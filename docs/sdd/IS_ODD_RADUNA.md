# RADUNA – Cenni di Object Design Document (ODD)

> Versione Markdown dell'ODD aggiornato, ripulita per la consultazione da parte degli agenti.
> Le immagini sono sostituite da descrizioni testuali, confrontate con i modelli in `docs/modelli/`.
> Le righe che iniziano con "Nota di conversione" non fanno parte del documento originale.

## Revision History

| Data | Versione | Descrizione | Autori |
|---|---|---|---|
| 26/11/2026 | 0.1 | Prima stesura del documento. Aggiunta del 1° Design Pattern: Observer | GDC, SS |
| 26/11/2026 | 0.2 | Aggiunta del 2° Design Pattern: Proxy. Aggiunto sommario. | EM, FS |

## Team Members

| Acronimo | Ruolo |
|---|---|
| CA | Team Member, gestione backend |
| RB | Team Member, gestione frontend |
| GDC | Team Member |
| SS | Team Member |
| FS | Team Member, gestione frontend |
| EM | Team Member, gestione backend/database |

## 1 - Design pattern: Observer

In Raduna, ogni Pubblico Amministratore ha la possibilità di chiudere un Need al termine dell'intervento operativo sul campo. La chiusura di un Need comporta automaticamente l'esecuzione di più operazioni verso i volontari coinvolti: l'assegnazione dei punti in classifica in base alla gravità del Need per i volontari che hanno effettuato il check-in, l'invio di un messaggio email di ringraziamento ai partecipanti e il rifiuto automatico delle candidature ancora in attesa di valutazione.

Senza un modello strutturato, il sistema potrebbe diventare rigido e difficile da manutenere poiché la chiusura di ciascun Need richiederebbe di invocare direttamente e pedissequamente tutti i componenti dei diversi sottosistemi interessati (Gestione Scoreboard e Gestione Partecipazione e Assegnazioni), creando un forte accoppiamento.

Questo meccanismo di aggiornamento e notificazione alla chiusura di un Need rientra perfettamente nelle casistiche affrontate dal design pattern Observer. Si ricorda che quest'ultimo è utilizzato per definire una relazione uno a molti tra oggetti, in cui un oggetto detto "Subject" mantiene una lista di altri oggetti dipendenti, detti "Observer", e li notifica automaticamente ogni volta che si verifica un cambiamento di stato (nel caso di Raduna, il passaggio dello stato del Need a "chiuso").

Ad esempio: si supponga che un Pubblico Amministratore chiuda un Need di gravità media a cui hanno partecipato 12 volontari. Al cambio di stato del Need, tutti gli observer registrati vengono notificati automaticamente: l'observer della Scoreboard accredita 20 punti a ciascuno dei 12 volontari con check-in, mentre l'observer delle partecipazioni invia loro l'email di ringraziamento e rifiuta le eventuali candidature rimaste in sospeso.

### Diagramma: Design Pattern Observer (schema generale)

- **Subject**: mantiene `observers` (1..*); metodi `Attach(Observer): void`, `Detach(Observer): void`, `Notify(): void`. In `Notify()`: `foreach (o in observers) { o.Update(); }`.
- **ConcreteSubject** (estende Subject): attributo `subjectState`; metodi `GetState()`, che restituisce `subjectState`, e `SetState()`.
- **Observer** (interfaccia): `Update(): void`.
- **ConcreteObserver** (implementa Observer): attributo `observerState` e riferimento `subject` al ConcreteSubject; costruttore `ConcreteObserver(ConcreteSubject)`, metodo `Update(): void`.

### Diagramma: Design Pattern Observer in Raduna

Modello: `docs/modelli/observer.drawio.xml`.

- **ObservableNeed** (interfaccia, ruolo Subject):
  - `attach(NeedObserver): void`
  - `detach(NeedObserver): void`
  - `notify(): void`
- **Need** (implementa ObservableNeed, ruolo ConcreteSubject):
  - attributi: `nome: String`, `descrizione: String`, `indirizzoIntervento: String`, `gravita: String`, `numeroVolontariRichiesti: int`, `numeroVolontariAssegnati: int`, `stato: String`, `observers: NeedObserver[0..*]`
  - metodi: `attach(NeedObserver): void`, `detach(NeedObserver): void`, `notify(): void`, `chiudiNeed(): void`
- **NeedObserver** (interfaccia, ruolo Observer): `update(Need): void`
- **AssegnazionePuntiObserver** (implementa NeedObserver): attributo `need: ObservableNeed`; metodo `update(Need): void`.
- **RingraziamentoObserver** (implementa NeedObserver): attributo `need: ObservableNeed`; metodo `update(Need): void`.

Relazioni: il soggetto **notifica** i propri `observers` (0..*); ogni observer concreto **osserva** un `need`.

> Nota di conversione: il testo affida agli observer anche il rifiuto automatico delle candidature in attesa, ma il diagramma non indica quale classe lo esegue.

## 2 - Design pattern: Proxy

In Raduna, ogni Pubblico Amministratore opera per conto di un singolo ente sottoscrittore e può agire soltanto sulle risorse che appartengono al proprio ente. In particolare può modificare, rimuovere e chiudere esclusivamente i Need pubblicati dal proprio ente. Sempre e solo per i volontari assegnati a quei Need, può consultare il recapito telefonico e il contatto di emergenza e registrarne il check-out quando non è stato effettuato. Queste operazioni non possono essere eseguite dai Volontari.

Senza un modello strutturato, il sistema potrebbe diventare rigido e difficile da manutenere. Ciascuna operazione del sottosistema Gestione Need dovrebbe infatti verificare da sé, in modo ripetuto, il ruolo dell'utente e l'ente di appartenenza della risorsa, mescolando i controlli di sicurezza con la logica di business. Ogni nuova funzionalità richiederebbe di replicare gli stessi controlli, con il rischio concreto di dimenticarne qualcuno e di esporre dati sensibili dei volontari, in contrasto con l'obiettivo di design "Sicurezza e protezione dati" e con il GDPR.

Questo meccanismo di controllo degli accessi rientra perfettamente nelle casistiche affrontate dal design pattern **Proxy**, più nello specifico dal **Protection Proxy**. Si ricorda che quest'ultimo è utilizzato per fornire un oggetto sostituto, detto "Proxy", che espone la stessa interfaccia dell'oggetto reale, detto "RealSubject", e ne controlla l'accesso. Il Proxy riceve le richieste del client e verifica che questo disponga dei permessi necessari. Solo in caso affermativo inoltra la richiesta al RealSubject, altrimenti la rifiuta. Nel caso di Raduna, il controllo verifica che l'utente sia un Pubblico Amministratore e che la risorsa richiesta appartenga al suo ente.

Ad esempio: si supponga che durante un'alluvione due enti gestiscano Need nella stessa zona, il Comune di Salerno e la Protezione Civile di Napoli. Il Pubblico Amministratore del Comune di Salerno prova a visualizzare il recapito telefonico e il contatto di emergenza dei 15 volontari assegnati a un Need pubblicato dalla Protezione Civile di Napoli. La richiesta viene **intercettata dal Proxy**, che rileva che il Need **non appartiene** all'ente del richiedente e la **rifiuta** senza mai inoltrarla all'oggetto reale. I **dati personali** dei volontari restano così **riservati**. Allo stesso modo, se lo stesso Pubblico Amministratore tentasse di chiudere quel Need, il Proxy bloccherebbe l'operazione. Di conseguenza non verrebbero notificati gli observer descritti nel capitolo 1 e non verrebbero assegnati punti né inviate email di ringraziamento in modo improprio.

### Diagramma: Design Pattern Proxy (schema generale)

Modello: `docs/modelli/DiagrammaDesignPatternProxy.drawio.xml`.

- **Client**: usa ServiceInterface.
- **ServiceInterface** (interfaccia): `operation()`.
- **Service** (implementa ServiceInterface, ruolo RealSubject): `operation()`.
- **Proxy** (implementa ServiceInterface): attributo `realService: Service`; costruttore `Proxy(s: Service)`, metodi `checkAccess()` e `operation()`. In `operation()`: `if (checkAccess()) { realService.operation(); }`.

### Diagramma: Design Pattern Proxy in Raduna

Modello: `docs/modelli/ImplementazioneProxyLambda.drawio.xml`.

- **DatiNeedControl** (ruolo Client): usa l'interfaccia GestioneNeed.
- **GestioneNeed** (interfaccia):
  - `modificaNeed(Need): void`
  - `rimuoviNeed(Need): void`
  - `chiudiNeed(Need): void`
  - `getRecapitiVolontari(Need): List<Volontario>`
  - `registraCheckOut(Need, Volontario): void`
- **RealGestioneNeed** (implementa GestioneNeed, ruolo RealSubject): gli stessi cinque metodi.
- **GestioneNeedProxy** (implementa GestioneNeed, ruolo Proxy):
  - attributi: `gestioneNeed: RealGestioneNeed`, `utente: Utente`
  - metodi: gli stessi cinque, più `verificaAccesso(Need): boolean`

Esempio nel diagramma: `if (verificaAccesso(need)) { gestioneNeed.chiudiNeed(need); }`.
