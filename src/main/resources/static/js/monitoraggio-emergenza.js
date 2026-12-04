(() => {
    const table = document.querySelector("[data-monitoraggio-url]");
    if (!table) {
        return;
    }

    const errorMessage = document.getElementById(
        "errore-aggiornamento-monitoraggio"
    );
    const pollingInterval = 2000;

    const aggiornaRighe = (needs) => {
        const needsPerId = new Map(
            needs.map((need) => [String(need.idNeed), need])
        );
        for (const row of table.querySelectorAll("[data-need-id]")) {
            const need = needsPerId.get(row.dataset.needId);
            if (!need) {
                continue;
            }
            row.querySelector("[data-volontari-richiesti]").textContent =
                String(need.numeroVolontariRichiesti);
            row.querySelector("[data-volontari-assegnati]").textContent =
                String(need.numeroVolontariAssegnati);
            row.querySelector("[data-volontari-presenti]").textContent =
                String(need.numeroVolontariPresenti);
            row.querySelector("[data-stato-need]").textContent = need.stato;
        }
    };

    const aggiornaMonitoraggio = async () => {
        try {
            const response = await fetch(table.dataset.monitoraggioUrl, {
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
