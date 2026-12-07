(() => {
    // Per i dettagli del volontario: usare /volontario/needs/{idNeed}/copertura,
    // data-need-id sul contenitore e gli stessi campi data-* della tabella.
    const contenitori = document.querySelectorAll("[data-copertura-url]");
    if (!contenitori.length) {
        return;
    }

    const errorMessage = document.querySelector(
        "[data-errore-aggiornamento-copertura]"
    );
    const pollingInterval = 2000;

    const aggiornaNeed = (elemento, copertura) => {
        if (elemento.dataset.needId
                && String(copertura.idNeed) !== elemento.dataset.needId) {
            throw new Error("La copertura ricevuta non corrisponde al Need visualizzato.");
        }

        const assegnati = elemento.querySelector("[data-volontari-assegnati]");
        const stato = elemento.querySelector("[data-stato-need]");
        if (!assegnati || !stato) {
            throw new Error("La vista non espone i campi della copertura del Need.");
        }

        assegnati.textContent = String(copertura.numeroVolontariAssegnati);
        stato.textContent = copertura.stato;

        const richiesti = elemento.querySelector("[data-volontari-richiesti]");
        if (richiesti) {
            richiesti.textContent = String(copertura.numeroVolontariRichiesti);
        }

        const azioneSollecito = elemento.querySelector("[data-sollecito-azione]");
        if (azioneSollecito) {
            const sollecitoDisponibile = copertura.stato === "aperto"
                && copertura.numeroVolontariAssegnati
                    < copertura.numeroVolontariRichiesti;
            azioneSollecito.hidden = !sollecitoDisponibile;
            const pulsanteSollecito = azioneSollecito.querySelector("button");
            if (pulsanteSollecito) {
                pulsanteSollecito.disabled = !sollecitoDisponibile;
            }
        }

        const barraCopertura = elemento.querySelector("[data-copertura-barra]");
        if (barraCopertura) {
            barraCopertura.value = copertura.numeroVolontariAssegnati;
            barraCopertura.max = copertura.numeroVolontariRichiesti;
        }
    };

    const aggiornaCopertura = async () => {
        let aggiornamentoFallito = false;

        // Per una vista singola, mettere data-copertura-url e data-need-id sul
        // contenitore e usare i campi data-* presenti nella tabella Need.
        for (const contenitore of contenitori) {
            try {
                const response = await fetch(contenitore.dataset.coperturaUrl, {
                    headers: {Accept: "application/json"},
                    cache: "no-store"
                });
                if (!response.ok) {
                    throw new Error(`Aggiornamento copertura fallito: ${response.status}`);
                }

                const coperture = await response.json();
                if (Array.isArray(coperture)) {
                    const coperturaPerNeed = new Map(
                        coperture.map((copertura) => [
                            String(copertura.idNeed),
                            copertura
                        ])
                    );
                    for (const riga of contenitore.querySelectorAll(
                        "[data-need-id]"
                    )) {
                        const copertura = coperturaPerNeed.get(riga.dataset.needId);
                        if (copertura) {
                            aggiornaNeed(riga, copertura);
                        }
                    }
                } else {
                    aggiornaNeed(contenitore, coperture);
                }
            } catch (errore) {
                console.error(errore);
                aggiornamentoFallito = true;
            }
        }

        if (errorMessage) {
            errorMessage.hidden = !aggiornamentoFallito;
        }

        window.setTimeout(aggiornaCopertura, pollingInterval);
    };

    aggiornaCopertura();
})();
