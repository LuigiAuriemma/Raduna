## Obiettivo e riferimenti

<!-- Descrivi il task autorizzato e i requisiti disponibili. Collega una Issue se presente; non inventare ID o documenti. -->

## Modifiche effettuate

<!-- Comportamento ottenuto e file principali. -->

## Verifiche

<!-- Comandi, esiti ed evidenze reali; verifiche non eseguite e motivo. Per SQL indicare il collaudo su MySQL. -->

## Modelli, assunzioni e decisioni

<!-- Fonti effettivamente consultate, lacune documentali, scostamenti autorizzati e decisioni PM necessarie. -->

## Flusso automatizzato (solo PR degli agenti)

<!-- I workflow compilano Closes #numero, Autorizzante e Responsabili assegnati. L'approvazione del piano deriva dalla label fase:implementazione applicata alla Issue dal TM assegnato dopo il piano. I metadati non autorizzano da soli il lavoro. Per PR manuali questa sezione e N/A. -->

## Review umana

<!-- Il TM richiede manualmente un revisore Write diverso dall'autore (e dagli assegnatari nel flusso automatizzato). Dopo le verifiche serve Files changed -> Review changes -> Approve -> Submit review sul commit finale. Un commento "approvato" non vale come review. Per Correzione AI riportare la PR in Draft e usare RICHIESTA CORREZIONE:. -->

- [ ] Modifiche entro il task autorizzato e coerenti con i vincoli del progetto.
- [ ] Verifiche pertinenti documentate, senza dichiarare superati controlli non eseguiti.
- [ ] Nessun segreto o dato personale aggiunto; nessun test indebolito.
- [ ] CI e Checkstyle superati prima dell'integrazione.
- [ ] Review umana indipendente APPROVED sul commit finale.

<!-- Le ultime caselle si completano soltanto dopo le verifiche e la review. Merge e accettazione restano umani. -->
