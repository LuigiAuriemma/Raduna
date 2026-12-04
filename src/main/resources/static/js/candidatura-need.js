(() => {
    const dialog = document.getElementById("conferma-candidatura-dialog");
    const cancelLink = document.getElementById("annulla-conferma-candidatura");
    const form = dialog?.querySelector("form");
    const confirmButton = document.getElementById(
        "pulsante-conferma-candidatura"
    );

    if (!(dialog instanceof HTMLDialogElement)
            || !(cancelLink instanceof HTMLAnchorElement)
            || !(form instanceof HTMLFormElement)
            || !(confirmButton instanceof HTMLButtonElement)) {
        return;
    }

    dialog.addEventListener("cancel", (event) => {
        event.preventDefault();
        window.location.assign(cancelLink.href);
    });

    form.addEventListener("submit", () => {
        confirmButton.disabled = true;
    });

    window.addEventListener("pageshow", () => {
        confirmButton.disabled = false;
    });

    if (dialog.open) {
        dialog.close();
    }
    dialog.showModal();
})();
