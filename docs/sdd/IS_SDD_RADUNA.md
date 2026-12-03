

# **_RADUNA_** 

# **_SYSTEM DESIGN DOCUMENT_** 

## **Revision History** 

|**Data**|**Versione**|**Descrizione**|**Autori**|
|---|---|---|---|
|14/11/2026|0.1|Prima stesura,<br>aggiunta design<br>goals e Trade-Off|CA, RB|
|14/11/2026|0.2|Aggiunta<br>gestione dei dati<br>persistenti|EM|
|17/11/2026|0.3|Aggiunta<br>Subsystem<br>Diagram,<br>Mapping<br>Hardware<br>Software e<br>Architectural<br>Diagram|CA,RB|
|17/11/2026|0.4|Aggiunta accesso<br>concorrente e<br>efficiente dei dati<br>nella tabella della<br>sezione 4.1|EM|
|19/11/2026|0.5|Rimozione<br>capitolo “Gestione<br>dei dati<br>persistenti”.<br>Aggiunta della<br>sezione 3.4: Servizi<br>di sottosistemi|CA|
|20/11/2026|0.6|Creazione di<br>“Gestione<br>registrazione e<br>accesso<br>volontario/pubbl.<br>amm.” in 3.4.2.<br>Ridenominazione<br>delle tabelle<br>“Gestione<br>messaggi” e<br>“Gestione<br>scoreboard”.|EM|
|21/11/2026|0.7|Aggiunta<br>architettura<br>sistema corrente|FS|



2 

|22/11/2026|0.8|Aggiunti sezione<br>definizioni,acroni<br>mi e<br>abbreviazioni, i<br>riferimenti, la<br>panoramica e il<br>glossario.|GDC|
|---|---|---|---|
|26/11/2026|0.9|Rimossi Logout<br>Volontario e<br>Logout Pubblico<br>Amministratore,<br>aggiunto Gestione<br>Uscita Utente con<br>Logout generale|FS|
|02/12/2026|1.0|Revisione e<br>correzione della<br>scomposizione in<br>sottosistemi|CA, SS|



## **Team Members** 

|**Nome**|**Ruolo**|**Acronimo**|**Contatti**|
|---|---|---|---|
|Carmine Amato|Team Member,<br>gestione backend|CA|C.AMATO43@STU<br>DENTI.UNISA.IT|
|Raffaele Barbaro|Team Member,<br>gestione frontend|RB|R.BARBARO2@ST<br>UDENTI.UNISA.IT|
|Giuseppe Di<br>Capua|Team Member|GDC|G.DICAPUA18@ST<br>UDENTI.UNISA.IT|
|Simone Soldà|Team Member|SS|S.SOLDA1@STUD<br>ENTI.UNISA.IT|
|Sannella<br>Francesco|Team Member,<br>gestione frontend|FS|F.SANNELLA@ST<br>UDENTI.UNISA.IT|
|Enrico Marrazzo|Team<br>Member,gestione<br>backend/databas<br>e|EM|E.MARRAZZO6@S<br>TUDENTI.UNISA.IT|



3 

## **Sommario** 

**REVISION HISTORY …………………………………………………………………………………………………..1 TEAM MEMBERS ………………………………………………………………………………………………………2 SOMMARIO ………………………………………………………………………………………………………….……2** 

4 

## **1 - Introduzione** 

### 1.1 Scopo del sistema 

Raduna è una piattaforma web dedicata al coordinamento dei cittadini volontari e delle risorse durante calamità naturali ed emergenze ambientali, progettata per mettere in contatto in modo strutturato e tempestivo gli enti territoriali competenti con chi si mobilita per prestare aiuto. 

La piattaforma centralizza i flussi comunicativi e logistici degli interventi, consentendo ai pubblici amministratori di organizzare, assegnare e monitorare le risorse sul territorio e ai volontari di individuare le attività compatibili con le proprie competenze. 

Le funzionalità principali offerte dal sistema comprendono: 

- gestione della registrazione, dell'accesso e dei profili di volontari e pubblici amministratori; 

- creazione e amministrazione delle emergenze, con monitoraggio in tempo reale delle risorse impiegate sul campo; 

- pubblicazione, consultazione e filtraggio dei Need territoriali; 

- gestione delle candidature, delle assegnazioni agli incarichi, delle notifiche e delle operazioni di check-in e check-out; 

- supporto informativo tramite avvisi istituzionali e consultazione del Chatbot AI Advisor integrato; 

- attribuzione dei punteggi e consultazione della Scoreboard dedicata ai volontari. 

5 

### 1.2 Obiettivi di design 

|**Rank**|**ID**|**ID Design**<br>**Goal**|**Descrizione**|**Categoria**|**RNF di**<br>**origine**|
|---|---|---|---|---|---|
|1|DG_01|Disponibilità<br>sistema|Il sistema deve<br>garantire<br>l'operatività<br>continua 24 ore<br>su 24, 7 giorni su<br>7, per assicurare<br>la gestione<br>immediata di<br>emergenze<br>improvvise.|Dependabi<br>lity|RNF_A_1|
|2|DG_02|Tempi di<br>risposta|Il sistema deve<br>garantire il<br>caricamento<br>delle pagine web<br>entro un tempo<br>massimo di 3<br>secondi e deve<br>rendere visibile<br>agli utenti ogni<br>variazione<br>relativa al<br>numero di<br>volontari<br>assegnati a un<br>Need entro 5<br>secondi.|Performan<br>ce|RNF_P_1<br>e<br>RNF_P_3|
|6|DG_03|Manutenibilit<br>à|Il codice<br>sorgente e<br>l'architettura<br>devono essere|Maintenan<br>ce|RNF_S_1<br>e<br>RNF_S_2|



6 

||||strutturati in<br>moduli ad alta<br>coesione e basso<br>accoppiamento<br>per facilitare<br>interventi<br>correttivi ed<br>evolutivi,<br>garantendo<br>l'utilizzo e la<br>manutenzione<br>del sistema per<br>almeno 3 anni<br>dal rilascio.|||
|---|---|---|---|---|---|
|3|DG_04|Resistenza ai<br>carichi|Il sistema deve<br>garantire un<br>funzionamento<br>stabile e privo di<br>interruzioni con<br>almeno 1.000<br>utenti connessi<br>contemporanea<br>mente.|Performan<br>ce|RNF_P_2|
|5|DG_05|Sicurezza e<br>protezione<br>dati|Il sistema deve<br>proteggere i dati<br>sensibili da<br>accessi non<br>autorizzati<br>tramite<br>crittografia e<br>controllo degli<br>accessi, nel<br>rispetto del<br>GDPR.|Dependabi<br>lity|RNF_A_4<br>,<br>RNF_LE_<br>2|
|8|DG_06|Intuitività di<br>interfaccia|L'interfaccia<br>deve essere<br>semplice e<br>chiara,<br>permettendo a<br>un utente alla<br>prima<br>esperienza di<br>completare le<br>operazioni<br>principali senza<br>assistenza.|End User|RNF_U_2|
|4|DG_07|Attendibilità|Il sistema deve|Dependabi|RNF_A_2|



7 

|||informativa|garantire che le<br>informazioni sui<br>Need mostrati<br>agli utenti<br>corrispondano<br>sempre<br>all'ultimo<br>aggiornamento<br>inserito dagli<br>enti.|lity||
|---|---|---|---|---|---|
|7|DG_08|Protezione<br>dei dati in<br>caso di<br>guasto|In caso di guasti,<br>il sistema non<br>deve perdere<br>quello che ha già<br>salvato.|Dependabi<br>lity|RNF_A_3|
|12|DG_09|Responsiven<br>ess|Il sistema deve<br>garantire un<br>design<br>responsive per<br>un’esperienza di<br>qualità da<br>smartphone, da<br>pc e da tablet, a<br>prescindere dalle<br>dimensioni del<br>display.|End User|RNF_U_1|
|10|DG_10|Conformità<br>Legale|Il sistema deve<br>seguire tutte<br>quante le<br>legislazioni che<br>concernono il<br>campo della<br>privacy<br>personale,<br>dell’intelligenza<br>artificiale e<br>dell'accessibilità<br>per le persone<br>con disabilità.|Dependabi<br>lity|RNF_LE_<br>1,<br>RNF_LE_<br>2 e<br>RNF_LE_<br>3|
|9|DG_11|Accesso in<br>browser|Il sistema deve<br>essere<br>accessibile<br>tramite un<br>browser web,<br>senza ulteriori<br>software<br>presenti sulla|End User|RNF_I_2|



8 

||||macchina.|||
|---|---|---|---|---|---|
|11|DG_12|Chatbot<br>in-house|Il Chatbot AI<br>advisor deve<br>basarsi su un<br>modello<br>linguistico open<br>source eseguito<br>in locale<br>sull'infrastruttura<br>della<br>piattaforma,<br>senza utilizzare<br>servizi di chatbot<br>o modelli<br>linguistici forniti<br>da terze parti<br>tramite servizi<br>esterni,<br>garantendo il<br>pieno controllo<br>sul codice e sui<br>dati trattati.|Maintenan<br>ce|RNF_I_1|



9 

### 1.2.1 Trade-off 

|**Trade-off**|**Descrizione**|
|---|---|
|**Tempi di risposta vs**<br>**risorse infrastrutturali**|In un contesto critico come quello della gestione<br>delle emergenze ambientali e di protezione civile<br>risulta cruciale garantire l'operatività continua 24/7<br>e un'esperienza fluida e reattiva. Per tale motivo, si è<br>considerato fondamentale ottimizzare i tempi di<br>risposta e la resistenza ai carichi, accettando un<br>maggiore impiego in termini di risorse server e<br>infrastruttura.<br>Dal lato dei volontari, l'immediatezza della risposta<br>è cruciale durante le fasi di mobilitazione sul<br>campo. Anche un lieve rallentamento nella<br>consultazione dei Need attivi, nell'invio della<br>candidatura o nella registrazione del check-in può<br>generare disorganizzazione e ritardare gli interventi.<br>Dal punto di vista della Pubblica Amministrazione,<br>ogni secondo di ritardo può tradursi in una perdita<br>di coordinamento sul territorio. I pubblici<br>amministratori necessitano di pubblicare Need,<br>valutare e accettare le candidature dei volontari e<br>monitorare l'aggiornamento della copertura in<br>tempo reale, mantenendo il sistema stabile anche<br>durante picchi improvvisi con almeno 1.000 utenti<br>connessi contemporaneamente.|
|**Tempi di consegna vs**<br>**funzionalità**|Si è deciso di favorire il rispetto delle invalicabili<br>scadenze di consegna a discapito della<br>completezza di alcune funzionalità non essenziali o<br>perfezionamenti marginali. Nel caso in cui le<br>tempistiche dovessero risultare stringenti, lo<br>sviluppo darà priorità alle funzionalità essenziali con<br>priorità elevata per garantire che il sistema soddisfi i<br>bisogni fondamentali di volontari e pubblici<br>amministratori già al primo rilascio. Tuttavia, il<br>sistema adotterà un approccio incrementale dove<br>funzionalità secondarie a priorità media o bassa<br>verranno rilasciate in fasi successive pianificate.|



10 

|**Sicurezza e conformità**<br>**legale vs rapidità d'uso**|Trattando dati sensibili dei volontari e operando con<br>enti istituzionali sottoscrittori, si è scelto di<br>privilegiare la Sicurezza e protezione dati e la<br>Conformità Legale rispetto alla massima<br>immediatezza d'accesso. Ciò comporta<br>l'introduzione di controlli di validazione rigorosi<br>sulle licenze degli enti, crittografia delle credenziali,<br>verifiche delle autorizzazioni e vincoli strutturali per<br>il rispetto di GDPR, AI Act e Legge Stanca. Sebbene<br>tali misure aggiungano passaggi nelle procedure di<br>registrazione e modifica, garantiscono l'affidabilità,<br>l'inclusività e la riservatezza richieste dal contesto<br>operativo.|
|---|---|
|**Sviluppo interno vs**<br>**tempi di sviluppo**|Si è deciso di privilegiare lo sviluppo interno del<br>Chatbot AI advisor a discapito della rapidità di<br>integrazione garantita da servizi di terze parti.<br>Sebbene questa scelta comporti un maggiore<br>sforzo progettuale e computazionale per il team,<br>risulta indispensabile per eliminare dipendenze da<br>fornitori esterni durante le emergenze e mantenere<br>il pieno controllo sul codice e sui dati trattati.|
|**Precisione della distanza**<br>**vs indipendenza da**<br>**servizi esterni**|Per il calcolo della distanza tra volontari e Need si è<br>scelto di usare le coordinate della zona del CAP,<br>conservate in una tabella del database, invece di un<br>servizio esterno di geolocalizzazione. In questo<br>modo il sistema non dipende da fornitori esterni<br>durante le emergenze e non invia a terzi i dati dei<br>volontari. Il prezzo è una distanza approssimata:<br>indirizzi con lo stesso CAP risultano a 0 km e in un<br>comune esteso l'errore può arrivare a qualche<br>chilometro, una precisione ritenuta sufficiente per<br>filtrare i Need entro una distanza massima.|



### 1.3 Definizioni 

- **Sottosistema** : Insieme di classi, associazioni, operazioni e vincoli correlati, organizzati per responsabilità e caratterizzati dai servizi offerti agli altri sottosistemi. 

- **Servizio e interfaccia** : Un servizio è un insieme di operazioni correlate per uno scopo comune. L'interfaccia definisce le operazioni accessibili agli altri sottosistemi. 

- **Design Goal** : Caratteristica di qualità o criterio progettuale prioritizzato, derivato principalmente dai requisiti non funzionali e anche da esigenze di dominio, cliente e progetto. 

- **Dati Persistenti** : dati che sopravvivono all'esecuzione del programma che li ha creati e che vengono memorizzati in modo permanente su una base di dati. 

11 

- **Mapping Hardware/Software** : studio e definizione dell'allocazione delle componenti logiche (software) sui nodi fisici (hardware) che compongono l'infrastruttura del sistema. 

- **Architettura Three-Tier chiusa** : pattern architetturale stratificato su tre livelli (Interface, Application Logic, Storage) in cui ogni livello può invocare esclusivamente i servizi offerti dal livello immediatamente sottostante. 

- **Need** : richiesta operativa o necessità specifica pubblicata da un ente della Pubblica Amministrazione durante un'emergenza, per la quale i volontari possono candidarsi. 

- **Chatbot AI Advisor** : assistente virtuale basato su intelligenza artificiale, sviluppato internamente (in-house), dedicato al supporto informativo per gli utenti della piattaforma. 

### Acronimi e abbreviazioni 

- **SDD** : _System Design Document_ 

- **RAD** : _Requirements Analysis Document_ 

- **SOW** : _Statement of Work_ 

- **RNF** : Requisiti Non Funzionali 

- **PA** : Pubblica Amministrazione 

- **GDPR** : _General Data Protection Regulation_ (Regolamento Generale sulla Protezione dei Dati) 

- **AI** : _Artificial Intelligence_ (Intelligenza Artificiale) 

- **DBMS** : _Database Management System_ 

- **UML** : _Unified Modeling Language_ 

- **HTTPS** : _HyperText Transfer Protocol Secure_ 

- **JDBC** : _Java Database Connectivity_ 

- **GPR** : Gestore Profili (sottosistema) 

- **GPA** : Gestore Partecipazione e Assegnazioni (sottosistema) 

- **GSI** : Gestore Supporto Informativo (sottosistema) 

- **GS** : Gestore Scoreboard (sottosistema) 

- **GN** : Gestore Need (sottosistema) 

- **GEM** : Gestore Emergenze e Monitoraggio (sottosistema) 

- **GDB** : Gestore Persistenza (sottosistema) 

### 1.4 Riferimenti 

**Nome riferimento Riferimento** 

12 

|**Libro**|“Object-Oriented Software<br>Engineering: Conquering Complex<br>and Changing Systems”, terza<br>edizione, Bernd Bruegge & Allen<br>Dutoit, 2014.|
|---|---|
|**Documento SOW**|C16_Raduna_SOW - Statement of<br>Work del Progetto Raduna|
|**RAD**|IS_RAD_RADUNA|



### 1.5 Panoramica 

Il System Design Document (SDD) è strutturato nei seguenti quattro capitoli: 

- **Capitolo 1** – Introduzione: presenta le finalità del sistema, gli obiettivi di design e i compromessi progettuali (trade-off) adottati. 

- **Capitolo 2** – Architettura del sistema corrente: descrive la struttura e l'organizzazione del sistema attualmente in uso. 

- **Capitolo 3** – Architettura del sistema proposto: illustra l'architettura progettata per Raduna, dettagliando le strategie di design e i servizi offerti. 

- **Capitolo 4** – Glossario: raccoglie e definisce i termini tecnici e di dominio impiegati nel documento. 

## **2 - Architettura del sistema** 

## **corrente** 

Il sistema Raduna nasce per superare i limiti strutturali e operativi degli strumenti attualmente utilizzati dagli enti preposti alla gestione delle emergenze per il reclutamento dei cittadini volontari. 

Tra questi figura HelpNeeded, una piattaforma web nata per raccogliere le disponibilità dei cittadini e trasmetterle via e-mail agli operatori dell'ente. Di seguito è riportata una panoramica generica dell'attuale progettazione architetturale di HelpNeeded: 

1. Il sistema attuale presenta un pattern architetturale di tipo three-tier chiuso 

2. I layer che compongono l'attuale architettura 

   - **Interfaccia utente** : comprende la pagina descrittiva e il modulo di registrazione, tramite il quale il cittadino inserisce nome, cognome, e-mail e indirizzo per manifestare una generica disponibilità ad aiutare; 

13 

- **Logica dell'applicazione** : si occupa di ricevere i dati inseriti nel modulo e di inviarli via e-mail agli operatori dell'ente, delegando il coordinamento e il contatto dei volontari a canali esterni alla piattaforma. 

- **Storage** : è il layer che si occupa di memorizzare e recuperare i dati anagrafici e gli indirizzi e-mail dei cittadini registrati. 

## **3 - Architettura del sistema proposto** 

### 3.1 Panoramica 

Il Capitolo 3 definisce l'architettura software proposta per il sistema **Raduna** , elaborata a partire dai requisiti del RAD e dagli obiettivi di design del Capitolo 1. Il sistema adotta un pattern architetturale _three-tier_ chiuso e suddivide il dominio applicativo in sottosistemi distinti, separando interfaccia utente, logica applicativa e persistenza dei dati. 

Nello specifico, il capitolo si articola nelle seguenti sezioni: 

- **Decomposizione in sottosistemi e livelli architetturali (Sezione 3.2):** individua i sottosistemi del dominio applicativo e della persistenza, ne rappresenta le dipendenze mediante il diagramma dei sottosistemi (Sezione 3.2.1) e definisce l'organizzazione nei livelli architetturali (Sezione 3.2.2). 

- **Mapping Hardware-Software (Sezione 3.3):** descrive l'allocazione delle componenti logiche sui nodi fisici dell'infrastruttura (client, server applicativo e database) attraverso un _deployment diagram_ UML. 

- **Servizi dei Sottosistemi (Sezione 3.4):** raccoglie le funzionalità offerte dai sottosistemi applicativi, associando ciascuna operazione alla relativa interfaccia di controllo. 

14 

### 3.2 Decomposizione in sottosistemi 

Di seguito sono riportati i sottosistemi individuati dalla decomposizione con relativa descrizione. 

|**ID**|**Nome**|**Descrizione**|
|---|---|---|
|GPR|Gestore Profili|Sottosistema che si<br>occupa di mettere a<br>disposizione i servizi utili<br>alla registrazione,<br>all'accesso e<br>all'amministrazione degli<br>account dei volontari e<br>dei pubblici<br>amministratori.|
|GPA|Gestore Partecipazione e<br>Assegnazioni|Sottosistema che si<br>occupa di mettere a<br>disposizione i servizi utili<br>alla gestione delle<br>candidature, delle<br>assegnazioni dei<br>volontari ai Need e delle<br>procedure di check-in e<br>check-out.|
|GSI|Gestore Supporto<br>Informativo|Sottosistema che si<br>occupa di mettere a<br>disposizione i servizi utili<br>alla pubblicazione e<br>visualizzazione degli<br>avvisi e alla<br>consultazione del<br>Chatbot AI advisor.|
|GS|Gestore Scoreboard|Sottosistema che si<br>occupa di mettere a<br>disposizione i servizi utili<br>all'assegnazione dei|



15 

|||punti e alla<br>visualizzazione e<br>filtraggio della<br>Scoreboard.|
|---|---|---|
|GN|Gestore Need|Sottosistema che si<br>occupa di mettere a<br>disposizione i servizi utili<br>alla pubblicazione, alla<br>consultazione, al<br>filtraggio e alla gestione<br>dei Need.|
|GEM|Gestore Emergenze e<br>Monitoraggio|Sottosistema che si<br>occupa di mettere a<br>disposizione i servizi utili<br>alla creazione e gestione<br>delle emergenze e al<br>monitoraggio delle<br>risorse impegnate sul<br>campo.|
|GDB|Gestore Persistenza|Sottosistema che si<br>occupa di mettere a<br>disposizione i servizi utili<br>per poter gestire la<br>persistenza dei dati.|



16 

#### 3.2.1 Diagramma dei sottosistemi 

Individuati tutti i sottosistemi di interesse, è stato successivamente possibile definir e il diagramma delle componenti in cui sono riportati i sottosistemi e le dipendenze che li caratterizzano. 

In particolare, data una coppia di sottosistemi, quando questi sono collegati da una freccia allora si ha che il sottosistema dal lato della coda della freccia dipende dal sottosistema dal lato della punta della freccia. All'interno dell'architettura di Raduna, tutti i sottosistemi applicativi dipendono dal componente Storage per le operazioni di lettura e scrittura dei dati persistenti, il quale a sua volta dipende dal componente DBMS. 

17 



<!-- Start of picture text -->
GS<br>GPA GPR GSI<br>A<br>GN GEM<br><<Component>><br>Storage<br>DBMS<br><!-- End of picture text -->

_Nota: Siamo a conoscenza di un ciclo di dipendenze tra_ 

#### 3.2.2 Definizione dei livelli architetturali 

Per il progetto **Raduna** è stato scelto il pattern architetturale di tipo **three-tier chiuso** . In un'architettura stratificata chiusa, ogni livello può accedere esclusivamente ai servizi offerti dal livello immediatamente sottostante, esponendo a sua volta i propri servizi al livello immediatamente sovrastante. 

I livelli che compongono l'architettura del sistema sono i seguenti: 

- **Interface:** racchiude tutti gli oggetti boundary con cui interagiscono i Volontari e i Pubblici Amministratori. Richiede i servizi esposti dal livello applicativo sottostante senza accedere mai direttamente alla persistenza. 

- **Application Logic:** racchiude la logica applicativa contenendo tutti quanti i sottosistemi che si occupano di gestire la logica di business. 

18 

- **Storage:** incapsula la logica di accesso ai dati e fornisce al Service Layer i servizi per memorizzare, aggiornare e recuperare gli oggetti persistenti ( _Entity_ ) dal database relazionale. 

La scelta di adottare un'architettura chiusa risponde direttamente all'obiettivo di design di **Manutenibilità** : l'isolamento tra i livelli riduce l'accoppiamento e consente di modificare l'interfaccia grafica o il motore di persistenza senza impattare sulla logica applicativa. 

19 



<!-- Start of picture text -->
Interface<br><<Component>><br>User Interface<br><!-- End of picture text -->



<!-- Start of picture text -->
Application Logic<br><<Component>>7<br>GS<br><<Component>> <<Component>> <<Component><br>GPA GPR GSI<br>本<br><<Component>>5 <<Component>>7<br>GN GEM<br>O<br>Storage<br><<Component>><br>Storage<br><!-- End of picture text -->

20 

### 3.3 Mapping Hardware-Software 

L'applicazione web sviluppata si basa su un mapping hardware/software costituito da una componente lato server, una componente lato client ed una per la persistenza. 

Il sistema viene effettivamente gestito da un web server non distribuito sul quale risiedono i sottosistemi applicativi e il componente Storage, il quale controlla le richieste effettuate dalle componenti lato client. 

Le componenti lato client sono rappresentate da dispositivi _PC/MAC_ e _Dispositivo Mobile_ dotati di un web browser attraverso cui gli utenti (volontari e pubblici amministratori) possono accedere al sistema tramite protocollo <<HTTPS>>. 

La gestione dei dati viene eseguita da una componente rappresentativa del database ( _Database Host_ ), ospitante il DBMS e connessa al server tramite protocollo <<JDBC>>. 

Di seguito un UML deployment diagram che descrive il mapping hardware/software. 

21 



<!-- Start of picture text -->
<<Device>> <<Device>><br>PC/MAC Dispositivo Mobile<br><<Component> <<Component>><br>Browser Browser<br><<HTTPS>> <<HTTPS>><br><!-- End of picture text -->



<!-- Start of picture text -->
<<Device>><br>Tomcat Web Server + Java SpringBoot<br><!-- End of picture text -->



<!-- Start of picture text -->
<<Component>>5<br>GS<br><<Component>>GPA <<Component>>5GPR 4 GSI<br>A<br>GN GEM<br>A<br><<Component>><br>Storage<br><!-- End of picture text -->



<!-- Start of picture text -->
<<JDBC>><br><<Device>><br>Database Host<br>MySQL<br><!-- End of picture text -->

22 

### 3.4 Servizi dei Sottosistemi 

Ciascun sottosistema espone i propri servizi attraverso una o più interfacce di controllo che raggruppano le operazioni correlate individuate in fase di analisi, nascondendo la decomposizione interna al sottosistema. 

#### 3.4.1 Gestione Need 

|**Gestione Visualiz**|**zazione Need**|
|---|---|
|**Nome Funzionalità**|**Interfaccia**|
|Visualizzazione Lista Need|VisualizzazioneNeedControl|
|Visualizzazione Dettagli Need|VisualizzazioneNeedControl|
|Filtraggio Need per Categoria e per<br>Distanza|VisualizzazioneNeedControl|
|Visualizzazione Need Pubblicati|VisualizzazioneNeedControl|
|Visualizzazione Need su Mappa|VisualizzazioneNeedControl|



|**Gestione Dati Need**|
|---|
|**Nome Funzionalità**<br>**Interfaccia**|
|Pubblicazione Need<br>DatiNeedControl|
|Modifica Need<br>DatiNeedControl|
|Rimuovi Need<br>DatiNeedControl|
|Chiusura Need<br>DatiNeedControl|
|Aggiornamento Copertura Need<br>DatiNeedControl|
|Indicazioni Stradali Verso il Need<br>DatiNeedControl|



|**Interfacce Agg**|**iuntive**|
|---|---|
|**Nome Funzionalità**|**Interfaccia**|
|Verifica Check-Out Volontari del Need|VerificaCheckOutNeed|
|Notifica Chiusura Need|NotificaChiusuraNeed|



_Nota: GN implementa l'interfaccia VerificaNeedEmergenza esposta da GEM. Inoltre, GN espone le interfacce VerificaCheckOutNeed (implementata da GPA per verificare prima della chiusura del Need che tutti i volontari con check-in abbiano registrato il check-out) e_ 

23 

_NotificaChiusuraNeed (implementata da GPA e GS per eseguire le azioni successive alla chiusura senza creare dipendenze inverse da GN verso GPA o GS)._ 

#### 3.4.2 Gestione Profili 

|**Gestione registrazion**|**e e accesso Volontario**|
|---|---|
|**Nome Funzionalità**|**Interfaccia**|
|Registrazione Volontario|AccessoVolontarioControl|
|Login Volontario|AccessoVolontarioControl|



|**Gestione acc**|**ount Volontario**|
|---|---|
|**Nome Funzionalità**|**Interfaccia**|
|Modifica Profilo Volontario|AccountVolontarioControl|
|Visualizzazione Area Personale<br>Volontario|AccountVolontarioControl|
|Cancellazione account Volontario|AccountVolontarioControl|
|Gestione Disponibilità Volontario|AccountVolontarioControl|
|**Gestione registrazione e acc**|**esso Pubblico Amministratore**|
|**Nome Funzionalità**|**Interfaccia**|
|Registrazione Pubblico<br>Amministratore|AccessoPubblicoAmministratoreContr<br>ol|
|Login Pubblico Amministratore|AccessoPubblicoAmministratoreContr<br>ol|



|**Gestione account P**|**ubblico Amministratore**|
|---|---|
|**Nome Funzionalità**|**Interfaccia**|
|Modifica Dati Pubblico<br>Amministratore|AccountPubblicoAmministratoreContr<br>ol|
|Visualizzazione Area Personale<br>Pubblico Amministratore|AccountPubblicoAmministratoreContr<br>ol|



24 



<!-- Start of picture text -->
Cancellazione Account Pubblico  AccountPubblicoAmministratoreContr<br>Amministratore  ol<br><!-- End of picture text -->

|**Gestione uscita Utente**|
|---|
|**Nome Funzionalità**<br>**Interfaccia**|
|Logout<br>LogoutControl|



#### 3.4.3 Gestione Partecipazioni e Assegnazioni 

|**Gestione Notifiche**|
|---|
|**Nome Funzionalità**<br>**Interfaccia**|
|Notifica Assegnazione Incarico<br>MessaggiControl|
|Sollecito Risorse Mancanti<br>MessaggiControl|
|Messaggio di Ringraziamento<br>MessaggiControl|



|**Gestione Visualizza**|**zione Partecipazioni**|
|---|---|
|**Nome Funzionalità**|**Interfaccia**|
|Visualizzazione Partecipazioni|VisualizzazionePartecipazioniControl|
|Visualizzazione Candidature Need|VisualizzazionePartecipazioniControl|
|Visualizzazione Recapiti Volontari<br>Assegnati|VisualizzazionePartecipazioniControl|



|**Gestione Dati Pa**|**rtecipazioni**|
|---|---|
|**Nome Funzionalità**|**Interfaccia**|
|Candidatura Need|DatiPartecipazioniControl|
|Accettazione Candidatura Volontario|DatiPartecipazioniControl|



25 

|Check-in Need|DatiPartecipazioniControl|
|---|---|
|Check-out Need|DatiPartecipazioniControl|
|Annullamento Partecipazione|DatiPartecipazioniControl|
|Registrazione Check-out da parte del<br>Pubblico Amministratore|DatiPartecipazioniControl|
|Rifiuto Candidatura Volontario|DatiPartecipazioniControl|



_Nota: Il sottosistema GPA implementa le interfacce VerificaCheckOutNeed e NotificaChiusuraNeed definite in GN, fornendo l'elenco dei volontari che non hanno ancora effettuato il check-out al momento della chiusura di un Need ed eseguendo il rifiuto automatico delle candidature in attesa e l'invio dei messaggi di ringraziamento_ 

#### 3.4.4 Gestione Emergenze e Monitoraggio 

|**Gestione Visualizza**|**zione Emergenze**|
|---|---|
|**Nome Funzionalità**|**Interfaccia**|
|Visualizzazione Emergenze Pubblico<br>Amministratore|VisualizzazioneEmergenzeControl|
|Visualizzazione Emergenze Attive|VisualizzazioneEmergenzeControl|
|Monitoraggio Risorse sul Campo|VisualizzazioneEmergenzeControl|



|**Gestione Dati**|**Emergenze**|
|---|---|
|**Nome Funzionalità**|**Interfaccia**|
|Creazione Emergenza|DatiEmergenzeControl|
|Modifica Emergenza|DatiEmergenzeControl|
|Chiusura Emergenza|DatiEmergenzeControl|
|Valutazione Finale Emergenza|DatiEmergenzeControl|



|**Interfacce Agg**|**iuntive**|
|---|---|
|**Nome Funzionalità**|**Interfaccia**|
|Verifica Chiusura Need dell’emergenza|VerificaNeedEmergenza|



26 

_Nota: L'interfaccia VerificaNeedEmergenza è definita in GEM ed è implementata da GN, così da permettere a DatiEmergenzeControl di verificare che tutti i Need associati a un'emergenza siano chiusi prima di procedere alla chiusura (Chiusura Emergenza), senza introdurre dipendenze da GEM verso GN._ 

#### 3.4.5 Gestione Supporto Informativo 

|**Gestione IA**|
|---|
|**Nome Funzionalità**<br>**Interfaccia**|
|Consultazione Chatbot AI Advisor<br>GestioneIAControl|



|**Gestione Avvisi**|
|---|
|**Nome Funzionalità**<br>**Interfaccia**|
|Pubblicazione Avvisi<br>AvvisiControl|
|Visualizzazione Avvisi<br>AvvisiControl|
|Modifica Avviso<br>AvvisiControl|
|Rimozione Avviso<br>AvvisiControl|
|Notifica Nuovo Avviso<br>AvvisiControl|



_Nota: Il sottosistema GPA implementa le interfacce VerificaCheckOutNeed e NotificaChiusuraNeed definite in GN, fornendo l'elenco dei volontari che non hanno ancora effettuato il check-out al momento della chiusura di un Need ed eseguendo il rifiuto automatico delle candidature in attesa e l'invio dei messaggi di ringraziamento._ 

#### 3.4.6 Gestione Scoreboard 

|**Gestione interazione**|**Scoreboard**|
|---|---|
|**Nome Funzionalità**|**Interfaccia**|
|Visualizzazione Scoreboard|ScoreboardControl|
|Filtraggio Scoreboard per categoria|ScoreboardControl|
|Assegnazione Punti Volontario|ScoreboardControl|
|Visibilità nella Scoreboard|ScoreboardControl|



27 

_Nota: Il sottosistema GS implementa l'interfaccia NotificaChiusuraNeed definita in GN, consentendo l'assegnazione automatica dei punti ai volontari che hanno effettuato il check-in alla chiusura di un Need senza introdurre dipendenze da GN verso GS._ 

## **4 - Glossario** 

|**Sigla/Termine**|**Definizione**|
|---|---|
|Avviso|Comunicazione informativa pubblicata sulla<br>piattaforma per fornire aggiornamenti e indicazioni<br>rilevanti agli utenti durante le emergenze.|
|Candidatura|Richiesta inviata da un volontario per partecipare a<br>un Need. Se accettata dal pubblico amministratore, la<br>candidatura si trasforma in un incarico assegnato.|
|Chatbot AI Advisor|Assistente virtuale basato su intelligenza artificiale,<br>sviluppato internamente senza dipendenze da servizi<br>o API di terze parti, dedicato alla consultazione e al<br>supporto informativo.|
|Emergenza|Evento critico di natura ambientale o di protezione<br>civile creato e monitorato dagli enti competenti che<br>richiede la mobilitazione di volontari e risorse sul<br>campo.|
|HelpNeeded|Piattaforma web per raccogliere disponibilità dei<br>cittadini e trasmetterle via e-mail agli operatori; il<br>coordinamento avviene esternamente.|
|Need|Richiesta operativa o necessità specifica pubblicata<br>da un ente della Pubblica Amministrazione durante<br>un'emergenza, per la quale i volontari possono<br>candidarsi e venire assegnati.|
|Pubblico<br>Amministratore|Attore istituzionale rappresentante di un ente<br>preposto alla gestione delle emergenze, abilitato a<br>creare emergenze, pubblicare Need e valutare<br>candidature.|
|Scoreboard|Classifica dei volontari basata sui punti ottenuti per le<br>attività svolte e filtrabile per categoria.|
|Volontario|Cittadino registrato sulla piattaforma che mette a<br>disposizione le proprie competenze, mezzi e<br>disponibilità per rispondere ai Need durante le<br>emergenze.|



28 

29 

