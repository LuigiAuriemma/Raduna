# 9 

**_RADUNA_** 

**_REQUIREMENTS ANALYSIS DOCUMENT_** 

## **Revision History** 

|**Data**|**Versione**|**Descrizione**|**Autori**|
|---|---|---|---|
|27/10/2026|0.1|Prima stesura dei<br>requisiti funzionali<br>e non funzionali|CA, EM, GDC|
|28/10/2026|0.2|Seconda stesura<br>di requisiti<br>funzionali e non<br>funzionali,<br>Aggiunto il<br>capitolo del<br>Sistema Corrente|FS,<br>RB|
|28/10/2026|0.3|Aggiunti Revision<br>History, Team<br>Members e<br>Tabelle divise per<br>insieme|CA|
|29/10/2026|0.4|Aggiunta<br>l’introduzione|GDC,SS|
|30/10/2026|0.5|Cleanup, aggiunta<br>dell’RNF AI Act|EM|
|31/10/2026|0.6|Terza stesura di<br>requisiti funzionali<br>e non funzionali.<br>Creazione degli<br>scenari|Tutto il team|
|31/10/2026|0.7|Creazione del<br>UCD della<br>Gestione Profili.<br>Creazione<br>UC_GN_1 e<br>UC_GS_2|FS, RB|
|01/11/2026|0.8|Creazione dei 2<br>restanti UCD.<br>Creazione<br>UC_GN_3 e|EM,CA|



|||UC_GN_6||
|---|---|---|---|
|01/11/2026|0.9|Creazione<br>dell’ultimo UCD.<br>Creazione<br>UC_GPR_2<br>Creazione<br>UC_GN_5|GDC,SS|
|02/11/2026|1.0|Modifica UCD_GN<br>e correzioni agli<br>scenari SC_GN_3,<br>SC_GN_6,<br>SC_GPA_1 e<br>SC_GPA_5.|CA,EM|
|03/11/2026|1.1|Creazione Sezione<br>3.4.3 - Modello ad<br>Oggetti<br>Creazione Tabella<br>degli Oggetti<br>OM_GS|FS, RB|
|07/11/2026|1.2|Creazione Activity<br>Diagram e<br>Sequence<br>Diagram|FS, RB|
|08/11/2026|1.3|Creazione delle<br>tabelle degli<br>oggetti OM_GN e<br>OM_GPA.<br>Creazione della<br>sezione<br>“Sommario”.|EM,CA|
|09/11/2026|1.4|Aggiunta del<br>Sequence<br>Diagram dello<br>UC_GN_3 -<br>Pubblicazione<br>Need|CA|
|10/11/2026|1.5|Modifica<br>Sequence<br>Diagram dello<br>UC_GN_3<br>Pubblicazione<br>need.|EM,CA|



3 

|||Aggiunta<br>StateChart<br>Diagram<br>SCD_GN_1 e Path<br>navigazionale<br>NP_GPR_2||
|---|---|---|---|
|10/11/2026|1.6|Creazione dello<br>Use Case<br>UC_GPA_1 e del<br>Sequence<br>Diagram<br>SD_GPA_1|GDC,SS|
|11/11/2026|1.7|Aggiornato il<br>capitolo 2,  i<br>requisiti funzionali<br>e non funzionali,<br>gli scenari<br>SC_GN__1,<br>SC_GPR_4,<br>SC_GPA_3,<br>SC_GS_2 e gli use<br>case UC_GS_2 e<br>UC_GN_1|RB,FS|
|12/11/2026|1.8|Aggiornamento<br>del Sequence<br>Diagram<br>SD_GPA_1 e<br>Creazione dello<br>StateChart<br>Diagram<br>SCD_GPA_1|GDC,SS|
|12/11/2026|1.9|Aggiornato<br>l’activity diagram<br>AD_GS_2, il<br>sequence<br>diagram SD_GS_2,<br>l’object model<br>OM_GS, in<br>navigational path<br>del volontario e lo<br>use case diagram<br>UCD_GPR.<br>Aggiunti gli use<br>case diagram<br>UCD_GEM,<br>UCD_GSI e<br>mock-up|RB, FS|



4 

|14/11/2026|2.0|Revisione di tutti<br>gli scenari e dei<br>requisiti funzionali<br>e non funzionali.<br>Modifica<br>RF_GPA_7 da<br>Assegnazione<br>volontari need a<br>accettazione<br>candidatura<br>volontario.<br>Rimozione del<br>requisito<br>funzionale RF_<br>GPA_11 e modifica<br>SD_GN_3.|EM, CA|
|---|---|---|---|
|18/11/2026|2.1|Revisione e<br>correzione del<br>RAD.|EM,CA,RB|
|19/11/2026|2.2|Correzione<br>requisito<br>funzionale Logout<br>[Passato da 2<br>requisiti per attori<br>specializzati a 1<br>requisito per<br>utente]|EM, CA, SS|



## **Team Members** 

|**Nome**|**Ruolo**|**Acronimo**|**Contatti**|
|---|---|---|---|
|Carmine Amato|Team Member,|CA|C.AMATO43@STU|



5 

||gestione backend||DENTI.UNISA.IT|
|---|---|---|---|
|Raffaele Barbaro|Team Member,<br>gestione frontend|RB|R.BARBARO2@ST<br>UDENTI.UNISA.IT|
|Giuseppe Di<br>Capua|Team Member|GDC|G.DICAPUA18@ST<br>UDENTI.UNISA.IT|
|Simone Soldà|Team Member|SS|S.SOLDA1@STUD<br>ENTI.UNISA.IT|
|Francesco<br>Sannella|Team Member,<br>gestione frontend|FS|F.SANNELLA@ST<br>UDENTI.UNISA.IT|
|Enrico Marrazzo|Team<br>Member,gestione<br>backend/databas<br>e|EM|E.MARRAZZO6@S<br>TUDENTI.UNISA.IT|



6 

## **Sommario** 

<u>Revision History Team Members Sommario 1 - Introduzione 1.1 Obiettivo del sistema 1.2 Ambito del sistema 1.3 Obiettivi e criteri di successo 1.4 Defnizioni, acronimi e abbreviazioni i 1.5 Riferimenti 1.6 Organizzazione del documento 2 - Sistema corrente 3 - Sistema Proposto 3.1 - Sintesi della sezione 3.2 - Requisiti Funzionali 3.2.1 - Attori del Sistema 3.2.2 - RF_GN: Gestione Need 3.2.3 - RF_GPR: Gestione Profli i 3.2.4 - RF_GPA: Gestione Partecipazione e Assegnazioni 3.2.5 – RF_GEM: Gestione Emergenze e Monitoraggio 3.2.6 – RF_GSI: Gestione Supporto Informativo 3.2.7 - RF_GS: Gestione scoreboard 3.3 - Requisiti Non Funzionali 3.3.1 - Usabilità 3.3.2 - Affdabilità i 3.3.3 - Prestazioni 3.3.4 - Supportabilità 3.3.5 - Legali 3.3.6 - Implementazione 3.4 - Modello del sistema 3.4.1 - Scenari 3.4.1.1 - SC_GN_1: Filtraggio Need per Categoria e Distanza 3.4.1.2 - SC_GN_3: Pubblicazione Need 3.4.1.3 - SC_GN_5: Modifca Need i 3.4.1.4 - SC_GN_6: Chiusura Need 3.4.1.5 - SC_GPR_2: Login Volontario 3.4.1.6 - SC_GPR_4: Modifca Profi lo Volontario i 3.4.1.7 - SC_GPR_6: Visualizzazione Area Personale Volontario 3.4.1.8 - SC_GPA_1: Candidatura Need 3.4.1.9 - SC_GPA_3: Notifca Assegnazione Incarico i</u> 

7 

<u>3.4.1.10 - SC_GPA_5: Annullamento partecipazione ad un need 3.4.1.11 - SC_GPA_7: Accettazione candidatura volontario 3.4.1.12 - SC_GS_2: Filtraggio scoreboard per categoria 3.4.2 - Modello dei casi d’uso 3.4.2.1 - UCDs 3.4.2.1.1 - UCD_GN 3.4.2.1.2 - UCD_GPR 3.4.2.1.3 - UCD_GPA 3.4.2.1.5 - UCD_GSI 3.4.2.1.6 - UCD_GS 3.4.2.1 - UC_GS_2 Filtraggio Scoreboard per categoria 3.4.2.2 - UC_GN_1 Filtraggio Need Per Categoria e Distanza 3.4.2.3 - UC_GN_3 Pubblicazione need 3.4.2.4 - UC_GN_5 Modifca Need i 3.4.2.5 - UC_GN_6 Chiusura Need 3.4.2.6 - UC_GPR_2 Login Volontario 3.4.2.7 - UC_GPA_1 Candidatura Need</u> 

<u>3.4.3 - Modello ad Oggetti</u> 

<u>3.4.3.1 - Tabelle degli Oggetti</u> 

<u>3.4.3.1.1 - OM_GPA Gestione Partecipazione e assegnazioni 3.4.3.1.2 - OM_GS Gestione ScoreBoard 3.4.3.1.3 - OM_GN Gestione Need 3.4.3.1.4 - OM_GEM Gestione Emergenze e Monitoraggio 3.4.3.1.5 - OM_GSI Gestione Servizi Informativi 3.4.3.1.6 - OM_GPR Gestione Profli i 3.4.4 - Modello Dinamico</u> 

<u>3.4.4.1. - Activity Diagram</u> 

<u>3.4.4.1.1 - AD_GS_2 Filtraggio ScoreBoard 3.4.4.2. - Sequence Diagram 3.4.4.2.1 - SD_GS_2 Filtraggio ScoreBoard 3.4.4.2.2 - SD_GN_3 - Pubblicazione Need 3.4.4.2.3 -SD_GPA_1-Candidatura need</u> 

<u>3.4.4.3. - Statechart diagram</u> 

<u>3.4.4.3.1 - SCD_GN_1: Need</u> 

<u>3.4.4.3.2 - SCD_GPA_1: Candidatura 3.4.5. - Interfaccia Utente 3.4.5.1 - Path Navigazionali 3.4.5.1.1 - NP_GPR_1 Volontario 3.4.5.1.2 - NP_GPR_2 Pubblico Amministratore 3.4.5.2 - Mock up</u> 

<u>4 - Glossario</u> 

8 

### **1 - Introduzione** 

###### 1.1 Obiettivo del sistema 

Raduna è una piattaforma progettata per coordinare in modo tempestivo, ordinato e sicuro i cittadini volontari e i mezzi a loro disposizione durante calamità naturali ed emergenze ambientali. 

L’obiettivo del sistema è colmare il divario comunicativo e logistico tra gli enti preposti alla gestione delle emergenze (Comuni, Protezione Civile ed enti del terzo settore) e i cittadini che si mobilitano spontaneamente per prestare aiuto, offrendo un portale accessibile che fornisce informazioni chiare e aggiornate sulle criticità in corso e indirizza i volontari dove il loro aiuto è realmente necessario. Il sistema permette di organizzare la mobilitazione dei volontari in modo strutturato, prevenendo disorganizzazione e intralci ai soccorsi ufficiali. 

Il sistema permette agli enti sottoscrittori, tramite i Pubblici Amministratori, di pubblicare richieste di intervento sul territorio, denominate "Need", associate a un'emergenza in corso e corredate di informazioni come competenze richieste, numero di volontari, attrezzature necessarie e luogo dell'intervento. 

I pubblici amministratori valutano e accettano le candidature ricevute dai volontari idonei assegnandoli ai Need, monitorano in tempo reale le risorse impegnate sul campo, chiudono i singoli Need e gestiscono la valutazione finale e la chiusura dell'emergenza. 

I volontari possono registrarsi gratuitamente indicando le proprie competenze e i mezzi posseduti, consultare e filtrare i Need aperti, candidarsi ed effettuare il check-in sul luogo dell’intervento. Per i Need ancora scoperti, il sistema consente ai pubblici amministratori di inviare solleciti mirati ai volontari con competenze compatibili. I volontari sono inoltre supportati da un Chatbot AI advisor, che fornisce indicazioni sulle dotazioni e sui comportamenti da adottare, e dagli avvisi pubblicati dai pubblici amministratori. Infine, la piattaforma valorizza il contributo dei volontari attraverso una classifica (Scoreboard) basata sui punti ottenuti per i Need completati. 

La piattaforma deve garantire il supporto di: 

**o Gestione Need (GN) o Gestione Profili (GPR) o Gestione Partecipazione e Assegnazioni (GPA) o Gestione Scoreboard (GS) o Gestione Emergenze e Monitoraggio (GEM) o Gestione Supporto Informativo (GSI)** 

9 

Nel complesso, la piattaforma si propone di snellire le procedure di intervento e di rafforzare la reattività degli enti sul territorio, contribuendo alla sicurezza dei volontari: li indirizza esclusivamente dove la loro presenza è richiesta e fornisce indicazioni su dotazioni e comportamenti sicuri. 

###### 1.2 Ambito del sistema 

Raduna mira a semplificare l'esperienza di coordinamento e di cooperazione durante le calamità naturali e le emergenze ambientali, promuovendo una maggiore connessione e sinergia tra gli enti preposti alla gestione delle emergenze e i cittadini che desiderano prestare aiuto. 

La piattaforma permette ai pubblici amministratori appartenenti a un ente di gestire le emergenze in corso sul proprio territorio, pubblicando Need dettagliati e monitorando in tempo reale le risorse impegnate sul campo. Attraverso il portale, i volontari registrati possono prendere visione delle emergenze attive, consultare i dettagli dei Need, verificare le mansioni richieste e candidarsi, così da essere impiegati in base alle proprie effettive capacità. 

Inoltre, Raduna integra un sistema di notifica che informa i volontari sull’esito delle candidature e sugli incarichi assegnati, e che invia solleciti mirati ai volontari con competenze compatibili e disponibili nell’area interessata quando un need non ha ancora raggiunto il numero di volontari richiesto. 

Nel dettaglio, le funzionalità sono: 

- Consentire ai pubblici amministratori dei vari enti (Comuni, Protezione Civile ed enti del terzo settore) di registrarsi inserendo il codice della licenza sottoscritta, accedere alla piattaforma, creare le emergenze e definire le relative richieste di intervento (“Need”), corredandole di luogo dell’intervento, descrizione, livello di gravità, numero di volontari necessari, profili e competenze richieste, mezzi e attrezzature necessari. 

- Consentire ai volontari di registrarsi gratuitamente creando un profilo dettagliato, comprensivo di dati anagrafici, contatti di emergenza, raggio di disponibilità, competenze e mezzi posseduti. 

- Consentire ai volontari di consultare e filtrare i Need aperti e di candidarsi a quelli di loro interesse. 

- Consentire ai pubblici amministratori di visualizzare le candidature ricevute e accettare i volontari idonei per ciascun Need accettandone la candidatura e assegnandoli così al Need. 

- Con l’invio della candidatura il volontario dichiara la propria disponibilità a svolgere l’incarico: l’accettazione della candidatura da parte del pubblico amministratore costituisce quindi l’assegnazione dell’incarico, senza un’ulteriore conferma da parte del volontario, che può comunque annullare la propria partecipazione. 

10 

- Gestire l'assegnazione dell'incarico notificandola al volontario e consentire ai pubblici amministratori di inviare solleciti mirati ai volontari idonei per i Need ancora scoperti. 

- Supportare la procedura di check-in presso il luogo dell’intervento, registrando la presenza effettiva del volontario, e la procedura di check-out al termine della sua attività. 

- Fornire ai pubblici amministratori strumenti di monitoraggio in tempo reale delle risorse impegnate sul campo e consentire la chiusura dei Need, la valutazione finale e la chiusura dell’emergenza. 

- Consentire agli enti (tramite i pubblici amministratori) di pubblicare avvisi sull’evoluzione delle emergenze in corso, consultabili dai volontari. 

- Mettere a disposizione dei volontari un Chatbot AI advisor che fornisce indicazioni sulle dotazioni e sui comportamenti da adottare prima di raggiungere il luogo dell’intervento. 

- Valorizzare il contributo dei volontari assegnando punti per i Need completati e mostrando una Scoreboard consultabile e filtrabile per categoria. 

Raduna si propone di risolvere il problema di seguito esposto. 

Attualmente, durante le crisi e le calamità naturali, la mobilitazione dei cittadini avviene spesso in modo frammentato e disorganizzato. Gli enti si trovano a gestire centinaia di contatti tramite canali eterogenei e non integrati, come gruppi di messaggistica istantanea, pagine social e moduli online generici. Tali soluzioni non permettono di censire le reali competenze e attrezzature dei volontari, di geolocalizzare puntualmente i bisogni, né di sapere in tempo reale quando un luogo ha raggiunto il numero di volontari necessario. Ciò causa rallentamenti, sovrapposizione di sforzi in alcune aree e totale carenza di supporto in altre, intralciando i soccorsi ufficiali. Di conseguenza, gli operatori degli enti devono disperdere risorse preziose in tentativi manuali di smistamento finché non individuano persone con le qualifiche idonee. 

Per ovviare a queste problematiche, Raduna non altera le procedure consolidate della Protezione Civile, bensì unifica in un’unica interfaccia digitale la gestione dei bisogni e il reclutamento qualificato dei volontari, offrendo agli enti una panoramica esaustiva e in tempo reale delle risorse disponibili e riducendo tempi e sforzi logistici. 

11 

###### **Vantaggi** 

###### **Svantaggi** 

- Centralizzazione e tracciabilità: un'unica piattaforma integra la 

- domanda di soccorso degli enti e l'offerta spontanea di aiuto dei cittadini. 

- Impiego mirato delle competenze: riduce il disordine logistico 

- indirizzando le risorse umane e i mezzi dove sono effettivamente richiesti. 

- Tempestività di mobilitazione: 

- notifiche immediate, assegnazione rapida dell'incarico e check-in sul luogo dell’intervento. 

- Nessun costo infrastrutturale per gli enti: la piattaforma è fruibile in modalità SaaS senza costi di 

- gestione e manutenzione dei server a carico dell’ente. 

- Dipendenza dalla connettività: in scenari calamitosi estremi con 

- interruzione prolungata della rete dati mobile, l'accessibilità alla 

- piattaforma sul campo può risultare momentaneamente limitata. 

- Curva di adozione iniziale: necessità di un breve addestramento per i 

- pubblici amministratori all'uso della piattaforma. 

- Accuratezza dei dati autodichiarati: l'efficacia della valutazione delle candidature e invio dei solleciti dipende dalla veridicità delle 

- competenze e dei mezzi dichiarati 

- dai volontari in fase di registrazione. 

Le seguenti attività non sono gestite dalla piattaforma Raduna: 

- **Gestione delle licenze e degli enti:** la sottoscrizione e il rinnovo delle licenze annuali, la registrazione degli enti sottoscrittori e la generazione dei codici licenza sono svolti dall’azienda fornitrice, al di fuori della piattaforma. Al momento della sottoscrizione, l’azienda rende disponibile al sistema il codice licenza associato all’ente. Il sistema si limita a verificarlo durante la registrazione del pubblico amministratore. 

- **Pagamenti:** la piattaforma non gestisce transazioni economiche. 

- **Gestione dei soccorsi ufficiali:** Raduna non sostituisce i sistemi interni della Protezione Civile e non coordina il personale già strutturato. Gestisce solo i cittadini volontari che si registrano alla piattaforma. 

- **Verifica delle competenze dichiarate:** il sistema non accerta la veridicità delle competenze e dei mezzi dichiarati dai volontari. 

12 

###### 1.3 Obiettivi e criteri di successo 

L’obiettivo del progetto è la creazione di una piattaforma Web-based conforme alle specifiche dello Statement of Work (SOW), destinata a supportare le attività di coordinamento dei volontari durante le calamità naturali e le emergenze ambientali. 

Lo scopo principale del progetto è fungere da trait d’union tra la domanda di intervento espressa dagli enti preposti alla gestione delle emergenze e l’offerta spontanea di aiuto da parte dei cittadini, unificando in un unico ambiente operativo la pubblicazione dei Need, la raccolta delle candidature e il coordinamento dei volontari sul campo, così da ridurre significativamente il tempo di reazione e lo sforzo organizzativo. 

I criteri di successo stabiliti sono: 

- **Completezza e conformità alle specifiche:** tutti i requisiti funzionali con priorità Elevata devono essere implementati e tutta la documentazione di prodotto prevista dallo SOW (RAD, SDD, ODD, matrice di tracciabilità, documenti di test, manuali) deve essere completata e consegnata. 

- **Qualità del software:** il sistema deve soddisfare i criteri di accettazione definiti nello SOW. In particolare, i casi d’uso specificati devono essere verificati tramite test di unità (category partition) e la qualità dell’implementazione deve essere controllata con strumenti dedicati. 

- **Usabilità dell’interfaccia:** l’interfaccia deve essere semplice, chiara e responsive, così che un utente alla prima esperienza possa completare le operazioni principali (ad esempio la candidatura a un Need o il check-in sul luogo dell’intervento) senza assistenza, anche da smartphone e in contesti di urgenza. 

- **Rispetto delle scadenze e dell’effort:** il progetto deve essere completato e consegnato entro dicembre 2026, con avvio delle attività a ottobre 2026, mantenendo l’impegno complessivo in linea con le stime su cui si basa il budget di progetto. 

- **Sostenibilità economica:** il sistema deve ripagarsi entro il primo anno dal rilascio, tramite la sottoscrizione delle licenze annuali da parte degli enti. 

- **Approvazione del progetto:** il progetto deve essere approvato formalmente dagli Sponsor, previa verifica del rispetto dei criteri di accettazione. 

13 

###### 1.4 Definizioni, acronimi e abbreviazioni 

Di seguito una lista di definizioni, acronimi e abbreviazioni utilizzati nel presente documento. I termini di dominio sono definiti nel Glossario (sezione 4). 

- **AD:** Activity Diagram 

- **AI:** Artificial Intelligence (Intelligenza Artificiale) 

- **CD:** Class Diagram 

- **FURPS+:** Functionality, Usability, Reliability, Performance, Supportability + (modello di classificazione dei requisiti) 

- **GDPR:** General Data Protection Regulation (Regolamento UE 2016/679) 

- **GEM:** Gestione Emergenze e Monitoraggio 

- **GN:** Gestione Need 

- **GPA:** Gestione Partecipazione e Assegnazioni 

- **GPR:** Gestione Profili 

- **GS:** Gestione Scoreboard 

- **GSI:** Gestione Supporto Informativo 

- **MU:** Mock-up 

- **NP:** Navigational Path 

- **ODD:** Object Design Document 

- **OM:** Object Model (Modello a Oggetti) 

- **RAD:** Requirements Analysis Document 

- **RF:** Requisito Funzionale 

- **RNF:** Requisito Non Funzionale 

- **SaaS:** Software as a Service 

- **SC:** Scenario 

- **SCD:** Statechart Diagram 

- **SD:** Sequence Diagram 

- **SDD:** System Design Document 

- **SOW:** Statement of Work 

- **UC:** Use Case (Caso d’Uso) 

- **UCD:** Use Case Diagram 

- **UE:** Unione Europea 

14 

###### 1.5 Riferimenti 

Di seguito sono riportati i riferimenti alle risorse che forniscono maggiori informazioni riguardo la stesura di questo documento. 

|**Nome riferimento**|**Riferimento**|
|---|---|
|**Libro**|“Object-Oriented Software<br>Engineering: Conquering Complex<br>and Changing Systems”, terza<br>edizione, Bernd Bruegge & Allen<br>Dutoit, 2014.|
|**Documento SOW**|C16_Raduna_SOW - Statement of<br>Work del Progetto Raduna|
|**Materiale didattico**|Slide del corso di Ingegneria del<br>Software: Requirement Elicitation,<br>Modeling with UML, Analisi, Modello<br>dinamico e sequence diagram, Class<br>e Sequence Diagram.|
|**Documento Business Case**|C16_Raduna_Business_Case –<br>Business Case del Progetto Raduna|
|**Documento Project Charter**|C16_Raduna_Project_Charter –<br>Project Charter del Progetto Raduna|
|**Legge Stanca**|Legge 9 gennaio 2004, n. 4 –<br>Disposizioni per favorire l’accesso dei<br>soggetti disabili agli strumenti<br>informatici|
|**GDPR**|Regolamento (UE) 2016/679 –<br>Regolamento generale sulla<br>protezione dei dati|
|**AI Act**|Regolamento (UE) 2024/1689 –<br>Regolamento sull’intelligenza<br>artificiale|



15 

###### 1.6 Organizzazione del documento 

Il presente documento è strutturato nel seguente modo: 

- **Introduzione:** la presente sezione contiene l’obiettivo e l’ambito del sistema, gli obiettivi e i criteri di successo del progetto, le definizioni, gli acronimi e le abbreviazioni, i riferimenti e l’organizzazione del documento. 

- **Sistema corrente:** descrive il contesto operativo attuale, evidenziando le caratteristiche e le criticità strutturali che hanno portato alla nascita di Raduna. 

- **Sistema proposto:** descrive il nuovo sistema, presentando in modo esaustivo i requisiti funzionali e i requisiti non funzionali. Tramite scenari e use case vengono descritti gli attori del sistema e le loro modalità di interazione. Mediante il Modello ad Oggetti e il Modello Dinamico vengono descritti, rispettivamente, la struttura e il comportamento del sistema dal punto di vista del dominio applicativo. Contiene inoltre la descrizione dell’interfaccia grafica utente, mostrata tramite mock-up e percorsi di navigazione. 

- **Glossario:** descrive i termini tecnici e di dominio presenti nel RAD. 

### **2 - Sistema corrente** 

Attualmente, durante le calamità naturali, gli enti preposti alla gestione delle emergenze (Comuni, Protezione Civile ed enti del terzo settore) gestiscono il reclutamento dei cittadini volontari attraverso strumenti digitali rudimentali e non integrati tra loro, come gruppi di messaggistica istantanea, pagine social e moduli online generici. Tra questi strumenti figura **HelpNeeded** , una piattaforma web essenziale, utilizzata da alcune realtà territoriali per raccogliere le disponibilità dei cittadini volontari. 

Accanto a questi strumenti, la Protezione Civile dispone di gestionali interni, riservati però al personale già censito e strutturato e non pensati per accogliere e coordinare i cittadini che si offrono spontaneamente durante un’emergenza. Il problema è reso più urgente dalla crescente frequenza di eventi climatici estremi, come le recenti alluvioni e frane in Emilia-Romagna, nelle Marche e a Ischia, che generano ogni volta un forte afflusso di volontari occasionali. 

La piattaforma **HelpNeeded** consente un’interazione estremamente limitata: l’utente può unicamente visualizzare una pagina descrittiva e compilare un modulo di registrazione inserendo nome, cognome, e-mail e indirizzo, per manifestare una generica disponibilità ad “aiutare il prossimo”. I dati inseriti vengono inviati via e-mail agli operatori dell’ente. Di seguito è riportata l’interfaccia grafica della pagina principale del sistema corrente. 

16 

#### HelpNeeded 



<!-- Start of picture text -->
Registrati come Nome<br>volontario per aiutare il<br>prossimo<br>Cognome<br>E-Mail<br>Indirizzo<br>REGISTRATI<br><!-- End of picture text -->

Figura 1 – Pagina principale di HelpNeeded 

Pur avendo introdotto una prima digitalizzazione rispetto al passaparola telefonico o cartaceo, **HelpNeeded** presenta criticità bloccanti: 

- **Assenza di profilazione delle competenze:** il modulo raccoglie solo informazioni anagrafiche generiche e non permette di specificare le competenze, le patenti speciali o i mezzi e le attrezzature in possesso del volontario. 

- **Assenza di una gestione dei Need:** la piattaforma non offre una bacheca centralizzata dei bisogni specifici del territorio (ad esempio dove spalare o quanti volontari servono), rendendo impossibile un’assegnazione mirata. 

- **Flusso unidirezionale:** gli operatori ricevono i dati anagrafici via e-mail ma devono coordinare gli interventi al di fuori della piattaforma, tramite chiamate o messaggi sparsi, senza uno strumento di smistamento e senza poter dare al cittadino un riscontro in tempo reale. 

- **Assenza di controllo sulla copertura:** il sistema non indica quando un luogo ha raggiunto il numero di volontari necessario, né permette di sapere chi è effettivamente presente sul posto, causando assembramenti in alcune zone e totale assenza di aiuto in altre. 

- **Assenza di supporto informativo:** il volontario non riceve indicazioni sulle dotazioni necessarie né sui comportamenti da adottare, e spesso raggiunge il luogo dell’intervento senza l’equipaggiamento adeguato. 

Per superare i limiti strutturali e operativi di strumenti circoscritti come **HelpNeeded** , nasce **Raduna** . L'obiettivo del nuovo sistema è trasformare la semplice raccolta di nominativi in una soluzione web-based completa, capace di unire la gestione dinamica delle emergenze e dei relativi Need, la profilazione delle competenze dei 

17 

volontari e il coordinamento delle risorse sul campo da parte dei pubblici amministratori. 

Raduna non è un’evoluzione di HelpNeeded e non si integra con esso né con gli altri canali informali: è una nuova piattaforma sviluppata da zero. I dati raccolti tramite questi strumenti non vengono importati, e i volontari che vi si erano registrati dovranno registrarsi su Raduna. 

### **3 - Sistema Proposto** 

###### 3.1 - Sintesi della sezione 

La sezione seguente è organizzata in questo modo: 

- **Requisiti funzionali:** descrizione delle interazioni tra il sistema e l’ambiente esterno, senza tenere conto dell’implementazione. 

- **Requisiti non funzionali:** descrizione degli aspetti del sistema non direttamente legati alle sue funzionalità, come usabilità, affidabilità, prestazioni e supportabilità, e dei vincoli imposti dal cliente o dall’ambiente operativo (pseudo-requisiti), come quelli di implementazione e legali. 

- **Modello del sistema:** 

   - **Scenari:** descrizione informale e concreta di una singola funzionalità del sistema, dal punto di vista dell’utente finale. 

   - **Modello dei casi d’uso:** insieme degli attori e dei casi d’uso del sistema, rappresentati tramite use case diagram e descritti testualmente, specificando il flusso principale degli eventi e gli eventuali flussi alternativi e di errore. 

   - **Modello a oggetti:** descrizione degli oggetti del dominio applicativo, classificati in entity, boundary e control tramite le tabelle degli oggetti, e delle loro proprietà e relazioni tramite il class diagram. 

   - **Modello dinamico:** descrizione del comportamento del sistema tramite sequence diagram, activity diagram e statechart diagram. 

   - **Percorsi di navigazione (Navigational Path):** descrivono il percorso tra le pagine che un attore può effettuare all’interno del sistema. 

   - **Mock-up:** prototipi illustrativi dell’interfaccia grafica delle pagine web. 

18 

###### 3.2 - Requisiti Funzionali 

Nella sezione seguente sono analizzati i requisiti funzionali relativi al progetto. Per rendere più chiara la rappresentazione, i requisiti sono stati suddivisi nelle seguenti gestioni: 

- Gestione Need ( **GN** ) 

- Gestione Profili ( **GPR** ) 

- Gestione Partecipazione e Assegnazioni ( **GPA** ) 

- Gestione Emergenze e Monitoraggio ( **GEM** ) 

- Gestione Supporto Informativo ( **GSI** ) 

- Gestione Scoreboard ( **GS** ) 

Ogni requisito è identificato da un codice nella forma RF_<sigla della gestione>_<numero progressivo>; il codice di un requisito rimosso non viene riassegnato. A ciascun requisito è associata una priorità: 

- **Elevata:** funzionalità essenziale, la cui implementazione è obbligatoria (criterio di successo “Completezza e conformità alle specifiche”, sezione 1.3); 

- **Media:** funzionalità importante, da implementare dopo quelle a priorità Elevata; 

- **Bassa:** funzionalità accessoria, implementata solo se le risorse lo consentono. 

###### 3.2.1 - Attori del Sistema 

Di seguito, sono presentati gli attori individuati che interagiscono con il sistema: 

- **_Utente_** _:_ attore astratto che generalizza Volontario e Pubblico amministratore. Rappresenta qualsiasi persona registrata alla piattaforma ed è associato alle funzionalità che si svolgono in modo identico per entrambi, come il logout (si veda la nota della sezione 3.2.3). 

- **_Volontario_** _:_ cittadino che si registra gratuitamente alla piattaforma indicando competenze e mezzi posseduti, per prestare aiuto durante le emergenze. Consulta e filtra i Need aperti, si candida ed effettua il check-in e il check-out sul luogo dell’intervento. Può inoltre consultare gli avvisi, interagire con il Chatbot AI advisor e visualizzare la Scoreboard. 

- **_Pubblico amministratore_** _:_ persona che opera per conto di un ente sottoscrittore (Comune, Protezione Civile o ente del terzo settore) e si registra alla piattaforma tramite il codice della licenza sottoscritta. Crea e gestisce le emergenze, pubblica, modifica e chiude i Need, monitora in tempo reale le risorse sul campo, pubblica avvisi e gestisce la valutazione finale e la chiusura dell’emergenza. Inoltre revisiona e accetta le candidature presentate dai Volontari nei riguardi dei Need e invia i solleciti per i Need ancora scoperti. Ogni ente sottoscrittore opera sulla piattaforma tramite un unico pubblico amministratore, che gestisce le emergenze, i Need, le candidature e gli avvisi del proprio ente. 

19 

###### 3.2.2 - RF_GN: Gestione Need 

Come già presentato nel punto 3.2, le tabelle contenenti i requisiti funzionali sono state suddivise per gestione. 

|**ID**|**NOME**|**DESCRIZIONE**|**ATTORE**|**PRIORITA’**|
|---|---|---|---|---|
|RF_GN_1|Visualizzazione<br>lista Need|Il sistema deve<br>permettere al<br>volontario di<br>visualizzare la lista<br>completa dei<br>Need aperti.|Volontario|Elevata|
|RF_GN_2|Visualizzazione<br>dettagli Need|Il sistema deve<br>permettere al<br>volontario di<br>visualizzare i<br>dettagli di un<br>Need selezionato.|Volontario|Elevata|
|RF_GN_3|Pubblicazione<br>Need|Il sistema deve<br>permettere al<br>pubblico<br>amministratore di<br>pubblicare un<br>nuovo Need<br>associato ad<br>un’emergenza<br>attiva,<br>specificandone<br>luogo<br>dell’intervento,<br>gravità,<br>competenze<br>richieste, mezzi e<br>attrezzature<br>necessari e<br>numero di<br>volontari richiesti.|Pubblico<br>amministratore|Elevata|
|RF_GN_4|Rimozione<br>Need|Il sistema deve<br>permettere al<br>pubblico<br>amministratore di<br>rimuovere un<br>Need afferente al<br>proprio ente.|Pubblico<br>amministratore|Media|



20 

|RF_GN_5|Modifica<br>Need|Il sistema deve<br>permettere al<br>pubblico<br>amministratore di<br>modificare un<br>Need afferente al<br>proprio ente.|Pubblico<br>amministratore|Elevata|
|---|---|---|---|---|
|RF_GN_6|Chiusura Need|Il sistema deve<br>permettere al<br>pubblico<br>amministratore di<br>chiudere un Need<br>al termine<br>dell’intervento.|Pubblico<br>amministratore|Elevata|
|RF_GN_7|Filtraggio Need<br>per Categoria e<br>per distanza|Il sistema deve<br>permettere al<br>volontario di<br>filtrare i Need in<br>base alla categoria<br>dell’emergenza<br>e/o alla distanza<br>massima.|Volontario|Elevata|
|RF_GN_8|Indicazioni<br>stradali verso il<br>Need|Il sistema<br>dovrebbe<br>permettere al<br>volontario di aprire<br>l’indirizzo del<br>Need in un<br>servizio di mappe<br>esterno.|Volontario|Bassa|
|RF_GN_9|Aggiornament<br>o copertura<br>Need|Il sistema deve<br>aggiornare in<br>tempo reale il<br>numero di<br>volontari<br>assegnati a<br>ciascun Need,<br>impostando il|Volontario,<br>Pubblico<br>amministratore|Elevata|



21 

|||Need come<br>"coperto" quando<br>raggiunge il<br>numero di<br>volontari richiesto<br>e di nuovo come<br>"aperto" quando il<br>numero scende<br>sotto quello<br>richiesto.|||
|---|---|---|---|---|
|RF_GN_10|Visualizzazione<br>Need<br>pubblicati|Il sistema deve<br>permettere al<br>pubblico<br>amministratore di<br>visualizzare la lista<br>dei Need afferente<br>al proprio ente.|Pubblico<br>amministratore|Elevata|
|RF_GN_11|Visualizzazione<br>Need su<br>mappa|Il sistema<br>dovrebbe<br>permettere al<br>volontario di<br>visualizzare su una<br>mappa la<br>posizione dei<br>Need aperti.|Volontario|Bassa|



22 

###### 3.2.3 - RF_GPR: Gestione Profili 

**NOTA:** il logout (RF_GPR_3) è assegnato all'attore generalizzato Utente, poiché si svolge in modo identico per il volontario e per il pubblico amministratore. I requisiti di registrazione, accesso, modifica dei dati, cancellazione dell'account e visualizzazione dell'area personale, pur comuni ai due attori, sono stati mantenuti distinti perché i due attori forniscono e consultano dati differenti. 

La cancellazione dell'account (RF_GPR_5, RF_GPR_11) ha priorità Media: finché non è implementata, il diritto alla cancellazione dei dati (RNF_LE_2) è garantito su richiesta all'azienda fornitrice. 

|**ID**|**NOME**|**DESCRIZIONE**|**ATTORE**|**PRIORITA’**|
|---|---|---|---|---|
|RF_GPR_1|Registrazione<br>volontario|Il sistema deve<br>permettere al<br>volontario di<br>registrarsi,<br>indicando i propri<br>dati anagrafici, il<br>contatto di<br>emergenza, la<br>posizione di<br>riferimento, il<br>raggio di<br>disponibilità, le<br>competenze e i<br>mezzi posseduti.<br>Al termine della<br>registrazione il<br>volontario risulta<br>disponibile a<br>ricevere solleciti e<br>visibile nella<br>Scoreboard.|Volontario|Elevata|
|RF_GPR_2|Login<br>volontario|Il sistema deve<br>permettere al<br>volontario di<br>effettuare<br>l’accesso al<br>sistema inserendo<br>le proprie<br>credenziali|Volontario|Elevata|
|RF_GPR_3|Logout|Il sistema deve<br>permettere<br>al’utente di<br>effettuare il|Utente|Elevata|



23 

|||logout|||
|---|---|---|---|---|
|RF_GPR_4|Modifica profilo<br>volontario|Il sistema deve<br>permettere al<br>volontario di<br>modificare i dati<br>del proprio profilo.|Volontario|Media|
|RF_GPR_5|Cancellazione<br>account<br>volontario|Il sistema deve<br>permettere al<br>volontario la<br>cancellazione del<br>proprio account.|Volontario|Media|
|RF_GPR_6|Visualizzazione<br>area personale<br>volontario|Il sistema deve<br>permettere al<br>volontario di<br>visualizzare la sua<br>area personale|Volontario|Media|
|RF_GPR_7|Registrazione<br>pubblico<br>amministratore|Il sistema deve<br>permettere al<br>pubblico<br>amministratore di<br>registrarsi tramite<br>il codice della<br>licenza<br>sottoscritta dal<br>proprio ente,<br>purché il codice<br>non sia già<br>associato a un<br>altro pubblico<br>amministratore.|Pubblico<br>amministratore|Elevata|
|RF_GPR_8|Login pubblico<br>amministratore|Il sistema deve<br>permettere al<br>pubblico<br>amministratore di<br>effettuare<br>l’accesso al<br>sistema inserendo<br>le proprie<br>credenziali|Pubblico<br>amministratore|Elevata|
|RF_GPR_10|Modifica dati<br>pubblico<br>amministratore|Il sistema deve<br>permettere al<br>Pubblico<br>amministratore di|Pubblico<br>amministratore|Media|



24 

|||modificare i suoi<br>dati personali.|||
|---|---|---|---|---|
|RF_GPR_11|Cancellazione<br>account<br>pubblico<br>amministratore|Il sistema deve<br>permettere al<br>pubblico<br>amministratore la<br>cancellazione del<br>proprio account.|Pubblico<br>amministratore|Media|
|RF_GPR_12|Visualizzazione<br>area personale<br>pubblico<br>amministratore|Il sistema deve<br>permettere al<br>pubblico<br>amministratore<br>di visualizzare la<br>sua area<br>personale|Pubblico<br>amministratore|Media|
|RF_GPR_13|Gestione<br>disponibilità<br>volontario|Il sistema deve<br>permettere al<br>volontario di<br>indicare la propria<br>disponibilità a<br>ricevere solleciti.|Volontario|Media|



25 

###### 3.2.4 - RF_GPA: Gestione Partecipazione e Assegnazioni 

|**ID**<br>RF_GPA_1|**NOME**<br>Candidatura<br>need|**DESCRIZIONE**<br>Il sistema deve<br>permettere al<br>volontario di<br>candidarsi a un<br>Need aperto.|**ATTORE**<br>Volontario|**PRIORITA’**<br>Elevata|
|---|---|---|---|---|
|RF_GPA_2|Visualizzazione<br>partecipazioni|Il sistema deve<br>permettere al<br>volontario di<br>visualizzare le<br>proprie<br>partecipazioni ai<br>Need, in corso e<br>completate.|Volontario|Elevata|
|RF_GPA_3|Notifica<br>assegnazione<br>incarico|Il sistema deve<br>notificare al<br>volontario, tramite<br>email,<br>l’assegnazione di<br>un incarico.|Volontario|Elevata|
|RF_GPA_4|Sollecito per<br>risorse<br>mancanti|Il sistema deve<br>permettere al<br>pubblico<br>amministratore di<br>inviare un sollecito<br>ai volontari idonei<br>per un Need che<br>non ha ancora<br>raggiunto il<br>numero di volontari<br>richiesto.|Pubblico<br>amministratore|Elevata|
|RF_GPA_5|Annullamento<br>partecipazione|Il sistema deve<br>permettere al<br>volontario di<br>annullare la propria<br>partecipazione a un<br>Need.|Volontario|Media|
|RF_GPA_6|Messaggio di<br>ringraziamento|Il sistema dovrebbe<br>inviare un<br>messaggio di<br>ringraziamento ai|Volontario|Bassa|



26 

|||volontari che hanno<br>partecipato a un<br>Need, alla chiusura<br>dello stesso.|||
|---|---|---|---|---|
|RF_GPA_7|Accettazione<br>candidatura<br>volontario|Il sistema deve<br>permettere al<br>pubblico<br>amministratore di<br>accettare la<br>candidatura di un<br>volontario per uno<br>specifico Need, fino<br>al raggiungimento<br>del numero di<br>volontari richiesto.|Pubblico<br>amministratore|Elevata|
|RF_GPA_8|Check-in Need|Il sistema deve<br>permettere al<br>volontario di<br>registrare la propria<br>presenza sul luogo<br>di un Need per cui<br>la sua candidatura<br>è stata accettata.|Volontario|Elevata|
|RF_GPA_9|Check-out<br>Need|Il sistema deve<br>permettere al<br>volontario di<br>registrare il termine<br>della propria attività<br>presso il Need.|Volontario|Elevata|
|RF_GPA_10|Visualizzazione<br>candidature<br>Need|Il sistema deve<br>permettere al<br>pubblico<br>amministratore di<br>visualizzare le<br>candidature<br>ricevute per un<br>Need da lui<br>pubblicato.|Pubblico<br>amministratore|Elevata|
|RF_GPA_11|Rifiuto<br>candidatura<br>volontario|Il sistema deve<br>permettere al<br>pubblico<br>amministratore di|Pubblico<br>amministratore|Elevata|



27 

|||rifiutare la<br>candidatura di un<br>volontario per uno<br>specifico Need,<br>notificando l'esito al<br>volontario. Alla<br>chiusura del Need,<br>le candidature<br>ancora in attesa di<br>valutazione<br>vengono rifiutate<br>automaticamente.|||
|---|---|---|---|---|
|RF_GPA_12|Visualizzazione<br>recapiti<br>volontari<br>assegnati|Il sistema deve<br>permettere al<br>pubblico<br>amministratore di<br>visualizzare il<br>recapito telefonico<br>e il contatto di<br>emergenza dei<br>volontari assegnati<br>a un Need del<br>proprio ente.|Pubblico<br>amministratore|Media|
|RF_GPA_13|Registrazione<br>check-out da<br>parte del<br>pubblico<br>amministratore|Il sistema deve<br>permettere al<br>pubblico<br>amministratore di<br>registrare il<br>check-out di un<br>volontario che non<br>lo ha effettuato.|Pubblico<br>amministratore|Elevata|



28 

###### 3.2.5 – RF_GEM: Gestione Emergenze e Monitoraggio 

La Gestione Emergenze e Monitoraggio raccoglie i requisiti relativi alle emergenze, che raggruppano i Need pubblicati da un ente in occasione di uno stesso evento calamitoso, e al controllo delle risorse impegnate sul campo. 

|**ID**|**NOME**|**DESCRIZIONE**|**ATTORE**|**PRIORITA’**|
|---|---|---|---|---|
|RF_GEM_1|Creazione<br>emergenza|Il sistema deve<br>permettere al<br>pubblico<br>amministratore di<br>creare<br>un’emergenza,<br>indicandone la<br>categoria.|Pubblico<br>amministratore|Elevata|
|RF_GEM_2|Modifica<br>emergenza|Il sistema deve<br>permettere al<br>pubblico<br>amministratore di<br>modificare<br>un’emergenza<br>attiva da lui<br>gestita|Pubblico<br>amministratore|Media|
|RF_GEM_3|Visualizzazione<br>emergenze<br>pubblico<br>amministratore|Il sistema deve<br>permettere al<br>pubblico<br>amministratore di<br>visualizzare la lista<br>delle emergenze<br>da lui gestite e i<br>Need ad esse<br>associati.|Pubblico<br>amministratore|Elevata|
|RF_GEM_4|Monitoraggio<br>risorse sul<br>campo|Il sistema deve<br>permettere al<br>pubblico<br>amministratore di<br>monitorare in|Pubblico<br>amministratore|Elevata|



29 

|||tempo reale le<br>risorse impegnate<br>sui Need di<br>un’emergenza.|||
|---|---|---|---|---|
|RF_GEM_5|Valutazione<br>finale<br>emergenza|Il sistema deve<br>permettere al<br>pubblico<br>amministratore di<br>visualizzare un<br>riepilogo finale<br>dell’emergenza.|Pubblico<br>amministratore|Elevata|
|RF_GEM_6|Chiusura<br>emergenza|Il sistema deve<br>permettere al<br>pubblico<br>amministratore di<br>chiudere<br>un’emergenza da<br>lui gestita, dopo<br>che tutti i Need ad<br>essa associati<br>sono stati chiusi|Pubblico<br>amministratore|Elevata|
|RF_GEM_7|Visualizzazione<br>emergenze<br>attive|Il sistema deve<br>permettere al<br>volontario di<br>visualizzare la lista<br>delle emergenze<br>attive e i Need<br>aperti associati a<br>ciascuna.|Volontario|Elevata|



30 

###### 3.2.6 – RF_GSI: Gestione Supporto Informativo 

La Gestione Supporto Informativo raccoglie i requisiti relativi agli strumenti che forniscono ai volontari le informazioni necessarie per intervenire in sicurezza: il Chatbot AI advisor e gli avvisi pubblicati dagli enti. 

|**ID**|**NOME**|**DESCRIZIONE**|**ATTORE**|**PRIORITA’**|
|---|---|---|---|---|
|RF_GSI_1|Consultazione<br>Chatbot AI<br>advisor|Il sistema deve<br>permettere al<br>volontario di<br>consultare il<br>Chatbot AI<br>advisor per<br>ricevere<br>indicazioni sulle<br>dotazioni e sui<br>comportamenti<br>da adottare<br>prima di<br>raggiungere il<br>luogo di un Need<br>segnalando che<br>tali indicazioni<br>non sostituiscono<br>quelle fornite<br>dalle autorità<br>competenti|Volontario|Elevata|
|RF_GSI_2|Pubblicazione<br>avviso|Il sistema deve<br>permettere al<br>pubblico<br>amministratore di<br>pubblicare un<br>avviso relativo a<br>un’emergenza da<br>lui gestita.|Pubblico<br>amministratore|Elevata|
|RF_GSI_3|Visualizzazione<br>avvisi|Il sistema deve<br>permettere al<br>volontario di|Volontario|Elevata|



31 

|||visualizzare gli<br>avvisi pubblicati<br>dai pubblici<br>amministratori.|||
|---|---|---|---|---|
|RF_GSI_4|Modifica e<br>rimozione<br>avviso|Il sistema deve<br>permettere al<br>pubblico<br>amministratore di<br>modificare o<br>rimuovere un<br>avviso da lui<br>pubblicato.|Pubblico<br>amministratore|Media|
|RF_GSI_5|Notifica nuovo<br>avviso|Il sistema<br>dovrebbe<br>notificare tramite<br>email ai volontari<br>assegnati ai Need<br>di un’emergenza<br>la pubblicazione<br>di un nuovo<br>avviso relativo a<br>quell’emergenza|Volontario|Bassa|



32 

###### 3.2.7 - RF_GS: Gestione scoreboard 

|**ID**|**NOME**|**DESCRIZIONE**|**ATTORE**|**PRIORITA’**|
|---|---|---|---|---|
|RF_GS_1|Visualizzazione<br>Scoreboard|Il sistema deve<br>permettere al<br>volontario di<br>visualizzare la<br>scoreboard della<br>piattaforma.|Volontario|Elevata|
|RF_GS_2|Filtraggio<br>scoreboard per<br>categoria|Il sistema deve<br>permettere al<br>volontario di<br>filtrare la<br>Scoreboard in<br>base alla<br>categoria<br>dell’emergenza.|Volontario|Elevata|
|RF_GS_3|Assegnazione<br>punti volontario|Il sistema deve<br>assegnare, alla<br>chiusura di un<br>Need, un<br>numero di punti<br>determinato<br>dalla gravità del<br>Need ai volontari<br>che vi hanno<br>effettuato il<br>check-out.|Volontario|Elevata|
|RF_GS_4|Visibilità nella<br>ScoreBoard|Il sistema deve<br>permettere al<br>volontario di<br>scegliere se<br>comparire nella<br>Scoreboard.|Volontario|Bassa|



33 

###### 3.3 - Requisiti Non Funzionali 

Di seguito viene presentato l’elenco dell’insieme dei requisiti non funzionali, seguendo il modello FURPS+. 

###### 3.3.1 - Usabilità 

|**ID**|**Nome**|**Descrizione**|**Priorità**|**Difficoltà**|
|---|---|---|---|---|
|RNF_U_1|Sistema<br>Responsive|Il sistema<br>deve<br>garantire che<br>le pagine<br>vengano<br>visualizzate<br>correttament<br>e su PC, tablet<br>e<br>smartphone,<br>a prescindere<br>dalle<br>dimensioni<br>del display.|Elevata|Bassa|
|RNF_U_2|Interfaccia<br>Intuitiva|Il sistema<br>deve fornire<br>un’interfaccia<br>che permetta<br>a un utente<br>alla prima<br>esperienza di<br>completare le<br>operazioni<br>principali<br>senza<br>assistenza, in<br>non più di 3<br>minuti.|Elevata|Media|



34 

###### 3.3.2 - Affidabilità 

|**ID**|**Nome**|**Descrizione**|**Priorità**|**Difficoltà**|
|---|---|---|---|---|
|RNF_A_1|Disponibilità<br>Sistema|Il sistema deve<br>essere<br>disponibile 24/7|Elevata|Media|
|RNF_A_2|Informazioni<br>aggiornate|Il sistema deve<br>garantire che le<br>informazioni sui<br>Need mostrate<br>agli utenti<br>corrispondano<br>all’ultimo<br>aggiornamento<br>inserito dai<br>pubblici<br>amministratori.|Elevata|Media|
|RNF_A_3|Tolleranza ai<br>Guasti|In caso di guasto,<br>il sistema non<br>deve perdere i<br>dati già salvati.|Elevata|Elevata|
|RNF_A_4|Sicurezza dati<br>sensibili|Il sistema deve<br>garantire la<br>sicurezza dei dati<br>da accessi<br>non autorizzati|Elevata|Media|



35 

###### 3.3.3 - Prestazioni 

|**ID**|**Nome**|**Descrizione**|**Priorità**|**Difficoltà**|
|---|---|---|---|---|
|RNF_P_1|Tempo<br>massimo di<br>caricamento<br>delle pagine|Il sistema deve<br>garantire che le<br>pagine non<br>impieghino più<br>di 3 secondi per<br>caricarsi.|Elevata|Media|
|RNF_P_2|Resistenza ai<br>Carichi|Il sistema deve<br>garantire un<br>funzionamento<br>stabile con<br>almeno 1.000<br>utenti connessi<br>contemporanea<br>mente.|Elevata|Media|
|RNF_P_3|Aggiornament<br>o della<br>copertura|Il sistema deve<br>rendere visibile<br>agli utenti ogni<br>variazione della<br>copertura di un<br>Need entro 5<br>secondi.|Elevata|Media|



###### 3.3.4 - Supportabilità 

|**ID**|**Nome**|**Descrizione**|**Priorità**|**Difficoltà**|
|---|---|---|---|---|
|RNF_S_1|Manutenibilità|Il sistema deve<br>garantire<br>una modularità<br>tale da<br>risultare<br>facilmente<br>manutenibile e<br>comprensibile,<br>attraverso la<br>suddivisione in<br>moduli<br>corrispondenti<br>alle gestioni<br>individuate..|Elevata|Elevata|



36 

|RNF_S_2|Vita utile|Il sistema deve<br>poter essere<br>utilizzato e<br>manutenuto per<br>almeno 3 anni<br>dal rilascio.|Media|Media|
|---|---|---|---|---|



3.3.5 - Legali 

|**ID**|**Nome**|**Descrizione**|**Priorità**|**Difficoltà**|
|---|---|---|---|---|
|RNF_LE_1|Conformità<br>legge Stanca|Il sistema deve<br>essere conforme<br>alla Legge Stanca<br>(L. 4/2004), che<br>impone alle<br>pubbliche<br>amministrazioni di<br>garantire alle<br>persone con<br>disabilità<br>l’accessibilità dei<br>servizi offerti<br>tramite siti web e<br>applicazioni.|Elevata|Elevata|
|RNF_LE_2|Conformità<br>regolamento<br>(UE) 2016/679<br>(GDPR)|Il sistema deve<br>rispettare la<br>normativa in<br>materia di<br>protezione dei dati<br>personali prevista<br>dal GDPR.|Elevata|Elevata|
|RNF_LE_3|Conformità<br>regolamento<br>UE 2024/1689<br>(AI act)|Il Chatbot AI<br>advisor deve<br>rispettare quanto<br>previsto dal<br>Regolamento (UE)<br>2024/1689 (AI Act).|Elevata|Media|



37 

###### 3.3.6 - Implementazione 

|**ID**|**Nome**|**Descrizione**|**Priorità**|**Difficoltà**|
|---|---|---|---|---|
|RNF_I_1|Chatbot<br>proprietario|Il Chatbot AI<br>advisor deve<br>basarsi su un<br>modello linguistico<br>open source<br>eseguito in locale<br>sull'infrastruttura<br>della piattaforma,<br>senza utilizzare<br>servizi di chatbot o<br>modelli linguistici<br>forniti da terze<br>parti tramite servizi<br>esterni.|Elevata|Elevata|
|RNF_I_2|Accesso<br>tramite<br>browser|Il sistema deve<br>essere accessibile<br>tramite un<br>normale browser<br>web, senza<br>richiedere<br>l’installazione di<br>software<br>aggiuntivo.|Elevata|Bassa|



38 

###### 3.4 - Modello del sistema 

###### 3.4.1 - Scenari 

In questo paragrafo sono elencati alcuni scenari, divisi per gestione in accordo con quanto specificato nel paragrafo 3.2. Data la mole consistente di funzionalità, si è scelto di descrivere in dettaglio solo gli scenari ritenuti più significativi per i servizi offerti dalla piattaforma. 

###### _3.4.1.1 - SC_GN_1: Filtraggio Need per Categoria e Distanza_ 

|**Nome scenario: S**<br>**Par**|**C_GN_1 Filtraggio Need per C**<br>**tecipanti: Francesco -> Volon**<br>|**ategoria e Distanza**<br>**tario**<br>|
|---|---|---|
||**Volontario**|**Sistema**|
||Francesco, volontario<br>registrato che vive a<br>Gambettola, vuole sapere<br>se ci sono interventi<br>legati all'alluvione vicino<br>a casa sua. Dopo aver<br>effettuato l'accesso alla<br>piattaforma, clicca sulla<br>sezione "Needs".||
|**Flusso degli eventi**||Il sistema mostra la lista<br>dei Need aperti. Per<br>ciascun Need riporta il<br>nome, la categoria<br>dell'emergenza, la distanza<br>dalla posizione di<br>riferimento indicata nel<br>profilo di Francesco, lo<br>stato di copertura e il<br>pulsante "Vedi Need".|
||La lista contiene molti<br>Need, alcuni a oltre 50<br>km. Francesco clicca sul<br>comando di filtraggio.||



39 



||Il sistema mostra un<br>modulo con il campo<br>"Categoria", che riporta<br>l'elenco delle categorie di<br>emergenza, e il campo<br>"Distanza massima (km)".|
|---|---|
|Francesco seleziona la<br>categoria "Alluvione",<br>inserisce 15 nel campo<br>della distanza massima e<br>clicca sul pulsante "Applica<br>filtri".||
||Il sistema aggiorna la lista<br>mostrando esclusivamente<br>i Need aperti appartenenti<br>a emergenze della<br>categoria "Alluvione" entro<br>15 km: "Svuotamento<br>cantine via Emilia" (5 km, 3<br>volontari su 8) e "Soccorso<br>esondazione fiume Savio"<br>(8 km, 10 volontari su 12).|
|Francesco consulta la lista<br>filtrata per scegliere a<br>quale Need candidarsi.||



###### _3.4.1.2 - SC_GN_3: Pubblicazione Need_ 

|**Nome scenario: Pubblicazione Need**<br>|
|---|
|**Partecipanti: Federico -> Pubblico Amministratore**|
|**Pubblico Amministratore**<br>**Sistema**|
|Federico è il pubblico<br>amministratore del<br>Comune di Nocera<br>Inferiore. Dopo il terremoto<br>deve organizzare la|



40 

|**Flusso degli eventi**|distribuzione di beni di<br>prima necessità alle<br>famiglie rimaste senza<br>casa. Effettua l'accesso alla<br>piattaforma, apre la<br>sezione "Needs" e clicca sul<br>pulsante "Nuovo Need".||
|---|---|---|
|||Il sistema mostra un<br>modulo con i campi da<br>compilare: emergenza di<br>riferimento, scelta tra le<br>emergenze attive del<br>Comune, nome del Need,<br>indirizzo del luogo<br>dell'intervento, descrizione,<br>gravità, competenze<br>richieste, mezzi e<br>attrezzature necessari e<br>numero di volontari<br>richiesti.|
||Federico seleziona<br>l'emergenza "Terremoto<br>Nocera Inferiore" e compila<br>il modulo: il nome è "Punto<br>di distribuzione beni di<br>prima necessità", l'indirizzo<br>è "Via Garibaldi 13, 84014<br>Nocera Inferiore" e la<br>descrizione è "Circa 200<br>famiglie sono rimaste<br>senza abitazione. Servono<br>volontari per scaricare,<br>smistare e distribuire<br>acqua, pasti e coperte<br>presso il punto di raccolta<br>allestito dal Comune.".<br>Imposta la gravità su "Alta",<br>sceglie la competenza<br>"Logistica e magazzino",<br>indica come mezzo<br>necessario "Furgone" e<br>richiede 15 volontari. Infine<br>clicca su "Avanti".||



41 



||Il sistema mostra il<br>riepilogo delle<br>informazioni inserite,<br>insieme ai pulsanti<br>"Pubblica Need" e<br>"Indietro".|
|---|---|
|Federico verifica che<br>tutte le informazioni<br>siano corrette e clicca su<br>"Pubblica Need".||
||Il sistema pubblica il Need,<br>rendendolo visibile ai<br>volontari, e mostra a<br>Federico un messaggio di<br>conferma dell'avvenuta<br>pubblicazione.|



###### _3.4.1.3 - SC_GN_5: Modifica Need_ 

|**Nom   i**<br>|**e scenario: SC_GN_5 Modifica need**<br>|
|---|---|
|**Partecip**|**anti: Marco -> Pubblico amministratore**<br> <br>|
||**Pubblico amministratore**<br>**Sistema**|
|**Flusso degli eventi**|Marco è il pubblico<br>amministratore del<br>Comune di Faenza. A<br>causa dell'aggravarsi<br>dell'alluvione, il Need<br>"Sgombero fango via<br>Ravegnana", associato|



42 



|all'emergenza<br>"Allagamento zona Sud",<br>ha bisogno di più<br>volontari. Marco effettua<br>l'accesso alla piattaforma<br>e apre la sezione dei<br>Need del suo ente.||
|---|---|
||Il sistema mostra l'elenco<br>dei Need attivi pubblicati<br>dal Comune, ciascuno con<br>il proprio stato di copertura<br>e il pulsante "Modifica<br>Need".|
|Marco individua il Need<br>"Sgombero fango via<br>Ravegnana", che risulta<br>coperto (10 volontari su<br>10), e clicca sul pulsante<br>"Modifica Need".||
||Il sistema mostra il modulo<br>precompilato con le<br>informazioni attuali del<br>Need; l'emergenza<br>associata è visibile ma non<br>modificabile.|
|Marco porta il numero di<br>volontari richiesti da 10 a<br>20 e clicca sul pulsante<br>"Avanti".||
||Il sistema mostra il<br>riepilogo delle<br>informazioni aggiornate,<br>insieme ai pulsanti<br>"Conferma modifiche" e<br>"Indietro".|



43 



|Marco clicca sul pulsante<br>"Conferma modifiche".||
|---|---|
||Il sistema salva le<br>modifiche, aggiorna la<br>copertura del Need a 10<br>volontari su 20<br>riportandolo nello stato<br>"aperto", rende visibili ai<br>volontari le informazioni<br>aggiornate e mostra a<br>Marco un messaggio di<br>avvenuta modifica.|



###### _3.4.1.4 - SC_GN_6: Chiusura Need_ 

|**Nom**<br>|**e scenario**: **SC_GN_6 Chiusura need**<br>|
|---|---|
|**Partecip**|**anti: Alberto -> Pubblico amministratore**|
||**Pubblico amministratore**<br>**Sistema**|
|**Flusso degli eventi**|Alberto è il pubblico<br>amministratore del<br>Comune di Cesena. Gli<br>interventi del need<br>“Soccorso esondazione<br>fiume Savio” sono<br>terminati e, dopo aver<br>verificato che tutti i<br>volontari abbiano|



44 



|effettuato il check-out,<br>Alberto decide di<br>chiudere il Need. Effettua<br>l’accesso alla piattaforma<br>e apre la sezione dei<br>Need del suo ente.||
|---|---|
||Il sistema mostra l'elenco<br>dei Need attivi pubblicati<br>dal Comune, ciascuno con<br>il proprio stato di copertura<br>e il pulsante "Chiudi Need".|
|Alberto identifica il Need<br>"Soccorso esondazione<br>fiume Savio" (di gravità<br>media a cui hanno<br>partecipato 12 volontari<br>su 12) e preme sul<br>pulsante "Chiudi Need".||
||Poiché tutti i volontari che<br>hanno effettuato il<br>check-in hanno registrato<br>anche il check-out, il<br>sistema chiede ad Alberto<br>di confermare la chiusura<br>del Need tramite un<br>popup.|
|Alberto clicca sul<br>pulsante di conferma del<br>popup.||
||Il sistema chiude il Need,<br>assegna 20 punti a<br>ciascuno dei 12 volontari<br>che vi hanno effettuato il<br>check-out, invia loro il<br>messaggio di<br>ringraziamento, rifiuta le 3<br>candidature ancora in<br>attesa di valutazione e<br>mostra ad Alberto un|



45 



messaggio di conferma dell'avvenuta chiusura. 

###### _3.4.1.5 - SC_GPR_2: Login Volontario_ 

|**Nome s**<br>**Pa**|**cenario: SC_GPR_2 Login Volontario**<br>**rtecipanti: Luigi -> Volontario**<br> <br>|
|---|---|
||**Volontario**<br>**Sistema**|
|**Flusso degli eventi**|Luigi, volontario<br>registrato su Raduna,<br>riceve via email un<br>sollecito per un Need<br>vicino a casa sua e vuole<br>consultarne i dettagli.<br>Apre la piattaforma dal<br>browser del proprio<br>smartphone e clicca sul<br>pulsante "Login".|



46 



<!-- Start of picture text -->
Il sistema mostra il modulo<br>di login con i campi<br>"E-mail" e "Password".<br>Luigi inserisce il proprio<br>indirizzo<br>"luigi.esposito@example.<br>com" e la propria<br>password, poi clicca sul<br>pulsante "Accedi".<br>Il sistema riconosce le<br>credenziali di Luigi e lo<br>reindirizza alla dashboard,<br>da cui può accedere alle<br>funzionalità riservate ai<br>volontari, come la lista dei<br>Need e le proprie<br>partecipazioni.<br><!-- End of picture text -->

###### _3.4.1.6 - SC_GPR_4: Modifica Profilo Volontario_ 

|**Nome scenario: SC_GPR_4 Modifica Profilo Volo**<br>**Partecipanti: Michele -> Volontario**<br>|**i i ntario**<br>|
|---|---|
|**Volontario**|**Sistema**|
|**Flusso degli eventi**<br>Michele, volontario<br>registrato su Raduna, ha<br>cambiato numero di<br>telefono e vuole<br>aggiornarlo, perché è il<br>recapito con cui il<br>pubblico amministratore<br>lo contatta quando è<br>assegnato a un Need.<br>Dopo aver effettuato<br>l'accesso, apre la sua area<br>personale e clicca sul||



47 



|pulsante "Modifica<br>Profilo".||
|---|---|
||Il sistema mostra il modulo<br>precompilato con i dati<br>attuali del profilo di<br>Michele e, per motivi di<br>sicurezza, richiede<br>l'inserimento della<br>password per confermare<br>le modifiche.|
|Michele inserisce la propria<br>password, sostituisce nel<br>campo "Recapito<br>telefonico" il vecchio<br>numero +39 333 1234567<br>con il nuovo +39 347<br>7654321 e clicca sul<br>pulsante "Salva modifiche".||
||Il sistema salva le<br>modifiche e mostra a<br>Michele un messaggio di<br>avvenuto salvataggio; il<br>nuovo numero compare<br>nella sua area personale.|



###### _3.4.1.7 - SC_GPR_6: Visualizzazione Area Personale Volontario_ 

|**Nome scenario: SC_GPR_6 Visualizzazione Area Personale Volontario**<br>**Partecipanti: Antonio -> Volontario**<br> <br>|
|---|
|**Volontario**<br>**Sistema**|
|**Flusso degli eventi**<br>Antonio, volontario<br>registrato su Raduna,<br>vuole controllare che i dati<br>del suo profilo siano<br>aggiornati prima di<br>candidarsi a un nuovo<br>Need. Mentre consulta la<br>lista dei Need, seleziona la<br>voce "Area Personale" dalla<br>barra di navigazione.|



48 



||Il sistema mostra l'area<br>personale di Antonio con il<br>riepilogo del suo profilo:<br>nome e cognome "Antonio<br>Verdi", tipo di profilo<br>"Volontario", recapito<br>telefonico +39 340<br>9876543, contatto di<br>emergenza Maria Romano<br>(+39 335 1122334), posizione<br>di riferimento "Via Roma<br>10, 84091 Battipaglia",<br>raggio di disponibilità di 15<br>km, mezzi registrati<br>"Fuoristrada Ford Ranger<br>4x4", competenze "Primo<br>soccorso" e "Uso di<br>motopompe", 120 punti<br>accumulati e l'indicatore di<br>disponibilità a ricevere<br>solleciti, impostato su<br>"Disponibile".|
|---|---|
|Antonio verifica che tutte<br>le informazioni siano<br>corrette e, soddisfatto,<br>clicca sul pulsante "Torna<br>alla Home".||
||Il sistema reindirizza<br>Antonio alla pagina<br>principale della<br>piattaforma.|



49 

_3.4.1.8 - SC_GPA_1: Candidatura Need_ 

|**Nome scenario: SC_GPA_1 Candidatura Need**<br>**Partecipanti: Luigi -> Volontario**|
|---|
|**Volontario**<br>**Sistema**|
|Luigi, volontario<br>registrato su Raduna, ha<br>la competenza "Logistica<br>e magazzino" e un<br>furgone tra i mezzi<br>registrati. Mentre<br>consulta la lista dei Need<br>aperti, nota il Need<br>"Punto di distribuzione|



50 

||beni di prima necessità" a<br>Nocera Inferiore e clicca<br>sul pulsante "Vedi Need".||
|---|---|---|
|**Flusso degli eventi**||Il sistema mostra i dettagli<br>del Need: emergenza<br>"Terremoto Nocera<br>Inferiore", indirizzo "Via<br>Garibaldi 13, 84014 Nocera<br>Inferiore" con il<br>collegamento "Indicazioni<br>stradali", descrizione,<br>gravità "Alta", competenza<br>richiesta "Logistica e<br>magazzino", mezzo<br>necessario "Furgone", 6<br>volontari assegnati su 15<br>richiesti e il pulsante<br>"Candidati".|
||Luigi verifica di avere la<br>competenza e il mezzo<br>richiesti e clicca sul<br>pulsante "Candidati".||
|||Il sistema mostra un<br>popup che riepiloga i dati<br>principali del Need e<br>chiede a Luigi di<br>confermare la candidatura.|
||Luigi clicca sul pulsante<br>di conferma del popup.||
|||Il sistema registra la<br>candidatura e mostra a<br>Luigi un messaggio che lo<br>informa che la candidatura<br>è stata inviata ed è in|



51 



attesa di valutazione da parte del pubblico amministratore del Comune di Nocera Inferiore. 

52 

_3.4.1.9 - SC_GPA_3: Notifica Assegnazione Incarico_ 

|**Nome scenari**<br>**Partecipanti: Luigi**|**o: SC_GPA_3** **Notifica Assegn**<br>**-> Volontario, Giovanni-> Pub**<br>|**i azione Incarico**<br>**blico amministratore**<br>|
|---|---|---|
||**Utente**|**Sistema**|
||Luigi si è candidato al<br>Need "Frana sulla Strada<br>Statale 163", sulla SS 163<br>Amalfitana all'altezza di<br>Positano, ed è in attesa di<br>sapere se la sua<br>candidatura verrà<br>accettata.||
||Giovanni, pubblico<br>amministratore del<br>Comune di Positano,<br>consulta le candidature<br>ricevute per il Need,<br>seleziona quella di Luigi e<br>la accetta.||
|**Flusso degli eventi**||Il sistema registra<br>l'accettazione, assegnando<br>l'incarico a Luigi, e invia al<br>suo indirizzo email una<br>notifica contenente il<br>nome del Need, l'indirizzo<br>del luogo dell'intervento<br>("SS 163 Amalfitana, km 32,<br>84017 Positano"),<br>l'attrezzatura necessaria<br>(pale e stivali<br>antinfortunistici) e un link<br>alla pagina dell'incarico.|



53 



|Luigi riceve l'email sul<br>proprio smartphone, la<br>apre e clicca sul link.||
|---|---|
||Il sistema mostra a Luigi la<br>pagina dell'incarico con i<br>dettagli del Need.|
|Luigi consulta le<br>informazioni per prepararsi<br>a raggiungere il luogo<br>dell'intervento.||



54 

_3.4.1.10 - SC_GPA_5: Annullamento partecipazione ad un need_ 

|**Nome scenario**: **SC**<br>**P**<br>|**_GPA_5 Annullamento partec**<br>**artecipanti: Anna -> Volontar**<br>|**ipazione ad un need**<br>**io**<br>|
|---|---|---|
|**Flusso degli eventi**|**Volontario**|**Sistema**|
||Anna, a causa di un<br>impegno familiare, si<br>rende conto di non poter<br>più partecipare al Need<br>“Soccorso esondazione<br>fiume Savio” a cui era<br>stata precedentemente<br>assegnata. Dopo aver<br>effettuato l’accesso, apre<br>la sezione delle sue<br>partecipazioni e<br>seleziona il Need.||
|||Il sistema mostra ad Anna i<br>dettagli del Need, in<br>particolare lo stato della<br>sua partecipazione<br>(Accettata) e il pulsante<br>“Annulla partecipazione”.|



55 

|Anna preme il pulsante<br>“Annulla partecipazione”||
|---|---|
||Il sistema chiede ad Anna<br>di confermare l’azione.|
|Anna conferma<br>l’annullamento.||
||Il sistema annulla la<br>partecipazione di Anna,<br>aggiorna la copertura del<br>Need da 12 a 11 volontari su<br>12, facendolo tornare allo<br>stato “aperto”. Infine, il<br>sistema mostra ad Anna<br>un messaggio di avvenuto<br>annullamento.|



###### _3.4.1.11 - SC_GPA_7: Accettazione candidatura volontario_ 

|**Nome scenario:**<br>**Partecip**|**SC_GPA_7 Accettazione candidat**<br>**anti: Andrea -> Pubblico Amminist**<br>|**ura volontario**<br>**ratore**<br>|
|---|---|---|
||**Pubblico Amministratore**|**Sistema**|
|**Flusso degli eventi**|Andrea è il pubblico<br>amministratore del<br>Comune di Sarno. Per<br>l'emergenza "Esondazione<br>torrente Sarno" ha<br>pubblicato il Need<br>"Rinforzo argini via<br>Lavorate", che ha 8||



56 



|volontari assegnati su 10<br>richiesti e alcune<br>candidature in attesa di<br>valutazione. Dalla scheda<br>del Need clicca sul<br>pulsante "Gestisci<br>Assegnazioni".||
|---|---|
||Il sistema mostra la lista<br>delle candidature in attesa<br>di valutazione per il Need,<br>con le competenze e i<br>mezzi dichiarati da<br>ciascun volontario,<br>ordinate per vicinanza al<br>luogo dell'intervento e<br>corrispondenza con le<br>competenze richieste.|
|Andrea seleziona i<br>candidati Flavio Rossi e<br>Antonio Valente, che<br>hanno dichiarato la<br>competenza richiesta "Uso<br>di motopompe", e clicca<br>sul pulsante "Assegna al<br>Need".||
||Il sistema mostra un<br>riepilogo con i due<br>volontari selezionati e<br>chiede ad Andrea di<br>confermare<br>l'assegnazione.|
|Andrea conferma<br>l'assegnazione.||
||Il sistema accetta le due<br>candidature assegnando<br>l'incarico ai volontari,<br>aggiorna la copertura del<br>Need a 10 volontari su 10|



57 



impostandolo come "coperto", invia a Flavio e Antonio la notifica di assegnazione e mostra ad Andrea un messaggio di conferma. 

_3.4.1.12 - SC_GS_2: Filtraggio scoreboard per categoria_ 

|**Nome scenario: SC_GS_2 Filtraggio scoreboa**<br>**Partecipanti: Davide-> Volonta**<br>|**rd per categoria**<br>**rio**<br>|
|---|---|
|**Volontario**|**Sistema**|
|Davide, volontario<br>registrato su Raduna che<br>ha scelto di comparire<br>nella Scoreboard, ha<br>partecipato a diversi<br>interventi durante le<br>alluvioni in<br>Emilia-Romagna. Dopo<br>aver effettuato l'accesso,<br>clicca sulla voce<br>"Scoreboard" del menu<br>principale.||
|**Flusso degli eventi**|Il sistema mostra la<br>Scoreboard con la<br>classifica generale dei<br>volontari, ordinata per<br>punti, in cui Davide<br>compare al 15° posto con<br>140 punti.|



58 



|Davide vuole conoscere la||
|---|---|
|sua posizione tra i volontari<br>intervenuti nelle alluvioni e<br>clicca sul comando di<br>filtraggio della Scoreboard.||
||Il sistema mostra un<br>modulo con il campo<br>"Categoria", che riporta<br>l'elenco delle categorie di<br>emergenza.|
|Davide seleziona la<br>categoria "Alluvione" e<br>clicca sul pulsante "Applica<br>filtro".||
||Il sistema mostra, in ordine<br>decrescente di punteggio,<br>solo i volontari visibili nella<br>Scoreboard che hanno<br>accumulato punti in<br>emergenze della categoria<br>"Alluvione". Davide<br>compare al 4° posto con<br>110 punti.|
|Davide confronta i propri<br>punti con quelli degli altri<br>volontari della classifica.||



59 

###### 3.4.2 - Modello dei casi d’uso 

3.4.2.1 - UCDs 

Di seguito sono riportati gli UCDs per ciascuna delle gestioni individuate. 

60 

###### 3.4.2.1.1 - UCD_GN 



<!-- Start of picture text -->
Raduna - Gestione Need<br>Visualizzazione Need su<br>Mappa<br>Volontario<br><<extend>><br>V<br>VisualizzazioneLista Need <<ext Categoria e per DistanzaFiltraggio Need per<br>Visualizzazione Dettagli Indicazioni Stradali verso<br>Need il Need<br>Modifica Need Chiusura Need<br>只<br>Visualizzazione Need<br>Pubblico amministratôre Pubblicazione Need Rimozione Need<br>Pubblicati<br><!-- End of picture text -->

61 



<!-- Start of picture text -->
3.4.2.1.2 - UCD_GPR<br>Raduna - Gestione<br>Profili<br>Registrazione volontario Login volontario<br>Gestione disponibilità<br>volontario (Modifica profilo volontario)<br>Volontario<br>Cancellazione account Visualizzazione area<br>volontario personale volontario<br>Logout<br>Yo<br>Utente<br>Registrazione pubblico Login pubblico<br>amministratore amministratore<br>Modifica dati pubblico<br>amministratore<br>Pubblico<br>amministratore<br>Visualizzazione area<br>Cancellazione account<br>personale pubblico<br>pubblico amministratore<br>amministratore<br><!-- End of picture text -->

62 

###### 3.4.2.1.3 - UCD_GPA 



<!-- Start of picture text -->
Raduna - Gestione Partecipazione e Assegnazioni<br>partecipazioneAnnullamento <<include>>X VisualizzazionePartecipazioni Raduna - Gestione Need<br>Volontario<br>Visualizzazione dettagli<br>Candidatura need need<br>Sollecito per Risorse Messaggio di Chiusura Need<br>Mancanti Ringraziamento<br>Rifiuto Candidatura<br>Volontario Check-in Need<br>Pubblico amministratore <<>><br>Visualizzazione<br>Candidature need Check-out Need<br><<include>><br>Accettazione Candidatura <<include>> Notifica Assegnazione<br>Volontario Incarico<br>Registrazione Check-out da<br>Visualizzazione Recapiti parte del pubblico<br>Volontari Assegnati amministratore<br><!-- End of picture text -->

63 

###### 3.4.2.1.4 - UCD_GEM 



<!-- Start of picture text -->
Raduna - Gestione<br>Emergenze e Monitoraggio<br>Visualizzazione<br>emergenze attive<br>Volontario<br>Creazione Emergenza Modifica Emergenza<br>Visualizzazione<br>emergenze pubblico Monitoraggio risorse sul<br>amministratore campo<br>Yo<br>Pubblico amministratore<br>Valutazione finale<br>Chiusura emergenza<br>emergenza<br><!-- End of picture text -->

64 

###### 3.4.2.1.5 - UCD_GSI 



<!-- Start of picture text -->
Raduna - Gestione Supporto<br>Informativo<br>Consultazione Chatbot Al<br>Visualizzazione avvisi<br>advisor<br>Volontario<br>Notifica nuovo avviso<br><<extend>><br>Pubblicazione avviso (Modifica e rimozione avviso<br>Yo<br>Pubblico amministratore<br><!-- End of picture text -->

###### 3.4.2.1.6 - UCD_GS 



<!-- Start of picture text -->
Raduna - Gestione Scoreboard<br>VisualizzazioneScoreboard <<extend>> Filtraggio Scoreboard perCategoria Raduna - Gestione Need<br>Volontario<br>(Visibilità nella Scoreboard) Assegnazione Punti … <<include>> Chiusura Need<br>Volontario<br><!-- End of picture text -->

65 

###### _3.4.2.2.1 - UC_GS_2 Filtraggio Scoreboard per categoria_ 

||**Filtraggio**<br>**Data**<br>**31/10/2026**|
|---|---|
|**ID UC_GS_2**|<br>**Scoreboard per**<br>**cateoria**<br>**Versione**<br>**1.1.0**|
||**g**<br>**Autore**<br>**RB**|
|**Descrizione**|Lo UC fornisce al Volontario la funzionalità di filtrare la classifica<br>generale (Scoreboard), per visualizzare esclusivamente i<br>punteggi ottenuti in emergenze di una specifica categoria.|
|**Attore**<br>**Principale**|**Volontario**<br>È l'utente che intende consultare i punteggi filtrati per una<br>specifica categoria di emergenza|
|**Attori Secondari**|**NA**|
|**Entry Condition**|Il Volontario ha effettuato l'accesso alla piattaforma<br>AND<br>Il Sistema mostra la Scoreboard generale|
|**Exit**<br>**Condition**<br>**On success**|Il Sistema applica il filtro richiesto<br>AND<br>Il Sistema mostra la classifica dei volontari relativa alla categoria<br>selezionata|
|**Exit**<br>**Condition**<br>**On failure**|Il Sistema non applica il filtro<br>AND<br>Il Sistema mantiene visualizzata la classifica generale|
|**Rilevanza/**<br>**User  priority**|**Elevata**|
|**Frequenza**<br>**stimata**|50/giorno|
|**Extension Point**|**NA**|
|**Generalization**<br>|**NA**|
|**of**<br>**F**|**LUSSO DI EVENTI PRINCIPALE/MAIN SCENARIO**<br>i|
|**1**|**Volontario**<br>Interagisce con il comando di filtraggio della<br>Scoreboard|
|**2**|**Sistema**<br>Mostra un modulo per il filtraggio contenenteil<br>campo “Categoria”, con l’elenco delle categorie di<br>emergenza.|



66 

|**3**|**Volontario**|Seleziona la categoria desiderata e clicca sul<br>pulsante di conferma|
|---|---|---|
|**4**|**Sistema**|Verifica la validità della categoria selezionata|
|**5**|**Sistema**|Recupera i punteggi dei volontari visibili nella<br>Scoreboard relativi alle emergenze della categoria<br>selezionata.|
|**6**<br>**I Scenario/**|**Sistema**<br>**Flusso di eventi**|Mostra la classifica dei volontari che hanno<br>accumulato punti nella categoria selezionata, in<br>ordine decrescente di punteggio.<br>**Alternativo:**Categoria senza punteggi registrati|
|**5.a1**|**Sistema**|Rileva che nessun volontario visibile nella<br>Scoreboard ha ancora accumulato punti per la<br>categoria selezionata.|
|**5.a2**|**Sistema**|Mostra una classifica vuota accompagnata da un<br>messaggio informativo|
|**II Sce**|**nario/Flusso di e**<br>|<br>**venti Alternativo**: Annullamento Filtraggio|
|**3.a1**|**Volontario**|Clicca sul pulsante "Annulla"|
|**3.a2**|**Sistema**|Chiude il modulo di filtraggio e mantiene<br>visalizzata la classifica enerale|
|**III Scena**|**rio/Flusso di eve**|u  i g.<br>**nti Alternativo**: Nessuna categoria selezionata<br>|
|**4.a1**|**Sistema**|Rileva che non è stata selezionata alcuna<br>categoria ed evidenzia il campo "Categoria".|
|**4.a2**|**Sistema**|Chiede di selezionare una categoria. Il flusso<br>|
|**I Scenario/**|**Flusso di eventi d**<br>|riprende dal passo 3.<br>**i ERRORE:**Fallimento nell'elaborazione del filtro<br>|
|**5.e1**|**Sistema**|Rileva un errore durante il recupero dei punteggi.|
|**5.e2**|**Sistema**|Mostra un messaggio di errore e mantiene<br>visualizzata la classifica generale.|
||**Note**|Lo UC estende lo use case<br>“Visualizzazione Scoreboard” (RF_GS_1).<br>Una volta applicato, il filtro può essere<br>rimosso tramite il pulsante “Rimuovi|



67 

||filtro”, che riporta alla classifica generale.<br>La classifica, sia generale sia filtrata,<br>mostra solo i volontari che hanno scelto<br>di comparire nella Scoreboard (RF_GS_4).|
|---|---|
|**Special Requirements**|Il risultato del filtraggio deve essere<br>mostrato entro 3 secondi (RNF_P_1).|



###### _3.4.2.2.2 - UC_GN_1 Filtraggio Need per Categoria e per distanza_ 

||**Filti Nd**<br>**Data**<br>**31/10/2026**|
|---|---|
|**ID UC_GN_1**|**raggo ee per**<br>**Categoria e per**<br> <br>**Versione**<br>**1.1.0**|
||**distanza**<br>**Autore**<br>**FS**|
|**Descrizione**|Lo UC fornisce al Volontario la funzionalità di filtrare la lista dei<br>Need aperti in base alla categoria dell'emergenza e/o alla distanza<br>massima dalla posizione di riferimento indicata nel proprio<br>profilo.|
|**Attore**<br>**Principale**|**Volontario**<br>è l’utente che intende consultare i Need aperti filtrati per<br>categoria dell’emergenza e/o distanza.|
|**Attori Secondari**|**NA**|
|**Entry Condition**|Il Volontario ha effettuato l'accesso alla piattaforma AND Il<br>Sistema mostra la lista dei Need aperti.|
|**Exit**<br>**Condition**<br>**On success**|Il Sistema applica il filtro richiesto AND Il Sistema mostra la lista<br>dei Need aperti che soddisfano i criteri inseriti.|
|**Exit**<br>**Condition**<br>**On failure**|Il sistema non applica il filtro<br>AND<br>Il Sistema mantiene visualizzata la lista dei Need aperti.|
|**Rilevanza/**|**Elevata**|



68 

|**User  priority**|||
|---|---|---|
|**Frequenza**<br>**stimata**||100/giorno|
|**Extension Point**||**NA**|
|**Generalizatio**<br>**n  of**||**NA**|
|<br>**F**|**LUSSO DI EV**|**ENTI PRINCIPALE/MAIN SCENARIO**<br>i|
|**1**|**Volontario**|Interagisce con il comando di filtraggio|
|**2**|**Sistema**|Mostra un modulo di filtraggio contenente il campo<br>“Categoria”, con l’elenco delle categorie di<br>emergenza, e il campo “Distanza massima” (in km).|
|**3**|**Volontario**|Seleziona una categoria e/o inserisce una distanza<br>massima e clicca sul pulsante di conferma.|
|**4**|**Sistema**|Verifica la validità dei parametri inseriti|
|**5**|**Sistema**|Recupera i Need aperti che soddisfano tutti i criteri<br>inseriti: appartenenza a emergenze della categoria<br>selezionata, se indicata, e distanza dalla posizione di<br>riferimento indicata nel profilo del Volontario non<br>superiore alla distanza massima, se indicata.|
|**6**|**Sistema**|Mostra la lista contenente esclusivamente i Need<br>aperti che soddisfano i criteri inseriti|
|**I Scenar**|**io/Flusso di e**|.<br>**venti Alternativo:**Nessun risultato trovato<br>|
|**5.a1**|**Sistema**|Rileva che nessun Need aperto soddisfa i criteri<br>inseriti.|
|**5.a2**|**Sistema**|Mostra un messaggio informativo e mantiene<br>aperto il modulo di filtraggio, per permettere al<br>li di difi i i l fl|
|**II Scenari**<br>**4.a1**|**o/Flusso di ev**<br>**Sistema**|Voontaro  moicare  parametr. I lusso<br>riprende dal passo 3.<br>**enti Alternativo**: Parametri inseriti non validi<br>Rileva parametri non validi (ad esempio nessun<br>parametro inserito, oppure una distanza minore o<br>uguale a zero o non numerica) ed evidenzia il<br>campo errato.|



69 

|**4.a2**<br>**Sistema**<br>**III Scenario/Flusso di e**<br>|Chiede la correzione dei dati. Il flusso riprende dal<br>passo 3.<br>**venti Alternativo:**Annullamento filtraggio|
|---|---|
|**3.a1**<br>**Volontario**|Clicca sul pulsante "Annulla"|
|**3.a2**<br>**Sistema**<br>**I Scenario/Flusso di eve**<br>|Chiude il modulo di filtraggio e mantiene<br>visualizzata la lista dei Need aperti.<br>**nti di ERRORE:**Fallimento dell’elaborazione<br>|
|**5.e1**<br>**Sistema**|Rileva un errore durante il recupero dei Need.|
|**5.e2**<br>**Sistema**|Mostra un messaggio di errore, invita il Volontario a<br>riprovare più tardi e mantiene visualizzata la lista<br>dei Need aperti.|
|**Note**|Lo UC realizza il requisito RF_GN_7 ed<br>estende lo use case “Visualizzazione lista<br>Need” (RF_GN_1), La distanza tra il<br>Volontario e i Need è quella definita nel<br>Glossario (voce “Distanza”).|
|**Special Requirements**|<br>Il risultato del filtraggio deve essere<br>mostrato entro 3 secondi (RNF_P_1).|



###### _3.4.2.2.3 - UC_GN_3 Pubblicazione Need_ 

|||**Data**<br>**23/11/2026**|
|---|---|---|
|**ID UC_GN_3**|**Pubblicazione Need**|**Versione**<br>**1.2.0**|
|||**Autore**<br>**EM**|
|**Descrizione**|Lo UC consente al Pu<br>nuovo Need associat<br>specificandone|bblico amministratore di pubblicare un<br>o a un’emergenza attiva da lui gestita,<br>i tutte le informazioni necessarie.|
|**Attore**<br>**Principale**|**Pub**<br>È l’utente che inte|**blico amministratore**<br>nde pubblicare un nuovo need sulla<br>piattaforma.|
|**Attori Secondari**||**NA**|
|**Entry Condition**|Il pubblico ammi<br>piattaforma AND Esiste<br>pub|nistratore ha effettuato l’accesso alla<br>almeno un’emergenza attiva gestita dal<br>blico amministratore|



70 

|**Exit**<br>**Condition**<br>**On success**|Il sistema sal|va il need AND lo associa all’emergenza selezionata<br>AND lo rende visibile ai volontari.|
|---|---|---|
|**Exit**<br>**Condition**<br>**On failure**||Il sistema non salva il need|
|**Rilevanza/**<br>**User  priority**||**Elevata**|
|**Frequenza**<br>**stimata**||15/giorno|
|**Extension Point**||**NA**|
|**Generalizatio**<br>**n  of**<br>**F**<br>**1**|**LUSSO DI EVE**<br>**Pubblico**<br>**Amministr**<br>**atore**|**NA**<br>**NTI PRINCIPALE/MAIN SCENARIO**<br>Accede alla sezione “Needs” e clicca sul pulsante<br>“Nuovo Need”.|
|**2**|**Sistema**|Mostra un modulo con i seguenti campi:<br>●Emergenza (La cui scelta ricade sulle<br>emergenze attive gestite dal pubblico<br>amministratore)<br>●Nome del Need<br>●Indirizzo del luogo dell’intervento<br>●Descrizione<br>●Gravità (bassa, media, alta)<br>●Competenze richieste<br>●Mezzi e attrezzature necessari<br>●Numero di volontari richiesti|
|**3**|**Pubblico**<br>**Amministr**<br>**atore**|Compila il modulo e clicca sul pulsante “Avanti”.|
|**4**|**Sistema**|Verifica la validità dei dati inseriti.|
|**5**|**Sistema**|Mostra un riepilogo delle informazioni inserite,<br>insieme ai pulsanti “Pubblica Need” e “Indietro”.|



71 

|**6**|**Pubblico**<br>**Amministr**<br>**atore**|Clicca sul pulsante “Pubblica Need”.|
|---|---|---|
|**7**|**Sistema**|Salva il Need nello stato “aperto”, lo associa<br>all’emergenza selezionata e lo rende visibile ai<br>volontari.|
|**8**|**Sistema**|Mostra un messaggio di conferma dell’avvenuta<br>pubblicazione.|
|**I S**|**cenario/Flusso d**<br>**Pubblico**|<br>**i eventi Alternativo:**Ritorno al modulo|
|**6.a1**|**Amministr**<br>**atore**|Preme il pulsante “Indietro”.|
|**6.a2**|**Sistema**|Mostra nuovamente il modulo, conservando i dati<br>iiti Il fl id dl  3|
|**II Scen**|**ario/Flusso di ev**|nser.  lusso rprene a passo .<br>**enti Alternativo**: Parametri inseriti non validi<br>|
|**4.a1**|**Sistema**|Rileva campi obbligatori non compilati o valori non<br>validi (ad esempio un numero di volontari non<br>positivo) ed evidenzia i campi errati.|
|**4.a2**|**Sistema**|Chiede la correzione dei dati. Il flusso riprende dal<br>passo 3.|
|**III Scenario**|**/Flusso di event**<br>**Pubblico**|<br>**i Alternativo:**Annullamento della pubblicazione|
|**3.a1**|**amministra**<br>**tore**|Clicca sul pulsante “Annulla”.|
|**3.a2**|**Sistema**|Chiude il modulo senza salvare i dati inseriti e<br>“”|
|**I Scen**|**ario/Flusso di ev**|mostra la sezione Needs.<br>**enti di ERRORE:**Fallimento del salvataggio|
|**7.e1**|**Sistema**|Rileva un errore durante il salvataggio del Need.|
|**7.e2**|**Sistema**|Mostra un messaggio di errore e informa il Pubblico<br>|
|||amministratore che il Need non è stato pubblicato.|
||**Note**|La gravità indicata determina i punti<br>assegnati, alla chiusura del Need, ai<br>volontari che vi hanno effettuato il<br>check-out (RF_GS_3).|



72 

Il Need pubblicato deve risultare **Special Requirements** immediatamente visibile ai volontari (RNF_A_2). 

###### _3.4.2.2.4 - UC_GN_5 Modifica Need_ 

||**Data**<br>**24/11/2026**|
|---|---|
|**ID**<br>**UC_GN_5**|**Modifica need**<br>**Versione**<br>**1.2.0**|
||**Autore**<br>**SS**|
|**Descrizione**|Lo UC consente al Pubblico amministratore di modificare le<br>informazioni di un Need attivo da lui pubblicato.|
|**Attore**<br>**Principale**|**Pubblico Amministratore**<br>è l’utente che intende modificare le informazioni di un Need già<br>pubblicato, a seguito di una variazione della situazione sul<br>territorio.|
|**Attori Secondari**|**NA**|
|**Entry Condition**|Il Pubblico amministratore ha effettuato l’accesso alla piattaforma<br>AND Esiste almeno un Need attivo da lui pubblicato.|
|**Exit**<br>**Condition**<br>**On success**|Il Sistema salva le modifiche al Need AND rende visibili ai volontari<br>le informazioni aggiornate.|
|**Exit**<br>**Condition**<br>**On failure**|Il Sistema non salva le modifiche AND il Need mantiene le<br>informazioni precedenti.|
|**Rilevanza/**<br>**User  priority**|**Elevata**|
|**Frequenza**<br>**stimata**|15/giorno|
|**Extension Point**|**NA**|
|**Generalizatio**<br>**n  of**|**NA**|
|**F**|**LUSSO DI EVENTI PRINCIPALE/MAIN SCENARIO**|



73 

|**1**|**Pubblico**<br>**Amministra**<br>**tore**|Accede alla sezione “Needs”.|
|---|---|---|
|**2**|**Sistema**|Mostra la lista dei Need attivi da lui pubblicati,<br>ciascuno con il proprio stato di copertura e il<br>pulsante "Modifica Need".|
|**3**|**Pubblico**<br>**Amministra**<br>**tore**|Individua il Need da modificare e clicca sul pulsante<br>“Modifica Need” ad esso associato.|
|**4**|**Sistema**|Mostra il modulo precompilato con i seguenti<br>campi del Need: Nome, Indirizzo del luogo<br>dell’intervento, Descrizione, Gravità, Competenze<br>richieste, Mezzi e attrezzature necessari, Numero di<br>volontari richiesti. L’emergenza associata è mostrata<br>ma non è modificabile.|
|**5**|**Pubblico**<br>**Amministra**<br>**tore**|Modifica i campi desiderati e clicca sul pulsante<br>“Avanti”.|
|**6**|**Sistema**|Verifica la validità dei dati inseriti.|
|**7**|**Sistema**|Mostra un riepilogo delle informazioni aggiornate,<br>insieme ai pulsanti “Conferma modifiche” e<br>“Indietro”.|
|**8**|**Pubblico**<br>**Amministra**<br>**tore**|Clicca sul pulsante “Conferma modifiche”.|
|**9**|**Sistema**|Salva le modifiche al Need, aggiorna la copertura e,<br>se necessario, lo stato del Need ("aperto" o<br>"coperto") e rende visibili ai volontari le informazioni<br>aggiornate.|
|**10**|**Sistema**|Mostra un messaggio di conferma dell’avvenuta<br>i|
|**I Sc**|**enario/Flusso d**<br>**Pubblico**|modifica.<br>**i eventi Alternativo:Ritorno al modulo**|
|**8.a1**|**Amministra**<br>**tore**|Clicca sul pulsante “Indietro”|



74 

|**8.a2**|**Sistema**|Mostra nuovamente il modulo, conservando le<br>modifiche inserite. Il flusso riprende dal passo 5.|
|---|---|---|
|**II Scen**|**ario/Flusso di ev**|**enti Alternativo**: Parametri inseriti non validi<br>|
|**6.a1**|**Sistema**|Rileva campi obbligatori non compilati o valori non<br>validi (ad esempio un numero di volontari richiesti<br>inferiore a quello dei volontari già assegnati) ed<br>evidenzia i campi errati.|
|**6.a2**<br>**III Scen**<br>**5.a1**|**Sistema **<br>**ario/Flusso di eve**<br>**Pubblico**<br>**Amministra**<br>**tore**|Chiede la correzione dei dati. Il flusso riprende dal<br>passo 5.<br>**nti Alternativo**: Annullamento della modifica<br>Clicca sul pulsante “Annulla”.|
|**5.a2**|**Sistema **|Chiude il modulo senza salvare le modifiche e<br>mostra la lista dei Need attivi da lui pubblicati|
|**I Scen**|**ario/Flusso di ev**|.<br>**enti di ERRORE:**Fallimento del salvataggio<br>Ril   dt il lti dll|
|**9.e1**|**Sistema**|eva un errore urane  savaaggo ee<br>modifiche.|
|**9.e2**|**Sistema**|Mostra un messaggio di errore e informa il Pubblico<br>amministratore che il Need mantiene le<br>informazioni precedenti.|
||**Note**|L’emergenza associata al Need non può<br>essere modificata. Una modifica della<br>gravità modifica di conseguenza i punti<br>assegnati ai volontari alla chiusura del<br>Need (RF_GS_3).|
|**Speci**|**al Requirements**|<br>Le informazioni aggiornate devono<br>risultare immediatamente visibili ai<br>volontari e la variazione della copertura<br>deve essere visibile entro 5 secondi.|



75 

###### _3.4.2.2.5 - UC_GN_6 Chiusura Need_ 

||**Data**<br>**23/11/26**|
|---|---|
|**ID UC_GN_6**|**Chiusura Need**<br>**Versione**<br>**1.2.0**|
||**Autore**<br>**CA**|
|**Descrizione**|Lo UC consente al Pubblico amministratore di chiudere un Need<br>attivo da lui pubblicato, al termine dell'intervento.|
|**Attore**<br>**Principale**|**Pubblico Amministratore**<br> è l'utente che, al termine dell'intervento, intende chiudere un<br>Need da lui pubblicato.|
|**Attori Secondari**|**NA**|
|**Entry Condition**|Il Pubblico amministratore ha effettuato l’accesso alla piattaforma<br>AND Esiste almeno un Need non chiuso pubblicato da lui|
|**Exit**<br>**Condition**<br>**On success**|Il Sistema classifica il Need come "chiuso" AND assegna i punti ai<br>volontari che vi hanno effettuato il check-out AND rifiuta le<br>candidature ancora in attesa di valutazione.|
|**Exit**<br>**Condition**<br>**On failure**|Il Sistema mantiene il Need nello stato in cui si trovava.|
|**Rilevanza/**<br>**User  priority**|**Elevata**|
|**Frequenza**<br>**stimata**|15/Giorno|
|**Extension Point**|Invio messaggio di ringraziamento: dopo il passo 7. Esteso dallo<br>use case "Messaggio di ringraziamento" (RF_GPA_6).|
|**Generalizatio**<br>**n  of**<br>**F**|**N/A**<br>**LUSSO DI EVENTI PRINCIPALE/MAIN SCENARIO**|
|**1**|**Pubblico**<br>Accede alla sezione "Needs".|



76 

||**Amministr**<br>**atore**||
|---|---|---|
|**2**|**Sistema**|Mostra la lista dei Need attivi da lui pubblicati,<br>ciascuno con il proprio stato di copertura e il<br>pulsante "Chiudi Need".|
|**3**|**Pubblico**<br>**Amministr**<br>**atore**|Individua il Need da chiudere e clicca sul pulsante<br>"Chiudi Need" ad esso associato.|
|**4**|**Sistema**|Verifica che tutti i volontari che hanno fatto il<br>check-in al Need abbiano effettuato il check-out.|
|**5**|**Sistema**|Chiede conferma dell’operazione tramite un popup.|
|**6**|**Pubblico**<br>**Amministr**<br>**atore**|Clicca sul pulsante di conferma del popup.|
|**7**|**Sistema**|Chiude il Need, assegna i punti ai volontari che vi<br>hanno effettuato il check-out (include<br>"Assegnazione punti volontario") e rifiuta<br>automaticamente le candidature ancora in attesa<br>di valutazione.|
|**8**|**Sistema**|Mostra un messaggio di conferma dell’avvenuta<br>chiusura|
|**I  Scen**|**ario/Flusso di ev**|.<br>**enti Alternativo:**Volontari senza check-out<br>|
|**4.a1**|**Sistema**|Rileva che uno o più volontari che avevano fatto il<br>check-in non hanno ancora effettuato il check-out.|
|**4.a2**|**Sistema**|Informa il Pubblico amministratore che il Need non<br>può ancora essere chiuso e mostra l’elenco dei<br>volontari che non hanno effettuato il check-out. Il|
|**II Scena**|**rio/Flusso di eve**<br>**Pubblico**|flusso riprende dal passo 2.<br>**nti Alternativo:**Annullamento della conferma|
|**6.a1**|**Amministr**<br>**atore**|Clicca sul pulsante “Annulla” del popup.|
|**6.a2**|**Sistema**|Chiude il popup senza chiudere il Need. Il flusso<br>|
|||riprende dal passo 2.|
|**I Sce**|**nario/Flusso di e**|**venti di ERRORE:**Fallimento della chiusura|



77 

|**7.e1**<br>**Sistema**|Rileva un errore durante la chiusura del Need.|
|---|---|
|**7.e2**<br>**Sistema**<br>**Note**|Informa il Pubblico amministratore che il Need non<br>è stato chiuso e rimane nello stato precedente.<br>Lo UC include lo use case "Assegnazione<br>punti volontario" (RF_GS_3): i punti sono<br>calcolati in base alla gravità del Need e<br>assegnati solo ai volontari che hanno<br>effettuato il check-out. Al punto di<br>estensione "Invio messaggio di<br>ringraziamento" lo UC è esteso dallo use<br>case "Messaggio di ringraziamento"<br>(RF_GPA_6). Alla chiusura, le candidature<br>ancora in attesa di valutazione vengono<br>rifiutate automaticamente (RF_GPA_11).<br>Se alcuni volontari non hanno effettuato<br>il check-out, il Pubblico amministratore<br>può registrarlo tramite lo use case<br>"Registrazione check-out da parte del<br>pubblico amministratore"..|
|**Special Requirements**|<br>**N/A**|



###### _3.4.2.2.6 - UC_GPR_2 Login Volontario_ 

|||**Data**|**01/11/2026**|
|---|---|---|---|
|**ID**<br>**UC_GPR_2**|**Login volontario**|**Versione**|**1.1.0**|
|||**Autore**|**GDC**|
|**Descrizione**|Lo UC fornisce al Volont<br>area personale della pia|ario la funzionalità di ac<br>ttaforma, inserendo le p|cedere alla propria<br>roprie credenziali.|
|**Attore**<br>**Principale**|è l’utente registrato<br>ri|**Volontario**<br>che intende accedere a<br>servate ai volontari.|lle funzionalità|
|**Attori Secondari**||**NA**||
|**Entry Condition**|Il Volontario ha comple<br>Il Volontari|tato la registrazione alla<br>o non ha effettuato l’ac|piattaforma AND<br>cesso.|



78 

|**Exit**<br>**Condition**<br>**On success**|Il Sistema a|utentica il Volontario AND lo reindirizza alla propria<br>Dashboard.|
|---|---|---|
|**Exit**<br>**Condition**<br>**On failure**||Il Sistema non autentica il Volontario.|
|**Rilevanza/**<br>**User  priority**||**Elevata**|
|**Frequenza**<br>**stimata**||150/giorno|
|**Extension Point**||**NA**|
|**Generalizatio**<br>**n  of**||**NA**|
|<br>**F**|**LUSSO DI EV**|**ENTI PRINCIPALE/MAIN SCENARIO**|
|**1**|**Volontario**|Accede alla sezione di autenticazione (Login) della<br>piattaforma.|
|**2**|**Sistema**|Mostra il modulo di login con i campi “E-mail” e<br>“Password”.|
|**3**|**Volontario**|Inserisce le proprie credenziali e clicca sul<br>pulsante “Accedi”.|
|**4**|**Sistema**|Verifica la correttezza delle credenziali inserite.|
|**5**|**Sistema**|Avvia la sessione e reindirizza il Volontario alla<br>propria Dashboard|
|**I Scenario/Flus**|**so di eventi A**|..<br>**lternativo:**Campi mancanti o formato e-mail non<br>valido<br>|
|**4.a1**|**Sistema**|Rileva che uno o entrambi i campi obbligatori non<br>sono stati compilati oppure che l'indirizzo e-mail<br>inserito non rispetta un formato valido.|
|**4.a2**|**Sistema**|Evidenzia i campi errati o mancanti e chiede al<br>Volontario di correggere i dati. Il flusso riprende dal|
|**II Sce**|**nario/Flusso**|passo 3<br>**di eventi Alternativo:**Credenziali errate|
|**4.b1**|**Sistema**|Rileva che l’e-mail non corrisponde a un volontario<br>registrato oppure che la password è errata.|



79 



<!-- Start of picture text -->
Mostra il messaggio “Credenziali errate” e svuota il<br>4.b2   Sistema<br>campo password. Il flusso riprende dal passo 3.<br>II Scenario/Flusso di eventi Alternativo:  Annullamento login<br>3.a1   Volontario  Clicca sul pulsante per tornare alla Home.<br>Annulla l’operazione e riporta il Volontario alla<br>3.a2   Sistema<br>Home della piattaforma.<br>I Scenario/Flusso di eventi di ERRORE:  Fallimento della verifica<br>4.e1   Sistema  Rileva un errore durante la verifica delle credenziali.<br>Mostra un messaggio di errore e invita il Volontario<br>4.e2   Sistema<br>a riprovare più tardi.<br>Lo UC realizza il requisito funzionale<br>RF_GPR_2. Il messaggio di errore<br>mostrato in caso di credenziali errate non<br>Note   specifica se sia errata l'e-mail o la<br>password, per non rivelare quali indirizzi<br>sono registrati sulla piattaforma.<br>Le credenziali del Volontario devono<br>Special Requirements   essere protette da accessi non autorizzati<br>(RNF_A_4).<br><!-- End of picture text -->

80 

###### _3.4.2.2.7 - UC_GPA_1 Candidatura Need_ 

||**Data**<br>**24/11/2026**|
|---|---|
|**ID**<br>**UC_GPA_1**|**Candidatura Need**<br>**Versione**<br>**1.2.0**|
||**Autore**<br>**SS**|
|**Descrizione**|Lo UC consente al Volontario di candidarsi a un Need aperto<br>presente sulla piattaforma, inviando la propria richiesta di<br>partecipazione al pubblico amministratore che lo ha pubblicato.|
|**Attore**<br>**Principale**|**Volontario**<br>è l’utente che intende candidarsi per partecipare alle attività di<br>uno specifico Need.|
|**Attori Secondari**|**NA**|
|**Entry Condition**|Il Volontario ha effettuato l’accesso alla piattaforma AND Il<br>Sistema mostra la lista dei Need aperti.|
|**Exit**<br>**Condition**<br>**On success**|Il Sistema registra la candidatura del Volontario per il Need<br>selezionato nello stato “In attesa di valutazione” AND Mostra un<br>messaggio di avvenuto invio.|
|**Exit**<br>**Condition**<br>**On failure**|Il Sistema non registra la candidatura del Volontario.|
|**Rilevanza/**<br>**User  priority**|**Elevata**|
|**Frequenza**<br>**stimata**|30/Giorno|
|**Extension Point**|**N/A**|
|**Generalizatio**<br>|**N/A**|
|**n  of**<br>**F**|<br>**LUSSO DI EVENTI PRINCIPALE/MAIN SCENARIO**<br>|
|**1**|**Volontario**<br>Individua nella lista il Need di proprio interesse e<br>clicca sul pulsante “Vedi Need”.|



81 

|**2**|**Sistema**|Mostra i dettagli del Need (include "Visualizzazione<br>dettagli Need"): emergenza, indirizzo del luogo<br>dell'intervento, descrizione, gravità, competenze<br>richieste, mezzi e attrezzature necessari, numero di<br>volontari richiesti e già assegnati, insieme al<br>pulsante "Candidati".|
|---|---|---|
|**3**|**Volontario**|Consulta i dettagli del Need, verifica di avere le<br>competenze richieste e clicca sul pulsante<br>“Candidati”.|
|**4**|**Sistema**|Verifica che il Need non abbia già raggiunto il<br>numero di volontari richiesto e che il Volontario non<br>sia già candidato.|
|**5**|**Sistema**|Mostra un popup che riepiloga i dati principali del<br>Need e chiede la conferma della candidatura.|
|**6**|**Volontario**|Clicca sul pulsante di conferma del popup.|
|**7**|**Sistema**|Registra la candidatura del Volontario per il Need<br>nello stato “In attesa di valutazione”.|
|**8**<br>**I Scenario/Flu**|**Sistema**<br>**sso di eventi Alt**|Mostra un messaggio che informa il Volontario che<br>la candidatura è stata inviata ed è in attesa di<br>valutazione da parte del pubblico amministratore<br>**ernativo:**Annullamento della candidatura da popup.<br>|
|**6.a1**|**Volontario**|Clicca sul pulsante “Annulla” del popup.|
|**6.a2**|**Sistema**|Chiude il popup e mostra nuovamente i dettagli del<br>|
|<br>**II Scenari**|<br>**o/Flusso di even**|Need.<br>**ti Alternativo:**Volontario già candidato al Need<br>Ril h il Vlti h ià iit|
|**4.a1**|**Sistema**|eva ce  oonaro a g nvao una<br>candidatura per il Need selezionato.|
|**4.a2**|**Sistema**|Informa il Volontario che la candidatura è già stata<br>reistrata e mostra nuovamente i dettali del Need|
|**III Scenar**|**io/Flusso di even**|g     g  .<br>**ti Alternativo:**Need già coperto|
|**4.b1**|**Sistema**|Rileva che il Need ha già raggiunto il numero di<br>volontari richiesto.|



82 

|**4.b2**<br>**IV Scena**|**Sistema**<br>**rio/Flusso di even**|Informa il Volontario che il Need non accetta nuove<br>candidature e mostra nuovamente i dettagli del<br>Need.<br>**ti Alternativo:**Ritorno alla lista dei Need<br>|
|---|---|---|
|**3.a1**|**Volontario**|Clicca sul pulsante “Torna alla lista”.|
|**3.a2**|**Sistema**|Mostra nuovamente la lista dei Need aperti.|
|<br>**I Scena**<br>**7.e1**|<br>**rio/Flusso di eve**<br>**Sistema**|<br>**nti di ERRORE:**Fallimento della registrazione<br>Rileva un errore durante la registrazione della<br>candidatura.|
|**7.e2**|**Sistema**|Mostra un messaggio di errore e informa il<br>Volontario che la candidatura non è stata inviata.|
||**Note**|Lo UC include lo use case “Visualizzazione<br>dettagli Need” (RF_GN_2). La verifica della<br>copertura al passo 4 viene effettuata<br>quando il Volontario clicca “Candidati”,<br>perché il Need potrebbe essersi riempito<br>mentre il Volontario ne consultava i<br>dettagli (RF_GN_9).|
|**Speci**|**al Requirements**|<br>**NA**|



83 

###### 3.4.3 - Modello ad Oggetti 

###### 3.4.3.1 - Tabelle degli Oggetti 

3.4.3.1.1 - OM_GPA Gestione Partecipazione e Assegnazioni 

|**Nome Oggetto**|**Tipologia**|**Descrizione**|
|---|---|---|
|Candidatura|Entity|Entità che conserva la<br>partecipazione di un<br>volontario a un Need:<br>stato (in attesa di<br>valutazione, accettata,<br>rifiutata, annullata), data<br>e ora di check-in e di<br>check-out, punti ottenuti<br>alla chiusura del Need.|
|Need|Entity|Entità che conserva le<br>informazioni di un Need:<br>nome, indirizzo del luogo<br>dell dell'intervento,<br>associato alla sua<br>ZonaCAP, descrizione,<br>gravità, competenze<br>richieste, mezzi e<br>attrezzature necessari,<br>numero di volontari<br>richiesti e assegnati, stato<br>(aperto, coperto, chiuso).|
|Volontario|Entity|Entità che conserva i dati<br>di un volontario: dati<br>anagrafici, recapito<br>telefonico, credenziali di<br>accesso, contatto di<br>emergenza, posizione di<br>riferimento, associata alla<br>sua ZonaCAP, e raggio di<br>disponibilità,<br>competenze e mezzi<br>posseduti, disponibilità a<br>ricevere solleciti e scelta<br>di comparire o meno<br>nella Scoreboard.|
|PubblicoAmministratore|Entity|Entità che conserva i dati<br>di un pubblico|



84 

|||amministratore: dati<br>personali, credenziali di<br>accesso ed ente di<br>appartenenza.|
|---|---|---|
|CandidatiButton|Boundary|Pulsante che consente al<br>volontario di avviare la<br>candidatura al Need<br>visualizzato.|
|ConfermaCandidaturaView|Boundary|Richiesta di conferma<br>che riepiloga i dati del<br>Need prima dell’invio<br>della candidatura.|
|ConfermaCandidaturaNotice|Boundary|Messaggio che informa il<br>volontario che la<br>candidatura è stata<br>inviata ed è in attesa di<br>valutazione da parte del<br>pubblico amministratore.|
|CandidaturaNeedControl|Control|Verifica che il Need non<br>abbia già raggiunto il<br>numero di volontari<br>richiesto e che il<br>volontario non sia già<br>candidato, quindi registra<br>la candidatura nello stato<br>“in attesa di valutazione”.|
|PartecipazioniView|Boundary|Schermata che mostra al<br>volontario le proprie<br>partecipazioni ai Need, in<br>corso e completate.|
|VisualizzazionePartecipazioniControl|Control|Gestisce il recupero delle<br>partecipazioni del<br>volontario ai Need, in<br>corso e completate.|
|EmailAssegnazioneNotice|Boundary|Email inviata al volontario<br>per notificargli<br>l’assegnazione di un<br>incarico, con il<br>collegamento alla pagina<br>dell’incarico.|



85 

|NotificaAssegnazioneControl|Control|Gestisce l’invio della<br>notifica di assegnazione<br>al volontario assegnato a<br>un Need.|
|---|---|---|
|InviaSollecitoButton|Boundary|Pulsante che consente al<br>pubblico amministratore<br>di inviare un sollecito ai<br>volontari idonei per un<br>Need che non ha ancora<br>raggiunto il numero di<br>volontari richiesto.|
|EmailSollecitoNotice|Boundary|Email inviata ai volontari<br>sollecitati, con i dati del<br>Need che non ha ancora<br>raggiunto il numero di<br>volontari richiesto.|
|ConfermaSollecitoNotice|Boundary|Messaggio che conferma<br>al pubblico<br>amministratore<br>l'avvenuto invio del<br>sollecito.|
|SollecitoControl|Control|Gestisce la ricerca e<br>l’invio di un sollecito ai<br>volontari idonei e<br>disponibili per un Need<br>che non ha ancora<br>raggiunto il numero di<br>volontari richiesto.|
|AnnullaPartecipazioneButton|Boundary|Pulsante che consente al<br>volontario di avviare<br>l’annullamento della<br>propria partecipazione a<br>un Need.|
|ConfermaAnnullamentoView|Boundary|Richiesta di conferma<br>dell’annullamento della<br>partecipazione.|
|ConfermaAnnullamentoNotice|Boundary|Messaggio che conferma<br>al volontario l’avvenuto<br>annullamento della<br>partecipazione.|



86 

|AnnullamentoPartecipazioneControl|Control|Annulla la partecipazione<br>del volontario al Need e,<br>se il volontario era<br>assegnato, aggiorna la<br>copertura del Need.|
|---|---|---|
|EmailRingraziamentoNotice|Boundary|Messaggio di<br>ringraziamento inviato ai<br>volontari che hanno<br>partecipato a un Need,<br>alla sua chiusura, con<br>l’indicazione dei punti<br>ottenuti.|
|RingraziamentoControl|Control|Gestisce l’invio del<br>messaggio di<br>ringraziamento ai<br>volontari che hanno<br>partecipato a un Need,<br>alla chiusura dello stesso.|
|AssegnaVolontariButton|Boundary|Pulsante che assegna al<br>Need i volontari<br>candidati.|
|ConfermaAssegnazioneView|Boundary|Riepilogo dei volontari<br>selezionati con la<br>richiesta di conferma<br>dell'assegnazione.|
|ConfermaAssegnazioneNotice|Boundary|Messaggio che conferma<br>al pubblico<br>amministratore<br>l’avvenuta assegnazione<br>dei volontari al Need.|
|AssegnazioneVolontariControl|Control|Verifica che il numero di<br>volontari selezionati non<br>superi i posti ancora<br>disponibili nel Need,<br>imposta le candidature<br>selezionate nello stato<br>"accettata" assegnando<br>l'incarico, aggiorna la<br>copertura del Need e<br>avvia l'invio della notifica<br>di assegnazione.|



87 

|RifiutaCandidaturaButton|Boundary|Pulsante che consente al<br>pubblico amministratore<br>di rifiutare la candidatura<br>selezionata.|
|---|---|---|
|EmailRifiutoCandidaturaNotice|Boundary|Email che comunica al<br>volontario il rifiuto della<br>propria candidatura.|
|RifiutoCandidaturaControl|Control|Imposta la candidatura<br>nello stato "rifiutata" e<br>avvia la notifica dell'esito<br>al volontario. È usato<br>anche alla chiusura del<br>Need per rifiutare<br>automaticamente le<br>candidature ancora in<br>attesa di valutazione.|
|RecapitiVolontariView|Boundary|Schermata che mostra al<br>pubblico amministratore<br>il recapito telefonico e il<br>contatto di emergenza<br>dei volontari assegnati a<br>un Need del proprio ente.|
|VisualizzazioneRecapitiControl|Control|Recupera i recapiti dei<br>volontari la cui<br>candidatura è stata<br>accettata per il Need<br>selezionato.|
|CheckInButton|Boundary|Pulsante che consente al<br>volontario di registrare la<br>propria presenza sul<br>luogo del Need.|
|CheckInControl|Control|Verifica che la<br>candidatura del<br>volontario per il Need sia<br>stata accettata, quindi<br>registra la data e l'ora di<br>arrivo sul luogo del Need.|
|CheckOutButton|Boundary|Pulsante che consente al<br>volontario di registrare il<br>termine della propria<br>attività presso il Need.|



88 

|CheckOutControl|Control|Verifica che il volontario<br>abbia effettuato il<br>check-in, quindi registra<br>la data e l'ora di termine<br>dell'attività presso il<br>Need.|
|---|---|---|
|RegistraCheckOutButton|Boundary|Pulsante che consente al<br>pubblico amministratore<br>di registrare il check-out<br>di un volontario che non<br>lo ha effettuato.|
|RegistrazioneCheckOutControl|Control|Verifica che il volontario<br>abbia effettuato il<br>check-in ma non il<br>check-out, quindi registra<br>la data e l'ora di termine<br>dell'attività.|
|ListaCandidatureView|Boundary|Schermata che mostra al<br>pubblico amministratore<br>le candidature ricevute<br>per un Need_da lui_<br>_gestito_, con le<br>competenze e i mezzi dei<br>volontari candidati.|
|VisualizzazioneCandidatureControl|Control|Gestisce il recupero delle<br>candidature ricevute per<br>un Need gestito dal<br>pubblico amministratore,<br>ordinandole per<br>vicinanza al luogo<br>dell'intervento e per<br>corrispondenza con le<br>competenze richieste.|



89 

_3.4.3.1.2 - OM_GS Gestione Scoreboard_ 

|**Nome Oggetto**|**Tipologia**|**Descrizione**|
|---|---|---|
|Volontario|Entity|Entità che conserva i dati<br>di un volontario: dati<br>anagrafici, recapito<br>telefonico, credenziali di<br>accesso, contatto di<br>emergenza, posizione di<br>riferimento, associata alla<br>sua ZonaCAP, e raggio di<br>disponibilità,<br>competenze e mezzi<br>posseduti, disponibilità a<br>ricevere solleciti e scelta<br>di comparire o meno<br>nella Scoreboard.|
|Candidatura|Entity|Entità che conserva la<br>partecipazione di un<br>volontario a un Need:<br>stato (in attesa di<br>valutazione, accettata,<br>rifiutata, annullata), data<br>e ora di check-in e di<br>check-out, punti ottenuti<br>alla chiusura del Need.|
|Need|Entity|Entità che conserva le<br>informazioni di un Need:<br>nome, indirizzo del luogo<br>dell dell'intervento,<br>associato alla sua<br>ZonaCAP, descrizione,<br>gravità, competenze<br>richieste, mezzi e<br>attrezzature necessari,<br>numero di volontari<br>richiesti e assegnati,<br>stato (aperto, coperto,<br>chiuso).|
|Emergenza|Entity|Entità che conserva le<br>informazioni di<br>un'emergenza creata e|



90 

|||gestita da un pubblico<br>amministratore: nome,<br>categoria, area<br>geografica interessata,<br>data di inizio e di<br>chiusura, stato (attiva,<br>chiusa). A un'emergenza<br>possono essere associati<br>zero o più Need.|
|---|---|---|
|Categoria|Entity|Entità che conserva le<br>informazioni relative a<br>una categoria di<br>emergenza (ad esempio<br>alluvione, frana,<br>terremoto).|
|MostraScoreboardButton|Boundary|Pulsante che consente al<br>Volontario di accedere<br>alla Scoreboard.|
|ScoreboardView|Boundary|Schermata che mostra la<br>classifica dei volontari,<br>ordinata per punti in<br>ordine decrescente.|
|MostraScoreboardControl|Control|Calcola i punti totali dei<br>volontari che hanno<br>scelto di comparire nella<br>Scoreboard, sommando i<br>punti delle loro<br>candidature, e li ordina in<br>modo decrescente.|
|FiltroScoreboardForm|Boundary|Modulo in cui il<br>volontario seleziona la<br>categoria<br>dell’emergenza con cui<br>filtrare la Scoreboard.|
|FiltraggioScoreboardControl|Control|Verifica che sia stata<br>selezionata una<br>categoria, quindi calcola i<br>punti ottenuti in Need di<br>emergenze della<br>categoria selezionata dai<br>volontari che hanno|



91 

|||scelto di comparire nella<br>Scoreboard e li ordina in<br>modo decrescente. Se<br>nessuno di questi<br>volontari ha accumulato<br>punti nella categoria,<br>restituisce una classifica<br>vuota.|
|---|---|---|
|AssegnazionePuntiControl|Control|Alla chiusura di un Need,<br>calcola i punti in base<br>alla gravità del Need (10<br>per gravità bassa, 20 per<br>media, 30 per alta) e li<br>assegna alle candidature<br>dei volontari che hanno<br>effettuato il check-out.|
|VisibilitaScoreboardForm|Boundary|Opzione con cui il<br>volontario sceglie se<br>comparire o meno nella<br>Scoreboard.|
|VisibilitaScoreboardControl|Control|Registra la scelta del<br>volontario di comparire o<br>meno nella Scoreboard.|



###### _3.4.3.1.3 - OM_GN Gestione Need_ 

|**Nome Oggetto**|**Tipologia**|**Descrizione**|
|---|---|---|
|Need|Entity|Entità che conserva le<br>informazioni di un Need:<br>nome, indirizzo del luogo<br>dell dell'intervento,<br>associato alla sua<br>ZonaCAP, descrizione,<br>gravità, competenze<br>richieste, mezzi e<br>attrezzature necessari,<br>numero di volontari<br>richiesti e assegnati,<br>stato (aperto, coperto,<br>chiuso).|
|Emergenza|Entity|Entità che conserva le<br>informazioni di|



92 

|||un'emergenza creata e<br>gestita da un pubblico<br>amministratore: nome,<br>categoria, area<br>geografica interessata,<br>data di inizio e di<br>chiusura, stato (attiva,<br>chiusa). A un'emergenza<br>possono essere associati<br>zero o più Need.|
|---|---|---|
|Categoria|Entity|Entità che conserva le<br>informazioni relative a<br>una categoria di<br>emergenza (ad esempio<br>alluvione, frana,<br>terremoto).|
|PubblicoAmministratore|Entity|Entità che conserva i dati<br>di un pubblico<br>amministratore: dati<br>personali, credenziali di<br>accesso ed ente di<br>appartenenza.|
|Volontario|Entity|Entità che conserva i dati<br>di un volontario: dati<br>anagrafici, recapito<br>telefonico, credenziali di<br>accesso, contatto di<br>emergenza, posizione di<br>riferimento, associata alla<br>sua ZonaCAP, e raggio di<br>disponibilità,<br>competenze e mezzi<br>posseduti, disponibilità a<br>ricevere solleciti e scelta<br>di comparire o meno<br>nella Scoreboard.|
|ZonaCAP|Entity|Entità che conserva le<br>coordinate geografiche<br>di ciascun CAP italiano<br>(CAP, località, latitudine,<br>longitudine). I dati sono<br>caricati dal file di|



93 

|||GeoNames e non sono<br>modificabili dagli utenti.|
|---|---|---|
|ListaNeedView|Boundary|Schermata che mostra al<br>volontario la lista dei<br>Need aperti, indicando<br>per ciascuno il nome, la<br>categoria<br>_dell’emergenza_, la<br>distanza e lo stato di<br>copertura.|
|VisualizzazioneListaNeedControl|Control|Gestisce il recupero dei<br>Need aperti e il calcolo<br>della loro distanza dalla<br>posizione di riferimento<br>indicata nel profilo del<br>volontario.|
|FiltroNeedForm|Boundary|Modulo in cui il<br>volontario seleziona la<br>categoria<br>dell’emergenza e/o<br>inserisce la distanza<br>massima.|
|FiltraggioNeedControl|Control|Verifica i parametri di<br>filtraggio e recupera i<br>Need aperti che<br>soddisfano tutti i criteri<br>inseriti: categoria<br>dell'emergenza, se<br>indicata, e distanza<br>massima dalla posizione<br>di riferimento indicata<br>nel profilo del volontario,<br>se indicata.|
|MappaNeedView|Boundary|Schermata che mostra al<br>volontario la posizione<br>dei Need aperti su una<br>mappa.|
|VisualizzazioneMappaNeedControl|Control|Recupera i Need aperti<br>con la posizione del<br>rispettivo luogo<br>dell'intervento per<br>mostrarli sulla mappa.|



94 

|PubblicazioneNeedForm|Boundary|Modulo in cui il pubblico<br>amministratore inserisce<br>i dati del nuovo Need e<br>sceglie l'emergenza a cui<br>associarlo.|
|---|---|---|
|RiepilogoPubblicazioneNeedView|Boundary|Schermata che mostra il<br>riepilogo dei dati inseriti<br>prima della<br>pubblicazione del Need,<br>con i pulsanti "Pubblica<br>Need" e "Indietro".|
|NuovoNeedButton|Boundary|Pulsante che consente al<br>pubblico amministratore<br>di avviare la<br>pubblicazione di un<br>nuovo Need.|
|ConfermaPubblicazioneNeedNotice|Boundary|Messaggio che conferma<br>al pubblico<br>amministratore<br>l'avvenuta pubblicazione<br>del Need.|
|PubblicazioneNeedControl|Control|Verifica i dati inseriti,<br>compreso che il CAP<br>dell'indirizzo sia presente<br>in ZonaCAP, crea il Need<br>nello stato "aperto", lo<br>associa alla sua ZonaCAP<br>e all'emergenza<br>selezionata, rendendolo<br>visibile ai volontari.|
|RimozioneNeedButton|Boundary|Pulsante che consente al<br>pubblico amministratore<br>di avviare la rimozione di<br>un Need.|
|ConfermaRimozioneNeedView|Boundary|Richiesta di conferma<br>della rimozione del Need<br>selezionato.|
|ConfermaRimozioneNeedNotice|Boundary|Messaggio che conferma<br>al pubblico<br>amministratore|



95 

|||l'avvenuta rimozione del<br>Need.|
|---|---|---|
|RimozioneNeedControl|Control|Gestisce la rimozione di<br>un Need pubblicato da<br>un pubblico<br>amministratore.|
|ModificaNeedButton|Boundary|Pulsante che consente al<br>pubblico amministratore<br>di avviare la modifica di<br>un Need.|
|ModificaNeedForm|Boundary|Modulo precompilato<br>con i dati del Need da<br>modificare. L’emergenza<br>associata è mostrata ma<br>non è modificabile.|
|RiepilogoModificaNeedView|Boundary|Schermata che mostra il<br>riepilogo delle<br>informazioni aggiornate<br>prima della conferma.|
|ConfermaModificaNeedNotice|Boundary|Messaggio che conferma<br>al pubblico<br>amministratore<br>l’avvenuta modifica del<br>Need.|
|ModificaNeedControl|Control|Verifica i dati modificati,<br>compreso che il numero<br>di volontari richiesti non<br>sia inferiore a quello dei<br>volontari già assegnati e<br>che il CAP dell'indirizzo<br>sia presente in ZonaCAP.<br>Salva le modifiche,<br>associando il Need alla<br>ZonaCAP del nuovo<br>indirizzo se l'indirizzo è<br>cambiato, e aggiorna la<br>copertura e, se<br>necessario, lo stato del<br>Need ("aperto" o<br>"coperto").|



96 

|ChiudiNeedButton|Boundary|Pulsante che consente al<br>pubblico amministratore<br>di avviare la chiusura di<br>un Need da lui<br>pubblicato.|
|---|---|---|
|ConfermaChiusuraNeedView|Boundary|Richiesta di conferma<br>della chiusura del Need<br>selezionato.|
|VolontariSenzaCheckOutNotice|Boundary|Messaggio che informa il<br>pubblico amministratore<br>che il Need non può<br>ancora essere chiuso,<br>con l'elenco dei volontari<br>che non hanno<br>effettuato il check-out.|
|ConfermaChiusuraNeedNotice|Boundary|Messaggio che conferma<br>al pubblico<br>amministratore<br>l’avvenuta chiusura del<br>Need.|
|ChiusuraNeedControl|Control|Verifica che tutti i<br>volontari che hanno fatto<br>il check-in al Need<br>abbiano effettuato il<br>check-out, chiude il<br>Need, avvia<br>l'assegnazione dei punti<br>ai volontari che vi hanno<br>effettuato il check-out<br>(AssegnazionePuntiCont<br>rol) e il rifiuto automatico<br>delle candidature ancora<br>in attesa di valutazione<br>(RifiutoCandidaturaContr<br>ol). Se previsto, avvia<br>l'invio del messaggio di<br>ringraziamento<br>(RingraziamentoControl).|



97 

|DettagliNeedView|Boundary|Schermata che mostra al<br>volontario i dettagli di un<br>Need selezionato.|
|---|---|---|
|DettagliNeedControl|Control|Gestisce il recupero delle<br>informazioni dettagliate<br>di un Need e della<br>relativa emergenza.|
|IndicazioniStradaliButton|Boundary|Pulsante che consente al<br>volontario di aprire<br>l’indirizzo del Need in un<br>servizio di mappe<br>esterno.|
|IndicazioniStradaliControl|Control|Costruisce, a partire<br>dall’indirizzo del Need, il<br>collegamento al servizio<br>di mappe esterno.|
|ListaNeedEnteView|Boundary|Schermata che mostra al<br>pubblico amministratore<br>la lista dei Need da lui<br>pubblicati,_con i_|



98 

|||_comandi per modificarli,_<br>_chiuderli o rimuoverli._|
|---|---|---|
|VisualizzazioneNeedEnteControl|Control|Gestisce il recupero dei<br>Need pubblicati dal<br>pubblico amministratore.|



3.4.3.1.4 - OM_GEM Gestione Emergenze e Monitoraggio 

|**Nome Oggetto**|**Tipologia**|**Descrizione**|
|---|---|---|
|Emergenza|Entity|Entità che conserva le<br>informazioni di<br>un'emergenza creata e<br>gestita da un pubblico<br>amministratore: nome,<br>categoria, area<br>geografica interessata,<br>data di inizio e di<br>chiusura, stato (attiva,<br>chiusa). A un'emergenza<br>possono essere associati<br>zero o più Need.|
|Categoria|Entity|Entità che conserva le<br>informazioni relative a<br>una categoria di<br>emergenza (ad esempio<br>alluvione, frana,<br>terremoto).|
|Need|Entity|Entità che conserva le<br>informazioni di un Need:<br>nome, indirizzo del luogo<br>dell dell'intervento,<br>associato alla sua<br>ZonaCAP, descrizione,<br>gravità, competenze<br>richieste, mezzi e<br>attrezzature necessari,<br>numero di volontari|



99 

|||richiesti e assegnati,<br>stato (aperto, coperto,<br>chiuso).|
|---|---|---|
|Candidatura|Entity|Entità che conserva la<br>partecipazione di un<br>volontario a un Need:<br>stato (in attesa di<br>valutazione, accettata,<br>rifiutata, annullata), data<br>e ora di check-in e di<br>check-out, punti ottenuti<br>alla chiusura del Need.|
|Volontario|Entity|Entità che conserva i dati<br>di un volontario: dati<br>anagrafici, recapito<br>telefonico, credenziali di<br>accesso, contatto di<br>emergenza, posizione di<br>riferimento, associata alla<br>sua ZonaCAP, e raggio di<br>disponibilità,<br>competenze e mezzi<br>posseduti, disponibilità a<br>ricevere solleciti e scelta<br>di comparire o meno<br>nella Scoreboard.|
|PubblicoAmministratore|Entity|Entità che conserva i dati<br>di un pubblico<br>amministratore: dati<br>personali, credenziali di<br>accesso ed ente di<br>appartenenza.|
|NuovaEmergenzaButton|Boundary|Pulsante che consente al<br>pubblico amministratore<br>di avviare la creazione di<br>una nuova emergenza.|
|CreazioneEmergenzaForm|Boundary|Modulo in cui il pubblico<br>amministratore inserisce<br>i dati della nuova<br>emergenza e ne<br>seleziona la categoria.|



100 

|ConfermaCreazioneEmergenzaNotice|Boundary|Messaggio che conferma<br>al pubblico<br>amministratore<br>l'avvenuta creazione<br>dell'emergenza.|
|---|---|---|
|CreazioneEmergenzaControl|Control|Verifica i dati inseriti e<br>crea l’emergenza nello<br>stato “attiva”,<br>associandola al pubblico<br>amministratore.|
|ModificaEmergenzaButton|Boundary|Pulsante che consente al<br>pubblico amministratore<br>di avviare la modifica di<br>un’emergenza attiva da<br>lui gestita.|
|ModificaEmergenzaForm|Boundary|Modulo precompilato<br>con i dati dell’emergenza<br>da modificare. La<br>categoria è mostrata ma<br>non è modificabile.|
|ConfermaModificaEmergenzaNotice|Boundary|Messaggio che conferma<br>al pubblico<br>amministratore<br>l’avvenuta modifica<br>dell’emergenza.|
|ModificaEmergenzaControl|Control|Verifica che l'emergenza<br>sia attiva e che i dati<br>modificati siano validi,<br>quindi salva le modifiche<br>all'emergenza.|
|ListaEmergenzeEnteView|Boundary|Schermata che mostra al<br>pubblico amministratore<br>le emergenze da lui<br>gestite e i Need associati<br>a ciascuna, con i<br>comandi per modificarle,<br>monitorarle, valutarle e<br>chiuderle.|
|VisualizzazioneEmergenzeEnteContr<br>ol|Control|Gestisce il recupero delle<br>emergenze gestite dal<br>pubblico amministratore|



101 

|||e dei Need ad esse<br>associati.|
|---|---|---|
|MonitoraggioEmergenzaView|Boundary|Schermata che mostra al<br>pubblico amministratore,<br>per ciascun Need<br>dell’emergenza, il<br>numero di volontari<br>richiesti, assegnati e<br>presenti sul luogo<br>dell’intervento.|
|MonitoraggioRisorseControl|Control|Recupera e aggiorna in<br>tempo reale lo stato delle<br>risorse impegnate sui<br>Need dell’emergenza.<br>Considera presenti sul<br>luogo i volontari che<br>hanno effettuato il<br>check-in ma non ancora<br>il check-out.|
|RiepilogoEmergenzaView|Boundary|Schermata che mostra al<br>pubblico amministratore<br>il riepilogo finale<br>dell’emergenza.|
|ValutazioneEmergenzaControl|Control|Calcola il riepilogo finale<br>dell’emergenza: Need<br>completati, volontari<br>impiegati e copertura<br>raggiunta da ciascun<br>Need.|
|ChiudiEmergenzaButton|Boundary|Pulsante che consente al<br>pubblico amministratore<br>di avviare la chiusura di<br>un’emergenza da lui<br>gestita.|
|ConfermaChiusuraEmergenzaView|Boundary|Richiesta di conferma<br>della chiusura<br>dell’emergenza<br>selezionata.|
|EmergenzaNonChiudibileNotice|Boundary|Messaggio che informa il<br>pubblico amministratore<br>che l'emergenza non|



102 

|||può essere chiusa finché<br>non sono stati chiusi tutti<br>i Need ad essa associati.|
|---|---|---|
|ConfermaChiusuraEmergenzaNotice|Boundary|Messaggio che conferma<br>al pubblico<br>amministratore<br>l’avvenuta chiusura<br>dell’emergenza.|
|ChiusuraEmergenzaControl|Control|Verifica che tutti i Need<br>associati all’emergenza<br>siano chiusi, quindi<br>chiude l’emergenza<br>registrandone la data di<br>chiusura.|
|ListaEmergenzeAttiveView|Boundary|Schermata che mostra al<br>volontario la lista delle<br>emergenze attive e, per<br>ciascuna, i Need aperti<br>associati.|
|VisualizzazioneEmergenzeAttiveContr<br>ol|Control|Gestisce il recupero delle<br>emergenze nello stato<br>"attiva" e dei Need aperti<br>associati a ciascuna.|



###### _3.4.3.1.5 - OM_GSI Gestione Supporto Informativo_ 

|**Nome Oggetto**|**Tipologia**|**Descrizione**|
|---|---|---|
|Avviso|Entity|Entità che conserva le<br>informazioni di un avviso<br>pubblicato da un<br>pubblico amministratore:<br>titolo, testo, data di<br>pubblicazione ed<br>emergenza a cui si<br>riferisce.|
|Emergenza|Entity|Entità che conserva le<br>informazioni di<br>un'emergenza creata e<br>gestita da un pubblico<br>amministratore: nome,<br>categoria, area<br>geografica interessata,|



103 

|||data di inizio e di<br>chiusura, stato (attiva,<br>chiusa). A un'emergenza<br>possono essere associati<br>zero o più Need.|
|---|---|---|
|Categoria|Entity|Entità che conserva le<br>informazioni relative a<br>una categoria di<br>emergenza (ad esempio<br>alluvione, frana,<br>terremoto).|
|Need|Entity|Entità che conserva le<br>informazioni di un Need:<br>nome, indirizzo del luogo<br>dell dell'intervento,<br>associato alla sua<br>ZonaCAP, descrizione,<br>gravità, competenze<br>richieste, mezzi e<br>attrezzature necessari,<br>numero di volontari<br>richiesti e assegnati,<br>stato (aperto, coperto,<br>chiuso).|
|Volontario|Entity|Entità che conserva i dati<br>di un volontario: dati<br>anagrafici, recapito<br>telefonico, credenziali di<br>accesso, contatto di<br>emergenza, posizione di<br>riferimento, associata alla<br>sua ZonaCAP, e raggio di<br>disponibilità,<br>competenze e mezzi<br>posseduti, disponibilità a<br>ricevere solleciti e scelta<br>di comparire o meno<br>nella Scoreboard.|
|Candidatura|Entity|Entità che conserva la<br>partecipazione di un<br>volontario a un Need:<br>stato (in attesa di<br>valutazione, accettata,|



104 

|||rifiutata, annullata), data<br>e ora di check-in e di<br>check-out, punti ottenuti<br>alla chiusura del Need.|
|---|---|---|
|PubblicoAmministratore|Entity|Entità che conserva i dati<br>di un pubblico<br>amministratore: dati<br>personali, credenziali di<br>accesso ed ente di<br>appartenenza.|
|ChatbotForm|Boundary|Modulo in cui il<br>volontario pone una<br>domanda al Chatbot AI<br>advisor, eventualmente<br>riferita a un Need, e ne<br>riceve la risposta.<br>Informa il volontario che<br>sta interagendo con un<br>sistema di intelligenza<br>artificiale e che le<br>indicazioni fornite non<br>sostituiscono quelle delle<br>autorità competenti.|
|ModelloLinguisticoGateway|Boundary|Interfaccia verso il<br>modello linguistico<br>eseguito in locale<br>sull'infrastruttura della<br>piattaforma, su cui si<br>basa il Chatbot AI<br>advisor. Costruisce la<br>richiesta da inviare al<br>modello e ne restituisce<br>la risposta.|
|ChatbotAiControl|Control|Recupera i dati del Need<br>e della categoria<br>dell’emergenza a cui si<br>riferisce la domanda,<br>richiede la risposta al<br>modello linguistico<br>tramite il gateway e la<br>verifica prima di<br>mostrarla. Se la risposta<br>non è valida o non arriva|



105 

|||in tempo, mostra al<br>volontario un messaggio<br>di riserva.|
|---|---|---|
|NuovoAvvisoButton|Boundary|Pulsante che consente al<br>pubblico amministratore<br>di avviare la<br>pubblicazione di un<br>nuovo avviso.|
|PubblicazioneAvvisoForm|Boundary|Modulo in cui il pubblico<br>amministratore inserisce<br>il titolo e il testo<br>dell’avviso e seleziona<br>l’emergenza attiva da lui<br>gestita a cui si riferisce.|
|ConfermaPubblicazioneAvvisoNotice|Boundary|Messaggio che conferma<br>al pubblico<br>amministratore<br>l’avvenuta pubblicazione<br>dell’avviso.|
|PubblicazioneAvvisoControl|Control|Verifica i dati inseriti e<br>crea l’avviso,<br>associandolo<br>all’emergenza<br>selezionata.|
|EmailNuovoAvvisoNotice|Boundary|Email che informa il<br>volontario della<br>pubblicazione di un<br>nuovo avviso relativo<br>all'emergenza dei Need a<br>cui è assegnato.|
|NotificaNuovoAvvisoControl|Control|Alla pubblicazione di un<br>avviso, recupera i<br>volontari la cui<br>candidatura è stata<br>accettata per i Need<br>dell'emergenza a cui<br>l'avviso si riferisce e invia<br>loro la notifica.|
|ListaAvvisiView|Boundary|Schermata che mostra al<br>volontario gli avvisi<br>pubblicati dai pubblici|



106 

|||amministratori, dal più<br>recente al meno recente.|
|---|---|---|
|VisualizzazioneAvvisiControl|Control|Gestisce il recupero degli<br>avvisi relativi alle<br>emergenze attive. Gli<br>avvisi delle emergenze<br>chiuse non vengono<br>mostrati.|
|AvvisiPubblicatiView|Boundary|Schermata che mostra al<br>pubblico amministratore<br>gli avvisi da lui<br>pubblicati, con i comandi<br>per modificarli o<br>rimuoverli.|
|ModificaAvvisoButton|Boundary|Pulsante che consente al<br>pubblico amministratore<br>di avviare la modifica di<br>un avviso da lui<br>pubblicato.|
|ModificaAvvisoForm|Boundary|Modulo precompilato<br>con il titolo e il testo<br>dell'avviso da modificare.|
|ConfermaModificaAvvisoNotice|Boundary|Messaggio che conferma<br>al pubblico<br>amministratore<br>l'avvenuta modifica<br>dell'avviso.|
|ModificaAvvisoControl|Control|Verifica i dati modificati e<br>salva le modifiche<br>all'avviso.|
|RimozioneAvvisoButton|Boundary|Pulsante che consente al<br>pubblico amministratore<br>di avviare la rimozione di<br>un avviso da lui<br>pubblicato.|
|ConfermaRimozioneAvvisoView|Boundary|Richiesta di conferma<br>della rimozione<br>dell'avviso selezionato.|
|ConfermaRimozioneAvvisoNotice|Boundary|Messaggio che conferma<br>al pubblico|



107 

|||amministratore<br>l'avvenuta rimozione<br>dell'avviso.|
|---|---|---|
|RimozioneAvvisoControl|Control|Gestisce la rimozione di<br>un avviso pubblicato dal|
|||pubblico amministratore.|



_3.4.3.1.6 - OM_GPR Gestione Profili_ 

|**Nome Oggetto**|**Tipologia**|**Descrizione**|
|---|---|---|
|Volontario|Entity|Entità che conserva i dati<br>di un volontario: dati<br>anagrafici, recapito<br>telefonico, credenziali di<br>accesso, contatto di<br>emergenza, posizione di<br>riferimento, associata alla<br>sua ZonaCAP, e raggio di<br>disponibilità,<br>competenze e mezzi<br>posseduti, disponibilità a<br>ricevere solleciti e scelta<br>di comparire o meno<br>nella Scoreboard.|
|ZonaCAP|Entity|Entità che conserva le<br>coordinate geografiche<br>di ciascun CAP italiano<br>(CAP, località, latitudine,<br>longitudine). I dati sono<br>caricati dal file di<br>GeoNames e non sono<br>modificabili dagli utenti.|
|PubblicoAmministratore|Entity|Entità che conserva i dati<br>di un pubblico<br>amministratore: dati<br>personali, credenziali di<br>accesso ed ente di<br>appartenenza.|
|EnteSottoscrittore|Entity|Entità che conserva le<br>informazioni di un ente|



108 

|||sottoscrittore: nome,<br>tipologia (Comune,<br>Protezione Civile o ente<br>del terzo settore) e<br>codice della licenza<br>sottoscritta. A ciascun<br>ente è associato al più un<br>pubblico amministratore.<br>I dati sono inseriti<br>dall'azienda fornitrice al<br>momento della<br>sottoscrizione della<br>licenza, al di fuori delle<br>funzionalità della<br>piattaforma (sezione 1.2).|
|---|---|---|
|RegistrazioneVolontarioForm|Boundary|Modulo in cui il<br>volontario inserisce i<br>propri dati, le<br>competenze e i mezzi<br>posseduti per registrarsi.|
|ConfermaRegistrazioneVolontarioNoti<br>ce|Boundary|Messaggio che conferma<br>al volontario l’avvenuta<br>registrazione.|
|RegistrazioneVolontarioControl|Control|Verifica i dati inseriti, che<br>l’email non sia già<br>registrata e che il CAP<br>della posizione di<br>riferimento sia presente<br>in ZonaCAP, quindi crea<br>il profilo del volontario<br>associandolo alla sua<br>ZonaCAP.|
|LoginVolontarioForm|Boundary|Modulo in cui il<br>volontario inserisce le<br>proprie credenziali per<br>accedere alla<br>piattaforma.|
|LoginVolontarioControl|Control|Verifica le credenziali<br>inserite e, se corrette,<br>avvia la sessione del<br>volontario.|



109 

|CredenzialiErrateNotice|Boundary|Messaggio che informa<br>l'utente che le<br>credenziali inserite non<br>sono corrette, senza<br>specificare se sia errata<br>l'e-mail o la password.|
|---|---|---|
|LogoutButton|Boundary|Pulsante che consente<br>all’utente di uscire dalla<br>piattaforma.|
|LogoutControl|Control|Termina la sessione<br>dell’utente.|
|ModificaProfiloVolontarioButton|Boundary|Pulsante che consente al<br>volontario di avviare la<br>modifica del proprio<br>profilo.|
|ModificaProfiloVolontarioForm|Boundary|Modulo precompilato<br>con i dati del profilo del<br>volontario, che richiede<br>l’inserimento della<br>password per<br>confermare le modifiche.|
|ConfermaModificaProfiloNotice|Boundary|Messaggio che conferma<br>al volontario l’avvenuto<br>salvataggio delle<br>modifiche.|
|ModificaProfiloVolontarioControl|Control|Verifica la password e i<br>dati modificati,<br>compreso che il CAP<br>della posizione di<br>riferimento sia presente<br>in ZonaCAP, quindi salva<br>le modifiche al profilo del<br>volontario, aggiornando<br>la sua ZonaCAP se la<br>posizione di riferimento<br>è cambiata.|
|CancellazioneAccountVolontarioButt<br>on|Boundary|Pulsante che consente al<br>volontario di avviare la<br>cancellazione del proprio<br>account.|



110 

|ConfermaCancellazioneVolontarioVie<br>w|Boundary|Richiesta di conferma<br>della cancellazione<br>dell’account del<br>volontario.|
|---|---|---|
|CancellazioneAccountVolontarioCont<br>rol|Control|Annulla le candidature in<br>attesa e le partecipazioni<br>in corso del volontario,<br>aggiornando la<br>copertura dei Need<br>interessati, quindi<br>cancella l'account del<br>volontario.|
|AreaPersonaleVolontarioView|Boundary|Schermata che mostra al<br>volontario il riepilogo del<br>proprio profilo.|
|VisualizzazioneAreaPersonaleVolontar<br>ioControl|Control|Gestisce il recupero dei<br>dati del profilo del<br>volontario.|
|DisponibilitaForm|Boundary|Opzione con cui il<br>volontario indica se è<br>attualmente disponibile<br>a ricevere solleciti.|
|GestioneDisponibilitaControl|Control|Registra la disponibilità<br>del volontario a ricevere<br>solleciti.|
|RegistrazionePubblicoAmministrator<br>eForm|Boundary|Modulo in cui il pubblico<br>amministratore inserisce<br>i propri dati e il codice<br>della licenza sottoscritta<br>dal proprio ente.|
|ConfermaRegistrazionePubblicoAm<br>ministratoreNotice|Boundary|Messaggio che conferma<br>al pubblico<br>amministratore<br>l’avvenuta registrazione.|



111 

|RegistrazionePubblicoAmministrator<br>eControl|Control|Verifica i dati inseriti e<br>che il codice licenza<br>corrisponda a un ente<br>sottoscrittore non ancora<br>associato a un altro<br>pubblico amministratore,<br>quindi crea il profilo del<br>pubblico amministratore<br>associandolo a<br>quell’ente.|
|---|---|---|
|LoginPubblicoAmministratoreForm|Boundary|Modulo in cui il pubblico<br>amministratore inserisce<br>le proprie credenziali per<br>accedere alla<br>piattaforma.|
|LoginPubblicoAmministratoreControl|Control|Verifica le credenziali<br>inserite e, se corrette,<br>avvia la sessione del<br>pubblico amministratore.|
|ModificaDatiPubblicoAmministratore<br>Button|Boundary|Pulsante che consente al<br>pubblico amministratore<br>di avviare la modifica dei<br>propri dati personali.|
|ModificaDatiPubblicoAmministratore<br>Form|Boundary|Modulo precompilato<br>con i dati personali del<br>pubblico amministratore.|
|ConfermaModificaDatiNotice|Boundary|Messaggio che conferma<br>al pubblico<br>amministratore<br>l’avvenuto salvataggio<br>delle modifiche.|
|ModificaDatiPubblicoAmministratore<br>Control|Control|Verifica i dati modificati e<br>li salva.|
|CancellazioneAccountPubblicoAmmi<br>nistratoreButton|Boundary|Pulsante che consente al<br>pubblico amministratore<br>di avviare la<br>cancellazione del proprio<br>account.|
|ConfermaCancellazionePubblicoAm<br>ministratoreView|Boundary|Richiesta di conferma<br>della cancellazione|



112 



<!-- Start of picture text -->
dell’account del pubblico<br>amministratore.<br>CancellazioneAccountPubblicoAmmi Control  Gestisce la cancellazione<br>nistratoreControl  dell’account del pubblico<br>amministratore. Le<br>emergenze e i Need<br>pubblicati restano<br>registrati al sistema.<br>AreaPersonalePubblicoAmministrator Boundary  Schermata che mostra al<br>eView  pubblico amministratore<br>i propri dati personali e<br>l’ente di appartenenza.<br>VisualizzazioneAreaPersonalePubblic Control  Gestisce il recupero dei<br>oAmministratoreControl  dati del pubblico<br>amministratore e del<br>relativo ente.<br><!-- End of picture text -->

###### _3.4.3.2 - Class Diagram_ 



<!-- Start of picture text -->
Utente<br>nome<br>cognome<br>email Candidatura<br>password dataOraCheckInstato<br>dataeccckout<br>puntiOttenuti<br>0.. 0..<br>Si riferisce a -><br>tipologiacodiceLicenzanomeEnte Sottoscrittore <- Appartiene a 0..1 PubblicoAmministratore mezziPosseduticontattoEmergenzaVolontario 0..*Si trova in -> localitacap ZonaCAP <- Si trova in descrizionenome Need<br>recapitoTelefonico longitudinelatitudine indirizzolntervento<br>raggioDisponibilita mezziRichiesti<br>Avviso posizioneRiferimento gravita<br>titolo competenzePossedute competenzeRichieste<br>testodataPubblicazione disponibilitaSolleciti Categoria numeroVolontariRichiesti<br>0.. visibilitaScoreboard nome numeroVolontariAssegnati<br>stato<br>Appartiene a 0..<br>0..*<br>Definito su -> Emergenza<br>nome<br>Crea -> 0..* areaGeograficadataainsuradatalnizio Raggruppa -><br>stato<br><!-- End of picture text -->

113 

###### 3.4.4 - Modello Dinamico 

###### 3.4.4.1. - Activity Diagram 

###### _3.4.4.1.1 - AD_GS_2 Filtraggio Scoreboard_ 



<!-- Start of picture text -->
Volontario Sistema<br>Interagisce con il comando<br>psr  e<br>contenente il campo Categoria". con<br>[Annulla]<br>Clicca sul pulsante"Annulla" siderata e clicca sul<br>Isante di conferme<br>categoria selezionata<br>[Categoria selezionata]<br>Recuperaunteggide volontarivisil<br>chiede di selezionare una categoria<br>della categoria selezionata<br>Rileva un errore durante<br>il recupero dei punteggi Rileva che nessun volontario<br>visibile nella Scoreboard ha ancora che hanno accumulato punti nella<br>mantiene visualizzata laMostra un messaggio di errore e accumulato punti per la categoriaselezionata categoria selezionata, in ordine<br>casnea grle Mostra una classifica vuota<br>informativoaccompagnata da un messaggio<br>Chiude il modulo di Sitraggio<br><!-- End of picture text -->

114 

###### 3.4.4.2. - Sequence Diagram 

###### _3.4.4.2.1 - SD_GS_2 Filtraggio ScoreBoard_ 



<!-- Start of picture text -->
3.4.4.2.1 - SD_GS_2 Filtraggio Scoreboard per categoria<br><!-- End of picture text -->



<!-- Start of picture text -->
Volontario ScoreboardView :Categoria :Candidatura :Volontario<br>1: interagisceConComandoFiltro()<br>2: «create» FiltraggioScoreboardControl<br>3: getCategorie()<br>4: listaCategorie<br>5: «create»(listaCategorie) FiltroScoreboardForm<br>loop [categoria non selezionata e filtraggio non annullato]<br>alt [conferma]<br>6: selezionaCategoriaEConferma(categoria)<br>7: applicaFiltro(categoria)<br>8: verificaCategoria(categoria)<br>opt [nessuna categoria selezionata]<br>9: evidenziaCampoERichiediCategoria()<br>[nnie]<br>10: annulla()<br>11: annullaFiltro()<br>alt [filtraggio annullato]<br>12: chiudiModulo()<br>13: mantieniClassificaGenerale()<br>[else]<br>14: getCandidatureByCategoria(categoria)<br>alt [errore nel recupero]<br>15: erroreRecupero<br>16: mostraErore()<br>17: mantieniClassificaGenerale()<br>[else]<br>18: listaCandidature<br>19: getVisibilitaScoreboard()<br>20: visibilita<br>21: calcolaPuntiPerVolontario(listaCandidature, visibilita)<br>alt [nessun punteggio]<br>22: mostraClassificaVuotaConMessaggio()<br>[else]<br>23: ordinaDecrescente(classifica)<br>24: aggiornáClassifica(clas�ifica)<br>25: mostraClassifica()<br><!-- End of picture text -->

115 

###### _3.4.4.2.2 - SD_GN_3 - Pubblicazione Need_ 



<!-- Start of picture text -->
PutblicoAmministratore ListaNeedview<br>1 dick)<br>4 intaEmergerze<br>Pueblica<br>6 compilaModuio(datihiond)<br>7 ararfi)<br>9.1 cercaZmalcap)<br>9.2 20na<br>I1 atreatea(datiNeed)<br>12 pubtlicalieed)<br>13 canfemaPubbicazione<br>14 indiatr)<br>15 tomaAModlo)<br>18 mstralfodo(daNend)<br>17 annula()<br>18 annulauebliazione()<br>19 chiodModu)<br>21 roeeed. stato apto?<br>22 estoSalvatagplo<br>24 agglungiNeed(need)<br>CanfermaPutei eNeedNotice<br><!-- End of picture text -->

###### _3.4.4.2.3 -SD_GPA_1 - Candidatura need_ 



<!-- Start of picture text -->
3.4.4.2.3 - SD_GPA_1 - Candidatura need<br>Volontario ListaNeedView CandidatiButton<br>1: vedNeed(need) 2: <<create>>(need)<br>edControl<br>3: getDettaglNeed()<br>4: dettagiNeed<br>5: create>(dettagiNed<br>DettaglNeedView<br>9: volontariRichiesti, volontariAssvegnati<br>10: verificaCandidaturaEsistente(idVolontario, IdNeed)<br>11: esitoVerifica<br>12:verificaCanddabilita(volontarRchiesti,volontarAssegnati,esitVerica)<br>altgià candidata 13: mostraAvisoGiaCandidato)<br>Need già coperte 14: mostraAvisoNeedCoperto()<br>15:reate(daPrincipalied)<br>17: confermaCandidatura()<br>18: create(volontario, need, statoi attesa di valutazione)<br>Candidatura<br>19: esitoRegistrazione<br>errere nslis registrazione 20: mostraEroreCandidaturaNonlmviatal)<br>21: <<create>><br>daturaNolice<br>22: mostraConfermalnvio)<br>23: annulla()<br>24: annullaCandidatura()<br>25: chludiPopup)<br>26: mostraDettagliNeed()<br>[toma als istal 27: tomaAlaLista)<br>28: richlediUista()<br>29: mostraListah�óed()<br><!-- End of picture text -->

116 

###### 3.4.4.3. - Statechart diagram 

In questa sezione sono presenti gli StateChart diagram, con lo scopo di descrivere formalmente il comportamento dei singoli oggetti 

###### _3.4.4.3.1 - SCD_GN_1: Need_ 



<!-- Start of picture text -->
pubblicazioneNeed<br>Attivo<br>annullamentoPartecipazione [volontario assegnato] / decrementaVolontariAssegnati<br>modificaNeed / aggiornaDati<br>[volontariAssegnati = volontariRichiesti]<br>Aperto<br>accettazioneCandidatura Coperto<br>/incrementaVolontariAssegnati [volontariAssegnati < volontariRichiesti]<br>chiusuraNeed<br>[Tutti i volontari con check-in hanno effettuato il check-out]<br>rimozioneNeed<br>Chiuso<br><!-- End of picture text -->

117 

###### _3.4.4.3.2 - SCD_GPA_1: Candidatura_ 



<!-- Start of picture text -->
candidaturaNeed<br>Accettata<br>accettazioneCandidatura<br>In attesa di valutazione<br>[Need non coperto]<br>In attesa di check-in<br>rifiutoCandidatura, checkIn [Need non chiuso]<br>chiusuraNeed / registraCheckIn<br>Presente sul luogo<br>Rifiutata checkOut / registraCheckOut<br>Attività terminata<br>assegnazionePunti(punti)<br>annullamentoPartecipazione / registraPunti<br>annullamentoPartecipazione [Need non chiuso]<br>Annullata<br>rimozioneNeed<br><!-- End of picture text -->

118 

###### 3.4.5. - Interfaccia Utente 

###### _3.4.5.1 - Path Navigazionali_ 

Di seguito sono riportati i navigational path atti a descrivere l’esperienza di navigazione di Volontari e Pubblica Amministrazione all’interno del sistema, delineando la sequenza logica e organizzata di passi che conduce dal punto di ingresso fino al raggiungimento di uno specifico obiettivo. 

###### _3.4.5.1.1 - NP_GPR_1 Volontario_ 



<!-- Start of picture text -->
Welcome Page<br>Login Registrazione<br>Dashboard<br>Logout<br>Sezione Need Sezione Scoreboard Sezione News Area Personale<br>Chatbot Al advisor Need aperti all'emergenza Filtro Scoreboard Partecipazioni<br>Filtro Need Mappa Need Dettagli Need Dettaglio partecipazione<br><!-- End of picture text -->

119 

- _3.4.5.1.2 - NP_GPR_2 Pubblico Amministratore_ 



<!-- Start of picture text -->
Welcome Page<br>Login Registrazione<br>Dashboard<br>Sezione Need Sazione Ners Area Personale<br>Nuovo Need Modifica Need Deftagli Need<br>Nuovo Avviso Modifica Awviso Modifica Dati<br>Monitoraggio Riepilogo Finale<br>Visualizza<br>yeeuesty<br><!-- End of picture text -->

120 

###### _3.4.5.2 - Mock up_ 

Di seguito sono riportati i principali mock up esemplificativi ed utili alla visualizzazione del sistema. 



<!-- Start of picture text -->
Raduna Raduna<br>Need vicino a te Need vicino a te<br>Il tuo tempo può fare la differenza. Il tuo tempo può fare la differenza.<br>Tutti Alluvioni Terremoti Tutti Alluvioni Terremoti<br>Entro 5 km 10 km 25 km 12 Need Entro 5 km 10 km 25 km 12 Need<br>ALLUVIONI +150 XP ALLUVIONI +150 XP<br>Aiuta il quartiere Aiuta il quartiere<br>a ripartire a ripartire<br>Navile, Bologna · 2,4 km Navile, Bologna·2,4 km<br>3 volontari su 8 partecipano 3 volontari su 8 partecipano<br>Vedi Need Vedi Need<br>TERREMOTI +200 XP TERREMOTI +200 XP<br>Porta beni essenziali Porta beni essenziali<br>alle famiglie alle famiglie<br>San Donato · 6,8 km San Donato · 6,8 km<br>5 volontari su 10 partecipano 5 volontari su 10 partecipano<br>Vedi Need Vedi Need<br>INCENDI +100 XP INCENDI +100 XP<br>Ripulisci i sentieri Ripulisci i sentieri<br>dopo l’incendio dopo l’incendio<br>Colli bolognesi · 9,2 km Colli bolognesi · 9,2 km<br>2 volontari su 6 partecipano 2 volontari su 6 partecipano<br>Vedi Need Vedi Need<br>nn 目 8<br>Need News Classifica Profilo Need News Classifica Profilo<br><!-- End of picture text -->

121 

#### Raduna 



<!-- Start of picture text -->
Notizie dalla comunità<br><!-- End of picture text -->

Informati, condividi, fai la differenza. 



<!-- Start of picture text -->
Piccoli gesti. Una<br>comunità più forte.<br>Dentro un centro di aiuto gestito dai volontari.<br>Redazione Raduna· 1 ora fa<br>PREVENZIONE<br>Cosa mettere nel kit<br>per le alluvioni?<br>Guida pratica · 4 min di lettura<br>STORIE DI VOLONTARI<br>Il primo soccorso<br>inizia dalla fiducia.<br>Comunità Raduna · 2 ore fa<br>国<br>Need News ScoreBoard Profilo<br><!-- End of picture text -->

##### Raduna 

###### Notizie dalla comunità 

Informati, condividi, fai la differenza. 



<!-- Start of picture text -->
Piccoli gesti. Una<br>comunità più forte.<br><!-- End of picture text -->



<!-- Start of picture text -->
Dentro un centro di aiuto gestito dai volontari.<br><!-- End of picture text -->



<!-- Start of picture text -->
Redazione Raduna · 1 ora fa<br><!-- End of picture text -->



<!-- Start of picture text -->
PREVENZIONE<br>Cosa mettere nel kit<br>per le alluvioni?<br>Guida pratica · 4 min di lettura<br>STORIE DI VOLONTARI<br>Il primo soccorso<br>inizia dalla fiducia.<br>Comunità Raduna · 2 ore fa<br>Need News ScoreBoard Profilo<br><!-- End of picture text -->

122 



<!-- Start of picture text -->
Raduna Raduna<br>ScoreBoard ScoreBoard<br>Ogni Need completato lascia il segno. Ogni Need completato lascia il segno.<br>IL TUO IMPATTO IL TUO IMPATTO<br>1.240 XP #8 1.240 XP #8<br>Livello 5 · Al fianco della comunità Livello 5 - Al fianco della comunità<br>ScoreBoard Tutti✓ ScoreBoard Tutti<br>Elena Rossi 2.860 Elena Rossi 2.860<br>24 Need completati XP 24 Need completati dX<br>Marco Bianchi 2.540 Marco Bianchi 2.540<br>21 Need completati XP 21 Need completati XP<br>Giulia Conti 2.310 Giulia Conti 2.310<br>19 Need completati XP 19 Need completati dX<br>Luca Ferrari 2.080 Luca Ferrari 2.080<br>4 4<br>18 Need completati XP 18 Need completati dX<br>Anna Romano 1.870 Anna Romano 1.870<br>5 5<br>16 Need completati XP 16 Need completati XP<br>Sofia Moretti 1.240 Sofia Moretti 1.240<br>8 8<br>12 Need completati XP 12 Need completati XP<br>国 国<br>Need Notizie ScoreBoard Profilo Need Notizie ScoreBoard Profilo<br><!-- End of picture text -->

123 



<!-- Start of picture text -->
Raduna<br><!-- End of picture text -->



<!-- Start of picture text -->
Modifica<br>Il tuo profilo<br>Il tuo impegno, un impatto concreto.<br>Sofia Moretti<br>Volontaria · Bologna<br>Volontaria verificata<br>Livello 5 1.240 XP<br>260 XP al livello 6<br>12 36 #8<br>Bisogni completati Ore dedicate Posizione locale<br>Informazioni personali<br>Email sofia.moretti@example.com<br>Città Bologna, Italia<br>Disponibilità Fine settimana<br>Le tue competenze<br>Primo soccorso Pulizie Logistica<br>Ultimo Need completato ti<br>Aiuto alluvione · Navile<br>+150 XP<br>Completato·9 nov<br>nl<br>Need News ScoreBoard Profilo<br><!-- End of picture text -->



<!-- Start of picture text -->
Raduna<br>Modifica<br>Il tuo profilo<br>Il tuo impegno, un impatto concreto.<br>Sofia Moretti<br>Volontaria · Bologna<br>Volontaria verificata<br>Livello 5 1.240 XP<br>260 XP al livello 6<br>12 36 #8<br>Bisogni completati Ore dedicate Posizione locale<br>Informazioni personali<br>Email sofia.moretti@example.com<br>Città Bologna, Italia<br>Disponibilità Fine settimana<br>Le tue competenze<br>Primo soccorso Pulizie Logistica<br>Ultimo Need completato ti<br>Aiuto alluvione · Navile<br>+150 XP<br>Completato· 9 nov<br>Need News ScoreBoard Profilo<br><!-- End of picture text -->

124 



<!-- Start of picture text -->
Raduna Sofia Moretti<br>Need vicino a te<br>Need<br>Il tuo tempo può fare la differenza.<br>国 Notizie<br>Alluvioni Terremoti Entro 5 km 10 km 25 km 12 Need<br>nln Classifica<br>ALLUVIONII +150 XP TERREMOTI +200 XP INCENDI +100 XP<br>8Profilo<br>Aiuta il quartiere Porta beni essenziali Ripulisci i sentieri<br>a ripartire alle famiglie dopo l’incendio<br>Navile, Bologna ·2,4 km San Donato - 6,8 km Colli bolognesi · 9,2 km<br>3 volontari su 8 partecipano 5 volontari su 10 partecipano 2 volontari su 6 partecipano<br>Vedi Need Vedi Need Vedi Need<br>Raduna Sofia Moretti<br>Need vicino a te<br>Need<br>Il tuo tempo può fare la differenza.<br>Notizie<br>Alluvioni Terremoti Entro 5 km 10 km 25 km 12 Need<br>dn Classifica<br>ALLUVIONI +150 XP TERREMOTI +200 XP INCENDI +100 XP<br>8 Profilo<br>Aiuta il quartiere Porta beni essenziali Ripulisci i sentieri<br>a ripartire alle famiglie dopo l’incendio<br>Navile, Bologna - 2,4 km San Donato - 6,8 km Colli bolognesi - 9,2 km<br>Svoloett o o pdano 2 volontarl su 6 partecipano<br>Vedi Need Vedi Need Vedi Need<br><!-- End of picture text -->

125 



<!-- Start of picture text -->
Raduna Sofia Moretti<br>Notizie dalla comunità<br>Need<br>Informati, condividi, fai la differenza.<br>园 Notizie<br>AIUTO<br>SOLIDALE IL QUARTIERE<br>nlln Classifica<br>8Profilo<br>PREVENZIONE<br>Cosa mettere nel kit<br>per le alluvioni?<br>Guida pratica · 4 min di lettura<br>Piccoli gesti. Una<br>comunità più forte.<br>Dentro un centro di aiuto gestito dai volontari. STORIE DI VOLONTARI<br>Il primo soccorso<br>inizia dalla fiducia.<br>Redazione Raduna - 1 ora fa Comunità Raduna · 2 ore fa<br>Raduna Sofia Moretti<br>Notizie dalla comunità<br>Need<br>Informati, condividi, fai la differenza.<br>Notizie<br>AIUTO<br>SOLIDALE IL QUARTIERE<br>n Classifica<br>8 Profilo<br>国 PREVENZIONE<br>Cosa mettere nel kit<br>per le alluvioni?<br>Guida pratica · 4 min di lettura<br>IGIENO<br>Piccoli gesti. Una<br>comunità più forte.<br>Dentro un centro di aiuto gestito dai volontari. STORIE DI VOLONTARI<br>Il primo soccorso<br>inizia dalla fiducia.<br>Redazione Raduna - 1 ora fa<br><!-- End of picture text -->



<!-- Start of picture text -->
Sofia Moretti<br>PREVENZIONE<br>Cosa mettere nel kit<br>per le alluvioni?<br>Guida pratica · 4 min di lettura<br>STORIE DI VOLONTARI<br>Il primo soccorso<br>inizia dalla fiducia.<br>Comunità Raduna - 2 ore fa<br><!-- End of picture text -->

126 



<!-- Start of picture text -->
Raduna Sofia Moretti<br>ScoreBoard<br>Need<br>Ogni Need completato lascia il segno.<br>Notizie<br>ScoreBoard Tuttiv<br>d Classifica<br>Elena Rossi 2.860 IL TUO IMPATTO<br>24 Need completati XP<br>8Profilo 1.240 XP #8<br>Marco Bianchi 2.540<br>21 Need completati XP Livello 5 - Al fianco della comunità<br>Giulia Conti 2.310 Tuttí Accoglienza Sfollati Alluvioni<br>XP<br>Crolli Strutturali Disastri Ambientali<br>18 Need completatiLuca Ferrari 2.080XP Emergenza Sanitaria Frane Gelo<br>Incendi Ondate di Calore<br>Anna Romano 1.870<br>16 Need completati XP Ricerca Dispersi Soccorso Animali<br>Terremoti Trombe d'aria / Vento forte<br>8 Sofia Moretti 1.240<br>12 Need completati XP<br><!-- End of picture text -->

###### Raduna 

Sofia Moretti 



<!-- Start of picture text -->
Need<br>Notizie<br><!-- End of picture text -->



<!-- Start of picture text -->
d Classifica<br><!-- End of picture text -->



<!-- Start of picture text -->
Profilo<br><!-- End of picture text -->



<!-- Start of picture text -->
ScoreBoard<br>Ogni Need completato lascia il segno.<br>ScoreBoard<br>Elena Rossi 2.860 IL TUO IMPATTO<br>24 Need completati XP<br>1.240 XP #8<br>Marco Bianchi 2.540<br>21 Need completati XP Livello 5 - Al fianco della comunità<br>Giulia Conti19 Need completati 2.310XP Accoglienza Sfollati Alluvioni<br>Crolli Strutturali Disastri Ambientali<br>4 Luca Ferrari18 Need completati 2.080XP Emergenza Sanitaria Frane<br>Incendi Ondate di Calore<br>Anna Romano 1.870<br>Soccorso Animali<br>16 Need completati XP Ricerca Dispersi<br>Terremoti Trombe d'aria / Vento forte<br>8 Sofia Moretti 1.240<br>12 Need completati XP<br><!-- End of picture text -->

127 



<!-- Start of picture text -->
Raduna Sofia Moretti<br>Modifica<br>Need Il tuo profilo<br>Il tuo impegno, un impatto concreto.<br>Notizie<br>Informazioni personali<br>Sofia Moretti<br>nln Classifica<br>Volontaria - Bologna Email sofia.moretti@example.com<br>Velontaria verificata<br>Profilo<br>Città Bologna, Italia<br>Livello 5 1.240 XP<br>260 XP al livello 6 Disponibilità Fine settimana<br>12 36 #8<br>Le tue competenze<br>Primo soccorso Pulizie Logistica<br>Ultimo Need completato Tutti<br>Aiuto alluvione · Navile<br>+150 XP<br>Completato - 9 nov<br>Raduna Sofia Moretti<br>Modifica<br>Need Il tuo profilo<br>Il tuo impegno, un impatto concreto.<br>Notizie<br>Informazioni personali<br>Classifica Sofia Moretti<br>Volontaria - Bologna Email sofia.moretti@example.com<br>Volontaria verificata<br>Profilo<br>Città Bologna, Italia<br>Livello 5 1.240 XP<br>260 XP al livello 6 Disponibilità Fine settimana<br>12 36 #8<br>Ore dedicate Posizione locale Le tue competenze<br>Primo soccorso Pulizie Logistica<br>Ultimo Need completato mnl<br>Aiuto alluvione - Navile<br>+150 XP<br>Completato · 9 nov<br><!-- End of picture text -->

128 

#### Raduna 

← Torna ai Need 

+150 XP 

ALLUVIONI 

Aiuta il quartiere a ripartire 

Navile, Bologna· 2,4 km 

Il tuo tempo può fare la differenza. 

###### Di cosa c'è bisogno 

Dopo l’alluvione, il quartiere ha bisogno di una mano. Aiuta a ripulire gli spazi e a sostenere le persone colpite, insieme agli altri volontari. 

###### Cosa farai 

- Rimuovere fango e piccoli detriti 

- Riordinare gli spazi indicati 

Supportare la distribuzione di beni 

###### Come prepararti 

Porta guanti da lavoro e scarpe chiuse. Segui le indicazioni del coordinamento e accedi solo alle aree autorizzate. 

###### Unisciti ai volontari 

3 volontari su 8 partecipano 



<!-- Start of picture text -->
5 posti disponibili<br><!-- End of picture text -->

Orario e punto d’incontro saranno confermati dal coordinamento. Candidati al Need Completa il Need e ottieni +150 XP 



<!-- Start of picture text -->
nl<br>Need News Classifica Profilo<br>129<br><!-- End of picture text -->

##### Raduna 

- ← Torna ai Need 

ALLUVIONI 

+150 XP 

###### Aiuta il quartiere a ripartire 

Navile, Bologna · 2,4 km 

Il tuo tempo può fare la differenza. 

###### Di cosa c'è bisogno 

Dopo l’alluvione, il quartiere ha bisogno di una mano. Aiuta a ripulire gli spazi e a sostenere le persone colpite, insieme agli altri volontari. 

###### Cosa farai 

- Rimuovere fango e piccoli detriti 

- Riordinare gli spazi indicati 

- Supportare la distribuzione di beni 

###### Come prepararti 

Porta guanti da lavoro e scarpe chiuse. Segui le indicazioni del coordinamento e accedi solo alle aree autorizzate. 

###### Unisciti ai volontari 

3 volontari su 8 partecipano 

###### 5 posti disponibili 

Orario e punto d’incontro saranno confermati dal coordinamento. 

Candidati al Need 

Completa il Need e ottieni +150 XP 

> 国 n Need News Classifica Profilo 

###### Raduna 

← Torna ai Need ALLUVIONI 

+150 XP 

Aiuta il quartiere a ripartire 

Navile, Bologna· 2,4 km 

Il tuo tempo può fare la differenza. 

###### Di cosa c’è bisogno 

Dopo l’alluvione, il quartiere ha bisogno di una mano. Aiuta a ripulire gli spazi e a sostenere le persone colpite, insieme agli altri volontari. 

###### Cosa farai 

- Rimuovere fango e piccoli detriti 

- Riordinare gli spazi indicati 

Supportare la distribuzione di beni 

###### Come prepararti 

Porta guanti da lavoro e scarpe chiuse. Segui le indicazioni del coordinamento e accedi solo alle aree autorizzate. 

###### Unisciti ai volontari 

3 volontari su 8 partecipano 

5 posti disponibili 

Orario e punto d’incontro saranno confermati dal coordinamento. 



<!-- Start of picture text -->
Annulla Candidatura<br>Completa il Need e ottieni +150 XP<br>目<br>Need News Classifica Profilo<br>130<br><!-- End of picture text -->

##### Raduna 

- ← Torna ai Need 

ALLUVIONI 

+150 XP 

###### Aiuta il quartiere a ripartire 

Navile, Bologna · 2,4 km 

Il tuo tempo può fare la differenza. 

###### Di cosa c’è bisogno 

Dopo l’alluvione, il quartiere ha bisogno di una mano. Aiuta a ripulire gli spazi e a sostenere le persone colpite, insieme agli altri volontari. 

###### Cosa farai 

- Rimuovere fango e piccoli detriti 

- Riordinare gli spazi indicati 

- Supportare la distribuzione di beni 

###### Come prepararti 

Porta guanti da lavoro e scarpe chiuse. Segui le indicazioni del coordinamento e accedi solo alle aree autorizzate. 

###### Unisciti ai volontari 

3 volontari su 8 partecipano 

5 posti disponibili 

Orario e punto d’incontro saranno 

confermati dal coordinamento. 

Annulla Candidatura Completa il Need e ottieni +150 XP 

Need News Classifica Profilo 



<!-- Start of picture text -->
Raduna Sofia Moretti<br>← Torna ai Need<br>Need ALLUVIONI +150 XP<br>Notizie Aiuta il quartiere<br>a ripartire<br>nnClassifica<br>Navile, Bologna· 2,4 km<br>8 Profilo<br>Unisciti ai volontari<br>Di cosa c’è bisogno 3 volontari su 8 partecipano<br>Dopo l'alluvione, il quartiere ha bisogno di una mano. Aiuta a ripulire gli spazi e a 5 posti disponibili<br>sostenere le persone colpite, insieme agli altri volontari.<br>Orario e punto d’incontro saranno<br>confermati dal coordinamento.<br>Cosa farai<br>• Rimuovere fango e piccoli detriti Candidati al Need<br>• Riordinare gli spazi indicati Completa il Need e ottieni +150 XP<br>• Supportare la distribuzione di beni<br>Come prepararti<br>Porta guanti da lavoro e scarpe chiuse. Segui le indicazioni del coordinamento e<br>accedi solo alle aree autorizzate.<br>Raduna Sofia Moretti<br>← Torna ai Need<br>Need ALLUVIONI +150 XP<br>Notizie Aiuta il quartiere<br>a ripartire<br>dn Classifica<br>Navile, Bologna · 2,4 km<br>8 Profilo<br>Unisciti ai volontari<br>Di cosa c'è bisogno 3 volontari su 8 partecipano<br>Dopo l'alluvione, il quartiere ha bisogno di una mano. Aiuta a ripulire gli spazi e a 5 posti disponibili<br>sostenere le persone colpite, insieme agli altri volontari.<br>Orario e punto dincontro saranno<br>confermati dal coordinamento.<br>Cosa farai<br>• Rimuovere fango e piccoli detriti Partecipa al Need<br>• Riordinare gli spazi indicati<br>Completa il Need e ottieni +150 XP<br>• Supportare la distribuzione di beni<br>Come prepararti<br>Porta guanti da lavoro e scarpe chiuse. Segui le indicazioni del coordinamento e<br>accedi solo alle aree autorizzate.<br><!-- End of picture text -->

131 



<!-- Start of picture text -->
Raduna Sofia Moretti<br>← Torna ai Need<br>Need ALLUVIONI +150 XP<br>Notizie Aiuta il quartiere<br>a ripartire<br>nnClassifica<br>Navile, Bologna· 2,4 km<br>8 Profilo<br>Unisciti ai volontari<br>Di cosa c’è bisogno 3 volontari su 8 partecipano<br>Dopo l'alluvione, il quartiere ha bisogno di una mano. Aiuta a ripulire gli spazi e a 5 posti disponibili<br>sostenere le persone colpite, insieme agli altri volontari.<br>Orario e punto d’incontro saranno<br>confermati dal coordinamento.<br>Cosa farai<br>• Rimuovere fango e piccoli detriti Annulla Candidatura<br>• Riordinare gli spazi indicati Completa il Need e ottieni +150 XP<br>• Supportare la distribuzione di beni<br>Come prepararti<br>Porta guanti da lavoro e scarpe chiuse. Segui le indicazioni del coordinamento e<br>accedi solo alle aree autorizzate.<br>Raduna Sofia Moretti<br>← Torna ai Need<br>Need ALLUVIONI +150 XP<br>Notizie Aiuta il quartiere<br>a ripartire<br>dn Classifica<br>Navile, Bologna · 2,4 km<br>8 Profilo<br>Unisciti ai volontari<br>Di cosa c'è bisogno 3 volontari su 8 partecipano<br>Dopo l'alluvione, il quartiere ha bisogno di una mano. Aiuta a ripulire gli spazi e a 5 posti disponibili<br>sostenere le persone colpite, insieme agli altri volontari.<br>Orario e punto dincontro saranno<br>confermati dal coordinamento.<br>Cosa farai<br>Annulla Candidatura<br>• Rimuovere fango e piccoli detriti<br>• Riordinare gli spazi indicati<br>Completa il Need e ottieni +150 XP<br>• Supportare la distribuzione di beni<br>Come prepararti<br>Porta guanti da lavoro e scarpe chiuse. Segui le indicazioni del coordinamento e<br>accedi solo alle aree autorizzate.<br><!-- End of picture text -->

132 



<!-- Start of picture text -->
Raduna Raduna<br>Assistente IA Nuova Assistente IA Nuova<br>Assistente virtuale Raduna Assistente virtuale Raduna<br>Per le emergenze chiama il 112. Per le emergenze chiama il 112.<br>L’assistente non sostituisce i soccorsi. L'assistente non sostituisce i soccorsi.<br>Raduna IA Raduna IA<br>Ciao Sofia! Ti aiuto a prepararti per dare una Ciao Sofia! Ti aiuto a prepararti per dare una<br>mano! mano!<br>Sto andando ad un' alluvione a Navile, Sto andando ad un’ alluvione a Navile,<br>cosa devo portare? cosa devo portare?<br>Raduna IA Raduna IA<br>Prima di partire, contatta il coordinamento: Prima di partire, contatta il coordinamento:<br>intervieni solo se autorizzata. intervieni solo se autorizzata.<br>Porta con te: Porta con te:<br>• Guanti da lavoro e calzature protettive • Guanti da lavoro e calzature protettive<br>impermeabili. impermeabili.<br>• Abiti coprenti, un cambio asciutto e acqua • Abiti coprenti, un cambio asciutto e acqua<br>potabile. potabile.<br>• Telefono carico e power bank. • Telefono carico e power bank.<br>Conferma i DPI richiesti con il Conferma i DPl richiesti con il<br>coordinamento. Non entrare nell’acqua coordinamento. Non entrare nell'acqua<br>alluvionale o in edifici danneggiati. alluvionale o in edifici danneggiati.<br>Cosa devo portare? Come partecipo? Cosa devo portare? Come partecipo?<br>Scrivi un messaggio... Invia Scrivi un messaggio... Invia<br>L'lIA può commettere errori. Verifica i dettagli. L'IA può commettere errori. Verifica i dettagli.<br>nln 目<br>Need News Classifica Profilo Need News Classifica Profilo<br><!-- End of picture text -->

133 



<!-- Start of picture text -->
Raduna Sofia Moretti<br>Assistente IA Nuova chat<br>Need Assistente virtuale Raduna<br>Per le emergenze chiama il 112.<br>园Notizie L'assistente non sostituisce i soccorsi. Come posso aiutarti<br>Trova un Need vicino a te,<br>Classifica Raduna IA preparati e chiarisci i tuoi dubbi.<br>Ciao Sofia! Ti aiuto a prepararti per dare una mano!<br>8 Profilo DOMANDE UTILI<br>Trova Need vicini<br>Sto andando ad un’ alluvione a Navile, cosa devo portare?<br>Assistente IA Come funziona Raduna?<br>Raduna IA Cosa devo portare?<br>Prima di partire, contatta il coordinamento: intervieni solo se autorizzata.<br>Porta con te:<br>• Guanti da lavoro e calzature protettive impermeabili.<br>• Abiti coprenti, un cambio asciutto e acqua potabile.<br>• Telefono carico e power bank.<br>Conferma i DPI richiesti con il coordinamento. Non entrare nell'acqua alluvionale o in Non condividere dati sensibili.<br>edifici danneggiati. Controlla sempre le indicazioni<br>del coordinamento.<br>Cosa devo portare? Come partecipo?<br>Scrivi un messaggio... Invia<br>L'IA può commettere errori. Verifica i dettagli.<br>Raduna Sofia Moretti<br>Assistente IA Nuova chat<br>O Need Assistente virtuale Raduna<br>Per le emergenze chiama il 112.<br>Notizie L'assistente non sostituisce i soccorsi. Come posso aiutarti<br>Trova un Need vicino a te,<br>alln Classifica Raduna IA preparati e chiarisci i tuoi dubbi.<br>Ciae n ee a eerd e oe  eis onol<br>8 Profilo DOMANDE UTILI<br>Trova Need vicini<br>Sto andando ad un' alluvione a Navile, cosa devo portare?<br>Assistente IA Come funziona Raduna?<br>Raduna IA Cosa devo portare?<br>Prima di partire, contatta il coordinamento: intervieni solo se autorizzata.<br>Porta con te:<br>• Guanti da lavoro e calzature protettive impermeabili.<br>• Abiti coprenti, un cambio asciutto e acqua potabile.<br>• Telefono carico e power bank.<br>Conferma i DPI richiesti con il coordinamento. Non entrare nell'acqua alluvionale o in Non condividere dati sensibili.<br>edifici danneggiati. Controlla sempre le indicazioni<br>del coordinamento.<br>Cosa devo portare? Come partecipo?<br>Scrivi un messaggio... Invia<br>L'1A può commettrere errori. Verifica i dettagli.<br><!-- End of picture text -->

134 

### **4 - Glossario** 

Di seguito sono definiti i termini di dominio utilizzati nel presente documento. 

|**Termine**|**Definizione**|
|---|---|
|Area personale|Sezione della piattaforma in cui<br>l’utente consulta il riepilogo dei propri<br>dati.|
|Avviso|Comunicazione pubblicata da un<br>pubblico amministratore e riferita a<br>un’emergenza attiva da lui gestita.|
|Candidatura|Richiesta con cui un volontario chiede<br>di partecipare a un Need aperto.|
|Categoria|Tipologia di un’emergenza (ad<br>esempio alluvione, frana, terremoto).|
|Chatbot AI advisor|Assistente basato su intelligenza<br>artificiale che fornisce al volontario<br>indicazioni sulle dotazioni e sui<br>comportamenti da adottare prima di<br>raggiungere il luogo di un Need.|
|Check-in|Operazione con cui il volontario<br>registra il proprio arrivo sul luogo<br>dell’intervento di un Need.|
|Check-out|Operazione con cui il volontario<br>registra la fine della propria attività<br>presso il Need.|
|Codice licenza|Codice univoco associato alla licenza<br>sottoscritta da un ente. Il pubblico<br>amministratore lo inserisce in fase di<br>registrazione per essere collegato al<br>proprio ente.|
|Competenza|Capacità o qualifica posseduta da un<br>volontario.|
|Copertura|Rapporto tra il numero di volontari la<br>cui candidatura è stata accettata e il<br>numero di volontari richiesti da un<br>Need. Si aggiorna in tempo reale.|
|Disponibilità|Indicazione con cui il volontario<br>dichiara se è attualmente disposto a<br>ricevere nuovi incarichi e solleciti.|



135 

|Distanza|Distanza in linea d’aria, in km, tra la<br>zona del CAP della posizione di<br>riferimento del volontario e quella del<br>luogo dell’intervento del Need. Indirizzi<br>con lo stesso CAP risultano a 0 km.|
|---|---|
|Emergenza|Evento calamitoso (ad esempio<br>un’alluvione o un terremoto) creato e<br>gestito da un pubblico<br>amministratore, che raggruppa i Need<br>pubblicati per farvi fronte.|
|Ente sottoscrittore|Comune, sede della Protezione Civile o<br>ente del terzo settore che ha<br>sottoscritto una licenza annuale della<br>piattaforma. Opera sulla piattaforma<br>tramite il proprio pubblico<br>amministratore.|
|Gravità|Livello di urgenza di un Need.|
|HelpNeeded|Piattaforma web per raccogliere<br>disponibilità dei cittadini e<br>trasmetterle via e-mail agli operatori; il<br>coordinamento avviene esternamente.|
|Luogo dell’intervento|Indirizzo in cui si svolgono le attività di<br>un Need. Ogni Need ha un solo luogo<br>dell’intervento.|
|Mezzi e attrezzature|Veicoli e strumenti (ad esempio<br>furgone, fuoristrada, pale,<br>motopompe) che il volontario dichiara<br>di possedere o che il pubblico<br>amministratore indica come necessari<br>per un Need.|
|Need|Richiesta di intervento pubblicata da<br>un pubblico amministratore e<br>associata a un’emergenza attiva.|
|Need attivo|Need non ancora chiuso, cioè nello<br>stato “aperto” o “coperto”.|
|Partecipazione|Coinvolgimento di un volontario in un<br>Need.|
|Pubblico amministratore|Persona che opera sulla piattaforma<br>per conto di un ente sottoscrittore.<br>Crea e gestisce emergenze e Need,<br>valuta le candidature, invia solleciti,<br>pubblica avvisi e monitora le risorse sul|



136 

||campo.|
|---|---|
|Punti|Punteggio assegnato a un volontario<br>alla chiusura di un Need.|
|Scoreboard|Classifica dei volontari ordinata in<br>modo decrescente per punti<br>accumulati, filtrabile per categoria di<br>emergenza.|
|Utente|Qualsiasi persona registrata alla<br>piattaforma, sia volontario sia pubblico<br>amministratore.|
|Incarico|Partecipazione di un volontario a un<br>Need, che nasce quando il pubblico<br>amministratore accetta la sua<br>candidatura.|
|Licenza|Contratto annuale con cui un ente<br>sottoscrittore acquisisce il diritto di<br>usare le funzionalità riservate agli enti.<br>Sottoscrizione e rinnovo avvengono al<br>di fuori della piattaforma.|
|Volontario|Cittadino che si registra gratuitamente<br>alla piattaforma indicando le proprie<br>competenze e i mezzi posseduti, per<br>prestare aiuto durante le emergenze.|
|Volontario idoneo|Volontario che possiede le<br>competenze richieste da un Need, si è<br>dichiarato disponibile e ha il luogo<br>dell’intervento entro il proprio raggio<br>di disponibilità.|



137 

