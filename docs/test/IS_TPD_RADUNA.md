# RADUNA

## TEST PLAN DOCUMENT

## Revision History

| Data | Versione | Descrizione | Autori |
| ----- | ----- | ----- | ----- |
| 28/11/2026 | 0.1 | Aggiunta dei capitoli 1, 2, 3, 4, 6. Prima stesura dei test case 6.2.4, 6.2.2 e 6.1.1. | EM, CA, RB |
| 29/11/2026 | 0.2 | Seconda stesura del test case 6.2.2 | EM |
| 29/11/2026 | 0.3 | Prima stesura del test case 6.3.1 | GDC |
| 29/11/2026 | 0.4 | Prima stesura del test case 6.2.1 | FS |
| 30/11/2026 | 0.5 | Aggiunta del test case 6.2.3 | SS |
| 01/12/2026 | 0.6 | Stesura del capitolo 5 | EM |

## Team Members

| Nome | Ruolo | Acronimo | Contatti |
| ----- | ----- | ----- | ----- |
| Carmine Amato | Team Member, gestione backend | CA | C.AMATO43@STUDENTI.UNISA.IT |
| Raffaele Barbaro | Team Member, gestione frontend | RB | R.BARBARO2@STUDENTI.UNISA.IT |
| Giuseppe Di Capua | Team Member | GDC | G.DICAPUA18@STUDENTI.UNISA.IT |
| Simone Soldà | Team Member | SS | S.SOLDA1@STUDENTI.UNISA.IT |
| Francesco Sannella | Team Member, gestione frontend | FS | F.SANNELLA@STUDENTI.UNISA.IT |
| Enrico Marrazzo | Team Member, gestione backend/database | EM | E.MARRAZZO6@STUDENTI.UNISA.IT |

## Sommario

* **REVISION HISTORY**

* **TEAM MEMBERS**

* **SOMMARIO**

* **1 - Introduzione**

* **2 - Riferimenti agli altri documenti**

* **3 - Feature da testare/da non testare**

* **4 - Criterio Passed/Failed**

* **5 - Approccio di testing**

  * 5.1 - Testing di unità

* **6 - Test case**

  * 6.1 - Gestione Scoreboard

    * 6.1.1 - Filtraggio scoreboard per categoria

  * 6.2 - Gestione Need

    * 6.2.1 - Filtraggio Need per Categoria e per distanza

    * 6.2.2 - Pubblicazione Need

    * 6.2.3 - Modifica Need

    * 6.2.4 - Chiusura Need

  * 6.3 - Gestione Profili

    * 6.3.1 - Login Volontario

# 1 - Introduzione

Raduna è una piattaforma progettata per coordinare in modo tempestivo, ordinato e sicuro i cittadini volontari e i mezzi a loro disposizione durante calamità naturali ed emergenze ambientali caricate dai pubblici amministratori appartenenti agli enti preposti alle gestioni delle stesse (Comuni, Protezione Civile ed enti del terzo settore). Per raggiungere questi obiettivi, la piattaforma consente ai Volontari registrati di visualizzare i Need e candidarsi ad essi; i pubblici amministratori, d’altro canto, potranno aggiungere e modificare le emergenze e Need, con la possibilità di approvare le candidature dei volontari e di chiudere un Need una volta confermato il suo corretto avvenimento da parte dei Volontari.

Questo documento ha l’obiettivo di descrivere e analizzare le attività di Testing per questa piattaforma. A seguire, saranno descritte le strategie di testing adottate, quali funzionalità saranno testate e gli strumenti scelti per la rilevazione degli errori. Le attività di testing riguarderanno le seguenti gestioni:

* Gestione Scoreboard (GS)

* Gestione Need (GN)

* Gestione Profili (GPR)

# 2 - Relazione con gli altri documenti

Nella tabella a seguire sono presenti tutti gli altri artefatti di documentazione relativi alla piattaforma Raduna a cui si farà riferimento in questo documento.

| Nome | Riferimento |
| ----- | ----- |
| IS_RADUNA_SOW | Nessun riferimento a questo documento. |
| IS_RAD_RADUNA | I test case presenti nel Test Plan sono definiti in base ai requisiti funzionali individuati nel RAD. |
| IS_SDD_RADUNA | I test case presenti nel Test Plan devono rispettare la suddivisione in sottosistemi definita nell’SDD. |
| IS_ODD_RADUNA | Nessun riferimento a questo documento. |

# 3 - Feature da testare/da non testare

In questo capitolo sono elencate tutte le funzionalità su cui si effettuerà il testing:

* **Gestione Scoreboard**

  * Filtraggio scoreboard per categoria

* **Gestione Need**

  * Filtraggio Need per Categoria e per distanza

  * Pubblicazione Need

  * Modifica Need

  * Chiusura Need

* **Gestione Profili**

  * Login Volontario

Le funzionalità di cui non si andrà a effettuare il testing riguardano requisiti funzionali di bassa o media priorità, e in generale i requisiti non riguardanti le descrizioni dettagliate degli use case definiti nel RAD.

# 4 - Criterio Passed/Failed

L’esito di un test case viene determinato confrontando il risultato ottenuto con quello atteso, anche definito oracolo, in base ai requisiti.

* Un test viene considerato **Passed** se, dato un input al sistema, l’output ottenuto è identico all’output atteso dall’oracolo.

* Un test viene considerato **Failed** se, dato un input al sistema, l’output ottenuto è diverso all’output atteso dall’oracolo.

# 5 - Approccio di testing

## 5.1 - Testing di unità

Attraverso il white-box testing, verrà eseguita la fase di testing di unità allo scopo di individuare il maggior numero possibile di fault. Tutti i risultati ottenuti dal testing dovranno essere riportati in un documento apposito.

Le tecnologie utilizzate in questa fase sono: **Mockito** e **JUnit**.

# 6 - Test case

Per sviluppare i test case, è stato scelto l’uso del metodo *category partition*. Per ogni funzionalità da testare sono definite due tabelle: una in cui sono identificati i parametri, le categorie e le scelte e una in cui sono rappresentati i test frame.

> **Nota:** Nella stesura dei test case, è stata presa la scelta di rappresentare i parametri nei test frame seguendo il loro rispettivo ordine rispetto alla stesura nella test suite. Alla presenza di parametri mancanti (facilmente osservabile, per esempio, nei primi test case riferenti a ogni test suite), è da ammettere implicitamente la loro presenza con i valori che non causino errori.

## 6.1 - Gestione Scoreboard

### 6.1.1 - Filtraggio scoreboard per categoria

* **Identificativo:** TC_GS_1

* **Caso d’uso:** UC_GS_2

* **Requisito funzionale:** RF_GS_2

* **Attore principale:** Volontario

* **Precondizioni:** Il volontario ha effettuato l'accesso alla piattaforma e il sistema mostra la Scoreboard generale.

#### Categorie e Scelte

* **Parametro: Azione utente**

  * **Formato:** $X = \{\text{"Annulla"}, \text{"Conferma"}\}$

  | Nome Categoria | Scelte categoria |
  | ----- | ----- |
  | Comando [CM] | 1. `CM == "Annulla"` `[single]`<br>2. `CM == "Conferma"` `[PROPERTY_CM_OK]` |

* **Parametro: Selezione Categoria**

  * **Formato:** Valore dall’elenco `{Alluvioni, Terremoti, Incendi, …}` o nullo

  | Nome Categoria | Scelte categoria |
  | ----- | ----- |
  | Selezione [SEL] | 1. Nessuna categoria selezionata (`null`) `[if PROPERTY_CM_OK]` `[error]`<br>2. Categoria selezionata `[if PROPERTY_CM_OK]` `[PROPERTY_SEL_OK]` |

* **Condizione d'ambiente: Errore di Sistema**

  * **Formato:** Booleano (simulazione fallimento connessione/query)

  | Nome Categoria | Scelte categoria |
  | ----- | ----- |
  | Eccezione [ERR] | 1. `ERR == true` (Errore tecnico) `[if PROPERTY_SEL_OK]` `[error]`<br>2. `ERR == false` (Nessun errore) `[if PROPERTY_SEL_OK]` `[PROPERTY_ERR_OK]` |

* **Condizione d'ambiente: Punteggi nel Database per la Categoria**

  * **Formato:** `[0-9]+` ($\text{Intero} \ge 0$)

  | Nome Categoria | Scelte categoria |
  | ----- | ----- |
  | Quantità Punteggi [QP] | 1. $QP = 0$ (Nessun volontario visibile con punti) `[if PROPERTY_ERR_OK]`<br>2. $QP > 0$ (Almeno un volontario visibile con punti) `[if PROPERTY_ERR_OK]` |

#### Test Frame

| Test Case ID | Test Frame | Oracolo |
| ----- | ----- | ----- |
| TC_GS_1_1 | CM1 | Il sistema chiude il modulo di filtraggio senza applicare il filtro e mantiene visualizzata la classifica generale. |
| TC_GS_1_2 | CM2, SEL1 | Il sistema evidenzia il campo «Categoria» e richiede al volontario di selezionare una categoria. Il filtro non viene applicato. |
| TC_GS_1_3 | CM2, SEL2, ERR1 | Il sistema mostra un messaggio di errore e mantiene visualizzata la classifica generale, senza applicare il filtro. |
| TC_GS_1_4 | CM2, SEL2, ERR2, QP1 | Il sistema applica il filtro e mostra una classifica vuota, accompagnata da un messaggio informativo. |
| TC_GS_1_5 | CM2, SEL2, ERR2, QP2 | Il sistema applica il filtro e mostra esclusivamente i volontari visibili nella Scoreboard che hanno accumulato punti nella categoria selezionata, ordinandoli in ordine decrescente rispetto ai punteggi ottenuti in tale categoria. |

## 6.2 - Gestione Need

### 6.2.1 - Filtraggio Need per Categoria e per distanza (`TC_GN1`)

#### Categorie e Scelte

* **Parametro: Selezione Categoria**

  * **Formato:** Valore dall'elenco `{Alluvioni, Terremoti, Incendi, ...}` o nullo

  | Nome Categoria | Scelte categoria |
  | ----- | ----- |
  | Selezione [SEL] | 1. Nessuna categoria selezionata (`null`)<br>2. Categoria selezionata `[PROPERTY_SEL_OK]` |

* **Parametro: Inserimento Distanza massima**

  * **Formato:** `^-?\d+([.,]\d+)?$` oppure campo vuoto

  | Nome Categoria | Scelte categoria |
  | ----- | ----- |
  | Formato [FD] | 1. Campo vuoto<br>2. Formato non rispettato `[error]`<br>3. Formato rispettato `[PROPERTY_FD_OK]` |
  | Valore [VD] | 1. $VD \le 0$ `[error]`<br>2. $VD > 0$ `[PROPERTY_VD_OK]` |

* **Parametro: Azione utente**

  * **Formato:** $X = \{\text{"Annulla"}, \text{"Applica filtri"}\}$

  | Nome Categoria | Scelte categoria |
  | ----- | ----- |
  | Comando [CM] | 1. `CM == "Annulla"` `[error]`<br>2. `CM == "Applica filtri"` `[PROPERTY_CM_OK]` |

* **Parametro: Need nel Database che soddisfano i criteri**

  * **Formato:** `[0-9]+` ($\text{Intero} \ge 0$)

  | Nome Categoria | Scelte categoria |
  | ----- | ----- |
  | Quantità Need [QN] | 1. $QN = 0$ (Nessun Need trovato) `[PROPERTY_QN1_OK]`<br>2. $QN > 0$ (Almeno un Need trovato) `[PROPERTY_QN2_OK]` |

* **Parametro: Errore di Sistema**

  * **Formato:** Booleano (simulazione fallimento connessione/query)

  | Nome Categoria | Scelte categoria |
  | ----- | ----- |
  | Eccezione [ERR] | 1. `ERR == true` (Errore tecnico) `[error]`<br>2. `ERR == false` (Nessun errore) `[PROPERTY_ERR_OK]` |

#### Test Frame

| Test Case ID | Test frame | Esito |
| ----- | ----- | ----- |
| TC_GN1_1 | CM1 | errore: filtraggio annullato |
| TC_GN1_2 | CM2, SEL1, FD1 | errore: nessun parametro inserito |
| TC_GN1_3 | CM2, SEL2, FD2 | errore: formato distanza non rispettato |
| TC_GN1_4 | CM2, SEL2, FD3, VD1 | errore: distanza minore o uguale a 0 |
| TC_GN1_5 | CM2, SEL2, FD3, VD2, ERR1 | errore: fallimento elaborazione filtro |
| TC_GN1_6 | CM2, SEL2, FD3, VD2, ERR2, QN1 | corretto (nessun Need trovato, messaggio informativo) |
| TC_GN1_7 | CM2, SEL2, FD1, ERR2, QN2 | corretto (lista filtrata per sola categoria) |
| TC_GN1_8 | CM2, SEL1, FD3, VD2, ERR2, QN2 | corretto (lista filtrata per sola distanza) |
| TC_GN1_9 | CM2, SEL2, FD3, VD2, ERR2, QN2 | corretto (lista filtrata per categoria e distanza) |

### 6.2.2 - Pubblicazione Need (`TC_GN2`)

#### Categorie e Scelte

* **Parametro: Azione utente modulo**

  | Nome Categoria | Scelte categoria |
  | ----- | ----- |
  | Comando [CM] | 1. Annulla `[single]`<br>2. Avanti `[property Avanti]` |

* **Parametro: Emergenza**

  * **Formato:** $X = \{\text{Lista di Emergenze relative all’ente}\}$

  | Nome Categoria | Scelte categoria |
  | ----- | ----- |
  | Valore [VE] | 1. $VE \notin X$ `[error]`<br>2. $VE \in X$ `[PROPERTY_VE_OK]` |

* **Parametro: Nome**

  * **Formato:** `^[A-Za-z]{2,}(?:\s+[A-Za-z]+)*$`

  | Nome Categoria | Scelte categoria |
  | ----- | ----- |
  | Formato [FN] | 1. Formato non rispettato `[error]`<br>2. Formato rispettato `[FN_PROPERTY_OK]` |
  | Lunghezza [LN] | 1. $LN < 2$ `[error]`<br>2. $LN > 40$ `[error]`<br>3. $2 \le LN \le 40$ `[LN_PROPRETY_OK]` |

* **Parametro: Indirizzo**

  * **Formato:** `^[A-Za-zÀ-ÿ\s]+ \d+,\s\d+\s[A-Za-zÀ-ÿ\s]{2,}$`

  | Nome Categoria | Scelte categoria |
  | ----- | ----- |
  | Formato [FI] | 1. Formato non rispettato `[error]`<br>2. Formato rispettato `[FI_PROPERTY_OK]` |
  | Lunghezza [LCAP] | 1. $LCAP \neq 5$ `[error]`<br>2. $LCAP = 5$ `[LCAP_PROPERTY_OK]` |
  | Lunghezza [LI] | 1. $LI < 15$ `[error]`<br>2. $LI > 255$ `[error]`<br>3. $15 \le LI \le 255$ `[LI_PROPERTY_OK]` |

* **Parametro: Descrizione**

  * **Formato:** `^[\s\S]{,256}+$`

  | Nome Categoria | Scelte categoria |
  | ----- | ----- |
  | Lunghezza [LD] | 1. $LD < 1$ `[error]`<br>2. $LD > 256$ `[error]`<br>3. $1 \le LD \le 256$ `[LD_PROPRETY_OK]` |

* **Parametro: Gravità**

  * **Formato:** $X = \{\text{bassa}, \text{media}, \text{alta}\}$

  | Nome Categoria | Scelte categoria |
  | ----- | ----- |
  | Valore [VG] | 1. $VG \notin X$ `[error]`<br>2. $VG \in X$ `[VG_PROPERTY_OK]` |

* **Parametro: Competenze richieste**

  * **Formato:** $X = \{\text{Primo soccorso}, \text{Mantenimento calma sotto stress}, \text{etc…}\}$

  | Nome Categoria | Scelte categoria |
  | ----- | ----- |
  | Valore [VC] | 1. $VC \notin X$ `[error]`<br>2. $VC \in X$ `[FC_PROPERTY_OK]` |

* **Parametro: Mezzi e attrezzature necessari**

  * **Formato:** $X = \{\text{Automobili}, \text{camion}, \text{etc…}\}$

  | Nome Categoria | Scelte categoria |
  | ----- | ----- |
  | Valore [VM] | 1. $VM \notin X$ `[error]`<br>2. $VM \in X$ `[FM_PROPERTY_OK]` |

* **Parametro: Numero volontari richiesti**

  * **Formato:** `([1-9]?\d|100)`

  | Nome Categoria | Scelte categoria |
  | ----- | ----- |
  | Valore [VV] | 1. $(VV < 1 \lor VV > 100) = \text{true}$ `[error]`<br>2. $(VV \ge 1 \land VV \le 100) = \text{true}$ `[VV_PROPERTY_OK]` |

* **Parametro: CAP dell’indirizzo**

  * **Formato:** 5 cifre presenti nella tabella `zona_cap`

  | Nome Categoria | Scelte categoria |
  | ----- | ----- |
  | Esistenza [EC] | 1. CAP non presente nell'elenco `[error]`<br>2. CAP presente nell'elenco `[EC_PROPERTY_OK]` |

* **Parametro: Azione sul riepilogo**

  | Nome Categoria | Scelte categoria |
  | ----- | ----- |
  | Comando [CR] | 1. Indietro `[if DatiValidi]`<br>2. Pubblica Need `[if DatiValidi]` `[property PubblicazioneConfermata]` |

* **Parametro: Salvataggio**

  | Nome Categoria | Scelte categoria |
  | ----- | ----- |
  | Esito [ES] | 1. Salvataggio fallito `[if PubblicazioneConfermata]` `[error]`<br>2. Salvataggio riuscito `[if PubblicazioneConfermata]` |

#### Test Frame

| Test Case ID | Test frame | Esito |
| ----- | ----- | ----- |
| TC_GN2_1 | CM1 | Il sistema chiude il modulo senza salvare i dati e mostra la sezione `<Needs>` |
| TC_GN2_2 | CM2, VE1 | errore: emergenza non presente nella lista delle emergenze gestite dal pubblico amministratore. |
| TC_GN2_3 | CM2, VE2, FN1 | errore: formato nome non rispettato |
| TC_GN2_4 | CM2, VE2, FN2, LN1 | errore: nome troppo breve |
| TC_GN2_5 | CM2, VE2, FN2, LN2 | errore: nome troppo lungo |
| TC_GN2_6 | CM2, VE2, FN2, LN3, FI1 | errore: formato indirizzo non rispettato |
| TC_GN2_7 | CM2, VE2, FN2, LN3, FI2, LCAP1 | errore: lunghezza CAP non rispettata |
| TC_GN2_8 | CM2, VE2, FN2, LN3, FI2, LCAP2, LI1 | errore: indirizzo troppo corto |
| TC_GN2_9 | CM2, VE2, FN2, LN3, FI2, LCAP2, LI2 | errore: indirizzo troppo lungo |
| TC_GN2_10 | CM2, VE2, FN2, LN3, FI2, LCAP2, LI3, LD1 | errore: descrizione troppo corta |
| TC_GN2_11 | CM2, VE2, FN2, LN3, FI2, LCAP2, LI3, LD2 | errore: descrizione troppo lunga |
| TC_GN2_12 | CM2, VE2, FN2, LN3, FI2, LCAP2, LI3, LD3, VG1 | errore: gravità non presente nell’elenco |
| TC_GN2_13 | CM2, VE2, FN2, LN3, FI2, LCAP2, LI3, LD3, VG2, VC1 | errore: competenza non presente nell’elenco |
| TC_GN2_14 | CM2, VE2, FN2, LN3, FI2, LCAP2, LI3, LD3, VG2, VC2, VM1 | errore: mezzo non presente nell’elenco |
| TC_GN2_15 | CM2, VE2, FN2, LN3, FI2, LCAP2, LI3, LD3, VG2, VC2, VM2, VV1 | errore: il valore dei volontari richiesti è minore di 1 o maggiore di 100 |
| TC_GN2_16 | CM2, VE2, FN2, LN3, FI2, LCAP2, LI3, LD3, VG2, VC2, VM2, VV2, EC1 | errore: CAP non presente nell'elenco |
| TC_GN2_17 | CM2, VE2, FN2, LN3, FI2, LCAP2, LI3, LD3, VG2, VC2, VM2, VV2, EC2, CR1 | Ritorno al modulo in seguito alla selezione del pulsante “indietro.” Nessun Need viene pubblicato. |
| TC_GN2_18 | CM2, VE2, FN2, LN3, FI2, LCAP2, LI3, LD3, VG2, VC2, VM2, VV2, EC2, CR2, ES1 | errore: il salvataggio del Need è fallito. |
| TC_GN2_19 | CM2, VE2, FN2, LN3, FI2, LCAP2, LI3, LD3, VG2, VC2, VM2, VV2, EC2, CR2, ES2 | corretto: il Need viene pubblicato. |

### 6.2.3 - Modifica Need (`TC_GN3`)

#### Categorie e Scelte

* **Parametro: Azione utente**

  * **Formato:** $X = \{\text{"Annulla"}, \text{"Avanti"}\}$

  | Nome Categoria | Scelte categoria |
  | ----- | ----- |
  | Comando [CM] | 1. `CM == "Annulla"` `[single]`<br>2. `CM == "Avanti"` `[property PROPERTY_CM_OK]` |

* **Parametro: Nome**

  * **Formato:** `^[A-Za-zÀ-ÿ\s]+$`

  | Nome Categoria | Scelte categoria |
  | ----- | ----- |
  | Lunghezza [LN] | 1. $LN < 2$ `[if PROPERTY_CM_OK]` `[error]`<br>2. $LN > 60$ `[if PROPERTY_CM_OK]` `[error]`<br>3. $2 \le LN \le 60$ `[if PROPERTY_CM_OK]` `[property PROPERTY_LN_OK]` |
  | Formato [FN] | 1. Formato non rispettato `[if PROPERTY_LN_OK]` `[error]`<br>2. Formato rispettato `[if PROPERTY_LN_OK]` `[property PROPERTY_FN_OK]` |

* **Parametro: Indirizzo del luogo dell’intervento**

  * **Formato:** `^[A-Za-zÀ-ÿ\s]+ \d+,\s\d+\s[A-Za-zÀ-ÿ\s]{2,}$`

  | Nome Categoria | Scelte categoria |
  | ----- | ----- |
  | Lunghezza [LI] | 1. $LI < 15$ `[if PROPERTY_FN_OK]` `[error]`<br>2. $LI > 255$ `[if PROPERTY_FN_OK]` `[error]`<br>3. $15 \le LI \le 255$ `[if PROPERTY_FN_OK]` `[property PROPERTY_LI_OK]` |
  | Formato [FI] | 1. Formato non rispettato `[if PROPERTY_LI_OK]` `[error]`<br>2. Formato rispettato `[if PROPERTY_LI_OK]` `[property PROPERTY_FI_OK]` |
  | Lunghezza CAP [LCAP] | 1. $LCAP \neq 5$ `[if PROPERTY_FI_OK]` `[error]`<br>2. $LCAP = 5$ `[if PROPERTY_FI_OK]` `[property PROPERTY_LCAP_OK]` |

* **Parametro: Descrizione**

  * **Formato:** `^[\s\S]+$`

  | Nome Categoria | Scelte categoria |
  | ----- | ----- |
  | Lunghezza [LD] | 1. $LD = 0$ `[if PROPERTY_LCAP_OK]` `[error]`<br>2. $LD > 256$ `[if PROPERTY_LCAP_OK]` `[error]`<br>3. $1 \le LD \le 256$ `[if PROPERTY_LCAP_OK]` `[property PROPERTY_LD_OK]` |

* **Parametro: Gravità**

  * **Formato:** $X = \{\text{"bassa"}, \text{"media"}, \text{"alta"}\}$

  | Nome Categoria | Scelte categoria |
  | ----- | ----- |
  | Valore [VG] | 1. Campo vuoto `[if PROPERTY_LD_OK]` `[error]`<br>2. Valore presente ma non in $X$ `[if PROPERTY_LD_OK]` `[error]`<br>3. $VG \in X$ `[if PROPERTY_LD_OK]` `[property PROPERTY_VG_OK]` |

* **Parametro: Competenze richieste**

  * **Formato:** $X = \{\text{Primo soccorso}, \text{Mantenimento calma sotto stress}, \text{Lavoro di squadra}, \dots\}$

  | Nome Categoria | Scelte categoria |
  | ----- | ----- |
  | Quantità [QC] | 1. $QC = 0$ (Nessuna competenza selezionata) `[if PROPERTY_VG_OK]` `[error]`<br>2. $QC = 1$ (Unica competenza selezionata) `[if PROPERTY_VG_OK]` `[property PROPERTY_QC_OK]`<br>3. $QC > 1$ (Multiple competenze selezionate) `[if PROPERTY_VG_OK]` `[property PROPERTY_QC_OK]` |
  | Valore [VC] | 1. Almeno una competenza non in $X$ `[if PROPERTY_QC_OK]` `[error]`<br>2. Tutte le competenze in $X$ `[if PROPERTY_QC_OK]` `[property PROPERTY_VC_OK]` |

* **Parametro: Mezzi e attrezzature necessari**

  * **Formato:** $X = \{\text{Automobili}, \text{Camion}, \text{Sacchi di sabbia}, \text{Motopompe}, \dots\}$

  | Nome Categoria | Scelte categoria |
  | ----- | ----- |
  | Quantità [QM] | 1. $QM = 0$ (Nessun mezzo selezionato) `[if PROPERTY_VC_OK]` `[property PROPERTY_VM_OK]`<br>2. $QM = 1$ (Unico mezzo selezionato) `[if PROPERTY_VC_OK]` `[property PROPERTY_QM_PRESENT]`<br>3. $QM > 1$ (Multipli mezzi selezionati) `[if PROPERTY_VC_OK]` `[property PROPERTY_QM_PRESENT]` |
  | Valore [VM] | 1. Almeno un mezzo non in $X$ `[if PROPERTY_QM_PRESENT]` `[error]`<br>2. Tutti i mezzi in $X$ `[if PROPERTY_QM_PRESENT]` `[property PROPERTY_VM_OK]` |

* **Condizione d’ambiente: Volontari già assegnati al Need**

  * **Formato:** `^([0-9]|[1-9][0-9]|100)$`

  | Nome Categoria | Scelte categoria |
  | ----- | ----- |
  | Quantità [QA] | 1. $n = 0$ (Nessun volontario assegnato) `[if PROPERTY_VM_OK]` `[property PROPERTY_QA0_OK]`<br>2. $n > 0$ (Almeno un volontario assegnato) `[if PROPERTY_VM_OK]` `[property PROPERTY_QA_OK]` |

* **Parametro: Numero volontari richiesti**

  * **Formato:** `^-?\d+$`

  | Nome Categoria | Scelte categoria |
  | ----- | ----- |
  | Formato [FV] | 1. Formato non rispettato `[if PROPERTY_VM_OK]` `[error]`<br>2. Formato numerico intero rispettato `[if PROPERTY_VM_OK]` `[property PROPERTY_FV_OK]` |
  | Valore [VV] | 1. $VV < 1$ `[if PROPERTY_FV_OK]` `[error]`<br>2. $VV > 100$ `[if PROPERTY_FV_OK]` `[error]`<br>3. $1 \le VV < n$ `[if PROPERTY_FV_OK and PROPERTY_QA_OK]` `[error]`<br>4. $VV = n$ ($1 \le VV \le 100$) `[if PROPERTY_FV_OK and PROPERTY_QA_OK]` `[property PROPERTY_VV_OK]`<br>5. $n < VV \le 100$ ($VV \ge 1$) `[if PROPERTY_FV_OK]` `[property PROPERTY_VV_OK]` |

* **Parametro: CAP dell'indirizzo**

  * **Formato:** 5 cifre presenti nella tabella `zona_cap`

  | Nome Categoria | Scelte categoria |
  | ----- | ----- |
  | Esistenza [EC] | 1. CAP non presente nell'elenco `[if PROPERTY_VV_OK]` `[error]`<br>2. CAP presente nell'elenco `[if PROPERTY_VV_OK]` `[property PROPERTY_EC_OK]` |

* **Parametro: Azione sul riepilogo**

  * **Formato:** $X = \{\text{"Indietro"}, \text{"Conferma modifiche"}\}$

  | Nome Categoria | Scelte categoria |
  | ----- | ----- |
  | Conferma [CF] | 1. `CF == "Indietro"` `[if PROPERTY_EC_OK]` `[single]`<br>2. `CF == "Conferma modifiche"` `[if PROPERTY_EC_OK]` `[property PROPERTY_CF_OK]` |

* **Condizione d’ambiente: Errore di Sistema**

  * **Formato:** Booleano (fallimento salvataggio/connessione)

  | Nome Categoria | Scelte categoria |
  | ----- | ----- |
  | Eccezione [ERR] | 1. `ERR == true` `[if PROPERTY_CF_OK]` `[error]`<br>2. `ERR == false` `[if PROPERTY_CF_OK]` `[property PROPERTY_ERR_OK]` |

#### Test Frame

| Test Case ID | Test frame | Esito |
| ----- | ----- | ----- |
| TC_GN3_1 | CM1 | corretto (modifica annullata, ritorno alla lista dei Need attivi senza salvare) |
| TC_GN3_2 | CM2, LN1 | errore: nome troppo breve ($LN < 2$) |
| TC_GN3_3 | CM2, LN2 | errore: nome troppo lungo ($LN > 60$) |
| TC_GN3_4 | CM2, LN3, FN1 | errore: formato nome non rispettato |
| TC_GN3_5 | CM2, LN3, FN2, LI1 | errore: indirizzo troppo corto ($LI < 15$) |
| TC_GN3_6 | CM2, LN3, FN2, LI2 | errore: indirizzo troppo lungo ($LI > 255$) |
| TC_GN3_7 | CM2, LN3, FN2, LI3, FI1 | errore: formato indirizzo non rispettato |
| TC_GN3_8 | CM2, LN3, FN2, LI3, FI2, LCAP1 | errore: lunghezza CAP diversa da 5 cifre |
| TC_GN3_9 | CM2, LN3, FN2, LI3, FI2, LCAP2, LD1 | errore: campo descrizione vuoto |
| TC_GN3_10 | CM2, LN3, FN2, LI3, FI2, LCAP2, LD2 | errore: descrizione troppo lunga ($LD > 256$) |
| TC_GN3_11 | CM2, LN3, FN2, LI3, FI2, LCAP2, LD3, VG1 | errore: gravità non selezionata |
| TC_GN3_12 | CM2, LN3, FN2, LI3, FI2, LCAP2, LD3, VG2 | errore: gravità non presente nell’elenco |
| TC_GN3_13 | CM2, LN3, FN2, LI3, FI2, LCAP2, LD3, VG3, QC1 | errore: nessuna competenza richiesta selezionata |
| TC_GN3_14 | CM2, LN3, FN2, LI3, FI2, LCAP2, LD3, VG3, QC3, VC1 | errore: almeno una competenza richiesta non presente nell’elenco |
| TC_GN3_15 | CM2, LN3, FN2, LI3, FI2, LCAP2, LD3, VG3, QC2, VC2, QM1, QA2, FV2, VV5, EC2, CF2, ERR2 | corretto (modifica riuscita senza mezzi o attrezzature necessari, stato "aperto") |
| TC_GN3_16 | CM2, LN3, FN2, LI3, FI2, LCAP2, LD3, VG3, QC2, VC2, QM3, VM1 | errore: almeno un mezzo o attrezzatura non presente nell’elenco |
| TC_GN3_17 | CM2, LN3, FN2, LI3, FI2, LCAP2, LD3, VG3, QC2, VC2, QM2, VM2, QA2, FV1 | errore: formato numero volontari richiesti non rispettato |
| TC_GN3_18 | CM2, LN3, FN2, LI3, FI2, LCAP2, LD3, VG3, QC2, VC2, QM2, VM2, QA1, FV2, VV1 | errore: numero volontari richiesti inferiore a 1 ($VV < 1$) |
| TC_GN3_19 | CM2, LN3, FN2, LI3, FI2, LCAP2, LD3, VG3, QC2, VC2, QM2, VM2, QA2, FV2, VV2 | errore: numero volontari richiesti superiore a 100 ($VV > 100$) |
| TC_GN3_20 | CM2, LN3, FN2, LI3, FI2, LCAP2, LD3, VG3, QC2, VC2, QM2, VM2, QA2, FV2, VV3 | errore: numero volontari richiesti inferiore ai volontari già assegnati ($VV < n$) |
| TC_GN3_21 | CM2, LN3, FN2, LI3, FI2, LCAP2, LD3, VG3, QC2, VC2, QM2, VM2, QA2, FV2, VV5, EC2, CF1 | corretto (ritorno al modulo conservando le modifiche inserite) |
| TC_GN3_22 | CM2, LN3, FN2, LI3, FI2, LCAP2, LD3, VG3, QC2, VC2, QM2, VM2, QA2, FV2, VV5, EC2, CF2, ERR1 | errore: fallimento salvataggio modifiche |
| TC_GN3_23 | CM2, LN3, FN2, LI3, FI2, LCAP2, LD3, VG3, QC2, VC2, QM2, VM2, QA1, FV2, VV5, EC2, CF2, ERR2 | corretto (modifica completa di tutti i campi con $n = 0$ assegnati, stato "aperto") |
| TC_GN3_24 | CM2, LN3, FN2, LI3, FI2, LCAP2, LD3, VG3, QC2, VC2, QM2, VM2, QA2, FV2, VV4, EC2, CF2, ERR2 | corretto (modifica con $VV = n$, copertura $n/n$ e stato "coperto") |
| TC_GN3_25 | CM2, LN3, FN2, LI3, FI2, LCAP2, LD3, VG3, QC3, VC2, QM3, VM2, QA2, FV2, VV5, EC2, CF2, ERR2 | corretto (modifica con multipli mezzi/competenze e $VV > n$, stato "aperto") |
| TC_GN3_26 | CM2, LN3, FN2, LI3, FI2, LCAP2, LD3, VG3, QC2, VC2, QM2, VM2, QA2, FV2, VV5, EC1 | errore: CAP non presente nell'elenco |

### 6.2.4 - Chiusura Need (`TC_GN6`)

#### Categorie e Scelte

* **Parametro: Conteggio Volontari con Checkout**

  * **Formato:** integer

  | Nome Categoria | Scelte categoria |
  | ----- | ----- |
  | Quantità [QCO] | 1. $QCO \neq n$ `[error]`<br>2. $QCO = n$ `[QCO_PROPERTY_OK]` |

* **Parametro: Azione di Conferma dell’utente**

  * **Formato:** $X = \{\text{Conferma}, \text{Annulla}\}$

  | Nome Categoria | Scelte categoria |
  | ----- | ----- |
  | Conferma [ACU] | 1. `ACU == Annulla` `[error]`<br>2. `ACU == Conferma` `[ACU_PROPERTY_OK]` |

* **Condizione d’Ambiente: Fallimento chiusura**

  * **Formato:** Booleano (simulazione fallimento chiusura)

  | Nome Categoria | Scelte categoria |
  | ----- | ----- |
  | Chiusura [FC] | 1. `FC == TRUE` `[error]`<br>2. `FC == FALSE` `[FC_PROPERTY_OK]` |

* **Parametro: Assegnazione punti in base alla gravità**

  * **Formato:** $X = \{\text{Bassa}, \text{Media}, \text{Alta}\}$

  | Nome Categoria | Scelte categoria |
  | ----- | ----- |
  | Gravità [GV] | 1. $GV \notin X$ `[error]`<br>2. `GV == Bassa` `[GV_PROPERTY_LOW]`<br>3. `GV == Media` `[GV_PROPERTY_AVERAGE]`<br>4. `GV == Alta` `[GV_PROPERTY_HIGH]` |

> **Nota:** per “$n$” si intende il numero di volontari assegnati al need in questione.

#### Test Frame

| Test Case ID | Test frame | Esito |
| ----- | ----- | ----- |
| TC_GN6_1 | QCO1 | Errore: il numero di volontari che hanno effettuato il check-in è diverso dal numero di volontari assegnati al need che hanno effettuato il checkout. |
| TC_GN6_2 | QCO2, ACU1 | Errore: l’utente ha cliccato “annulla” sulla schermata di conferma |
| TC_GN6_3 | QCO2, ACU2, FC1 | Errore: vi è stato un errore di sistema nella chiusura |
| TC_GN6_4 | QCO2, ACU2, FC2, GV1 | Errore: il valore di gravità non è tra quelli segnati |
| TC_GN6_5 | QCO2, ACU2, FC2, GV2 | Corretto: il need viene chiuso correttamente e ai volontari vengono assegnati 10 punti |
| TC_GN6_6 | QCO2, ACU2, FC2, GV3 | Corretto: il need viene chiuso correttamente e ai volontari vengono assegnati 20 punti |
| TC_GN6_7 | QCO2, ACU2, FC2, GV4 | Corretto: il need viene chiuso correttamente e ai volontari vengono assegnati 30 punti |

## 6.3 - Gestione Profili

### 6.3.1 - Login Volontario (`TC_GPR`)

#### Categorie e Scelte

* **Parametro: Azione utente**

  | Nome Categoria | Scelte categoria |
  | ----- | ----- |
  | Comando [CM] | 1. Torna alla Home `[single]`<br>2. Accedi `[PROPERTY_CM_OK]` |

* **Parametro: Email**

  * **Formato:** `^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}$`

  | Nome Categoria | Scelte categoria |
  | ----- | ----- |
  | Lunghezza [LE] | 1. $LE < 6$ `[if PROPERTY_CM_OK]` `[error]`<br>2. $LE > 254$ `[if PROPERTY_CM_OK]` `[error]`<br>3. $6 \le LE \le 254$ `[if PROPERTY_FE_OK]` `[PROPERTY_LE_OK]` |
  | Formato [FE] | 1. Formato non rispettato `[if PROPERTY_LE_OK]` `[error]`<br>2. Formato rispettato `[if PROPERTY_LE_OK]` `[PROPERTY_FE_OK]` |

* **Parametro: Password**

  * **Formato:** Stringa alfanumerica e caratteri speciali (`^[\S]+$`)

  | Nome Categoria | Scelte categoria |
  | ----- | ----- |
  | Lunghezza [LP] | 1. $LP < 8$ `[if PROPERTY_FE_OK]` `[error]`<br>2. $LP > 64$ `[if PROPERTY_FE_OK]` `[error]`<br>3. $8 \le LP \le 64$ `[if PROPERTY_FE_OK]` `[PROPERTY_LP_OK]` |
  | Formato [FP] | 1. Presenza di caratteri di spaziatura `[if PROPERTY_LP_OK]` `[error]`<br>2. Assenza di caratteri di spaziatura `[if PROPERTY_LP_OK]` `[PROPERTY_FP_OK]` |

* **Parametro: Verifica delle credenziali**

  | Nome Categoria | Scelte categoria |
  | ----- | ----- |
  | Eccezione [ERR] | 1. Errore tecnico durante la verifica `[if PROPERTY_FP_OK]` `[error]`<br>2. Verifica eseguita senza errori tecnici `[if PROPERTY_FP_OK]` `[PROPERTY_ERR_OK]` |

* **Condizione d’ambiente: Volontari registrati**

  * **Formato:** Elenco delle e-mail associate a volontari registrati

  | Nome Categoria | Scelte categoria |
  | ----- | ----- |
  | Esistenza [EE] | 1. E-mail non associata a un volontario registrato `[if PROPERTY_ERR_OK]` `[error]`<br>2. E-mail associata a un volontario registrato `[if PROPERTY_ERR_OK]` `[PROPERTY_EE_OK]` |

* **Condizioni d’ambiente: Credenziali Registrate**

  * **Formato:** Corrispondenza tra password inserita e credenziali registrate

  | Nome Categoria | Scelte categoria |
  | ----- | ----- |
  | Corrispondenza [CP] | 1. Password non corrispondente alle credenziali registrate `[if PROPERTY_EE_OK]` `[error]`<br>2. Password corrispondente alle credenziali registrate `[if PROPERTY_EE_OK]` `[PROPERTY_CP_OK]` |

#### Test Frame

| Test Case ID | Test frame | Esito |
| ----- | ----- | ----- |
| TC_GPR_1 | CM2-LE3-FE1 | errore: formato e-mail non rispettato |
| TC_GPR_2 | CM2-LE1 | errore: e-mail troppo corta |
| TC_GPR_3 | CM2-LE2 | errore: e-mail troppo lunga |
| TC_GPR_4 | CM2-LE3-FE2-LP2 | errore: password troppo corta |
| TC_GPR_5 | CM2-LE3-FE2-LP2 | errore: password troppo lunga |
| TC_GPR_6 | CM2-LE3-FE2-LP3-FP2-ERR2-EE1 | errore: credenziali errate |
| TC_GPR_7 | CM2-LE3-FE2-LP3-FP2-ERR2-CP1 | errore: credenziali errate |
| TC_GPR_8 | CM2-LE3-FE2-LP3--FP2-ERR2-EE2-CP2 | corretto (autenticazione riuscita e reindirizzamento all'area personale) |
| TC_GPR_9 | CM1 | corretto (reindirizzamento alla Home) |
| TC_GPR_10 | CM2-LE3-FE2-LP3-FP2-ERR1 | errore: errore tecnico |
| TC_GPR_11 | CM2-LE3-FP2-LP3-FP1 | errore: formato password non valido |