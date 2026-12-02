# RADUNA – System Design Document (SDD)

> Versione Markdown dell'SDD aggiornato, ripulita per la consultazione da parte degli agenti.
> Le immagini sono sostituite da descrizioni testuali; le frecce sono ricavate dai modelli in `docs/modelli/`.
> Le righe che iniziano con "Nota di conversione" non fanno parte del documento originale.

## Revision History

| Data | Versione | Descrizione | Autori |
|---|---|---|---|
| 14/11/2026 | 0.1 | Prima stesura, aggiunta design goals e Trade-Off | CA, RB |
| 14/11/2026 | 0.2 | Aggiunta gestione dei dati persistenti | EM |
| 17/11/2026 | 0.3 | Aggiunta Subsystem Diagram, Mapping Hardware Software e Architectural Diagram | CA, RB |
| 17/11/2026 | 0.4 | Aggiunta accesso concorrente ed efficiente dei dati nella tabella della sezione 4.1 | EM |
| 19/11/2026 | 0.5 | Rimozione capitolo "Gestione dei dati persistenti". Aggiunta della sezione 3.4: Servizi di sottosistemi | CA |
| 20/11/2026 | 0.6 | Creazione di "Gestione registrazione e accesso volontario/pubbl. amm." in 3.4.2. Ridenominazione delle tabelle "Gestione messaggi" e "Gestione scoreboard". | EM |
| 21/11/2026 | 0.7 | Aggiunta architettura sistema corrente | FS |
| 22/11/2026 | 0.8 | Aggiunti sezione definizioni, acronimi e abbreviazioni, i riferimenti, la panoramica e il glossario. | GDC |
| 26/11/2026 | 0.9 | Rimossi Logout Volontario e Logout Pubblico Amministratore, aggiunto Gestione Uscita Utente con Logout generale | FS |

## Team Members

| Acronimo | Ruolo |
|---|---|
| CA | Team Member, gestione backend |
| RB | Team Member, gestione frontend |
| GDC | Team Member |
| SS | Team Member |
| FS | Team Member, gestione frontend |
| EM | Team Member, gestione backend/database |

## 1 - Introduzione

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

### 1.2 Obiettivi di design

| Rank | ID | Design Goal | Descrizione | Categoria | RNF di origine |
|---|---|---|---|---|---|
| 1 | DG_01 | Disponibilità sistema | Il sistema deve garantire l'operatività continua 24 ore su 24, 7 giorni su 7, per assicurare la gestione immediata di emergenze improvvise. | Dependability | RNF_A_1 |
| 2 | DG_02 | Tempi di risposta | Il sistema deve garantire il caricamento delle pagine web entro un tempo massimo di 3 secondi e deve rendere visibile agli utenti ogni variazione relativa al numero di volontari assegnati a un Need entro 5 secondi. | Performance | RNF_P_1 e RNF_P_3 |
| 6 | DG_03 | Manutenibilità | Il codice sorgente e l'architettura devono essere strutturati in moduli ad alta coesione e basso accoppiamento per facilitare interventi correttivi ed evolutivi, garantendo l'utilizzo e la manutenzione del sistema per almeno 3 anni dal rilascio. | Maintenance | RNF_S_1 e RNF_S_2 |
| 3 | DG_04 | Resistenza ai carichi | Il sistema deve garantire un funzionamento stabile e privo di interruzioni con almeno 1.000 utenti connessi contemporaneamente. | Performance | RNF_P_2 |
| 5 | DG_05 | Sicurezza e protezione dati | Il sistema deve proteggere i dati sensibili da accessi non autorizzati tramite crittografia e controllo degli accessi, nel rispetto del GDPR. | Dependability | RNF_A_4, RNF_LE_2 |
| 8 | DG_06 | Intuitività di interfaccia | L'interfaccia deve essere semplice e chiara, permettendo a un utente alla prima esperienza di completare le operazioni principali senza assistenza. | End User | RNF_U_2 |
| 4 | DG_07 | Attendibilità informativa | Il sistema deve garantire che le informazioni sui Need mostrati agli utenti corrispondano sempre all'ultimo aggiornamento inserito dagli enti. | Dependability | RNF_A_2 |
| 7 | DG_08 | Protezione dei dati in caso di guasto | In caso di guasti, il sistema non deve perdere quello che ha già salvato. | Dependability | RNF_A_3 |
| 12 | DG_09 | Responsiveness | Il sistema deve garantire un design responsive per un'esperienza di qualità da smartphone, da pc e da tablet, a prescindere dalle dimensioni del display. | End User | RNF_U_1 |
| 10 | DG_10 | Conformità Legale | Il sistema deve seguire tutte quante le legislazioni che concernono il campo della privacy personale, dell'intelligenza artificiale e dell'accessibilità per le persone con disabilità. | Dependability | RNF_LE_1, RNF_LE_2 e RNF_LE_3 |
| 9 | DG_11 | Accesso in browser | Il sistema deve essere accessibile tramite un browser web, senza ulteriori software presenti sulla macchina. | End User | RNF_I_2 |
| 11 | DG_12 | Chatbot in-house | Il Chatbot AI advisor deve basarsi su un modello linguistico open source eseguito in locale sull'infrastruttura della piattaforma, senza utilizzare servizi di chatbot o modelli linguistici forniti da terze parti tramite servizi esterni, garantendo il pieno controllo sul codice e sui dati trattati. | Maintenance | RNF_I_1 |

### 1.2.1 Trade-off

| Trade-off | Descrizione |
|---|---|
| **Tempi di risposta vs risorse infrastrutturali** | In un contesto critico come quello della gestione delle emergenze ambientali e di protezione civile risulta cruciale garantire l'operatività continua 24/7 e un'esperienza fluida e reattiva. Per tale motivo, si è considerato fondamentale ottimizzare i tempi di risposta e la resistenza ai carichi, accettando un maggiore impiego in termini di risorse server e infrastruttura. Dal lato dei volontari, l'immediatezza della risposta è cruciale durante le fasi di mobilitazione sul campo. Anche un lieve rallentamento nella consultazione dei Need attivi, nell'invio della candidatura o nella registrazione del check-in può generare disorganizzazione e ritardare gli interventi. Dal punto di vista della Pubblica Amministrazione, ogni secondo di ritardo può tradursi in una perdita di coordinamento sul territorio. I pubblici amministratori necessitano di pubblicare Need, valutare e accettare le candidature dei volontari e monitorare l'aggiornamento della copertura in tempo reale, mantenendo il sistema stabile anche durante picchi improvvisi con almeno 1.000 utenti connessi contemporaneamente. |
| **Tempi di consegna vs funzionalità** | Si è deciso di favorire il rispetto delle invalicabili scadenze di consegna a discapito della completezza di alcune funzionalità non essenziali o perfezionamenti marginali. Nel caso in cui le tempistiche dovessero risultare stringenti, lo sviluppo darà priorità alle funzionalità essenziali con priorità elevata per garantire che il sistema soddisfi i bisogni fondamentali di volontari e pubblici amministratori già al primo rilascio. Tuttavia, il sistema adotterà un approccio incrementale dove funzionalità secondarie a priorità media o bassa verranno rilasciate in fasi successive pianificate. |
| **Sicurezza e conformità legale vs rapidità d'uso** | Trattando dati sensibili dei volontari e operando con enti istituzionali sottoscrittori, si è scelto di privilegiare la Sicurezza e protezione dati e la Conformità Legale rispetto alla massima immediatezza d'accesso. Ciò comporta l'introduzione di controlli di validazione rigorosi sulle licenze degli enti, crittografia delle credenziali, verifiche delle autorizzazioni e vincoli strutturali per il rispetto di GDPR, AI Act e Legge Stanca. Sebbene tali misure aggiungano passaggi nelle procedure di registrazione e modifica, garantiscono l'affidabilità, l'inclusività e la riservatezza richieste dal contesto operativo. |
| **Sviluppo interno vs tempi di sviluppo** | Si è deciso di privilegiare lo sviluppo interno del Chatbot AI advisor a discapito della rapidità di integrazione garantita da servizi di terze parti. Sebbene questa scelta comporti un maggiore sforzo progettuale e computazionale per il team, risulta indispensabile per eliminare dipendenze da fornitori esterni durante le emergenze e mantenere il pieno controllo sul codice e sui dati trattati. |

### 1.3 Definizioni

- **Sottosistema**: insieme di classi, associazioni, operazioni e vincoli correlati, organizzati per responsabilità e caratterizzati dai servizi offerti agli altri sottosistemi.
- **Servizio e interfaccia**: un servizio è un insieme di operazioni correlate per uno scopo comune. L'interfaccia definisce le operazioni accessibili agli altri sottosistemi.
- **Design Goal**: caratteristica di qualità o criterio progettuale prioritizzato, derivato principalmente dai requisiti non funzionali e anche da esigenze di dominio, cliente e progetto.
- **Dati Persistenti**: dati che sopravvivono all'esecuzione del programma che li ha creati e che vengono memorizzati in modo permanente su una base di dati.
- **Mapping Hardware/Software**: studio e definizione dell'allocazione delle componenti logiche (software) sui nodi fisici (hardware) che compongono l'infrastruttura del sistema.
- **Architettura Three-Tier chiusa**: pattern architetturale stratificato su tre livelli (Interface, Application Logic, Storage) in cui ogni livello può invocare esclusivamente i servizi offerti dal livello immediatamente sottostante.
- **Need**: richiesta operativa o necessità specifica pubblicata da un ente della Pubblica Amministrazione durante un'emergenza, per la quale i volontari possono candidarsi.
- **Chatbot AI Advisor**: assistente virtuale basato su intelligenza artificiale, sviluppato internamente (in-house), dedicato al supporto informativo per gli utenti della piattaforma.

### Acronimi e abbreviazioni

- **SDD**: System Design Document
- **RAD**: Requirements Analysis Document
- **SOW**: Statement of Work
- **RNF**: Requisiti Non Funzionali
- **PA**: Pubblica Amministrazione
- **GDPR**: General Data Protection Regulation (Regolamento Generale sulla Protezione dei Dati)
- **AI**: Artificial Intelligence (Intelligenza Artificiale)
- **DBMS**: Database Management System
- **UML**: Unified Modeling Language
- **HTTPS**: HyperText Transfer Protocol Secure
- **JDBC**: Java Database Connectivity
- **GPR**: Gestore Profili (sottosistema)
- **GPA**: Gestore Partecipazione e Assegnazioni (sottosistema)
- **GSI**: Gestore Supporto Informativo (sottosistema)
- **GS**: Gestore Scoreboard (sottosistema)
- **GN**: Gestore Need (sottosistema)
- **GEM**: Gestore Emergenze e Monitoraggio (sottosistema)
- **GDB**: Gestore Persistenza (sottosistema)

### 1.4 Riferimenti

| Nome riferimento | Riferimento |
|---|---|
| Libro | "Object-Oriented Software Engineering: Conquering Complex and Changing Systems", terza edizione, Bernd Bruegge & Allen Dutoit, 2014. |
| Documento SOW | C16_Raduna_SOW - Statement of Work del Progetto Raduna |
| RAD | IS_RAD_RADUNA |

### 1.5 Panoramica

Il System Design Document (SDD) è strutturato nei seguenti quattro capitoli:

- **Capitolo 1** – Introduzione: presenta le finalità del sistema, gli obiettivi di design e i compromessi progettuali (trade-off) adottati.
- **Capitolo 2** – Architettura del sistema corrente: descrive la struttura e l'organizzazione del sistema attualmente in uso.
- **Capitolo 3** – Architettura del sistema proposto: illustra l'architettura progettata per Raduna, dettagliando le strategie di design e i servizi offerti.
- **Capitolo 4** – Glossario: raccoglie e definisce i termini tecnici e di dominio impiegati nel documento.

## 2 - Architettura del sistema corrente

Il sistema Raduna nasce per superare i limiti strutturali e operativi degli strumenti attualmente utilizzati dagli enti preposti alla gestione delle emergenze per il reclutamento dei cittadini volontari.

Tra questi figura HelpNeeded, una piattaforma web nata per raccogliere le disponibilità dei cittadini e trasmetterle via e-mail agli operatori dell'ente. Di seguito è riportata una panoramica generica dell'attuale progettazione architetturale di HelpNeeded:

1. Il sistema attuale presenta un pattern architetturale di tipo three-tier chiuso.
2. I layer che compongono l'attuale architettura:
   - **Interfaccia utente**: comprende la pagina descrittiva e il modulo di registrazione, tramite il quale il cittadino inserisce nome, cognome, e-mail e indirizzo per manifestare una generica disponibilità ad aiutare;
   - **Logica dell'applicazione**: si occupa di ricevere i dati inseriti nel modulo e di inviarli via e-mail agli operatori dell'ente, delegando il coordinamento e il contatto dei volontari a canali esterni alla piattaforma;
   - **Storage**: è il layer che si occupa di memorizzare e recuperare i dati anagrafici e gli indirizzi e-mail dei cittadini registrati.

## 3 - Architettura del sistema proposto

### 3.1 Panoramica

Il Capitolo 3 definisce l'architettura software proposta per il sistema **Raduna**, elaborata a partire dai requisiti del RAD e dagli obiettivi di design del Capitolo 1. Il sistema adotta un pattern architetturale three-tier chiuso e suddivide il dominio applicativo in sottosistemi distinti, separando interfaccia utente, logica applicativa e persistenza dei dati.

Nello specifico, il capitolo si articola nelle seguenti sezioni:

- **Decomposizione in sottosistemi e livelli architetturali (Sezione 3.2)**: individua i sottosistemi del dominio applicativo e della persistenza, ne rappresenta le dipendenze mediante il diagramma dei sottosistemi (Sezione 3.2.1) e definisce l'organizzazione nei livelli architetturali (Sezione 3.2.2).
- **Mapping Hardware-Software (Sezione 3.3)**: descrive l'allocazione delle componenti logiche sui nodi fisici dell'infrastruttura (client, server applicativo e database) attraverso un deployment diagram UML.
- **Servizi dei Sottosistemi (Sezione 3.4)**: raccoglie le funzionalità offerte dai sottosistemi applicativi, associando ciascuna operazione alla relativa interfaccia di controllo.

### 3.2 Decomposizione in sottosistemi

Di seguito sono riportati i sottosistemi individuati dalla decomposizione con relativa descrizione.

| ID | Nome | Descrizione |
|---|---|---|
| GPR | Gestore Profili | Sottosistema che si occupa di mettere a disposizione i servizi utili alla registrazione, all'accesso e all'amministrazione degli account dei volontari e dei pubblici amministratori. |
| GPA | Gestore Partecipazione e Assegnazioni | Sottosistema che si occupa di mettere a disposizione i servizi utili alla gestione delle candidature, delle assegnazioni dei volontari ai Need e delle procedure di check-in e check-out. |
| GSI | Gestore Supporto Informativo | Sottosistema che si occupa di mettere a disposizione i servizi utili alla pubblicazione e visualizzazione degli avvisi e alla consultazione del Chatbot AI advisor. |
| GS | Gestore Scoreboard | Sottosistema che si occupa di mettere a disposizione i servizi utili all'assegnazione dei punti e alla visualizzazione e filtraggio della Scoreboard. |
| GN | Gestore Need | Sottosistema che si occupa di mettere a disposizione i servizi utili alla pubblicazione, alla consultazione, al filtraggio e alla gestione dei Need. |
| GEM | Gestore Emergenze e Monitoraggio | Sottosistema che si occupa di mettere a disposizione i servizi utili alla creazione e gestione delle emergenze e al monitoraggio delle risorse impegnate sul campo. |
| GDB | Gestore Persistenza | Sottosistema che si occupa di mettere a disposizione i servizi utili per poter gestire la persistenza dei dati. |

#### 3.2.1 Diagramma dei sottosistemi

Individuati tutti i sottosistemi di interesse, è stato successivamente possibile definire il diagramma delle componenti in cui sono riportati i sottosistemi e le dipendenze che li caratterizzano.

In particolare, data una coppia di sottosistemi, quando questi sono collegati da una freccia allora si ha che il sottosistema dal lato della coda della freccia dipende dal sottosistema dal lato della punta della freccia. All'interno dell'architettura di Raduna, tutti i sottosistemi applicativi dipendono dal componente Storage per le operazioni di lettura e scrittura dei dati persistenti, il quale a sua volta dipende dal componente DBMS.

Descrizione del diagramma (da `docs/modelli/Component Diagram.xml`; "A → B" significa "A dipende da B"):

- **GS** → GPA, GPR, GN, Storage
- **GPA** → GPR, GN, Storage
- **GSI** → GEM, GPR, GN, Storage
- **GN** → GEM, Storage
- **GEM** → GPR, Storage
- **GPR** → Storage
- **Storage** → DBMS

_Nota: Siamo a conoscenza di un ciclo di dipendenze tra_

> Nota di conversione: la frase precedente è incompleta già nel documento di partenza. Nel Component Diagram non risultano cicli.

#### 3.2.2 Definizione dei livelli architetturali

Per il progetto **Raduna** è stato scelto il pattern architetturale di tipo **three-tier chiuso**. In un'architettura stratificata chiusa, ogni livello può accedere esclusivamente ai servizi offerti dal livello immediatamente sottostante, esponendo a sua volta i propri servizi al livello immediatamente sovrastante.

I livelli che compongono l'architettura del sistema sono i seguenti:

- **Interface**: racchiude tutti gli oggetti boundary con cui interagiscono i Volontari e i Pubblici Amministratori. Richiede i servizi esposti dal livello applicativo sottostante senza accedere mai direttamente alla persistenza.
- **Application Logic**: racchiude la logica applicativa contenendo tutti quanti i sottosistemi che si occupano di gestire la logica di business.
- **Storage**: incapsula la logica di accesso ai dati e fornisce al Service Layer i servizi per memorizzare, aggiornare e recuperare gli oggetti persistenti (Entity) dal database relazionale.

La scelta di adottare un'architettura chiusa risponde direttamente all'obiettivo di design di **Manutenibilità**: l'isolamento tra i livelli riduce l'accoppiamento e consente di modificare l'interfaccia grafica o il motore di persistenza senza impattare sulla logica applicativa.

Descrizione del diagramma dei livelli:

- **Interface**: componente User Interface, che usa i servizi di Application Logic.
- **Application Logic**: componenti GS, GPA, GPR, GSI, GN, GEM, che usano i servizi di Storage.
- **Storage**: componente Storage.

> Nota di conversione: in `docs/modelli/Architectural Diagram.xml` la freccia tra GN e GEM è GEM → GN, al contrario di Component Diagram e Mapping. Le note delle sezioni 3.4.1 e 3.4.4 confermano GN → GEM (nessuna dipendenza da GEM verso GN).

### 3.3 Mapping Hardware-Software

L'applicazione web sviluppata si basa su un mapping hardware/software costituito da una componente lato server, una componente lato client ed una per la persistenza.

Il sistema viene effettivamente gestito da un web server non distribuito sul quale risiedono i sottosistemi applicativi e il componente Storage, il quale controlla le richieste effettuate dalle componenti lato client.

Le componenti lato client sono rappresentate da dispositivi PC/MAC e Dispositivo Mobile dotati di un web browser attraverso cui gli utenti (volontari e pubblici amministratori) possono accedere al sistema tramite protocollo HTTPS.

La gestione dei dati viene eseguita da una componente rappresentativa del database (Database Host), ospitante il DBMS e connessa al server tramite protocollo JDBC.

Descrizione del deployment diagram UML:

- Due nodi `<<Device>>` client (PC/MAC e Dispositivo Mobile), ciascuno con il componente **Browser**, collegati al server tramite `<<HTTPS>>`.
- Nodo `<<Device>>` **Tomcat Web Server + Java Spring Boot**, con i componenti GS, GPA, GPR, GSI, GN, GEM e Storage, con le stesse dipendenze della sezione 3.2.1.
- Nodo `<<Device>>` **Database Host**, con il componente **MySQL**, collegato al server tramite `<<JDBC>>`.

### 3.4 Servizi dei Sottosistemi

#### 3.4.1 Gestione Need

**Gestione Visualizzazione Need**

| Nome Funzionalità | Interfaccia |
|---|---|
| Visualizzazione Lista Need | VisualizzazioneNeedControl |
| Visualizzazione Dettagli Need | VisualizzazioneNeedControl |
| Filtraggio Need per Categoria e per Distanza | VisualizzazioneNeedControl |
| Visualizzazione Need Pubblicati | VisualizzazioneNeedControl |
| Visualizzazione Need su Mappa | VisualizzazioneNeedControl |

**Gestione Dati Need**

| Nome Funzionalità | Interfaccia |
|---|---|
| Pubblicazione Need | DatiNeedControl |
| Modifica Need | DatiNeedControl |
| Rimuovi Need | DatiNeedControl |
| Chiusura Need | DatiNeedControl |
| Aggiornamento Copertura Need | DatiNeedControl |
| Indicazioni Stradali Verso il Need | DatiNeedControl |

**Interfacce Aggiuntive**

| Nome Funzionalità | Interfaccia |
|---|---|
| Verifica Check-Out Volontari del Need | VerificaCheckOutNeed |
| Notifica Chiusura Need | NotificaChiusuraNeed |

_Nota: GN implementa l'interfaccia VerificaNeedEmergenza esposta da GEM. Inoltre, GN espone le interfacce VerificaCheckOutNeed (implementata da GPA per verificare prima della chiusura del Need che tutti i volontari con check-in abbiano registrato il check-out) e NotificaChiusuraNeed (implementata da GPA e GS per eseguire le azioni successive alla chiusura senza creare dipendenze inverse da GN verso GPA o GS)._

#### 3.4.2 Gestione Profili

**Gestione registrazione e accesso Volontario**

| Nome Funzionalità | Interfaccia |
|---|---|
| Registrazione Volontario | AccessoVolontarioControl |
| Login Volontario | AccessoVolontarioControl |

**Gestione account Volontario**

| Nome Funzionalità | Interfaccia |
|---|---|
| Modifica Profilo Volontario | AccountVolontarioControl |
| Visualizzazione Area Personale Volontario | AccountVolontarioControl |
| Cancellazione account Volontario | AccountVolontarioControl |
| Gestione Disponibilità Volontario | AccountVolontarioControl |

**Gestione registrazione e accesso Pubblico Amministratore**

| Nome Funzionalità | Interfaccia |
|---|---|
| Registrazione Pubblico Amministratore | AccessoPubblicoAmministratoreControl |
| Login Pubblico Amministratore | AccessoPubblicoAmministratoreControl |

**Gestione account Pubblico Amministratore**

| Nome Funzionalità | Interfaccia |
|---|---|
| Modifica Dati Pubblico Amministratore | AccountPubblicoAmministratoreControl |
| Visualizzazione Area Personale Pubblico Amministratore | AccountPubblicoAmministratoreControl |
| Cancellazione Account Pubblico Amministratore | AccountPubblicoAmministratoreControl |

**Gestione uscita Utente**

| Nome Funzionalità | Interfaccia |
|---|---|
| Logout | LogoutControl |

#### 3.4.3 Gestione Partecipazioni e Assegnazioni

**Gestione Notifiche**

| Nome Funzionalità | Interfaccia |
|---|---|
| Notifica Assegnazione Incarico | MessaggiControl |
| Sollecito Risorse Mancanti | MessaggiControl |
| Messaggio di Ringraziamento | MessaggiControl |

**Gestione Visualizzazione Partecipazioni**

| Nome Funzionalità | Interfaccia |
|---|---|
| Visualizzazione Partecipazioni | VisualizzazionePartecipazioniControl |
| Visualizzazione Candidature Need | VisualizzazionePartecipazioniControl |
| Visualizzazione Recapiti Volontari Assegnati | VisualizzazionePartecipazioniControl |

**Gestione Dati Partecipazioni**

| Nome Funzionalità | Interfaccia |
|---|---|
| Candidatura Need | DatiPartecipazioniControl |
| Accettazione Candidatura Volontario | DatiPartecipazioniControl |
| Check-in Need | DatiPartecipazioniControl |
| Check-out Need | DatiPartecipazioniControl |
| Annullamento Partecipazione | DatiPartecipazioniControl |
| Registrazione Check-out da parte del Pubblico Amministratore | DatiPartecipazioniControl |
| Rifiuto Candidatura Volontario | DatiPartecipazioniControl |

_Nota: Il sottosistema GPA implementa le interfacce VerificaCheckOutNeed e NotificaChiusuraNeed definite in GN, fornendo l'elenco dei volontari che non hanno ancora effettuato il check-out al momento della chiusura di un Need ed eseguendo il rifiuto automatico delle candidature in attesa e l'invio dei messaggi di ringraziamento._

#### 3.4.4 Gestione Emergenze e Monitoraggio

**Gestione Visualizzazione Emergenze**

| Nome Funzionalità | Interfaccia |
|---|---|
| Visualizzazione Emergenze Pubblico Amministratore | VisualizzazioneEmergenzeControl |
| Visualizzazione Emergenze Attive | VisualizzazioneEmergenzeControl |
| Monitoraggio Risorse sul Campo | VisualizzazioneEmergenzeControl |

**Gestione Dati Emergenze**

| Nome Funzionalità | Interfaccia |
|---|---|
| Creazione Emergenza | DatiEmergenzeControl |
| Modifica Emergenza | DatiEmergenzeControl |
| Chiusura Emergenza | DatiEmergenzeControl |
| Valutazione Finale Emergenza | DatiEmergenzeControl |

**Interfacce Aggiuntive**

| Nome Funzionalità | Interfaccia |
|---|---|
| Verifica Chiusura Need dell'emergenza | VerificaNeedEmergenza |

_Nota: L'interfaccia VerificaNeedEmergenza è definita in GEM ed è implementata da GN, così da permettere a DatiEmergenzeControl di verificare che tutti i Need associati a un'emergenza siano chiusi prima di procedere alla chiusura (Chiusura Emergenza), senza introdurre dipendenze da GEM verso GN._

#### 3.4.5 Gestione Supporto Informativo

**Gestione IA**

| Nome Funzionalità | Interfaccia |
|---|---|
| Consultazione Chatbot AI Advisor | GestioneIAControl |

**Gestione Avvisi**

| Nome Funzionalità | Interfaccia |
|---|---|
| Pubblicazione Avvisi | AvvisiControl |
| Visualizzazione Avvisi | AvvisiControl |
| Modifica Avviso | AvvisiControl |
| Rimozione Avviso | AvvisiControl |
| Notifica Nuovo Avviso | AvvisiControl |

_Nota: Il sottosistema GPA implementa le interfacce VerificaCheckOutNeed e NotificaChiusuraNeed definite in GN, fornendo l'elenco dei volontari che non hanno ancora effettuato il check-out al momento della chiusura di un Need ed eseguendo il rifiuto automatico delle candidature in attesa e l'invio dei messaggi di ringraziamento._

> Nota di conversione: questa nota è identica a quella della sezione 3.4.3 e riguarda GPA, non GSI. È probabilmente un errore di copia nel documento originale.

#### 3.4.6 Gestione Scoreboard

**Gestione interazione Scoreboard**

| Nome Funzionalità | Interfaccia |
|---|---|
| Visualizzazione Scoreboard | ScoreboardControl |
| Filtraggio Scoreboard per categoria | ScoreboardControl |
| Assegnazione Punti Volontario | ScoreboardControl |
| Visibilità nella Scoreboard | ScoreboardControl |

_Nota: Il sottosistema GS implementa l'interfaccia NotificaChiusuraNeed definita in GN, consentendo l'assegnazione automatica dei punti ai volontari che hanno effettuato il check-in alla chiusura di un Need senza introdurre dipendenze da GN verso GS._

## 4 - Glossario

| Sigla/Termine | Definizione |
|---|---|
| Avviso | Comunicazione informativa pubblicata sulla piattaforma per fornire aggiornamenti e indicazioni rilevanti agli utenti durante le emergenze. |
| Candidatura | Richiesta inviata da un volontario per partecipare a un Need. Se accettata dal pubblico amministratore, la candidatura si trasforma in un incarico assegnato. |
| Chatbot AI Advisor | Assistente virtuale basato su intelligenza artificiale, sviluppato internamente senza dipendenze da servizi o API di terze parti, dedicato alla consultazione e al supporto informativo. |
| Emergenza | Evento critico di natura ambientale o di protezione civile creato e monitorato dagli enti competenti che richiede la mobilitazione di volontari e risorse sul campo. |
| HelpNeeded | Piattaforma web per raccogliere disponibilità dei cittadini e trasmetterle via e-mail agli operatori; il coordinamento avviene esternamente. |
| Need | Richiesta operativa o necessità specifica pubblicata da un ente della Pubblica Amministrazione durante un'emergenza, per la quale i volontari possono candidarsi e venire assegnati. |
| Pubblico Amministratore | Attore istituzionale rappresentante di un ente preposto alla gestione delle emergenze, abilitato a creare emergenze, pubblicare Need e valutare candidature. |
| Scoreboard | Classifica dei volontari basata sui punti ottenuti per le attività svolte e filtrabile per categoria. |
| Volontario | Cittadino registrato sulla piattaforma che mette a disposizione le proprie competenze, mezzi e disponibilità per rispondere ai Need durante le emergenze. |
