9 

# **_RADUNA TEST PLAN DOCUMENT_** 

## **Revision History** 

|**Data**|**Versione**|**Descrizione**|**Autori**|
|---|---|---|---|
|28/11/2026|0.1|Aggiunta dei<br>capitoli capitoli<br>1,2,3,4,6.<br>Prima stesura<br>dei test case<br>6.2.4, 6.2.2 e 6.1.1.|EM,CA,RB|
|29/11/2026|0.2|Seconda stesura<br>del test case<br>6.2.2|EM|
|29/11/2026|0.3|Prima stesura<br>del test case 6.3.1|GDC|
|29/11/2026|0.4|Prima Stesura<br>del test case<br>6.2.1|FS|
|30/11/2026|0.5|Aggiunta del<br>test case 6.2.3|SS|
|01/12/2026|0.6|Stesura del<br>capitolo 5|EM|



## **Team Members** 

|**Nome**|**Ruolo**|**Acronimo**|**Contatti**|
|---|---|---|---|
|Carmine Amato|Team Member,<br>gestione<br>backend|CA|C.AMATO43@ST<br>UDENTI.UNISA.I<br>T|
|Raffaele Barbaro|Team Member,<br>gestione<br>frontend|RB|R.BARBARO2@S<br>TUDENTI.UNISA.<br>IT|
|Giuseppe Di<br>Capua|Team Member|GDC|G.DICAPUA18@S<br>TUDENTI.UNISA.<br>IT|
|Simone Soldà|Team Member|SS|S.SOLDA1@STU<br>DENTI.UNISA.IT|
|Francesco<br>Sannella|Team Member,<br>gestione<br>frontend|FS|F.SANNELLA@S<br>TUDENTI.UNISA.<br>IT|
|Enrico Marrazzo|Team<br>Member,gestion<br>e backend/<br>database|EM|E.MARRAZZO6<br>@STUDENTI.UNI<br>SA.IT|



## **Sommario** 

|**REVISION HISTORY ………………………………………………………………………………………………….2**|
|---|
|**TEAM MEMBERS ………………………………………………………………………………………………………2**|
|**SOMMARIO ………………………………………………………………………………………………………….……3**|
|**1 - Introduzione ………………………………………………….……………………………………………….……4**|
|**2 - Riferimenti agli altri documenti ………………………………………………….……………………5**|
|**3 - Feature da testare/da non testare……………………………………………………………….……5**|
|**4 - Criterio Passed/Failed………………………………….……………………………………………….……6**|



## **1 - Introduzione** 

Raduna è una piattaforma progettata per coordinare in modo tempestivo, ordinato e sicuro i cittadini volontari e i mezzi a loro disposizione durante calamità naturali ed emergenze ambientali caricate dai pubblici amministratori appartenenti agli enti preposti alle gestioni delle stesse (Comuni, Protezione Civile ed enti del terzo settore.). Per raggiungere questi obiettivi, la piattaforma consente ai Volontari registrati di visualizzare i Need e candidarsi ad essi; i pubblici amministratori, d’altro canto, potranno aggiungere e modificare le emergenze e Need, con la possibilità di approvare le candidature dei volontari e di chiudere un Need una volta confermato il suo corretto avvenimento da parte dei Volontari. 

Questo documento ha l’obiettivo di descrivere e analizzare le attività di Testing per questa piattaforma. A seguire, saranno descritte le strategie di testing adottate, quali funzionalità saranno testate e gli strumenti scelti per la rilevazione degli errori. 

Le attività di testing riguarderanno le seguenti gestioni: 

- Gestione Scoreboard (GS) 

- Gestione Need (GN) 

- Gestione Profili (GPR) 

## **2 - Relazione con gli altri** 

## **documenti** 

Nella tabella a seguire sono presenti tutti gli altri artefatti di documentazione relativi alla piattaforma Raduna a cui si farà riferimento in questo documento. 

|**Nome**|**Riferimento**|
|---|---|
|IS_RADUNA_SOW|Nessun riferimento a questo<br>documento.|
|IS_RAD_RADUNA|I test case presenti nel Test Plan<br>sono definiti in base ai requisiti<br>funzionali individuati nel RAD|
|IS_SDD_RADUNA|I test case presenti nel Test Plan<br>devono rispettare la suddivisione in<br>sottosistemi definita nell’SDD.|
|IS_ODD_RADUNA|Nessun riferimento a questo<br>documento|



## **3 - Feature da testare/da non** 

## **testare** 

In questo capitolo sono elencate tutte le funzionalità su cui si effettuerà il testing: 

- **Gestione Scoreboard** 

   - Filtraggio scoreboard per categoria 

- **Gestione Need** 

   - Filtraggio Need per Categoria e per distanza 

   - Pubblicazione Need 

   - Modifica Need 

   - Chiusura Need 

- **Gestione Profili** 

   - Login Volontario 

Le funzionalità di cui non si andrà a effettuare il testing riguardano requisiti funzionali di bassa o media priorità, e in generale i requisiti non riguardanti le descrizioni dettagliate degli use case definiti nel RAD. 

## **4 - Criterio Passed/Failed** 

L’esito di un test case viene determinato confrontando il risultato ottenuto con quello atteso, anche definito oracolo, in base ai requisiti. 

Un test viene considerato **Passed** se, dato un input al sistema, l’output ottenuto è identico all’output atteso dall’oracolo. 

Un test viene considerato **Failed** se, dato un input al sistema, l’output ottenuto è diverso dall’output atteso dall’oracolo. 

## **5 - Approccio di testing** 

5.1 - Testing di unità 

Attraverso il white-box testing, verrà eseguita la fase di testing di unità allo scopo di individuare il maggior numero possibile di fault. Tutti i risultati ottenuti dal testing dovranno essere riportati in un documento apposito. 

Le tecnologie utilizzate in questa fase sono: **Mochito** e **Junit** 

## **6 - Test case** 

Per sviluppare i test case, è stato scelto l’uso del metodo category partition. Per ogni funzionalità da testare sono definite due tabelle, una in cui sono identificati i parametri, le categorie e le scelte e una in cui sono rappresentati i test frame. 

### 6.1 - Gestione Scoreboard 

#### 6.1.1 - Filtraggio scoreboard per categoria 

|**Identificat**|**iivo: TC_GS_1**|
|---|---|
|**Caso d’us**|**o: UC_GS_2**|
|**Requisito funz**|**ionale: RF_GS_2**|
|**Attore princip**<br>**Precondizioni: Il volontario ha eff**<br>**il sistema mostra la**<br>**Parametro:**<br>**Formato: X={“Ann**|**ale: Volontario**<br>**ettuato l'accesso alla piattaforma e**<br>**Scoreboard generale.**<br>**Azione utente**<br>**ulla”, “Conferma”}**|
|**Nome Categoria**|**Scelte categoria**|
|Comando [CM]|1. CM == "Annulla" [single]<br>2. CM == "Conferma"<br>[PROPERTY_CM_OK]|
|**Parametro: Sel**|**ezione Categoria**|
|**Formato: Valore dall’elenco {Allu**|**vioni, Terremoti, Incendi…} o nullo**|
|**Nome Categoria**|**Scelte categoria**|
|Selezione [SEL]|1. Nessuna categoria<br>selezionata (null) [if<br>PROPERTY_CM_OK]  [error]<br>2. Categoria selezionata [if<br>PROPERTY_CM_OK]<br>[PROPERTY_SEL_OK]|



|**Condizione d'ambiente: Errore di Sistema**|
|---|
|**Formato: Booleano (simulazione fallimento connessione/query)**|
|**Nome Categoria**<br>**Scelte categoria**|
|Eccezione [ERR]<br>1. ERR==true (Errore<br>tecnico) [if<br>PROPERTY_SEL_OK]<br>[error]<br>2. ERR==false (Nessun<br>errore) [if<br>PROPERTY_SEL_OK]<br>[PROPERTY_ERR_OK]|
|**Condizione d'ambiente: Punteggi nel Database per la Categoria**|
|**Formato: [0-9]+ (Intero>=0)**|
|**Nome Categoria**<br>**Scelte categoria**|
|Quantità Punteggi [QP]<br>1. QP==0 (Nessun<br>volontario visibile con<br>punti) [if<br>PROPERTY_ERR_OK]<br>2. QP>0 (Almeno un<br>volontario visibile con<br>punti) [if<br>PROPERTY_ERR_OK]|



|**Test Case ID**|**Test Frame**|**Oracolo**|
|---|---|---|
|TC_GS_1_1|CM1|Il sistema chiude il<br>modulo di filtraggio<br>senza applicare il filtro<br>e mantiene<br>visualizzata la classifica<br>generale.|
|TC_GS_1_2|CM2, SEL1|Il sistema evidenzia il<br>campo «Categoria» e<br>richiede al volontario<br>di selezionare una<br>categoria. Il filtro non<br>viene applicato.|



|TC_GS_1_3|CM2, SEL2, ERR1|Il sistema mostra un<br>messaggio di errore e<br>mantiene visualizzata<br>la classifica generale,<br>senza applicare il filtro.|
|---|---|---|
|TC_GS_1_4|CM2, SEL2, ERR2, QP1|Il sistema applica il<br>filtro e mostra una<br>classifica vuota,<br>accompagnata da un<br>messaggio<br>informativo.|
|TC_GS_1_5|CM2, SEL2, ERR2, QP2|Il sistema applica il<br>filtro e mostra<br>esclusivamente i<br>volontari visibili nella<br>Scoreboard che hanno<br>accumulato punti nella<br>categoria selezionata,<br>ordinandoli in ordine<br>decrescente rispetto ai<br>punteggi ottenuti in<br>tale categoria.|



6.2 - Gestione Need 

6.2.1 - Filtraggio Need per Categoria e per distanza 

**TC_GN1 Parametro: Selezione Categoria Formato: Valore dall'elenco {Alluvioni, Terremoti, Incendi, ...} o nullo** 

|**Nome Categoria**<br>**Scelte categoria**|
|---|
|Selezione [SEL]<br>1. Nessuna categoria selezionata<br>(null)<br>2. Categoria selezionata<br>[PROPERTY_SEL_OK]|
|**Parametro: Inserimento Distanza massima**<br>**Formato: ^-?\d+([.,]\d+)?$ oppure campo vuoto**|
|**Nome Categoria**<br>**Scelte categoria**|
|Formato [FD]<br>1. Campo vuoto<br>2. Formato non rispettato [error]<br>3. Formato rispettato<br>[PROPERTY_FD_OK]|
|Valore [VD]<br>1. VD <= 0 [error]<br>2. VD > 0 [PROPERTY_VD_OK]|
|<br>**Parametro: Azione utente**<br>**Formato: X = {"Annulla", "Applica filtri"}**<br> <br>|
|**Nome Categoria**<br>**Scelte categoria**|
|Comando [CM]<br>1. CM == "Annulla" [error]<br>2. CM == "Applica filtri"<br>[PROPERTY_CM_OK]|
|**Parametro: Need nel Database che soddisfano i criteri**|
|**Formato: [0-9]+ (Intero >= 0)**|
|**Nome Categoria**<br>**Scelte categoria**|
|Quantità Need [QN]<br>1. QN == 0 (Nessun Need trovato)<br>[PROPERTY_QN1_OK]<br>2. QN > 0 (Almeno un Need trovato)<br>[PROPERTY_QN2_OK]<br>**Parametro: Errore di Sistema**|



|**Formato: Booleano (simulazi**|**one fallimento connessione/query)**|
|---|---|
|**Nome Categoria**|**Scelte categoria**|
|Eccezione [ERR]|1. ERR == true (Errore tecnico)<br>[error]<br>2. ERR == false (Nessun errore)<br>[PROPERTY_ERR_OK]|



|**Test Case ID**|**Test frame**|**Esito**|
|---|---|---|
|TC_GN1_1|CM1|errore: filtraggio<br>annullato|
|TC_GN1_2|CM2, SEL1, FD1|errore: nessun<br>parametro inserito|
|TC_GN1_3|CM2, SEL2, FD2|errore: formato<br>distanza non rispettato|
|TC_GN1_4|CM2, SEL2, FD3, VD1|errore: distanza minore<br>o uguale a 0|
|TC_GN1_5|CM2, SEL2, FD3, VD2,<br>ERR1|errore: fallimento<br>elaborazione filtro|
|TC_GN1_6|CM2, SEL2, FD3, VD2,<br>ERR2, QN1|corretto (nessun Need<br>trovato, messaggio<br>informativo)|
|TC_GN1_7|CM2, SEL2, FD1, ERR2,<br>QN2|corretto (lista filtrata<br>per sola categoria)|
|TC_GN1_8|CM2, SEL1, FD3, VD2,<br>ERR2, QN2|corretto (lista filtrata<br>per sola distanza)|
|TC_GN1_9|CM2, SEL2, FD3, VD2,<br>ERR2, QN2|corretto (lista filtrata<br>per categoria e<br>distanza)|



#### 6.2.2 - Pubblicazione Need 



<!-- Start of picture text -->
TC_GN2<br>Parametro: Azione utente modulo<br>Nome Categoria  Scelte categoria<br>1. Annulla [single]<br>Comando [CM]<br>2. Avanti [property Avanti]<br>Parametro: Emergenza<br>Formato: X = {Lista di Emergenze relative all’ente}<br>Nome Categoria  Scelte categoria<br>1. VC non in X [error]<br>Valore [VE]<br>2. VC in X [PROPERTY_VE_OK]<br>Parametro: Nome<br>Formato: ^[A-Za-z]{2,}(?:\s+[A-Za-z]+)*$<br>Nome Categoria  Scelte categoria<br>1. Formato non rispettato<br>[error]<br>Formato [FN]<br>2. Formato rispettato<br>[FN_PROPERTY_OK]<br>1. LN < 2 [error]<br>2. LN > 40[error]<br>Lunghezza [LN]<br>3. 2 <= LN <=<br>40[LN_PROPRETY_OK]<br>Parametro: Indirizzo<br>Formato: ^[A-Za-zÀ-ÿ\s]+ \d+,\s\d+\s[A-Za-zÀ-ÿ\s]{2,}$<br>Nome Categoria  Scelte categoria<br>1.  Formato non rispettato<br>[error]<br>Formato [FI]<br>2. Formato rispettato<br>[FI_PROPERTY_OK]<br><!-- End of picture text -->



<!-- Start of picture text -->
1.  LCAP != 5 [error]<br>Lunghezza [LCAP]  2.  LCAP == 5<br>[LCAP_PROPERTY_OK]<br>1.  LI < 15 [error]<br>2.  LI > 255 [error]<br>Lunghezza [LI]<br>3. LI >=15 AND LI <=255<br>[LI_PROPERTY_OK]<br>Parametro: Descrizione<br>Formato: ^[\s\S]{,256}+$<br>Nome Categoria  Scelte categoria<br>1. LD < 1 [error]<br>2. LD > 256[error]<br>Lunghezza [LD]  3. 1 <= LN <=<br>256[LD_PROPRETY_OK<br>]<br>Parametro: Gravità<br>Formato: X = {bassa, media, alta}<br>Nome Categoria  Scelte categoria<br>1. VG not in X [error]<br>Valore [VG]<br>2. VG in X [VG_PROPERTY_OK]<br>Parametro: Competenze richieste<br>Formato: X = {Primo soccorso, Mantenimento calma sotto stress,<br>etc…}<br>Nome Categoria  Scelte categoria<br>1. VC not in X [error]<br>Valore [VC]<br>2. VC in X [FC_PROPERTY_OK]<br>Parametro: Mezzi e attrezzature necessari<br>Formato: X = {Automobili, camion, etc…}<br>Nome Categoria  Scelte categoria<br>1. VM not in X [error]<br>Valore [VM]<br>2. VM in X [FM_PROPERTY_OK]<br>Parametro: Numero volontari richiesti<br><!-- End of picture text -->



<!-- Start of picture text -->
Formato: ([1-9]?\d|100)<br>Nome Categoria  Scelte categoria<br>1. (VV<1 OR VV >100) ==<br>true [error]<br>Valore [VV]  2. (VB>=1 AND VB <=100)<br>== true<br>[VV_PROPERTY_OK]<br>Parametro: CAP dell’indirizzo<br>Formato: 5 cifre presenti nella tabella zona_cap<br>Nome Categoria  Scelte categoria<br>1. CAP non presente<br>nell'elenco [error]<br>Esistenza [EC]  2. CAP presente<br>nell'elenco<br>[EC_PROPERTY_OK]<br>Parametro: Azione sul riepilogo<br>Nome Categoria  Scelte categoria<br>1. Indietro [if DatiValidi]<br>2. Pubblica Need [if<br>Comando [CR]  DatiValidi] [property<br>PubblicazioneConferm<br>ata<br>Parametro: Salvataggio<br>Nome Categoria  Scelte categoria<br>1. Salvataggio fallito [if<br>PubblicazioneConferm<br>ata] [error]<br>Esito [ES]<br>2. Salvataggio riuscito [if<br>PubblicazioneConferm<br>ata]<br><!-- End of picture text -->

|**Test Case ID**|**Test frame**|**Esito**|
|---|---|---|
|TC_GN2_1|CM1|Il sistema chiude il|



|||modulo senza salvare i<br>dati e mostra la<br>sezione <Needs>|
|---|---|---|
|TC_GN2_2|CM2, VE1|errore: emergenza non<br>presente nella lista<br>delle emergenze<br>gestite dal pubblico<br>amminstratore.|
|TC_GN2_3|CM2,VE2,FN1|errore: formato nome<br>non rispettato|
|TC_GN2_4|CM2,VE2,FN2,LN1|errore: nome troppo<br>breve|
|TC_GN2_5|CM2, VE2,FN2,LN2|errore: nome troppo<br>lungo|
|TC_GN2_6|CM2, VE2,FN2,LN3,FI1|errore: formato<br>indirizzo non rispettato|
|TC_GN2_7|CM2,VE2,FN2,LN3,FI2,L<br>CAP1|errore: lunghezza CAP<br>non rispettata|
|TC_GN2_8|CM2,VE2,FN2,LN3,FI2,L<br>CAP2,LI1|errore: indirizzo troppo<br>corto|
|TC_GN2_9|CM2,VE2,FN2,LN3,FI2,L<br>CAP2,LI2|errore: indirizzo troppo<br>lungo|
|TC_GN2_10|CM2,VE2,FN2,LN3,FI2,L<br>CAP2,LI3,LD1|errore: descrizione<br>troppo corta|
|TC_GN2_11|CM2,VE2,FN2,LN3,FI2,L<br>CAP2,LI3,LD2|errore: descrizione<br>troppo lunga|
|TC_GN2_12|CM2,VE2,FN2,LN3,FI2,L<br>CAP2,LI3,LD3,VG1|errore: gravità non<br>presente nell’elenco|
|TC_GN2_13|CM2,VE2,FN2,LN3,FI2,L<br>CAP2,LI3,LD3,VG2,VC1|errore: competenza<br>non presente<br>nell’elenco|
|TC_GN2_14|CM2,VE2,FN2,LN3,FI2,L<br>CAP2,LI3,LD3,VG2,VC2,<br>VM1|errore: mezzo non<br>presente nell’elenco|
|TC_GN2_15|CM2,VE2,FN2,LN3,FI2,L<br>CAP2,LI3,LD3,VG2,VC2,|errore: il valore dei<br>volontari richiesti è|



||VM2,VV1|minore di 1 o maggiore<br>di 100|
|---|---|---|
|TC_GN2_16|CM2,VE2,FN2,LN3,FI2,L<br>CAP2,LI3,LD3,VG2,VC2,<br>VM2,VV2,EC1|errore: CAP non<br>presente nell'elenco|
|TC_GN2_17|CM2,VE2,FN2,LN3,FI2,L<br>CAP2,LI3,LD3,VG2,VC2,<br>VM2,VV2, EC2,CR1|Ritorno al modulo in<br>seguito alla selezione<br>del pulsante “indietro.”<br>Nessun Need viene<br>pubblicato.|
|TC_GN2_18|CM2,VE2,FN2,LN3,FI2,L<br>CAP2,LI3,LD3,VG2,VC2,<br>VM2,VV2, EC2,CR2,ES1|errore: il salvataggio<br>del Need è fallito.|
|TC_GN2_19|CM2,VE2,FN2,LN3,FI2,L<br>CAP2,LI3,LD3,VG2,VC2,<br>VM2,VV2, EC2,CR2,ES2|corretto: il Need viene<br>pubblicato.|



6.2.3 - Modifica Need 

|**Pa**<br>**Form**<br>|**TC_GN3**<br>**rametro: Azione utente**<br>**ato: X ={"Annulla", "Avanti"}**<br>|
|---|---|
|**Nome Categoria**|**Scelte categoria**|
|Comando [CM]|CM == "Annulla" [single]<br>CM == "Avanti"[propertyPROPERTY_CM_OK]|
|**Fo**<br>**Nome Categoria**|**Parametro: Nome**<br>**rmato: ^[A-Za-zÀ-ÿ\s]+$**<br>**Scelte categoria**|
|Lunghezza [LN]|LN < 2 [if PROPERTY_CM_OK] [error]<br>LN > 60 [if PROPERTY_CM_OK] [error]<br>2 <= LN <= 60 [if PROPERTY_CM_OK] [property<br>PROPERTY_LN_OK]|
|Formato [FN]|Formato non rispettato [if PROPERTY_LN_OK]<br>[error]<br>Formato rispettato [if PROPERTY_LN_OK]<br>[propertyPROPERTY_FN_OK]|
|**Parametro:**|**Indirizzo del luogo dell’intervento**|



|**Formato: ^[A-Z**|**a-zÀ-ÿ\s]+ \d+,\s\d+\s[A-Za-zÀ-ÿ\s]{2,}$ **|
|---|---|
|**Nome Categoria**|**Scelte categoria**|
|Lunghezza [LI]|LI < 15 [if PROPERTY_FN_OK] [error]<br>LI > 255 [if PROPERTY_FN_OK] [error]<br>15 <= LI <= 255 [if PROPERTY_FN_OK] [property<br>PROPERTY_LI_OK]|
|Formato [FI]|Formato non rispettato [if PROPERTY_LI_OK]<br>[error]<br>Formato rispettato [if PROPERTY_LI_OK]<br>[property PROPERTY_FI_OK]|
|Lunghezza CAP [LCAP]|LCAP != 5 [if PROPERTY_FI_OK] [error]<br>LCAP == 5 [if PROPERTY_FI_OK] [property<br>PROPERTY_LCAP_OK]|
|<br>**Nome Categoria**|**Parametro: Descrizione**<br>**Formato: ^[\s\S]+$**<br>**Scelte categoria**|
|Lunghezza [LD]|LD == 0 [if PROPERTY_LCAP_OK] [error]<br>LD > 256 [if PROPERTY_LCAP_OK] [error]<br>1 <= LD <= 256 [if PROPERTY_LCAP_OK]<br>[property PROPERTY_LD_OK]|
|**Format**<br>**Nome Categoria**|<br>**Parametro: Gravità**<br>**o: X = {"bassa", "media", "alta"}**<br>**Scelte categoria**|
|Valore [VG]|Campo vuoto [if PROPERTY_LD_OK] [error]<br>Valore presente ma non in X [if<br>PROPERTY_LD_OK] [error]<br>VG in X [if PROPERTY_LD_OK] [property<br>PROPERTY_VG_OK]|
|**Param**<br>**Formato: X = {Primo s**<br>**Nome Categoria**|**etro: Competenze richieste**<br>**occorso, Mantenimento calma sotto stress,**<br>**Lavoro di squadra, …}**<br>**Scelte categoria**|
|Quantità [QC]|QC == 0 (Nessuna competenza selezionata) [if<br>PROPERTY_VG_OK] [error]<br>QC == 1 (Unica competenza selezionata) [if<br>PROPERTY_VG_OK] [property<br>PROPERTY_QC_OK]<br>QC > 1 (Multiple competenze selezionate) [if<br>PROPERTY_VG_OK] [property<br>PROPERTY_QC_OK]|



||Almeno una competenza non in X [if|
|---|---|
|Valore [VC]|PROPERTY_QC_OK] [error]<br>Tutte le competenze in X [if<br>PROPERTY_QC_OK] [property<br>PROPERTY_VC_OK]|
|**Paramet**<br>|**ro: Mezzi e attrezzature necessari**<br>|
|**Formato: X = {Automo**<br>**Nome Categoria**|**bili, Camion, Sacchi di sabbia, Motopompe, …}**<br>**Scelte categoria**|
|Quantità [QM]|QM == 0 (Nessun mezzo selezionato) [if<br>PROPERTY_VC_OK] [property<br>PROPERTY_VM_OK]<br>QM == 1 (Unico mezzo selezionato) [if<br>PROPERTY_VC_OK] [property<br>PROPERTY_QM_PRESENT]<br>QM > 1 (Multipli mezzi selezionati) [if<br>PROPERTY_VC_OK] [property<br>PROPERTY_QM_PRESENT]|
|Valore [VM]|Almeno un mezzo non in X [if<br>PROPERTY_QM_PRESENT] [error]<br>Tutti i mezzi in X [if PROPERTY_QM_PRESENT]<br>[propertyPROPERTY_VM_OK]|
|**Condizione d’a**<br>**For**<br>**Nome Categoria**|**mbiente: Volontarigià assegnati al Need**<br>**mato: ^([0-9]|[1-9][0-9]|100)$ **<br>**Scelte categoria**|
|Quantità [QA]|n == 0 (Nessun volontario assegnato) [if<br>PROPERTY_VM_OK] [property<br>PROPERTY_QA0_OK]<br>n > 0 (Almeno un volontario assegnato) [if<br>PROPERTY_VM_OK] [property<br>PROPERTY_QA_OK]|
|**Param**|**etro: Numero volontari richiesti**<br>**Formato: ^-?\d+$**|
|**Nome Categoria**|**Scelte categoria**|
||Formato non rispettato [if PROPERTY_VM_OK]<br>[error]|
|Formato [FV]|Formato numerico intero rispettato [if<br>PROPERTY_VM_OK] [property<br>PROPERTY_FV_OK]|



|Valore [VV]|VV < 1 [if PROPERTY_FV_OK] [error]<br>VV > 100 [if PROPERTY_FV_OK] [error]<br>1 <= VV < n [if PROPERTY_FV_OK and<br>PROPERTY_QA_OK] [error]<br>VV == n (1 <= VV <= 100) [if PROPERTY_FV_OK<br>and PROPERTY_QA_OK] [property<br>PROPERTY_VV_OK]<br>n < VV <= 100 (VV >= 1) [if PROPERTY_FV_OK]<br>[property PROPERTY_VV_OK]|
|---|---|
|**Pa**<br>**Formato: 5**|**rametro: CAP dell'indirizzo**<br>**cifre presenti nella tabella zona_cap**|
|**Nome Categoria**|**Scelte categoria**|
|Esistenza [EC]|1. CAP non presente nell'elenco [if<br>PROPERTY_VV_OK] [error]<br>2. CAP presente nell'elenco [if<br>PROPERTY_VV_OK] [property<br>PROPERTY_EC_OK]|
|**Par**<br>**Formato: X**<br>**Nome Categoria**|**ametro: Azione sul riepilogo **<br>**={"Indietro", "Conferma modifiche"}**<br>**Scelte categoria**|
|Conferma [CF]|CF == "Indietro" [if PROPERTY_EC_OK] [single]<br>CF == "Conferma modifiche" [if<br>PROPERTY_EC_OK] [property<br>PROPERTY_CF_OK]|
|**Condizio**<br>**Formato: Boolea**|**ne d’ambiente: Errore di Sistema**<br>**no(fallimento salvataggio/connessione)**|
|**Nome Categoria**|**Scelte categoria**|
|Eccezione [ERR]|ERR == true [if PROPERTY_CF_OK] [error]<br>ERR == false [if PROPERTY_CF_OK] [property<br>PROPERTY_ERR_OK]|



|**Test Case ID**|**Test frame**|**Esito**|
|---|---|---|
|||corretto (modifica annullata,|
|TC_GN3_1|CM1|ritorno alla lista dei Need<br>attivi senza salvare)|
|TC_GN3_2|CM2, LN1|errore: nome troppo breve<br>(LN < 2)|



|TC_GN3_3|CM2, LN2|errore: nome troppo lungo<br>(LN > 60)|
|---|---|---|
|TC_GN3_4|CM2, LN3, FN1|errore: formato nome non<br>rispettato|
|TC_GN3_5|CM2, LN3, FN2, LI1|errore: indirizzo troppo corto<br>(LI < 15)|
|TC_GN3_6|CM2, LN3, FN2, LI2|errore: indirizzo troppo<br>lungo(LI > 255)|
|TC_GN3_7|CM2, LN3, FN2, LI3, FI1|errore: formato indirizzo non<br>rispettato|
|TC_GN3_8|CM2, LN3, FN2, LI3, FI2,<br>LCAP1|errore: lunghezza CAP<br>diversa da 5 cifre|
|TC_GN3_9|CM2, LN3, FN2, LI3, FI2,<br>LCAP2, LD1|errore: campo descrizione<br>vuoto|
|TC_GN3_10|CM2, LN3, FN2, LI3, FI2,<br>LCAP2, LD2|errore: descrizione troppo<br>lunga (LD > 256)|
|TC_GN3_11|CM2, LN3, FN2, LI3, FI2,<br>LCAP2, LD3, VG1|errore: gravità non<br>selezionata|
|TC_GN3_12|CM2, LN3, FN2, LI3, FI2,<br>LCAP2, LD3, VG2|errore: gravità non presente<br>nell’elenco|
|TC_GN3_13|CM2, LN3, FN2, LI3, FI2,<br>LCAP2, LD3, VG3, QC1|errore: nessuna competenza<br>richiesta selezionata|
|TC_GN3_14|CM2, LN3, FN2, LI3, FI2,<br>LCAP2, LD3, VG3, QC3, VC1|errore: almeno una<br>competenza richiesta non<br>presente nell’elenco|
|TC_GN3_15|CM2, LN3, FN2, LI3, FI2,<br>LCAP2, LD3, VG3, QC2,<br>VC2, QM1, QA2, FV2, VV5,<br>EC2, CF2, ERR2|corretto (modifica riuscita<br>senza mezzi o attrezzature<br>necessari, stato "aperto")|
|TC_GN3_16|CM2, LN3, FN2, LI3, FI2,<br>LCAP2, LD3, VG3, QC2,<br>VC2, QM3, VM1|errore: almeno un mezzo o<br>attrezzatura non presente<br>nell’elenco|
|TC_GN3_17|CM2, LN3, FN2, LI3, FI2,<br>LCAP2, LD3, VG3, QC2,<br>VC2, QM2, VM2, QA2, FV1|errore: formato numero<br>volontari richiesti non<br>rispettato|
|TC_GN3_18|CM2, LN3, FN2, LI3, FI2,<br>LCAP2, LD3, VG3, QC2,<br>VC2, QM2, VM2, QA1, FV2,<br>VV1|errore: numero volontari<br>richiesti inferiore a 1 (VV < 1)|



|TC_GN3_19|CM2, LN3, FN2, LI3, FI2,<br>LCAP2, LD3, VG3, QC2,<br>VC2, QM2, VM2, QA2, FV2,<br>VV2|errore: numero volontari<br>richiesti superiore a 100 (VV<br>> 100)|
|---|---|---|
|TC_GN3_20|CM2, LN3, FN2, LI3, FI2,<br>LCAP2, LD3, VG3, QC2,<br>VC2, QM2, VM2, QA2, FV2,<br>VV3|errore: numero volontari<br>richiesti inferiore ai volontari<br>già assegnati (VV < n)|
|TC_GN3_21|CM2, LN3, FN2, LI3, FI2,<br>LCAP2, LD3, VG3, QC2,<br>VC2, QM2, VM2, QA2, FV2,<br>VV5, EC2,  CF1|corretto (ritorno al modulo<br>conservando le modifiche<br>inserite)|
|TC_GN3_22|CM2, LN3, FN2, LI3, FI2,<br>LCAP2, LD3, VG3, QC2,<br>VC2, QM2, VM2, QA2, FV2,<br>VV5, EC2, CF2, ERR1|errore: fallimento<br>salvataggio modifiche|
|TC_GN3_23|CM2, LN3, FN2, LI3, FI2,<br>LCAP2, LD3, VG3, QC2,<br>VC2, QM2, VM2, QA1, FV2,<br>VV5, EC2, CF2, ERR2|corretto (modifica completa<br>di tutti i campi con n == 0<br>assegnati, stato "aperto")|
|TC_GN3_24|CM2, LN3, FN2, LI3, FI2,<br>LCAP2, LD3, VG3, QC2,<br>VC2, QM2, VM2, QA2, FV2,<br>VV4, EC2,  CF2, ERR2|corretto (modifica con VV ==<br>n, copertura n/n e stato<br>"coperto")|
|TC_GN3_25|CM2, LN3, FN2, LI3, FI2,<br>LCAP2, LD3, VG3, QC3,<br>VC2, QM3, VM2, QA2, FV2,<br>VV5, EC2, CF2, ERR2|corretto (modifica con<br>multipli mezzi/competenze<br>e VV > n, stato "aperto")|
|TC_GN3_26|CM2, LN3, FN2, LI3, FI2,<br>LCAP2, LD3, VG3, QC2,<br>VC2, QM2, VM2, QA2, FV2,<br>VV5, EC1|errore: CAP non presente<br>nell'elenco|



#### 6.2.4 - Chiusura Need 



<!-- Start of picture text -->
TC_GN6<br>Parametro: Conteggio Volontari con Checkout<br>Formato: integer<br>Nome Categoria  Scelte categoria<br>1. QCO != n [error]<br>Quantità [QCO]  2. QCO == n<br>[QCO_PROPERTY_OK]<br>Parametro: Azione di Conferma dell’utente<br>Formato: X = {Conferma, Annulla}<br>Nome Categoria  Scelte categoria<br>1. ACU == Annulla [error]<br>Conferma [ACU]  2. ACU == Conferma<br>[ACU_PROPERTY_OK]<br>Condizione d’Ambiente: Fallimento chiusura<br><!-- End of picture text -->



<!-- Start of picture text -->
Formato: Booleano (simulazione fallimento chiusura)<br>Nome Categoria  Scelte categoria<br>1. FC == TRUE [error]<br>Chiusura [FC]  2. FC == FALSE<br>[FC_PROPERTY_OK]<br>Parametro: Assegnazione punti in base alla gravità<br>Formato: X = {Bassa, Media, Alta}<br>Nome Categoria  Scelte categoria<br>1. GV non appartenente a<br>X [error]<br>2. GV == Bassa<br>[GV_PROPERTY_LOW]<br>Gravità [GV]<br>3. GV == Media<br>[GV_PROPERTY_AVER<br>AGE]<br>4. GV == Alta<br>[GV_PROPERTY_HIGH]<br><!-- End of picture text -->

_Nota: per “n” si intende il numero di volontari assegnati al need in questione._ 

|**Test Case ID**|**Test frame**|**Esito**|
|---|---|---|
|TC_GN6_1|QCO1|Errore: il numero di<br>volontari che hanno<br>effettuato il check in è<br>diverso dal numero di<br>volontari assegnati al<br>need che hanno<br>effettuato il checkout.|
|TC_GN6_2|QCO2, ACU1|Errore: l’utente ha<br>cliccato “annulla” sulla<br>schermata di conferma|
|TC_GN6_3|QCO2, ACU2, FC1|Errore: vi è stato un<br>errore di sistema nella|



|||chiusura|
|---|---|---|
|TC_GN6_4|QCO2, ACU2, FC2, GV1|Errore: il valore di<br>gravità non è tra quelli<br>segnati|
|TC_GN6_5|QCO2, ACU2, FC2, GV2|Corretto: il need viene<br>chiuso correttamente e<br>ai volontari vengono<br>assegnati 10 punti|
|TC_GN6_6|QCO2, ACU2, FC2, GV3|Corretto: il need viene<br>chiuso correttamente e<br>ai volontari vengono<br>assegnati 20 punti|
|TC_GN6_7|QCO2, ACU2, FC2, GV4|Corretto: il need viene<br>chiuso correttamente e<br>ai volontari vengono<br>assegnati 30 punti|



6.3 - Gestione Profili 

6.3.1 - Login Volontario 

**TC_GPR** 

**Parametro: Email** 

**Formato: ^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}$** 

|**Nome Categoria**|**Scelte categoria**|
|---|---|
|Formato[FE]|1. Formato non rispettato [error]<br>2. Formato rispettato<br>[PROPERTY_FE_OK]|
|Lunghezza[LE]|1. LE < 6 [error]<br>2. LE > 254 [error]<br>3. 6 <= LE <= 254<br>[PROPERTY_LE_OK]|
|Esistenza[EE]|1. E-mail non associata a un<br>volontario registrato [error]<br>2. E-mail associata a un volontario<br>registrato [PROPERTY_EE_OK]|
|**Parame**|**tro: Password**|
|**Formato: Stringa alfanum**|**erica e caratteri speciali (^[\S]+$)**|
|Lunghezza [LP]|1. LP < 8 [error]<br>2. LP > 64 [error]<br>3. 8 <= LP <= 64<br>[PROPERTY_LP_OK]|
|Corrispondenza [CP]|1. Password non corrispondente<br>all'e-mail inserita [error]<br>2. Password corrispondente all'e-<br>mail inserita [PROPERTY_CP_OK]|



|**Test Case ID**|**Test frame**|**Esito**|
|---|---|---|
|TC_GPR_1|FE1|errore: formato e-mail non<br>rispettato|
|TC_GPR_2|FE2, LE1|errore: e-mail troppo corta|
|TC_GPR_3|FE2, LE2|errore: e-mail troppo lunga|



|TC_GPR_4|FE2, LE3, LP1|errore: password troppo corta|
|---|---|---|
|TC_GPR_5|FE2, LE3, LP2|errore: password troppo lunga|
|TC_GPR_6|FE2, LE3, LP3, EE1|errore: credenziali errate|
|TC_GPR_7|FE2, LE3, LP3, EE2, CP1|errore: credenziali errate|
|TC_GPR_8|FE2, LE3, LP3, EE2, CP2|corretto (autenticazione<br>riuscita e reindirizzamento<br>all'area personale)|



