

# **_RADUNA CENNI DI OBJECT DESIGN DOCUMENT_** 

## **Revision History** 

|**Data**|**Versione**|**Descrizione**|**Autori**|
|---|---|---|---|
|26/11/2026|0.1|Prima stesura del<br>documento.<br>Aggiunta del 1 Design<br>Pattern: Observer|GDC,SS|
|26/11/2026|0.2|Aggiunta del 2 Design<br>Pattern: Proxy<br>Aggiunto sommario.|EM,FS|



## **Sommario** 

|**REVISION HISTORY …………………………………………………………………………………………………..2**|
|---|
|**SOMMARIO ………………………………………………………………………………………………………….……2**|
|**TEAM MEMBERS ………………………………………………………………………………………………………3**|
|**1 - Design pattern: Observer …………………………………………………………………………..………4**|
|**2 - Design pattern: Proxy……..……………………………………………………………………………..……6**|



## **Team Members** 

|**Nome**|**Ruolo**|**Acronimo**|**Contatti**|
|---|---|---|---|
|Carmine Amato|Team Member,<br>gestione backend|CA|C.AMATO43@STU<br>DENTI.UNISA.IT|
|Raffaele Barbaro|Team Member,<br>gestione frontend|RB|R.BARBARO2@ST<br>UDENTI.UNISA.IT|
|Giuseppe Di<br>Capua|Team Member|GDC|G.DICAPUA18@ST<br>UDENTI.UNISA.IT|
|Simone Soldà|Team Member|SS|S.SOLDA1@STUD<br>ENTI.UNISA.IT|
|Francesco<br>Sannella|Team Member,<br>gestione frontend|FS|F.SANNELLA@ST<br>UDENTI.UNISA.IT|
|Enrico Marrazzo|Team<br>Member,gestione<br>backend/<br>database|EM|E.MARRAZZO6@S<br>TUDENTI.UNISA.IT|



## **1 - Design pattern: Observer** 

In Raduna, ogni Pubblico Amministratore ha la possibilità di chiudere un Need al termine dell’intervento operativo sul campo. La chiusura di un Need comporta automaticamente l’esecuzione di più operazioni verso i volontari coinvolti: l’assegnazione dei punti in classifica in base alla gravità del Need per i volontari che hanno effettuato il check-in, l’invio di un messaggio email di ringraziamento ai partecipanti e il rifiuto automatico delle candidature ancora in attesa di valutazione. 

Senza un modello strutturato, il sistema potrebbe diventare rigido e difficile da manutenere poiché la chiusura di ciascun Need richiederebbe di invocare direttamente e pedissequamente tutti i componenti dei diversi sottosistemi interessati (Gestione Scoreboard e Gestione Partecipazione e Assegnazioni), creando un forte accoppiamento. 

Questo meccanismo di aggiornamento e notificazione alla chiusura di un Need rientra perfettamente nelle casistiche affrontate dal design pattern Observer. Si ricorda che quest’ultimo è utilizzato per definire una relazione uno a molti tra oggetti, in cui un oggetto detto "Subject" mantiene una lista di altri oggetti dipendenti, detti "Observer", e li notifica automaticamente ogni volta che si verifica un cambiamento di stato (nel caso di Raduna, il passaggio dello stato del Need a "chiuso"). 

Ad esempio: si supponga che un Pubblico Amministratore chiuda un Need di gravità media a cui hanno partecipato 12 volontari. Al cambio di stato del Need, tutti gli observer registrati vengono notificati automaticamente: l’observer della Scoreboard accredita 20 punti a ciascuno dei 12 volontari con check-in, mentre l’observer delle partecipazioni invia loro l’email di ringraziamento e rifiuta le eventuali candidature rimaste in sospeso. 



<!-- Start of picture text -->
DESIGN PATTERN OBSERVER<br>Subject<br>Notify() {<br>foreach (o in observers) { + Attach(Observer): void<br>o.Update(); + Detach(Observer): void<br>{ + Notify(): void<br>{<br>-observers<br>1..*<br>««Interface»»<br>Observer<br>+ Update(): void<br>ConcreteObserver<br>- observerState<br>+ ConcreteObserver(ConcreteSubject)<br>+ Update(): void<br>-subject<br>ConcreteSubject<br>+ subjectState<br>+ GetState()<br>+ SetState()<br>GetState() {<br>return subjectState;<br>}<br>DESIGN PATTERN OBSERVER DI RADUNA<br><!-- End of picture text -->



<!-- Start of picture text -->
<<|nterface>><br>ObservableNeed<br>+ attach(NeedObserver): void<br>+ detach(NeedObserver): void<br>+ notify(): void△<br>Need<br>- nome: String<br>- descrizione: String<br>- indirizzolntervento: String<br>- gravita: String<br>- numeroVolontariRichiesti: int<br>- numeroVolontariAssegnati: int<br>- stato: String<br>- observers: NeedObserver[0.."]<br>+ detach(NeedObserver): void+ attach(NeedObserver): void osserva-need<br>+notr : (void<br>+ chiudiNeed(): void<br>notifica<br>-observers<br>«<|nterface>»<br>NeedObserver<br>+ update(Need): void<br>AssegnazionePuntiObserver RingraziamentoObserver<br>- need: ObservableNeed - need: ObservableNeed<br>+ update(Need): void + update(Need): void<br><!-- End of picture text -->

## **2 - Design pattern: Proxy** 

In Raduna, ogni Pubblico Amministratore opera per conto di un singolo ente sottoscrittore e può agire soltanto sulle risorse che appartengono al proprio ente. In particolare può modificare, rimuovere e chiudere esclusivamente i Need pubblicati dal proprio ente. Sempre e solo per i volontari assegnati a quei Need, può consultare il recapito telefonico e il contatto di emergenza e registrarne il check-out quando non è stato effettuato. Queste operazioni non possono essere eseguite dai Volontari. 

Senza un modello strutturato, il sistema potrebbe diventare rigido e difficile da manutenere. Ciascuna operazione del sottosistema Gestione Need dovrebbe infatti verificare da sé, in modo ripetuto, il ruolo dell'utente e l'ente di appartenenza della risorsa, mescolando i controlli di sicurezza con la logica di business. Ogni nuova funzionalità richiederebbe di replicare gli stessi controlli, con il rischio concreto di dimenticarne qualcuno e di esporre dati sensibili dei volontari, in contrasto con l'obiettivo di design "Sicurezza e protezione dati" e con il GDPR. 

Questo meccanismo di controllo degli accessi rientra perfettamente nelle casistiche affrontate dal design pattern **Proxy** , più nello specifico dal **Protection Proxy** . Si ricorda che quest'ultimo è utilizzato per fornire un oggetto sostituto, detto "Proxy", che espone la stessa interfaccia dell'oggetto reale, detto 

"RealSubject", e ne controlla l'accesso. Il Proxy riceve le richieste del client e verifica che questo disponga dei permessi necessari. Solo in caso affermativo inoltra la richiesta al RealSubject, altrimenti la rifiuta. Nel caso di Raduna, il controllo verifica che l'utente sia un Pubblico Amministratore e che la risorsa richiesta appartenga al suo ente. 

Ad esempio: si supponga che durante un'alluvione due enti gestiscano Need nella stessa zona, il Comune di Salerno e la Protezione Civile di Napoli. Il Pubblico Amministratore del Comune di Salerno prova a visualizzare il recapito telefonico e il contatto di emergenza dei 15 volontari assegnati a un Need pubblicato dalla Protezione Civile di Napoli. La richiesta viene **intercettata dal Proxy** , che rileva che il Need **non appartiene** all'ente del richiedente e la **rifiuta** senza mai inoltrarla all'oggetto reale. I **dati personali** dei volontari restano così **riservati** . Allo stesso modo, se lo stesso Pubblico Amministratore tentasse di chiudere quel Need, il Proxy bloccherebbe l'operazione. Di conseguenza non verrebbero notificati gli observer descritti nel capitolo 1 e non verrebbero assegnati punti né inviate email di ringraziamento in modo improprio. 



<!-- Start of picture text -->
DESIGN PATTERN PROXY<br><<Interface>><br>Servicelnterface<br>Client<br>+operation()<br>Proxy Service<br>- realService: Service<br>+ Proxy (s: Service) + operation()<br>+checkAccess()<br>+operation()<br>if (checkAccess())<br>realService.operation()<br>}<br>DESIGN PATTERN PROXY IN RADUNA<br><!-- End of picture text -->



<!-- Start of picture text -->
<<Interface>><br>GestioneNeed<br>DatiNeedControl + modificaNeed(Need): void<br>+ rimuoviNeed(Need): void<br>+ chiudiNeed(Need): void<br>+ getRecapitiVolontari(Need):List<Volontario><br>+registraCheckOut(Need,Volontario): void<br>GestioneNeedProxy RealGestioneNeed<br>-gestioneNeed:RealGestioneNeed<br>-utente:Utente + modificaNeed(Need): void<br>+ rimuoviNeed(Need): void<br>+ chiudiNeed(Need): void<br>+ modificaNeed(Need): void + getRecapitiVolontari(Need):List<Volontario><br>+ rimuoviNeed(Need): void +registraCheckOut(Need,Volontario): void<br>+ chiudiNeed(Need): void<br>+ getRecapitiVolontari(Need):List<Volontario><br>+ registraCheckOut(Need, Volontario): void<br>+ verificaAccesso(Need): boolean<br>if(verificaAccesso(Need)<br>gestioneNeed.chiudiNeed(Need);<br>}<br><!-- End of picture text -->

