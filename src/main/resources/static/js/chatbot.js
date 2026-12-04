(() => {
    const form = document.querySelector("[data-chatbot-form]");
    const cronologia = document.querySelector("[data-chatbot-cronologia]");
    if (!form || !cronologia) {
        return;
    }

    const asyncUrl = form.dataset.asyncUrl;
    if (!asyncUrl) {
        return;
    }

    const selectNeed = form.querySelector("#idNeed");
    const textareaDomanda = form.querySelector("#domanda");
    const pulsanteInvio = form.querySelector("[data-chatbot-submit]");
    const statoVuoto = cronologia.querySelector("[data-chatbot-vuoto]");
    const needsVuoti = form.querySelector("[data-needs-vuoti]");
    const erroreGenerale = document.querySelector("[data-errore-generale]");
    const erroreNeed = form.querySelector("[data-errore-need]");
    const erroreDomanda = form.querySelector("[data-errore-domanda]");
    const maxDomandaLength = 1000;

    const scorriInFondo = () => {
        cronologia.scrollTop = cronologia.scrollHeight;
    };

    const aggiornaStatoVuoto = () => {
        if (!statoVuoto) {
            return;
        }
        const presentiMessaggi =
                cronologia.querySelector(".chatbot-messaggio") !== null;
        statoVuoto.hidden = presentiMessaggi;
    };

    const pulisciErrori = () => {
        if (erroreGenerale) {
            erroreGenerale.textContent = "";
            erroreGenerale.hidden = true;
        }
        if (erroreNeed) {
            erroreNeed.textContent = "";
            erroreNeed.hidden = true;
        }
        if (erroreDomanda) {
            erroreDomanda.textContent = "";
            erroreDomanda.hidden = true;
        }
        if (selectNeed) {
            selectNeed.classList.remove("is-invalid");
            selectNeed.setAttribute("aria-invalid", "false");
            selectNeed.removeAttribute("aria-describedby");
        }
        if (textareaDomanda) {
            textareaDomanda.classList.remove("is-invalid");
            textareaDomanda.setAttribute("aria-invalid", "false");
            textareaDomanda.removeAttribute("aria-describedby");
        }
    };

    const mostraErrore = (testo, campo) => {
        if (campo === "idNeed" && erroreNeed && selectNeed) {
            erroreNeed.textContent = testo;
            erroreNeed.hidden = false;
            selectNeed.classList.add("is-invalid");
            selectNeed.setAttribute("aria-invalid", "true");
            selectNeed.setAttribute("aria-describedby", "erroreNeed");
            selectNeed.focus();
            return;
        }
        if (campo === "domanda" && erroreDomanda && textareaDomanda) {
            erroreDomanda.textContent = testo;
            erroreDomanda.hidden = false;
            textareaDomanda.classList.add("is-invalid");
            textareaDomanda.setAttribute("aria-invalid", "true");
            textareaDomanda.setAttribute("aria-describedby", "erroreDomanda");
            textareaDomanda.focus();
            return;
        }
        if (erroreGenerale) {
            erroreGenerale.textContent = testo;
            erroreGenerale.hidden = false;
        }
    };

    const aggiornaOpzioniNeed = (needs) => {
        if (!selectNeed || !Array.isArray(needs)) {
            return;
        }
        selectNeed.replaceChildren();
        const opzionePredefinita = document.createElement("option");
        opzionePredefinita.value = "";
        opzionePredefinita.textContent = "Nessun Need specifico";
        selectNeed.appendChild(opzionePredefinita);

        for (const need of needs) {
            const opzione = document.createElement("option");
            opzione.value = String(need.idNeed);
            opzione.textContent = need.nome;
            selectNeed.appendChild(opzione);
        }
        selectNeed.value = "";

        if (needsVuoti) {
            needsVuoti.hidden = needs.length > 0;
        }
    };

    const creaElementoMessaggio = ({
        ruolo,
        testo,
        nomeNeed = null,
        diRiserva = false,
        inAttesa = false
    }) => {
        const articolo = document.createElement("article");
        articolo.classList.add("chatbot-messaggio");
        if (inAttesa) {
            articolo.classList.add("chatbot-messaggio-attesa");
        } else if (ruolo === "utente") {
            articolo.classList.add("chatbot-messaggio-utente");
        } else if (diRiserva) {
            articolo.classList.add("chatbot-messaggio-riserva");
        } else {
            articolo.classList.add("chatbot-messaggio-assistente");
        }

        const intestazione = document.createElement("header");
        intestazione.className = "chatbot-intestazione";

        const etichettaRuolo = document.createElement("span");
        etichettaRuolo.className = "chatbot-ruolo";
        if (ruolo === "utente") {
            etichettaRuolo.textContent = "Tu";
        } else if (diRiserva) {
            etichettaRuolo.textContent = "Messaggio di riserva";
        } else {
            etichettaRuolo.textContent = "Raduna AI Advisor";
        }
        intestazione.appendChild(etichettaRuolo);

        if (nomeNeed) {
            const badgeNeed = document.createElement("span");
            badgeNeed.className = "chatbot-contesto-need";
            badgeNeed.textContent = `Need: ${nomeNeed}`;
            intestazione.appendChild(badgeNeed);
        }

        const paragrafo = document.createElement("p");
        paragrafo.className = "chatbot-testo";
        paragrafo.textContent = testo;

        articolo.appendChild(intestazione);
        articolo.appendChild(paragrafo);
        return articolo;
    };

    const impostaCaricamento = (attivo) => {
        cronologia.setAttribute("aria-busy", attivo ? "true" : "false");
        if (pulsanteInvio) {
            pulsanteInvio.disabled = attivo;
            pulsanteInvio.textContent = attivo ? "Invio in corso..." : "Invia domanda";
        }
    };

    const leggiNeedSelezionato = () => {
        if (!selectNeed || !selectNeed.value) {
            return {idNeed: null, nomeNeed: null};
        }
        const parsedId = Number(selectNeed.value);
        if (!Number.isInteger(parsedId) || parsedId <= 0) {
            return {idNeed: null, nomeNeed: null, nonValido: true};
        }
        const selectedOption = selectNeed.selectedOptions[0];
        return {
            idNeed: parsedId,
            nomeNeed: selectedOption ? selectedOption.textContent : null
        };
    };

    const estraiJsonSicuro = async (response) => {
        try {
            return await response.json();
        } catch {
            return null;
        }
    };

    scorriInFondo();

    form.addEventListener("submit", async (event) => {
        event.preventDefault();
        if (!textareaDomanda || (pulsanteInvio && pulsanteInvio.disabled)) {
            return;
        }

        pulisciErrori();

        const domanda = textareaDomanda.value.trim();
        if (!domanda || domanda.length > maxDomandaLength) {
            mostraErrore(
                "Inserisci una domanda di massimo 1000 caratteri.",
                "domanda"
            );
            return;
        }

        const selezioneNeed = leggiNeedSelezionato();
        if (selezioneNeed.nonValido) {
            mostraErrore(
                "Seleziona un Need disponibile valido oppure nessun Need specifico.",
                "idNeed"
            );
            return;
        }

        const messaggioUtenteEl = creaElementoMessaggio({
            ruolo: "utente",
            testo: domanda,
            nomeNeed: selezioneNeed.nomeNeed
        });
        const messaggioAttesaEl = creaElementoMessaggio({
            ruolo: "assistente",
            testo: "Sto elaborando la risposta...",
            inAttesa: true
        });

        if (statoVuoto) {
            statoVuoto.hidden = true;
        }
        cronologia.appendChild(messaggioUtenteEl);
        cronologia.appendChild(messaggioAttesaEl);
        scorriInFondo();
        impostaCaricamento(true);

        const headers = {
            "Content-Type": "application/json",
            Accept: "application/json"
        };
        if (form.dataset.csrfHeader && form.dataset.csrfToken) {
            headers[form.dataset.csrfHeader] = form.dataset.csrfToken;
        }

        try {
            const response = await fetch(asyncUrl, {
                method: "POST",
                credentials: "same-origin",
                headers,
                body: JSON.stringify({
                    domanda,
                    idNeed: selezioneNeed.idNeed
                })
            });

            if (response.redirected
                    || response.status === 401
                    || response.status === 403) {
                window.location.assign("/login");
                return;
            }

            const data = await estraiJsonSicuro(response);
            if (!response.ok || !data || !data.messaggioAssistente) {
                messaggioUtenteEl.remove();
                messaggioAttesaEl.remove();
                aggiornaStatoVuoto();
                if (data && data.needs) {
                    aggiornaOpzioniNeed(data.needs);
                }
                mostraErrore(
                    (data && data.errore)
                        || "Non è stato possibile elaborare la richiesta. Riprova più tardi.",
                    data ? data.campoErrore : null
                );
                return;
            }

            if (data.messaggioUtente) {
                const needBadge = messaggioUtenteEl.querySelector(".chatbot-contesto-need");
                if (!needBadge && data.messaggioUtente.nomeNeed) {
                    const header = messaggioUtenteEl.querySelector(".chatbot-intestazione");
                    const badge = document.createElement("span");
                    badge.className = "chatbot-contesto-need";
                    badge.textContent = `Need: ${data.messaggioUtente.nomeNeed}`;
                    header.appendChild(badge);
                }
            }

            const messaggioAssistenteEl = creaElementoMessaggio({
                ruolo: data.messaggioAssistente.ruolo,
                testo: data.messaggioAssistente.testo,
                diRiserva: Boolean(data.messaggioAssistente.diRiserva)
            });
            messaggioAttesaEl.replaceWith(messaggioAssistenteEl);
            textareaDomanda.value = "";
            scorriInFondo();
            textareaDomanda.focus();
        } catch (errore) {
            console.error(errore);
            messaggioUtenteEl.remove();
            messaggioAttesaEl.remove();
            aggiornaStatoVuoto();
            mostraErrore("Impossibile contattare il server. Riprova tra poco.", null);
        } finally {
            impostaCaricamento(false);
        }
    });
})();
