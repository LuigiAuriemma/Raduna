(() => {
    const monitoraggio = document.querySelector("[data-monitoraggio-url]");
    if (!monitoraggio) {
        return;
    }

    const errorMessage = document.getElementById(
        "errore-aggiornamento-monitoraggio"
    );
    const emptyState = document.getElementById("stato-vuoto-monitoraggio");
    const tableContainer = document.getElementById("tabella-monitoraggio");
    const tbody = tableContainer.querySelector("tbody");
    const pollingInterval = 2000;

    const creaRiga = () => {
        const row = document.createElement("tr");
        const name = document.createElement("th");
        name.scope = "row";
        name.dataset.needNome = "";
        row.append(name);

        for (const attribute of [
            "volontariRichiesti",
            "volontariAssegnati",
            "volontariPresenti",
            "statoNeed"
        ]) {
            const cell = document.createElement("td");
            cell.dataset[attribute] = "";
            row.append(cell);
        }
        return row;
    };

    const aggiornaRighe = (needs) => {
        const righeEsistenti = new Map(
            Array.from(tbody.querySelectorAll("[data-need-id]"))
                .map((row) => [row.dataset.needId, row])
        );
        const idNeedAggiornati = new Set();

        for (const need of needs) {
            const idNeed = String(need.idNeed);
            idNeedAggiornati.add(idNeed);
            const row = righeEsistenti.get(idNeed) ?? creaRiga();
            row.dataset.needId = idNeed;

            const campi = [
                ["[data-need-nome]", need.nome],
                ["[data-volontari-richiesti]", need.numeroVolontariRichiesti],
                ["[data-volontari-assegnati]", need.numeroVolontariAssegnati],
                ["[data-volontari-presenti]", need.numeroVolontariPresenti],
                ["[data-stato-need]", need.stato]
            ];
            for (const [selettore, valore] of campi) {
                row.querySelector(selettore).textContent = String(valore ?? "");
            }
            tbody.append(row);
        }

        for (const [idNeed, row] of righeEsistenti) {
            if (!idNeedAggiornati.has(idNeed)) {
                row.remove();
            }
        }

        const needsVuoti = needs.length === 0;
        tableContainer.hidden = needsVuoti;
        emptyState.hidden = !needsVuoti;
    };

    const aggiornaMonitoraggio = async () => {
        try {
            const response = await fetch(monitoraggio.dataset.monitoraggioUrl, {
                headers: {Accept: "application/json"},
                cache: "no-store"
            });
            if (!response.ok) {
                throw new Error(
                    `Aggiornamento monitoraggio fallito: ${response.status}`
                );
            }
            aggiornaRighe(await response.json());
            errorMessage.hidden = true;
        } catch (error) {
            console.error(error);
            errorMessage.hidden = false;
        }
        window.setTimeout(aggiornaMonitoraggio, pollingInterval);
    };

    window.setTimeout(aggiornaMonitoraggio, pollingInterval);
})();
