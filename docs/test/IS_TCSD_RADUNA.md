# RADUNA

## TEST CASE SPECIFICATION DOCUMENT

## Revision History

| Data | Versione | Descrizione | Autori |
| ----- | ----- | ----- | ----- |
| 29/11/2026 | 0.1 | Prima stesura | EM |
| 29/11/2026 | 0.2 | Aggiunto test case 1.3.1 | GDC |
| 29/11/2026 | 0.3 | Prima stesura dei test case 1.2.1 | FS |
| 30/11/2026 | 0.4 | Aggiunti i test case 1.2.3 | SS |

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

* **1 - Test case di sistema**

  * **1.1 - Gestione Scoreboard**

    * 1.1.1 - Filtraggio Scoreboard per Categoria

  * **1.2 - Gestione Need**

    * 1.2.1 - Filtraggio Need per Categoria e per distanza

    * 1.2.2 - Pubblicazione Need

    * 1.2.3 - Modifica Need

    * 1.2.4 - Chiusura Need

  * **1.3 - Gestione Profili**

    * 1.3.1 - Login Volontario

# 1 - Test case di sistema

## 1.1 - Gestione Scoreboard

### 1.1.1 - Filtraggio Scoreboard per Categoria

#### TC_GS_1_1

* **Nome:** TC_GS_1_1

* **Test Frame:** CM1

* **Pre-condizione:** Il Volontario ha effettuato l'accesso alla piattaforma e il Sistema mostra la Scoreboard generale.

* **Flusso degli eventi:**
  Il Volontario interagisce con il comando di filtraggio della Scoreboard. Il sistema mostra un modulo per il filtraggio contenente il campo “Categoria”, con l’elenco delle categorie di emergenza. Il Volontario effettua la seguente scelta:

  | Input | Valore |
  | ----- | ----- |
  | Categoria | (Nessuna selezione) |

  Il Volontario clicca sul pulsante “Annulla”.

* **Oracolo:** Il filtraggio viene annullato. Il sistema chiude il modulo di filtraggio e mantiene visualizzata la classifica generale.

#### TC_GS_1_2

* **Nome:** TC_GS_1_2

* **Test Frame:** CM2, SEL1

* **Pre-condizione:** Il Volontario ha effettuato l'accesso alla piattaforma e il Sistema mostra la Scoreboard generale.

* **Flusso degli eventi:**
  Il Volontario interagisce con il comando di filtraggio della Scoreboard. Il sistema mostra un modulo per il filtraggio contenente il campo “Categoria”, con l’elenco delle categorie di emergenza. Il Volontario effettua la seguente scelta:

  | Input | Valore |
  | ----- | ----- |
  | Categoria | (Nessuna selezione) |

  Il Volontario clicca sul pulsante di conferma.

* **Oracolo:** Il filtraggio non va a buon fine. Il sistema rileva che non è stata selezionata alcuna categoria, evidenzia il campo "Categoria" e chiede di selezionare una categoria.

#### TC_GS_1_3

* **Nome:** TC_GS_1_3

* **Test Frame:** CM2, SEL2, ERR1

* **Pre-condizione:** Il Volontario ha effettuato l'accesso alla piattaforma e il Sistema mostra la Scoreboard generale. La categoria «Incidenti» è presente nell'elenco delle categorie disponibili. Il recupero dei punteggi relativi alla categoria selezionata è predisposto per generare un errore tecnico, senza compromettere la visualizzazione iniziale della Scoreboard generale.

* **Flusso degli eventi:**
  Il Volontario interagisce con il comando di filtraggio della Scoreboard. Il sistema mostra un modulo per il filtraggio contenente il campo “Categoria”, con l’elenco delle categorie di emergenza. Il Volontario effettua la seguente scelta:

  | Input | Valore |
  | ----- | ----- |
  | Categoria | Incidenti |

  Il Volontario clicca sul pulsante di conferma.
  Il Sistema tenta di recuperare i punteggi relativi alla categoria selezionata, ma si verifica l'errore tecnico precedentemente predisposto.

* **Oracolo:** Il Sistema rileva un errore durante il recupero dei punteggi, mostra un messaggio di errore e mantiene visualizzata la classifica generale, senza applicare il filtro richiesto.

#### TC_GS_1_4

* **Nome:** TC_GS_1_4

* **Test Frame:** CM2, SEL2, ERR2, QP1

* **Pre-condizione:** Il Volontario ha effettuato l'accesso alla piattaforma e il Sistema mostra la Scoreboard generale. La categoria «Alluvioni» è presente nell'elenco delle categorie disponibili e il recupero dei punteggi avviene senza errori tecnici. Nel sistema sono presenti i seguenti volontari:

  | Volontario | Visibile nella Scoreboard | Punti Alluvioni | Punti Terremoti |
  | ----- | ----- | ----- | ----- |
  | Volontario A | Sì | 0 | 30 |
  | Volontario B | Sì | 0 | 20 |
  | Volontario C | No | 40 | 0 |

  Nessun altro volontario visibile nella Scoreboard ha accumulato punti nella categoria «Alluvioni».

* **Flusso degli eventi:**

  1. Il Volontario interagisce con il comando di filtraggio della Scoreboard.

  2. Il sistema mostra un modulo per il filtraggio contenente il campo “Categoria”, con l’elenco delle categorie di emergenza.

  3. Il Volontario effettua la seguente scelta:

     | Input | Valore |
     | ----- | ----- |
     | Categoria | Alluvioni |

  4. Il Volontario clicca sul pulsante di conferma.

  5. Il Sistema recupera i punteggi dei volontari visibili nella Scoreboard relativi alla categoria selezionata.

* **Oracolo:** Il Sistema applica il filtro e mostra una classifica vuota, accompagnata da un messaggio informativo, poiché nessun volontario visibile nella Scoreboard ha accumulato punti nella categoria «Alluvioni». Il Volontario C non viene mostrato, nonostante abbia accumulato punti nella categoria selezionata, poiché ha scelto di non comparire nella Scoreboard.

#### TC_GS_1_5

* **Nome:** TC_GS_1_5

* **Test Frame:** CM2, SEL2, ERR2, QP2

* **Pre-condizione:** Il Volontario ha effettuato l'accesso alla piattaforma e il Sistema mostra la Scoreboard generale. La categoria «Terremoti» è presente nell'elenco delle categorie disponibili e il recupero dei punteggi avviene senza errori tecnici. Nel sistema sono presenti i seguenti volontari:

  | Volontario | Visibile nella Scoreboard | Punti Terremoti | Punti Alluvioni | Punti totali |
  | ----- | ----- | ----- | ----- | ----- |
  | Volontario A | Sì | 30 | 0 | 30 |
  | Volontario B | Sì | 20 | 50 | 70 |
  | Volontario C | Sì | 0 | 60 | 60 |
  | Volontario D | No | 40 | 0 | 40 |

  Non sono presenti altri volontari con punteggi rilevanti per il test.

* **Flusso degli eventi:**

  1. Il Volontario interagisce con il comando di filtraggio della Scoreboard.

  2. Il sistema mostra un modulo per il filtraggio contenente il campo “Categoria”, con l’elenco delle categorie di emergenza.

  3. Il Volontario effettua la seguente scelta:

     | Input | Valore |
     | ----- | ----- |
     | Categoria | Terremoti |

  4. Il Volontario clicca sul pulsante di conferma.

  5. Il Sistema verifica la validità della categoria selezionata.

  6. Il Sistema recupera i punteggi dei volontari visibili nella Scoreboard relativi alla categoria «Terremoti».

* **Oracolo:** Il Sistema applica correttamente il filtro e mostra esclusivamente i volontari visibili nella Scoreboard che hanno accumulato punti nella categoria «Terremoti», ordinandoli in ordine decrescente rispetto ai punti ottenuti in tale categoria.
  La classifica risultante è la seguente:

  | Posizione | Volontario | Punteggio |
  | ----- | ----- | ----- |
  | 1 | Volontario A | 30 |
  | 2 | Volontario B | 20 |

  Il Volontario C non viene mostrato, poiché non ha accumulato punti nella categoria selezionata. Il Volontario D non viene mostrato, poiché ha scelto di non comparire nella Scoreboard. I punti accumulati nella categoria «Alluvioni» non influenzano né il punteggio visualizzato né l'ordinamento della classifica filtrata.

## 1.2 - Gestione Need

### 1.2.1 - Filtraggio Need per Categoria e per distanza

#### TC_GN1_1

* **Nome:** TC_GN1_1

* **Test Frame:** CM1

* **Pre-condizione:** Il Volontario ha effettuato l'accesso alla piattaforma e il Sistema mostra la lista dei Need aperti.

* **Flusso degli eventi:**
  Il Volontario interagisce con il comando di filtraggio della lista dei Need. Il sistema mostra un modulo per il filtraggio contenente il campo "Categoria", con l'elenco delle categorie di emergenza, e il campo "Distanza massima (km)". Il Volontario effettua la seguente scelta:

  | Input | Valore |
  | ----- | ----- |
  | Categoria | Alluvioni |
  | Distanza massima (km) | 15 |

  Il Volontario clicca sul pulsante "Annulla".

* **Oracolo:** Il filtraggio non va a buon fine. Il sistema chiude il modulo di filtraggio e mantiene visualizzata la lista dei Need aperti.

#### TC_GN1_2

* **Nome:** TC_GN1_2

* **Test Frame:** CM2, SEL1, FD1

* **Pre-condizione:** Il Volontario ha effettuato l'accesso alla piattaforma e il Sistema mostra la lista dei Need aperti.

* **Flusso degli eventi:**
  Il Volontario interagisce con il comando di filtraggio della lista dei Need. Il sistema mostra un modulo per il filtraggio contenente il campo "Categoria", con l'elenco delle categorie di emergenza, e il campo "Distanza massima (km)". Il Volontario effettua la seguente scelta:

  | Input | Valore |
  | ----- | ----- |
  | Categoria | (Nessuna selezione) |
  | Distanza massima (km) | (Campo vuoto) |

  Il Volontario clicca sul pulsante "Applica filtri".

* **Oracolo:** Il filtraggio non va a buon fine. Il sistema rileva che non è stato inserito alcun parametro, evidenzia i campi "Categoria" e "Distanza massima (km)" e chiede di inserire almeno un criterio di filtraggio.

#### TC_GN1_3

* **Nome:** TC_GN1_3

* **Test Frame:** CM2, SEL2, FD2

* **Pre-condizione:** Il Volontario ha effettuato l'accesso alla piattaforma e il Sistema mostra la lista dei Need aperti.

* **Flusso degli eventi:**
  Il Volontario interagisce con il comando di filtraggio della lista dei Need. Il sistema mostra un modulo per il filtraggio contenente il campo "Categoria", con l'elenco delle categorie di emergenza, e il campo "Distanza massima (km)". Il Volontario effettua la seguente scelta:

  | Input | Valore |
  | ----- | ----- |
  | Categoria | Alluvioni |
  | Distanza massima (km) | quindici |

  Il Volontario clicca sul pulsante "Applica filtri".

* **Oracolo:** Il filtraggio non va a buon fine. Il sistema rileva che la distanza inserita non è un valore numerico, evidenzia il campo "Distanza massima (km)" e chiede la correzione del dato.

#### TC_GN1_4

* **Nome:** TC_GN1_4

* **Test Frame:** CM2, SEL2, FD3, VD1

* **Pre-condizione:** Il Volontario ha effettuato l'accesso alla piattaforma e il Sistema mostra la lista dei Need aperti.

* **Flusso degli eventi:**
  Il Volontario interagisce con il comando di filtraggio della lista dei Need. Il sistema mostra un modulo per il filtraggio contenente il campo "Categoria", con l'elenco delle categorie di emergenza, e il campo "Distanza massima (km)". Il Volontario effettua la seguente scelta:

  | Input | Valore |
  | ----- | ----- |
  | Categoria | Alluvioni |
  | Distanza massima (km) | \-5 |

  Il Volontario clicca sul pulsante "Applica filtri".

* **Oracolo:** Il filtraggio non va a buon fine. Il sistema rileva che la distanza inserita è minore o uguale a 0, evidenzia il campo "Distanza massima (km)" e chiede la correzione del dato.

#### TC_GN1_5

* **Nome:** TC_GN1_5

* **Test Frame:** CM2, SEL2, FD3, VD2, ERR1

* **Pre-condizione:** Il Volontario ha effettuato l'accesso alla piattaforma e il Sistema mostra la lista dei Need aperti.

* **Flusso degli eventi:**
  Il Volontario interagisce con il comando di filtraggio della lista dei Need. Il sistema mostra un modulo per il filtraggio contenente il campo "Categoria", con l'elenco delle categorie di emergenza, e il campo "Distanza massima (km)". Il Volontario effettua la seguente scelta:

  | Input | Valore |
  | ----- | ----- |
  | Categoria | Alluvioni |
  | Distanza massima (km) | 15 |

  Il Volontario clicca sul pulsante "Applica filtri".
  Il sistema tenta di recuperare i Need ma genera un errore tecnico (es. errore di connessione al database).

* **Oracolo:** Il filtraggio non va a buon fine. Il sistema rileva un errore durante il recupero dei Need, mostra un messaggio di errore che invita il Volontario a riprovare più tardi e mantiene visualizzata la lista dei Need aperti.

#### TC_GN1_6

* **Nome:** TC_GN1_6

* **Test Frame:** CM2, SEL2, FD3, VD2, ERR2, QN1

* **Pre-condizione:** Il Volontario ha effettuato l'accesso alla piattaforma e il Sistema mostra la lista dei Need aperti. La posizione di riferimento del Volontario è "Via Roma 10, 47035 Gambettola". Nel sistema sono presenti i seguenti Need aperti: "Svuotamento cantine via Emilia" (Alluvioni, Via Emilia 100, 47039 Savignano sul Rubicone, 5 km); "Soccorso esondazione fiume Savio" (Alluvioni, Via Savio 20, 47023 Cesena, 8 km); "Rimozione detriti Forlimpopoli" (Alluvioni, Via Roma 5, 47034 Forlimpopoli, 19 km); "Presidio antincendio Mercato Saraceno" (Incendi, Via Roma 1, 47025 Mercato Saraceno, 19 km).

* **Flusso degli eventi:**
  Il Volontario interagisce con il comando di filtraggio della lista dei Need. Il sistema mostra un modulo per il filtraggio contenente il campo "Categoria", con l'elenco delle categorie di emergenza, e il campo "Distanza massima (km)". Il Volontario effettua la seguente scelta:

  | Input | Valore |
  | ----- | ----- |
  | Categoria | Incendi |
  | Distanza massima (km) | 15 |

  Il Volontario clicca sul pulsante "Applica filtri".

* **Oracolo:** Il filtraggio va a buon fine ma non produce risultati. Il sistema rileva che nessun Need aperto della categoria "Incendi" si trova entro 15 km dalla posizione di riferimento del Volontario. Mostra quindi un messaggio informativo e lascia aperto il modulo di filtraggio, così il Volontario può modificare i parametri.

#### TC_GN1_7

* **Nome:** TC_GN1_7

* **Test Frame:** CM2, SEL2, FD1, ERR2, QN2

* **Pre-condizione:** Il Volontario ha effettuato l'accesso alla piattaforma e il Sistema mostra la lista dei Need aperti. La posizione di riferimento del Volontario è "Via Roma 10, 47035 Gambettola". Nel sistema sono presenti i seguenti Need aperti: "Svuotamento cantine via Emilia" (Alluvioni, Via Emilia 100, 47039 Savignano sul Rubicone, 5 km); "Soccorso esondazione fiume Savio" (Alluvioni, Via Savio 20, 47023 Cesena, 8 km); "Rimozione detriti Forlimpopoli" (Alluvioni, Via Roma 5, 47034 Forlimpopoli, 19 km); "Presidio antincendio Mercato Saraceno" (Incendi, Via Roma 1, 47025 Mercato Saraceno, 19 km).

* **Flusso degli eventi:**
  Il Volontario interagisce con il comando di filtraggio della lista dei Need. Il sistema mostra un modulo per il filtraggio contenente il campo "Categoria", con l'elenco delle categorie di emergenza, e il campo "Distanza massima (km)". Il Volontario effettua la seguente scelta:

  | Input | Valore |
  | ----- | ----- |
  | Categoria | Alluvioni |
  | Distanza massima (km) | (Campo vuoto) |

  Il Volontario clicca sul pulsante "Applica filtri".

* **Oracolo:** Il filtraggio va a buon fine. Il sistema mostra esclusivamente i Need aperti appartenenti a emergenze della categoria "Alluvioni", senza vincoli di distanza.

#### TC_GN1_8

* **Nome:** TC_GN1_8

* **Test Frame:** CM2, SEL1, FD3, VD2, ERR2, QN2

* **Pre-condizione:** Il Volontario ha effettuato l'accesso alla piattaforma e il Sistema mostra la lista dei Need aperti. La posizione di riferimento del Volontario è "Via Roma 10, 47035 Gambettola". Nel sistema sono presenti i seguenti Need aperti: "Svuotamento cantine via Emilia" (Alluvioni, Via Emilia 100, 47039 Savignano sul Rubicone, 5 km); "Soccorso esondazione fiume Savio" (Alluvioni, Via Savio 20, 47023 Cesena, 8 km); "Rimozione detriti Forlimpopoli" (Alluvioni, Via Roma 5, 47034 Forlimpopoli, 19 km); "Presidio antincendio Mercato Saraceno" (Incendi, Via Roma 1, 47025 Mercato Saraceno, 19 km).

* **Flusso degli eventi:**
  Il Volontario interagisce con il comando di filtraggio della lista dei Need. Il sistema mostra un modulo per il filtraggio contenente il campo "Categoria", con l'elenco delle categorie di emergenza, e il campo "Distanza massima (km)". Il Volontario effettua la seguente scelta:

  | Input | Valore |
  | ----- | ----- |
  | Categoria | (Nessuna selezione) |
  | Distanza massima (km) | 15 |

  Il Volontario clicca sul pulsante "Applica filtri".

* **Oracolo:** Il filtraggio va a buon fine. Il sistema mostra esclusivamente i Need aperti, di qualsiasi categoria, che distano non più di 15 km dalla posizione di riferimento indicata nel profilo del Volontario.

#### TC_GN1_9

* **Nome:** TC_GN1_9

* **Test Frame:** CM2, SEL2, FD3, VD2, ERR2, QN2

* **Pre-condizione:** Il Volontario ha effettuato l'accesso alla piattaforma e il Sistema mostra la lista dei Need aperti. La posizione di riferimento del Volontario è "Via Roma 10, 47035 Gambettola". Nel sistema sono presenti i seguenti Need aperti: "Svuotamento cantine via Emilia" (Alluvioni, Via Emilia 100, 47039 Savignano sul Rubicone, 5 km); "Soccorso esondazione fiume Savio" (Alluvioni, Via Savio 20, 47023 Cesena, 8 km); "Rimozione detriti Forlimpopoli" (Alluvioni, Via Roma 5, 47034 Forlimpopoli, 19 km); "Presidio antincendio Mercato Saraceno" (Incendi, Via Roma 1, 47025 Mercato Saraceno, 19 km).

* **Flusso degli eventi:**
  Il Volontario interagisce con il comando di filtraggio della lista dei Need. Il sistema mostra un modulo per il filtraggio contenente il campo "Categoria", con l'elenco delle categorie di emergenza, e il campo "Distanza massima (km)". Il Volontario effettua la seguente scelta:

  | Input | Valore |
  | ----- | ----- |
  | Categoria | Alluvioni |
  | Distanza massima (km) | 15 |

  Il Volontario clicca sul pulsante "Applica filtri".

* **Oracolo:** Il filtraggio va a buon fine. Il sistema mostra esclusivamente i Need aperti appartenenti a emergenze della categoria "Alluvioni" entro 15 km dalla posizione del Volontario: "Svuotamento cantine via Emilia" (5 km) e "Soccorso esondazione fiume Savio" (8 km).

### 1.2.2 - Pubblicazione Need

#### TC_GN2_1

* **Nome:** TC_GN2_1

* **Test Frame:** CM1

* **Pre-condizione:** Il Pubblico amministratore ha effettuato l'accesso alla piattaforma, gestisce almeno un'emergenza attiva e si trova nel modulo di pubblicazione di un nuovo Need.

* **Flusso degli eventi:**
  Il pubblico amministratore ha inserito nel modulo di aggiunta i seguenti input:

  | Input | Valore |
  | ----- | ----- |
  | Emergenza | Esondazione Fiume Savio |
  | Nome | Soccorso Esondazione Fiume Savio |
  | Indirizzo | Via Ragazzena 12, 48015 Cervia |
  | Descrizione | In vista dell’avvenuta esondazione è richiesto supporto |
  | Gravità | Alta |
  | Competenze richieste | Primo soccorso, lavoro di squadra |
  | Mezzi e attrezzature necessari | Sacchi di sabbia, motopompe |
  | Numero volontari richiesti | 5 |

  Il pubblico amministratore clicca sul pulsante “Annulla”.

* **Oracolo:** Il Sistema chiude il modulo senza salvare i dati inseriti e riporta il Pubblico amministratore alla sezione “Needs”. Il Need inserito non viene pubblicato.

#### TC_GN2_2

* **Nome:** TC_GN2_2

* **Test Frame:** CM2, VE1

* **Pre-condizione:** Il pubblico amministratore ha effettuato l'accesso alla piattaforma, si trova nel modulo di pubblicazione di un nuovo Need e gestisce almeno un emergenza attiva salvata sulla piattaforma.
  Circa le emergenze attive, si verifica quanto segue:

  * Emergenza attiva gestita dal pubblico amministratore: Esondazione Fiume Savio

  * Emergenza attiva NON gestita dal pubblico amministratore: Esondazione Fiume Sarno

* **Flusso degli eventi:**
  Il pubblico amministratore ha inserito nel modulo di aggiunta i seguenti input:

  | Input | Valore |
  | ----- | ----- |
  | Emergenza | Esondazione Fiume Sarno |
  | Nome | Soccorso Esondazione Fiume Savio |
  | Indirizzo | Via Ragazzena 12, 48015 Cervia |
  | Descrizione | In vista dell’avvenuta esondazione è richiesto supporto |
  | Gravità | Alta |
  | Competenze richieste | Primo soccorso, lavoro di squadra |
  | Mezzi e attrezzature necessari | Sacchi di sabbia, motopompe |
  | Numero volontari richiesti | 5 |

  Il pubblico amministratore clicca sul pulsante “Avanti”.
  Il sistema verifica la validità dei dati inseriti.

* **Oracolo:** La pubblicazione del Need non prosegue, essendo che l’emergenza selezionata non è gestita dall’ente del pubblico amministratore.

#### TC_GN2_3

* **Nome:** TC_GN2_3

* **Test Frame:** CM2, VE2, FN1

* **Pre-condizione:** Il pubblico amministratore ha effettuato l'accesso alla piattaforma, si trova nel modulo di pubblicazione di un nuovo Need e gestisce almeno un emergenza attiva salvata sulla piattaforma.
  Circa le emergenze attive, si verifica quanto segue:

  * Emergenza attiva gestita dal pubblico amministratore: Esondazione Fiume Savio

  * Emergenza attiva NON gestita dal pubblico amministratore: Esondazione Fiume Sarno

* **Flusso degli eventi:**
  Il pubblico amministratore ha inserito nel modulo di aggiunta i seguenti input:

  | Input | Valore |
  | ----- | ----- |
  | Emergenza | Esondazione Fiume Savio |
  | Nome | Soccorso Esondazione Fiume Savio2 |
  | Indirizzo | Via Ragazzena 12, 48015 Cervia |
  | Descrizione | In vista dell’avvenuta esondazione è richiesto supporto |
  | Gravità | Alta |
  | Competenze richieste | Primo soccorso, lavoro di squadra |
  | Mezzi e attrezzature necessari | Sacchi di sabbia, motopompe |
  | Numero volontari richiesti | 5 |

  Il pubblico amministratore clicca sul pulsante “Avanti”.
  Il sistema verifica la validità dei dati inseriti.

* **Oracolo:** La pubblicazione del Need non prosegue, essendo che il nome del Need non rispetta il formato.

#### TC_GN2_4

* **Nome:** TC_GN2_4

* **Test Frame:** CM2, VE2, FN2, LN1

* **Pre-condizione:** Il pubblico amministratore ha effettuato l'accesso alla piattaforma, si trova nel modulo di pubblicazione di un nuovo Need e gestisce almeno un emergenza attiva salvata sulla piattaforma.
  Circa le emergenze attive, si verifica quanto segue:

  * Emergenza attiva gestita dal pubblico amministratore: Esondazione Fiume Savio

  * Emergenza attiva NON gestita dal pubblico amministratore: Esondazione Fiume Sarno

* **Flusso degli eventi:**
  Il pubblico amministratore ha inserito nel modulo di aggiunta i seguenti input:

  | Input | Valore |
  | ----- | ----- |
  | Emergenza | Esondazione Fiume Savio |
  | Nome | S |
  | Indirizzo | Via Ragazzena 12, 48015 Cervia |
  | Descrizione | In vista dell’avvenuta esondazione è richiesto supporto |
  | Gravità | Alta |
  | Competenze richieste | Primo soccorso, lavoro di squadra |
  | Mezzi e attrezzature necessari | Sacchi di sabbia, motopompe |
  | Numero volontari richiesti | 5 |

  Il pubblico amministratore clicca sul pulsante “Avanti”.
  Il sistema verifica la validità dei dati inseriti.

* **Oracolo:** La pubblicazione del Need non prosegue, essendo che la lunghezza del nome del Need è troppo breve.

#### TC_GN2_5

* **Nome:** TC_GN2_5

* **Test Frame:** CM2, VE2, FN2, LN2

* **Pre-condizione:** Il pubblico amministratore ha effettuato l'accesso alla piattaforma, si trova nel modulo di pubblicazione di un nuovo Need e gestisce almeno un emergenza attiva salvata sulla piattaforma.
  Circa le emergenze attive, si verifica quanto segue:

  * Emergenza attiva gestita dal pubblico amministratore: Esondazione Fiume Savio

  * Emergenza attiva NON gestita dal pubblico amministratore: Esondazione Fiume Sarno

* **Flusso degli eventi:**
  Il pubblico amministratore ha inserito nel modulo di aggiunta i seguenti input:

  | Input | Valore |
  | ----- | ----- |
  | Emergenza | Esondazione Fiume Savio |
  | Nome | Soccorso Esondazione Fiume Savioooooooooooooooo |
  | Indirizzo | Via Ragazzena 12, 48015 Cervia |
  | Descrizione | In vista dell’avvenuta esondazione è richiesto supporto |
  | Gravità | Alta |
  | Competenze richieste | Primo soccorso, lavoro di squadra |
  | Mezzi e attrezzature necessari | Sacchi di sabbia, motopompe |
  | Numero volontari richiesti | 5 |

  Il pubblico amministratore clicca sul pulsante “Avanti”.
  Il sistema verifica la validità dei dati inseriti.

* **Oracolo:** La pubblicazione del Need non prosegue, essendo che il nome del Need è troppo lungo.

#### TC_GN2_6

* **Nome:** TC_GN2_6

* **Test Frame:** CM2, VE2, FN2, LN3, FI1

* **Pre-condizione:** Il pubblico amministratore ha effettuato l'accesso alla piattaforma, si trova nel modulo di pubblicazione di un nuovo Need e gestisce almeno un emergenza attiva salvata sulla piattaforma.
  Circa le emergenze attive, si verifica quanto segue:

  * Emergenza attiva gestita dal pubblico amministratore: Esondazione Fiume Savio

  * Emergenza attiva NON gestita dal pubblico amministratore: Esondazione Fiume Sarno

* **Flusso degli eventi:**
  Il pubblico amministratore ha inserito nel modulo di aggiunta i seguenti input:

  | Input | Valore |
  | ----- | ----- |
  | Emergenza | Esondazione Fiume Savio |
  | Nome | Soccorso Esondazione Fiume Savio |
  | Indirizzo | Via Ragazzena, 48015 Cervia |
  | Descrizione | In vista dell’avvenuta esondazione è richiesto supporto |
  | Gravità | Alta |
  | Competenze richieste | Primo soccorso, lavoro di squadra |
  | Mezzi e attrezzature necessari | Sacchi di sabbia, motopompe |
  | Numero volontari richiesti | 5 |

  Il pubblico amministratore clicca sul pulsante “Avanti”.
  Il sistema verifica la validità dei dati inseriti.

* **Oracolo:** La pubblicazione del Need non prosegue, essendo che il formato dell’indirizzo non è rispettato.

#### TC_GN2_7

* **Nome:** TC_GN2_7

* **Test Frame:** CM2, VE2, FN2, LN3, FI2, LCAP1

* **Pre-condizione:** Il pubblico amministratore ha effettuato l'accesso alla piattaforma, si trova nel modulo di pubblicazione di un nuovo Need e gestisce almeno un emergenza attiva salvata sulla piattaforma.
  Circa le emergenze attive, si verifica quanto segue:

  * Emergenza attiva gestita dal pubblico amministratore: Esondazione Fiume Savio

  * Emergenza attiva NON gestita dal pubblico amministratore: Esondazione Fiume Sarno

* **Flusso degli eventi:**
  Il pubblico amministratore ha inserito nel modulo di aggiunta i seguenti input:

  | Input | Valore |
  | ----- | ----- |
  | Emergenza | Esondazione Fiume Savio |
  | Nome | Soccorso Esondazione Fiume Savio |
  | Indirizzo | Via Ragazzena 12, 4 Cervia |
  | Descrizione | In vista dell’avvenuta esondazione è richiesto supporto |
  | Gravità | Alta |
  | Competenze richieste | Primo soccorso, lavoro di squadra |
  | Mezzi e attrezzature necessari | Sacchi di sabbia, motopompe |
  | Numero volontari richiesti | 5 |

  Il pubblico amministratore clicca sul pulsante “Avanti”.
  Il sistema verifica la validità dei dati inseriti.

* **Oracolo:** La pubblicazione del Need non prosegue, essendo che il CAP dell’indirizzo è troppo corto.

#### TC_GN2_8

* **Nome:** TC_GN2_8

* **Test Frame:** CM2, VE2, FN2, LN3, FI2, LCAP2, LI1

* **Pre-condizione:** Il pubblico amministratore ha effettuato l'accesso alla piattaforma, si trova nel modulo di pubblicazione di un nuovo Need e gestisce almeno un emergenza attiva salvata sulla piattaforma.
  Circa le emergenze attive, si verifica quanto segue:

  * Emergenza attiva gestita dal pubblico amministratore: Esondazione Fiume Savio

  * Emergenza attiva NON gestita dal pubblico amministratore: Esondazione Fiume Sarno

* **Flusso degli eventi:**
  Il pubblico amministratore ha inserito nel modulo di aggiunta i seguenti input:

  | Input | Valore |
  | ----- | ----- |
  | Emergenza | Esondazione Fiume Savio |
  | Nome | Soccorso Esondazione Fiume Savio |
  | Indirizzo | VR 1, 48015 Ce |
  | Descrizione | In vista dell’avvenuta esondazione è richiesto supporto |
  | Gravità | Alta |
  | Competenze richieste | Primo soccorso, lavoro di squadra |
  | Mezzi e attrezzature necessari | Sacchi di sabbia, motopompe |
  | Numero volontari richiesti | 5 |

  Il pubblico amministratore clicca sul pulsante “Avanti”.
  Il sistema verifica la validità dei dati inseriti.

* **Oracolo:** La pubblicazione del Need non prosegue, essendo l’indirizzo è troppo corto.

#### TC_GN2_9

* **Nome:** TC_GN2_9

* **Test Frame:** CM2, VE2, FN2, LN3, FI2, LCAP2, LI2

* **Pre-condizione:** Il pubblico amministratore ha effettuato l'accesso alla piattaforma, si trova nel modulo di pubblicazione di un nuovo Need e gestisce almeno un emergenza attiva salvata sulla piattaforma.
  Circa le emergenze attive, si verifica quanto segue:

  * Emergenza attiva gestita dal pubblico amministratore: Esondazione Fiume Savio

  * Emergenza attiva NON gestita dal pubblico amministratore: Esondazione Fiume Sarno

* **Flusso degli eventi:**
  Il pubblico amministratore ha inserito nel modulo di aggiunta i seguenti input:

  | Input | Valore |
  | ----- | ----- |
  | Emergenza | Esondazione Fiume Savio |
  | Nome | Soccorso Esondazione Fiume Savio |
  | Indirizzo | Via Ragazzenaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa 12, 48015 Cervia |
  | Descrizione | In vista dell’avvenuta esondazione è richiesto supporto |
  | Gravità | Alta |
  | Competenze richieste | Primo soccorso, lavoro di squadra |
  | Mezzi e attrezzature necessari | Sacchi di sabbia, motopompe |
  | Numero volontari richiesti | 5 |

  Il pubblico amministratore clicca sul pulsante “Avanti”.
  Il sistema verifica la validità dei dati inseriti.

* **Oracolo:** La pubblicazione del Need non prosegue, essendo che l’indirizzo è troppo lungo.

#### TC_GN2_10

* **Nome:** TC_GN2_10

* **Test Frame:** CM2, VE2, FN2, LN3, FI2, LCAP2, LI3, LD1

* **Pre-condizione:** Il pubblico amministratore ha effettuato l'accesso alla piattaforma, si trova nel modulo di pubblicazione di un nuovo Need e gestisce almeno un emergenza attiva salvata sulla piattaforma.
  Circa le emergenze attive, si verifica quanto segue:

  * Emergenza attiva gestita dal pubblico amministratore: Esondazione Fiume Savio

  * Emergenza attiva NON gestita dal pubblico amministratore: Esondazione Fiume Sarno

* **Flusso degli eventi:**
  Il pubblico amministratore ha inserito nel modulo di aggiunta i seguenti input:

  | Input | Valore |
  | ----- | ----- |
  | Emergenza | Esondazione Fiume Savio |
  | Nome | Soccorso Esondazione Fiume Savio |
  | Indirizzo | Via Ragazzena 12, 48015 Cervia |
  | Descrizione | *(vuoto)* |
  | Gravità | Alta |
  | Competenze richieste | Primo soccorso, lavoro di squadra |
  | Mezzi e attrezzature necessari | Sacchi di sabbia, motopompe |
  | Numero volontari richiesti | 5 |

  Il pubblico amministratore clicca sul pulsante “Avanti”.
  Il sistema verifica la validità dei dati inseriti.

* **Oracolo:** La pubblicazione del Need non prosegue, essendo che la descrizione è troppo breve.

#### TC_GN2_11

* **Nome:** TC_GN2_11

* **Test Frame:** CM2, VE2, FN2, LN3, FI2, LCAP2, LI3, LD2

* **Pre-condizione:** Il pubblico amministratore ha effettuato l'accesso alla piattaforma, si trova nel modulo di pubblicazione di un nuovo Need e gestisce almeno un emergenza attiva salvata sulla piattaforma.
  Circa le emergenze attive, si verifica quanto segue:

  * Emergenza attiva gestita dal pubblico amministratore: Esondazione Fiume Savio

  * Emergenza attiva NON gestita dal pubblico amministratore: Esondazione Fiume Sarno

* **Flusso degli eventi:**
  Il pubblico amministratore ha inserito nel modulo di aggiunta i seguenti input:

  | Input | Valore |
  | ----- | ----- |
  | Emergenza | Esondazione Fiume Savio |
  | Nome | Soccorso Esondazione Fiume Savio |
  | Indirizzo | Via Ragazzena 12, 48015 Cervia |
  | Descrizione | In vista dell’avvenuta esondazione è richiesto supporto supporto supporto supporto supporto supporto supporto supporto supporto supporto supporto supporto supporto supporto supporto supporto supporto supporto supporto supporto supporto supporto supporto supporto supporto supporto supporto supporto supporto supporto supporto supporto supporto supporto supporto supporto supporto supporto supporto supporto supporto supporto supporto supporto supporto supporto supporto supporto supporto supporto supporto supporto supporto supporto supporto supporto |
  | Gravità | Alta |
  | Competenze richieste | Primo soccorso, lavoro di squadra |
  | Mezzi e attrezzature necessari | Sacchi di sabbia, motopompe |
  | Numero volontari richiesti | 5 |

  Il pubblico amministratore clicca sul pulsante “Avanti”.
  Il sistema verifica la validità dei dati inseriti.

* **Oracolo:** La pubblicazione del Need non prosegue, essendo che la descrizione è troppo lunga.

#### TC_GN2_12

* **Nome:** TC_GN2_12

* **Test Frame:** CM2, VE2, FN2, LN3, FI2, LCAP2, LI3, LD3, VG1

* **Pre-condizione:** Il pubblico amministratore ha effettuato l'accesso alla piattaforma, si trova nel modulo di pubblicazione di un nuovo Need e gestisce almeno un emergenza attiva salvata sulla piattaforma.
  Circa le emergenze attive, si verifica quanto segue:

  * Emergenza attiva gestita dal pubblico amministratore: Esondazione Fiume Savio

  * Emergenza attiva NON gestita dal pubblico amministratore: Esondazione Fiume Sarno

* **Flusso degli eventi:**
  Il pubblico amministratore ha inserito nel modulo di aggiunta i seguenti input:

  | Input | Valore |
  | ----- | ----- |
  | Emergenza | Esondazione Fiume Savio |
  | Nome | Soccorso Esondazione Fiume Savio |
  | Indirizzo | Via Ragazzena 12, 48015 Cervia |
  | Descrizione | In vista dell’avvenuta esondazione è richiesto supporto |
  | Gravità | Gravissima |
  | Competenze richieste | Primo soccorso, lavoro di squadra |
  | Mezzi e attrezzature necessari | Sacchi di sabbia, motopompe |
  | Numero volontari richiesti | 5 |

  Il pubblico amministratore clicca sul pulsante “Avanti”.
  Il sistema verifica la validità dei dati inseriti.

* **Oracolo:** La pubblicazione del Need non prosegue, essendo il valore in gravità non è ammesso.

#### TC_GN2_13

* **Nome:** TC_GN2_13

* **Test Frame:** CM2, VE2, FN2, LN3, FI2, LCAP2, LI3, LD3, VG2, VC1

* **Pre-condizione:** Il pubblico amministratore ha effettuato l'accesso alla piattaforma, si trova nel modulo di pubblicazione di un nuovo Need e gestisce almeno un emergenza attiva salvata sulla piattaforma.
  Circa le emergenze attive, si verifica quanto segue:

  * Emergenza attiva gestita dal pubblico amministratore: Esondazione Fiume Savio

  * Emergenza attiva NON gestita dal pubblico amministratore: Esondazione Fiume Sarno
    Circa le competenze richieste, la competenza “Bravura ai videogiochi” non è presente nell’elenco.

* **Flusso degli eventi:**
  Il pubblico amministratore ha inserito nel modulo di aggiunta i seguenti input:

  | Input | Valore |
  | ----- | ----- |
  | Emergenza | Esondazione Fiume Savio |
  | Nome | Soccorso Esondazione Fiume Savio |
  | Indirizzo | Via Ragazzena 12, 48015 Cervia |
  | Descrizione | In vista dell’avvenuta esondazione è richiesto supporto |
  | Gravità | Alta |
  | Competenze richieste | Bravura ai videogiochi |
  | Mezzi e attrezzature necessari | Sacchi di sabbia, motopompe |
  | Numero volontari richiesti | 5 |

  Il pubblico amministratore clicca sul pulsante “Avanti”.
  Il sistema verifica la validità dei dati inseriti.

* **Oracolo:** La pubblicazione del Need non prosegue, essendo che il valore in competenze richieste non è ammesso.

#### TC_GN2_14

* **Nome:** TC_GN2_14

* **Test Frame:** CM2, VE2, FN2, LN3, FI2, LCAP2, LI3, LD3, VG2, VC2, VM1

* **Pre-condizione:** Il pubblico amministratore ha effettuato l'accesso alla piattaforma, si trova nel modulo di pubblicazione di un nuovo Need e gestisce almeno un emergenza attiva salvata sulla piattaforma.
  Circa le emergenze attive, si verifica quanto segue:

  * Emergenza attiva gestita dal pubblico amministratore: Esondazione Fiume Savio

  * Emergenza attiva NON gestita dal pubblico amministratore: Esondazione Fiume Sarno
    Circa i mezzi richiesti, il mezzo “Astronave” non è presente nell’elenco.

* **Flusso degli eventi:**
  Il pubblico amministratore ha inserito nel modulo di aggiunta i seguenti input:

  | Input | Valore |
  | ----- | ----- |
  | Emergenza | Esondazione Fiume Savio |
  | Nome | Soccorso Esondazione Fiume Savio |
  | Indirizzo | Via Ragazzena 12, 48015 Cervia |
  | Descrizione | In vista dell’avvenuta esondazione è richiesto supporto |
  | Gravità | Alta |
  | Competenze richieste | Primo soccorso, lavoro di squadra |
  | Mezzi e attrezzature necessari | Astronave |
  | Numero volontari richiesti | 5 |

  Il pubblico amministratore clicca sul pulsante “Avanti”.
  Il sistema verifica la validità dei dati inseriti.

* **Oracolo:** La pubblicazione del Need non prosegue, essendo che il valore in mezzi e competenze richiesti non è ammesso.

#### TC_GN2_15

* **Nome:** TC_GN2_15

* **Test Frame:** CM2, VE2, FN2, LN3, FI2, LCAP2, LI3, LD3, VG2, VC2, VM2, VV1

* **Pre-condizione:** Il pubblico amministratore ha effettuato l'accesso alla piattaforma, si trova nel modulo di pubblicazione di un nuovo Need e gestisce almeno un emergenza attiva salvata sulla piattaforma.
  Circa le emergenze attive, si verifica quanto segue:

  * Emergenza attiva gestita dal pubblico amministratore: Esondazione Fiume Savio

  * Emergenza attiva NON gestita dal pubblico amministratore: Esondazione Fiume Sarno

* **Flusso degli eventi:**
  Il pubblico amministratore ha inserito nel modulo di aggiunta i seguenti input:

  | Input | Valore |
  | ----- | ----- |
  | Emergenza | Esondazione Fiume Savio |
  | Nome | Soccorso Esondazione Fiume Savio |
  | Indirizzo | Via Ragazzena 12, 48015 Cervia |
  | Descrizione | In vista dell’avvenuta esondazione è richiesto supporto |
  | Gravità | Alta |
  | Competenze richieste | Primo soccorso, lavoro di squadra |
  | Mezzi e attrezzature necessari | Sacchi di sabbia, motopompe |
  | Numero volontari richiesti | 500 |

  Il pubblico amministratore clicca sul pulsante “Avanti”.
  Il sistema verifica la validità dei dati inseriti.

* **Oracolo:** La pubblicazione del Need non prosegue, essendo che il valore in numero di volontari richiesti non è ammesso.

#### TC_GN2_16

* **Nome:** TC_GN2_16

* **Test Frame:** CM2, VE2, FN2, LN3, FI2, LCAP2, LI3, LD3, VG2, VC2, VM2, VV2, EC1

* **Pre-condizione:** Il pubblico amministratore ha effettuato l'accesso alla piattaforma, si trova nel modulo di pubblicazione di un nuovo Need e gestisce almeno un emergenza attiva salvata sulla piattaforma.
  Circa le emergenze attive, si verifica quanto segue:

  * Emergenza attiva gestita dal pubblico amministratore: Esondazione Fiume Savio

  * Emergenza attiva NON gestita dal pubblico amministratore: Esondazione Fiume Sarno

* **Flusso degli eventi:**
  Il pubblico amministratore ha inserito nel modulo di aggiunta i seguenti input:

  | Input | Valore |
  | ----- | ----- |
  | Emergenza | Esondazione Fiume Savio |
  | Nome | Soccorso Esondazione Fiume Savio |
  | Indirizzo | Via Ragazzena 12, 00000 Cervia |
  | Descrizione | In vista dell’avvenuta esondazione è richiesto supporto |
  | Gravità | Alta |
  | Competenze richieste | Primo soccorso, lavoro di squadra |
  | Mezzi e attrezzature necessari | Sacchi di sabbia, motopompe |
  | Numero volontari richiesti | 5 |

  Il pubblico amministratore clicca sul pulsante “Avanti”.
  Il sistema verifica la validità dei dati inseriti.

* **Oracolo:** La pubblicazione del Need non prosegue, essendo che il CAP indicato non è presente nell'elenco dei CAP.

#### TC_GN2_17

* **Nome:** TC_GN2_17

* **Test Frame:** CM2, VE2, FN2, LN3, FI2, LCAP2, LI3, LD3, VG2, VC2, VM2, VV2, EC2, CR1

* **Pre-condizione:** Il pubblico amministratore ha effettuato l'accesso alla piattaforma, si trova nel modulo di pubblicazione di un nuovo Need e gestisce almeno un emergenza attiva salvata sulla piattaforma.
  Circa le emergenze attive, si verifica quanto segue:

  * Emergenza attiva gestita dal pubblico amministratore: Esondazione Fiume Savio

  * Emergenza attiva NON gestita dal pubblico amministratore: Esondazione Fiume Sarno

* **Flusso degli eventi:**
  Il pubblico amministratore ha inserito nel modulo di aggiunta i seguenti input:

  | Input | Valore |
  | ----- | ----- |
  | Emergenza | Esondazione Fiume Savio |
  | Nome | Soccorso Esondazione Fiume Savio |
  | Indirizzo | Via Ragazzena 12, 48015 Cervia |
  | Descrizione | In vista dell’avvenuta esondazione è richiesto supporto |
  | Gravità | Alta |
  | Competenze richieste | Primo soccorso, lavoro di squadra |
  | Mezzi e attrezzature necessari | Sacchi di sabbia, motopompe |
  | Numero volontari richiesti | 5 |

  Il pubblico amministratore clicca sul pulsante “Avanti”.
  Il sistema verifica la validità dei dati inseriti, mostrando in seguito il riepilogo dei dati inseriti.
  Il pubblico amministratore decide di tornare al modulo e clicca sul pulsante “indietro”.

* **Oracolo:** Il Sistema mostra nuovamente il modulo di pubblicazione del Need, mantenendo tutti i valori precedentemente inseriti e consentendo al Pubblico amministratore di modificarli. Il Need non viene pubblicato.

#### TC_GN2_18

* **Nome:** TC_GN2_18

* **Test Frame:** CM2, VE2, FN2, LN3, FI2, LCAP2, LI3, LD3, VG2, VC2, VM2, VV2, EC2, CR2, ES1

* **Pre-condizione:** Il pubblico amministratore ha effettuato l'accesso alla piattaforma, si trova nel modulo di pubblicazione di un nuovo Need e gestisce almeno un emergenza attiva salvata sulla piattaforma.
  Circa le emergenze attive, si verifica quanto segue:

  * Emergenza attiva gestita dal pubblico amministratore: Esondazione Fiume Savio

  * Emergenza attiva NON gestita dal pubblico amministratore: Esondazione Fiume Sarno

* **Flusso degli eventi:**
  Il pubblico amministratore ha inserito nel modulo di aggiunta i seguenti input:

  | Input | Valore |
  | ----- | ----- |
  | Emergenza | Esondazione Fiume Savio |
  | Nome | Soccorso Esondazione Fiume Savio |
  | Indirizzo | Via Ragazzena 12, 48015 Cervia |
  | Descrizione | In vista dell’avvenuta esondazione è richiesto supporto |
  | Gravità | Alta |
  | Competenze richieste | Primo soccorso, lavoro di squadra |
  | Mezzi e attrezzature necessari | Sacchi di sabbia, motopompe |
  | Numero volontari richiesti | 5 |

  Il pubblico amministratore clicca sul pulsante “Avanti”.
  Il sistema verifica la validità dei dati inseriti, mostrando in seguito il riepilogo dei dati inseriti.
  Il pubblico amministratore preme su “Pubblica Need”.
  Si verifica un errore imprevisto da parte del sistema.

* **Oracolo:** Il Sistema rileva un errore durante il salvataggio, mostra un messaggio di errore e informa il Pubblico amministratore che il Need non è stato pubblicato. Il nuovo Need non risulta salvato né visibile ai volontari.

#### TC_GN2_19

* **Nome:** TC_GN2_19

* **Test Frame:** CM2, VE2, FN2, LN3, FI2, LCAP2, LI3, LD3, VG2, VC2, VM2, VV2, EC2, CR2, ES2

* **Pre-condizione:** Il pubblico amministratore ha effettuato l'accesso alla piattaforma, si trova nel modulo di pubblicazione di un nuovo Need e gestisce almeno un emergenza attiva salvata sulla piattaforma.
  Circa le emergenze attive, si verifica quanto segue:

  * Emergenza attiva gestita dal pubblico amministratore: Esondazione Fiume Savio

  * Emergenza attiva NON gestita dal pubblico amministratore: Esondazione Fiume Sarno

* **Flusso degli eventi:**
  Il pubblico amministratore ha inserito nel modulo di aggiunta i seguenti input:

  | Input | Valore |
  | ----- | ----- |
  | Emergenza | Esondazione Fiume Savio |
  | Nome | Soccorso Esondazione Fiume Savio |
  | Indirizzo | Via Ragazzena 12, 48015 Cervia |
  | Descrizione | In vista dell’avvenuta esondazione è richiesto supporto |
  | Gravità | Alta |
  | Competenze richieste | Primo soccorso, lavoro di squadra |
  | Mezzi e attrezzature necessari | Sacchi di sabbia, motopompe |
  | Numero volontari richiesti | 5 |

  Il pubblico amministratore clicca sul pulsante “Avanti”.
  Il Sistema mostra il riepilogo delle informazioni, insieme ai pulsanti «Pubblica Need» e «Indietro».
  Il Pubblico amministratore verifica le informazioni e clicca sul pulsante «Pubblica Need».

* **Oracolo:** La pubblicazione del Need procede e va a buon fine.

### 1.2.3 - Modifica Need

#### TC_GN3_1

* **Nome:** TC_GN3_1

* **Test Frame:** CM1

* **Pre-condizione:** Il Pubblico Amministratore è autenticato e si trova nel modulo precompilato di modifica del Need attivo “Sgombero fango via Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n = 10 volontari già assegnati su 10, stato “coperto” e tutti i campi precompilati con valori validi).

* **Flusso degli eventi:**
  Il Pubblico Amministratore modifica nel modulo precompilato il seguente campo:

  | Input | Valore |
  | ----- | ----- |
  | Nome | Sgombero fango urgente |

  Il Pubblico Amministratore clicca sul pulsante “Annulla”.

* **Oracolo:** La modifica del Need viene annullata. Il sistema chiude il modulo senza salvare le modifiche effettuate, mantiene inalterati i dati del Need e mostra la lista dei Need attivi.

#### TC_GN3_2

* **Nome:** TC_GN3_2

* **Test Frame:** CM2, LN1

* **Pre-condizione:** Il Pubblico Amministratore è autenticato e si trova nel modulo precompilato di modifica del Need attivo “Sgombero fango via Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n = 10 volontari già assegnati su 10, stato “coperto” e tutti i campi precompilati con valori validi).

* **Flusso degli eventi:**
  Il Pubblico Amministratore modifica nel modulo precompilato il seguente campo (lasciando invariati gli altri campi validi):

  | Input | Valore |
  | ----- | ----- |
  | Nome | S |

  Il Pubblico Amministratore clicca sul pulsante “Avanti”.

* **Oracolo:** La modifica del Need non prosegue. Il sistema rileva che la lunghezza del campo “Nome” è inferiore a 2 caratteri, evidenzia il campo, richiede la correzione del dato e mantiene inalterate le informazioni precedenti del Need (“Sgombero fango via Ravegnana”).

#### TC_GN3_3

* **Nome:** TC_GN3_3

* **Test Frame:** CM2, LN2

* **Pre-condizione:** Il Pubblico Amministratore è autenticato e si trova nel modulo precompilato di modifica del Need attivo “Sgombero fango via Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n = 10 volontari già assegnati su 10, stato “coperto” e tutti i campi precompilati con valori validi).

* **Flusso degli eventi:**
  Il Pubblico Amministratore modifica nel modulo precompilato il seguente campo (lasciando invariati gli altri campi validi):

  | Input | Valore |
  | ----- | ----- |
  | Nome | Sgombero fango e messa in sicurezza argini via Ravegnana Nord |

  Il Pubblico Amministratore clicca sul pulsante “Avanti”.

* **Oracolo:** La modifica del Need non prosegue. Il sistema rileva che la lunghezza del campo “Nome” supera il limite massimo consentito di 60 caratteri, evidenzia il campo, richiede la correzione del dato e mantiene inalterate le informazioni precedenti del Need.

#### TC_GN3_4

* **Nome:** TC_GN3_4

* **Test Frame:** CM2, LN3, FN1

* **Pre-condizione:** Il Pubblico Amministratore è autenticato e si trova nel modulo precompilato di modifica del Need attivo “Sgombero fango via Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n = 10 volontari già assegnati su 10, stato “coperto” e tutti i campi precompilati con valori validi).

* **Flusso degli eventi:**
  Il Pubblico Amministratore modifica nel modulo precompilato il seguente campo (lasciando invariati gli altri campi validi):

  | Input | Valore |
  | ----- | ----- |
  | Nome | Sgombero fango 2 |

  Il Pubblico Amministratore clicca sul pulsante “Avanti”.

* **Oracolo:** La modifica del Need non prosegue. Il sistema rileva che il campo “Nome” non rispetta il formato previsto (contiene caratteri numerici), evidenzia il campo, richiede la correzione del dato e mantiene inalterate le informazioni precedenti del Need.

#### TC_GN3_5

* **Nome:** TC_GN3_5

* **Test Frame:** CM2, LN3, FN2, LI1

* **Pre-condizione:** Il Pubblico Amministratore è autenticato e si trova nel modulo precompilato di modifica del Need attivo “Sgombero fango via Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n = 10 volontari già assegnati su 10, stato “coperto” e tutti i campi precompilati con valori validi).

* **Flusso degli eventi:**
  Il Pubblico Amministratore modifica nel modulo precompilato il seguente campo (lasciando invariati gli altri campi validi):

  | Input | Valore |
  | ----- | ----- |
  | Indirizzo del luogo dell’intervento | Via Roma 1 |

  Il Pubblico Amministratore clicca sul pulsante “Avanti”.

* **Oracolo:** La modifica del Need non prosegue. Il sistema rileva che la lunghezza dell’indirizzo è inferiore al minimo consentito di 15 caratteri, evidenzia il campo “Indirizzo del luogo dell’intervento”, richiede la correzione del dato e mantiene inalterate le informazioni precedenti del Need.

#### TC_GN3_6

* **Nome:** TC_GN3_6

* **Test Frame:** CM2, LN3, FN2, LI2

* **Pre-condizione:** Il Pubblico Amministratore è autenticato e si trova nel modulo precompilato di modifica del Need attivo “Sgombero fango via Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n = 10 volontari già assegnati su 10, stato “coperto” e tutti i campi precompilati con valori validi).

* **Flusso degli eventi:**
  Il Pubblico Amministratore modifica nel modulo precompilato il seguente campo (lasciando invariati gli altri campi validi):

  | Input | Valore |
  | ----- | ----- |
  | Indirizzo del luogo dell’intervento | Via Ravegnana 12, 48018 Faenza Provincia di Ravenna Regione Emilia Romagna Zona Industriale Sud Comparto Operativo Protezione Civile Settore Logistico Comunale Area Raccolta Mezzi Soccorso Piazzale Emergenza Alluvione Ingresso Principale Lato Fiume Lamone Civico Secondario |

  Il Pubblico Amministratore clicca sul pulsante “Avanti”.

* **Oracolo:** La modifica del Need non prosegue. Il sistema rileva che la lunghezza dell’indirizzo supera il limite massimo consentito di 255 caratteri, evidenzia il campo “Indirizzo del luogo dell’intervento”, richiede la correzione del dato e mantiene inalterate le informazioni precedenti del Need.

#### TC_GN3_7

* **Nome:** TC_GN3_7

* **Test Frame:** CM2, LN3, FN2, LI3, FI1

* **Pre-condizione:** Il Pubblico Amministratore è autenticato e si trova nel modulo precompilato di modifica del Need attivo “Sgombero fango via Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n = 10 volontari già assegnati su 10, stato “coperto” e tutti i campi precompilati con valori validi).

* **Flusso degli eventi:**
  Il Pubblico Amministratore modifica nel modulo precompilato il seguente campo (lasciando invariati gli altri campi validi):

  | Input | Valore |
  | ----- | ----- |
  | Indirizzo del luogo dell’intervento | Via Ravegnana, 48018 Faenza |

  Il Pubblico Amministratore clicca sul pulsante “Avanti”.

* **Oracolo:** La modifica del Need non prosegue. Il sistema rileva che il formato dell’indirizzo non è rispettato (numero civico assente), evidenzia il campo “Indirizzo del luogo dell’intervento”, richiede la correzione del dato e mantiene inalterate le informazioni precedenti del Need.

#### TC_GN3_8

* **Nome:** TC_GN3_8

* **Test Frame:** CM2, LN3, FN2, LI3, FI2, LCAP1

* **Pre-condizione:** Il Pubblico Amministratore è autenticato e si trova nel modulo precompilato di modifica del Need attivo “Sgombero fango via Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n = 10 volontari già assegnati su 10, stato “coperto” e tutti i campi precompilati con valori validi).

* **Flusso degli eventi:**
  Il Pubblico Amministratore modifica nel modulo precompilato il seguente campo (lasciando invariati gli altri campi validi):

  | Input | Valore |
  | ----- | ----- |
  | Indirizzo del luogo dell’intervento | Via Ravegnana 12, 480 Faenza |

  Il Pubblico Amministratore clicca sul pulsante “Avanti”.

* **Oracolo:** La modifica del Need non prosegue. Il sistema rileva che il CAP inserito non è composto da 5 cifre, evidenzia il campo “Indirizzo del luogo dell’intervento”, richiede la correzione del dato e mantiene inalterate le informazioni precedenti del Need.

#### TC_GN3_9

* **Nome:** TC_GN3_9

* **Test Frame:** CM2, LN3, FN2, LI3, FI2, LCAP2, LD1

* **Pre-condizione:** Il Pubblico Amministratore è autenticato e si trova nel modulo precompilato di modifica del Need attivo “Sgombero fango via Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n = 10 volontari già assegnati su 10, stato “coperto” e tutti i campi precompilati con valori validi).

* **Flusso degli eventi:**
  Il Pubblico Amministratore modifica nel modulo precompilato il seguente campo (lasciando invariati gli altri campi validi):

  | Input | Valore |
  | ----- | ----- |
  | Descrizione | *(vuoto)* |

  Il Pubblico Amministratore clicca sul pulsante “Avanti”.

* **Oracolo:** La modifica del Need non prosegue. Il sistema rileva che il campo “Descrizione” è vuoto, evidenzia il campo, richiede la compilazione del dato e mantiene inalterate le informazioni precedenti del Need.

#### TC_GN3_10

* **Nome:** TC_GN3_10

* **Test Frame:** CM2, LN3, FN2, LI3, FI2, LCAP2, LD2

* **Pre-condizione:** Il Pubblico Amministratore è autenticato e si trova nel modulo precompilato di modifica del Need attivo “Sgombero fango via Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n = 10 volontari già assegnati su 10, stato “coperto” e tutti i campi precompilati con valori validi).

* **Flusso degli eventi:**
  Il Pubblico Amministratore modifica nel modulo precompilato il seguente campo (lasciando invariati gli altri campi validi):

  | Input | Valore |
  | ----- | ----- |
  | Descrizione | In seguito all’aggravarsi dell’alluvione nella zona sud del Comune di Faenza è richiesto supporto urgente per lo sgombero del fango lungo tutta via Ravegnana, inclusi gli accessi pedonali, i cortili interni, le cantine allagate e le aree di sosta limitrofe al fine di consentire il transito dei mezzi di soccorso. |

  Il Pubblico Amministratore clicca sul pulsante “Avanti”.

* **Oracolo:** La modifica del Need non prosegue. Il sistema rileva che la lunghezza del campo “Descrizione” supera il limite massimo consentito di 256 caratteri, evidenzia il campo, richiede la correzione del dato e mantiene inalterate le informazioni precedenti del Need.

#### TC_GN3_11

* **Nome:** TC_GN3_11

* **Test Frame:** CM2, LN3, FN2, LI3, FI2, LCAP2, LD3, VG1

* **Pre-condizione:** Il Pubblico Amministratore è autenticato e si trova nel modulo precompilato di modifica del Need attivo “Sgombero fango via Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n = 10 volontari già assegnati su 10, stato “coperto” e tutti i campi precompilati con valori validi).

* **Flusso degli eventi:**
  Il Pubblico Amministratore lascia vuoto il campo “Gravità”, mantenendo validi gli altri campi:

  | Input | Valore |
  | ----- | ----- |
  | Gravità | *(vuoto)* |

  Il Pubblico Amministratore clicca sul pulsante “Avanti”.

* **Oracolo:** La modifica del Need non prosegue. Il sistema rileva che non è stato selezionato alcun livello di gravità, evidenzia il campo “Gravità”, richiede la selezione di un valore valido e mantiene inalterate le informazioni precedenti del Need.

#### TC_GN3_12

* **Nome:** TC_GN3_12

* **Test Frame:** CM2, LN3, FN2, LI3, FI2, LCAP2, LD3, VG2

* **Pre-condizione:** Il Pubblico Amministratore è autenticato e si trova nel modulo precompilato di modifica del Need attivo “Sgombero fango via Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n = 10 volontari già assegnati su 10, stato “coperto” e tutti i campi precompilati con valori validi).

* **Flusso degli eventi:**
  Il Pubblico Amministratore invia un valore di gravità non ammesso, mantenendo validi gli altri campi:

  | Input | Valore |
  | ----- | ----- |
  | Gravità | gravissima |

  Il Pubblico Amministratore clicca sul pulsante “Avanti”.

* **Oracolo:** La modifica del Need non prosegue. Il sistema rileva che il valore indicato in “Gravità” non appartiene all’elenco consentito, evidenzia il campo, richiede la correzione del dato e mantiene inalterate le informazioni precedenti del Need.

#### TC_GN3_13

* **Nome:** TC_GN3_13

* **Test Frame:** CM2, LN3, FN2, LI3, FI2, LCAP2, LD3, VG3, QC1

* **Pre-condizione:** Il Pubblico Amministratore è autenticato e si trova nel modulo precompilato di modifica del Need attivo “Sgombero fango via Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n = 10 volontari già assegnati su 10, stato “coperto” e tutti i campi precompilati con valori validi).

* **Flusso degli eventi:**
  Il Pubblico Amministratore modifica nel modulo precompilato il seguente campo (lasciando invariati gli altri campi validi):

  | Input | Valore |
  | ----- | ----- |
  | Competenze richieste | (nessuna selezione) |

  Il Pubblico Amministratore clicca sul pulsante “Avanti”.

* **Oracolo:** La modifica del Need non prosegue. Il sistema rileva che non è stata selezionata alcuna competenza richiesta, evidenzia il campo “Competenze richieste”, invita a selezionare almeno una competenza e mantiene inalterate le informazioni precedenti del Need.

#### TC_GN3_14

* **Nome:** TC_GN3_14

* **Test Frame:** CM2, LN3, FN2, LI3, FI2, LCAP2, LD3, VG3, QC3, VC1

* **Pre-condizione:** Il Pubblico Amministratore è autenticato e si trova nel modulo precompilato di modifica del Need attivo “Sgombero fango via Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n = 10 volontari già assegnati su 10, stato “coperto” e tutti i campi precompilati validi). La competenza “Primo soccorso” appartiene all’elenco delle competenze consentite, mentre “Bravura ai videogiochi” non vi appartiene.

* **Flusso degli eventi:**
  Il Pubblico Amministratore imposta una selezione multipla contenente una competenza valida e una non ammessa, lasciando invariati gli altri campi validi:

  | Input | Valore |
  | ----- | ----- |
  | Competenze richieste | Primo soccorso, Bravura ai videogiochi |

  Il Pubblico Amministratore clicca sul pulsante “Avanti”.

* **Oracolo:** La modifica del Need non prosegue. Il sistema rileva che almeno una delle competenze indicate non appartiene all’elenco ammesso, evidenzia il campo “Competenze richieste”, richiede la correzione della selezione e mantiene inalterate le informazioni precedenti del Need.

#### TC_GN3_15

* **Nome:** TC_GN3_15

* **Test Frame:** CM2, LN3, FN2, LI3, FI2, LCAP2, LD3, VG3, QC2, VC2, QM1, QA2, FV2, VV5, EC2, CF2, ERR2

* **Pre-condizione:** Il Pubblico Amministratore è autenticato e si trova nel modulo precompilato di modifica del Need attivo “Sgombero fango via Ravegnana” associato all’emergenza “Allagamento zona Sud”, nello stato “aperto” con n = 10 volontari già assegnati su 15 richiesti. Il Need richiede la competenza “Primo soccorso” e il mezzo “Motopompe”. Tutti i campi precompilati contengono valori validi e il salvataggio avviene senza errori tecnici.

* **Flusso degli eventi:**
  Il Pubblico Amministratore modifica nel modulo precompilato il seguente campo (lasciando invariati gli altri campi validi):

  | Input | Valore |
  | ----- | ----- |
  | Mezzi e attrezzature necessari | (nessuna selezione) |

  Il Pubblico Amministratore clicca sul pulsante “Avanti”.
  Il sistema verifica la validità dei dati e mostra il riepilogo delle modifiche.
  Il Pubblico Amministratore clicca sul pulsante “Conferma modifiche”.

* **Oracolo:** La modifica del Need va a buon fine. Il sistema salva le modifiche rimuovendo tutti i mezzi e le attrezzature precedentemente richiesti, mantiene la competenza “Primo soccorso”, la copertura 10/15, lo stato “aperto” e l’emergenza associata invariati, rende visibili ai volontari le informazioni aggiornate e mostra un messaggio di conferma.

#### TC_GN3_16

* **Nome:** TC_GN3_16

* **Test Frame:** CM2, LN3, FN2, LI3, FI2, LCAP2, LD3, VG3, QC2, VC2, QM3, VM1

* **Pre-condizione:** Il Pubblico Amministratore è autenticato e si trova nel modulo precompilato di modifica del Need attivo “Sgombero fango via Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n = 10 volontari già assegnati su 10, stato “coperto” e tutti i campi precompilati validi). Il mezzo “Motopompe” appartiene all’elenco dei mezzi consentiti, mentre “Jet privato” non vi appartiene.

* **Flusso degli eventi:**
  Il Pubblico Amministratore imposta una selezione multipla contenente un mezzo valido e uno non ammesso, lasciando invariati gli altri campi validi:

  | Input | Valore |
  | ----- | ----- |
  | Mezzi e attrezzature necessari | Motopompe, Jet privato |

  Il Pubblico Amministratore clicca sul pulsante “Avanti”.

* **Oracolo:** La modifica del Need non prosegue. Il sistema rileva che almeno uno dei mezzi o delle attrezzature indicati non appartiene all’elenco ammesso, evidenzia il campo “Mezzi e attrezzature necessari”, richiede la correzione della selezione e mantiene inalterate le informazioni precedenti del Need.

#### TC_GN3_17

* **Nome:** TC_GN3_17

* **Test Frame:** CM2, LN3, FN2, LI3, FI2, LCAP2, LD3, VG3, QC2, VC2, QM2, VM2, QA2, FV1

* **Pre-condizione:** Il Pubblico Amministratore è autenticato e si trova nel modulo precompilato di modifica del Need attivo “Sgombero fango via Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n = 10 volontari già assegnati su 10, stato “coperto” e tutti i campi precompilati con valori validi).

* **Flusso degli eventi:**
  Il Pubblico Amministratore modifica nel modulo precompilato il seguente campo, lasciando invariati gli altri campi validi:

  | Input | Valore |
  | ----- | ----- |
  | Numero volontari richiesti | venti |

  Il Pubblico Amministratore clicca sul pulsante “Avanti”.

* **Oracolo:** La modifica del Need non prosegue. Il sistema rileva che il campo “Numero volontari richiesti” non rispetta il formato numerico intero richiesto, evidenzia il campo, richiede la correzione del dato e mantiene inalterate le informazioni precedenti del Need.

#### TC_GN3_18

* **Nome:** TC_GN3_18

* **Test Frame:** CM2, LN3, FN2, LI3, FI2, LCAP2, LD3, VG3, QC2, VC2, QM2, VM2, QA1, FV2, VV1

* **Pre-condizione:** Il Pubblico Amministratore è autenticato e si trova nel modulo precompilato di modifica del Need attivo “Sgombero fango via Ravegnana” associato all’emergenza “Allagamento zona Sud”, nello stato “aperto” e senza volontari ancora assegnati (n = 0 volontari assegnati su 10 richiesti, tutti i campi precompilati validi).

* **Flusso degli eventi:**
  Il Pubblico Amministratore modifica nel modulo precompilato il seguente campo (lasciando invariati gli altri campi validi):

  | Input | Valore |
  | ----- | ----- |
  | Numero volontari richiesti | 0 |

  Il Pubblico Amministratore clicca sul pulsante “Avanti”.

* **Oracolo:** La modifica del Need non prosegue. Il sistema rileva che il numero di volontari richiesti è inferiore a 1 (non positivo), evidenzia il campo “Numero volontari richiesti”, richiede la correzione del dato e mantiene inalterate le informazioni precedenti del Need (copertura 0/10, stato “aperto”).

#### TC_GN3_19

* **Nome:** TC_GN3_19

* **Test Frame:** CM2, LN3, FN2, LI3, FI2, LCAP2, LD3, VG3, QC2, VC2, QM2, VM2, QA2, FV2, VV2

* **Pre-condizione:** Il Pubblico Amministratore è autenticato e si trova nel modulo precompilato di modifica del Need attivo “Sgombero fango via Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n = 10 volontari già assegnati su 10, stato “coperto” e tutti i campi precompilati con valori validi).

* **Flusso degli eventi:**
  Il Pubblico Amministratore modifica nel modulo precompilato il seguente campo (lasciando invariati gli altri campi validi):

  | Input | Valore |
  | ----- | ----- |
  | Numero volontari richiesti | 101 |

  Il Pubblico Amministratore clicca sul pulsante “Avanti”.

* **Oracolo:** La modifica del Need non prosegue. Il sistema rileva che il numero di volontari richiesti supera il limite massimo consentito di 100, evidenzia il campo “Numero volontari richiesti”, richiede la correzione del dato e mantiene inalterate le informazioni precedenti del Need (copertura 10/10, stato “coperto”).

#### TC_GN3_20

* **Nome:** TC_GN3_20

* **Test Frame:** CM2, LN3, FN2, LI3, FI2, LCAP2, LD3, VG3, QC2, VC2, QM2, VM2, QA2, FV2, VV3

* **Pre-condizione:** Il Pubblico Amministratore è autenticato e si trova nel modulo precompilato di modifica del Need attivo “Sgombero fango via Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n = 10 volontari già assegnati su 10, stato “coperto” e tutti i campi precompilati con valori validi).

* **Flusso degli eventi:**
  Il Pubblico Amministratore modifica nel modulo precompilato il seguente campo (lasciando invariati gli altri campi validi):

  | Input | Valore |
  | ----- | ----- |
  | Numero volontari richiesti | 5 |

  Il Pubblico Amministratore clicca sul pulsante “Avanti”.

* **Oracolo:** La modifica del Need non prosegue. Il sistema rileva che il numero di volontari richiesti (5) è inferiore al numero di volontari già assegnati (10), evidenzia il campo “Numero volontari richiesti”, richiede la correzione del dato e mantiene inalterate le informazioni precedenti del Need.

#### TC_GN3_21

* **Nome:** TC_GN3_21

* **Test Frame:** CM2, LN3, FN2, LI3, FI2, LCAP2, LD3, VG3, QC2, VC2, QM2, VM2, QA2, FV2, VV5, EC2, CF1

* **Pre-condizione:** Il Pubblico Amministratore è autenticato e si trova nel modulo precompilato di modifica del Need attivo “Sgombero fango via Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n = 10 volontari già assegnati su 10, stato “coperto” e tutti i campi precompilati con valori validi).

* **Flusso degli eventi:**
  Il Pubblico Amministratore modifica nel modulo precompilato il seguente campo (lasciando invariati gli altri campi validi):

  | Input | Valore |
  | ----- | ----- |
  | Numero volontari richiesti | 20 |

  Il Pubblico Amministratore clicca sul pulsante “Avanti”.
  Il sistema verifica la validità dei dati e mostra il riepilogo delle modifiche.
  Il Pubblico Amministratore clicca sul pulsante “Indietro”.

* **Oracolo:** Il sistema torna al modulo di modifica conservando le modifiche inserite dal Pubblico Amministratore (Numero volontari richiesti = 20), senza effettuare il salvataggio del Need.

#### TC_GN3_22

* **Nome:** TC_GN3_22

* **Test Frame:** CM2, LN3, FN2, LI3, FI2, LCAP2, LD3, VG3, QC2, VC2, QM2, VM2, QA2, FV2, VV5, EC2, CF2, ERR1

* **Pre-condizione:** Il Pubblico Amministratore è autenticato e si trova nel modulo precompilato di modifica del Need attivo “Sgombero fango via Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n = 10 volontari già assegnati su 10, stato “coperto” e tutti i campi precompilati validi). Il salvataggio delle modifiche è predisposto per generare un errore tecnico (es. errore di connessione al database), senza compromettere il caricamento iniziale del Need.

* **Flusso degli eventi:**
  Il Pubblico Amministratore modifica nel modulo precompilato il seguente campo (lasciando invariati gli altri campi validi):

  | Input | Valore |
  | ----- | ----- |
  | Numero volontari richiesti | 20 |

  Il Pubblico Amministratore clicca sul pulsante “Avanti”.
  Il sistema verifica la validità dei dati e mostra il riepilogo delle modifiche.
  Il Pubblico Amministratore clicca sul pulsante “Conferma modifiche”.
  Il sistema tenta di salvare le modifiche ma si verifica l’errore tecnico predisposto durante il salvataggio.

* **Oracolo:** La modifica del Need non va a buon fine. Il sistema mostra un messaggio di errore e informa il Pubblico Amministratore che le informazioni precedenti sono state mantenute. Il Need conserva la copertura 10/10 e lo stato “coperto”, e nessuna modifica viene resa visibile ai volontari.

#### TC_GN3_23

* **Nome:** TC_GN3_23

* **Test Frame:** CM2, LN3, FN2, LI3, FI2, LCAP2, LD3, VG3, QC2, VC2, QM2, VM2, QA1, FV2, VV5, EC2, CF2, ERR2

* **Pre-condizione:** Il Pubblico Amministratore è autenticato e si trova nel modulo precompilato di modifica del Need attivo “Sgombero fango via Ravegnana” associato all’emergenza “Allagamento zona Sud”, nello stato “aperto” e senza volontari ancora assegnati (n = 0 su 10 richiesti). I campi precompilati contengono valori validi e differenti da quelli che verranno inseriti; il salvataggio avviene senza errori tecnici.

* **Flusso degli eventi:**
  Il Pubblico Amministratore modifica nel modulo precompilato tutti i seguenti campi (l’emergenza associata resta visibile ma non modificabile):

  | Input | Valore |
  | ----- | ----- |
  | Nome | Messa in sicurezza argine Lamone |
  | Indirizzo del luogo dell’intervento | Via Argine 4, 48018 Faenza |
  | Descrizione | Rinforzo argine e presidio con motopompe. |
  | Gravità | Alta |
  | Competenze richieste | Primo soccorso |
  | Mezzi e attrezzature necessari | Motopompe |
  | Numero volontari richiesti | 15 |

  Il Pubblico Amministratore clicca sul pulsante “Avanti”.
  Il sistema verifica la validità dei dati e mostra il riepilogo delle modifiche.
  Il Pubblico Amministratore clicca sul pulsante “Conferma modifiche”.

* **Oracolo:** La modifica del Need va a buon fine. Il sistema salva tutte le modifiche effettuate sui campi del Need (aggiornando il nome a “Messa in sicurezza argine Lamone” e lasciando invariata l’emergenza associata “Allagamento zona Sud”), aggiorna la copertura a 0/15 mantenendo lo stato “aperto”, rende visibili le informazioni aggiornate ai volontari e mostra un messaggio di conferma.

#### TC_GN3_24

* **Nome:** TC_GN3_24

* **Test Frame:** CM2, LN3, FN2, LI3, FI2, LCAP2, LD3, VG3, QC2, VC2, QM2, VM2, QA2, FV2, VV4, EC2, CF2, ERR2

* **Pre-condizione:** Il Pubblico Amministratore è autenticato e si trova nel modulo precompilato di modifica del Need attivo “Sgombero fango via Ravegnana” associato all’emergenza “Allagamento zona Sud”, nello stato “aperto” (con n = 10 volontari già assegnati su 15 richiesti, tutti i campi precompilati validi e salvataggio senza errori tecnici).

* **Flusso degli eventi:**
  Il Pubblico Amministratore modifica nel modulo precompilato il seguente campo (lasciando invariati gli altri campi validi):

  | Input | Valore |
  | ----- | ----- |
  | Numero volontari richiesti | 10 |

  Il Pubblico Amministratore clicca sul pulsante “Avanti”.
  Il sistema verifica la validità dei dati e mostra il riepilogo delle modifiche.
  Il Pubblico Amministratore clicca sul pulsante “Conferma modifiche”.

* **Oracolo:** La modifica del Need va a buon fine. Il sistema salva le modifiche, aggiorna la copertura a 10/10 impostando lo stato del Need da “aperto” a “coperto”, lascia invariata l’emergenza associata, rende visibili le informazioni aggiornate ai volontari e mostra un messaggio di conferma.

#### TC_GN3_25

* **Nome:** TC_GN3_25

* **Test Frame:** CM2, LN3, FN2, LI3, FI2, LCAP2, LD3, VG3, QC3, VC2, QM3, VM2, QA2, FV2, VV5, EC2, CF2, ERR2

* **Pre-condizione:** Il Pubblico Amministratore è autenticato e si trova nel modulo precompilato di modifica del Need attivo “Sgombero fango via Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n = 10 volontari già assegnati su 10, stato “coperto”, tutti i campi precompilati validi e salvataggio senza errori tecnici).

* **Flusso degli eventi:**
  Il Pubblico Amministratore modifica nel modulo precompilato i seguenti campi (lasciando invariati gli altri campi validi):

  | Input | Valore |
  | ----- | ----- |
  | Competenze richieste | Primo soccorso, Lavoro di squadra |
  | Mezzi e attrezzature necessari | Sacchi di sabbia, Motopompe |
  | Numero volontari richiesti | 20 |

  Il Pubblico Amministratore clicca sul pulsante “Avanti”.
  Il sistema verifica la validità dei dati e mostra il riepilogo delle modifiche.
  Il Pubblico Amministratore clicca sul pulsante “Conferma modifiche”.

* **Oracolo:** La modifica del Need va a buon fine. Il sistema salva le modifiche (competenze “Primo soccorso” e “Lavoro di squadra”, mezzi “Sacchi di sabbia” e “Motopompe”, 20 volontari richiesti), aggiorna la copertura da 10/10 a 10/20 riportando il Need dallo stato “coperto” allo stato “aperto”, lascia invariata l’emergenza associata, rende visibili le informazioni aggiornate ai volontari e mostra un messaggio di conferma.

#### TC_GN3_26

* **Nome:** TC_GN3_26

* **Test Frame:** CM2, LN3, FN2, LI3, FI2, LCAP2, LD3, VG3, QC2, VC2, QM2, VM2, QA2, FV2, VV5, EC1

* **Pre-condizione:** Il Pubblico Amministratore è autenticato e si trova nel modulo precompilato di modifica del Need attivo “Sgombero fango via Ravegnana” associato all’emergenza “Allagamento zona Sud”, nello stato “aperto” (con n = 10 volontari già assegnati su 15 richiesti). Il Need richiede la competenza “Primo soccorso” e il mezzo “Motopompe”. Tutti i campi precompilati contengono valori validi. Il CAP 00000 non è presente nell’elenco dei CAP.

* **Flusso degli eventi:**
  Il Pubblico Amministratore modifica nel modulo precompilato il seguente campo (lasciando invariati gli altri campi validi):

  | Input | Valore |
  | ----- | ----- |
  | Indirizzo del luogo dell’intervento | Via Ravegnana 12, 00000 Faenza |

  Il Pubblico Amministratore clicca sul pulsante “Avanti”.

* **Oracolo:** La modifica del Need non prosegue. Il sistema rileva che il CAP indicato non è presente nell’elenco dei CAP, evidenzia il campo “Indirizzo del luogo dell’intervento”, richiede la correzione del dato e mantiene inalterate le informazioni precedenti del Need.

### 1.2.4 - Chiusura Need

#### TC_GN6_1

* **Nome:** TC_GN6_1

* **Test Frame:** QCO1

* **Pre-condizione:** Il pubblico amministratore si trova nella lista dei need da lui pubblicati.

* **Flusso degli eventi:** Il pubblico amministratore clicca sul pulsante “Chiudi Need”.

* **Oracolo:** La chiusura non occorre e il Sistema segnala al Pubblico Amministratore che non tutti i volontari assegnati hanno effettuato il check-out.

#### TC_GN6_2

* **Nome:** TC_GN6_2

* **Test Frame:** QCO2, ACU1

* **Pre-condizione:** Il pubblico amministratore si trova nella schermata di conferma della chiusura del need.

* **Flusso degli eventi:** Il pubblico amministratore clicca sul pulsante “Annulla”.

* **Oracolo:** Il need non viene chiuso e si torna alla schermata di chiusura precedente.

#### TC_GN6_3

* **Nome:** TC_GN6_3

* **Test Frame:** QCO2, ACU2, FC1

* **Pre-condizione:** Il pubblico amministratore si trova nella schermata di conferma della chiusura del need.

* **Flusso degli eventi:** Il Pubblico Amministratore ha cliccato sul pulsante “Conferma”.

* **Oracolo:** Il need non viene chiuso e il Sistema mostra un messaggio di errore generale. Rimanda poi il Pubblico Amministratore alla schermata di chiusura need.

#### TC_GN6_4

* **Nome:** TC_GN6_4

* **Test Frame:** QCO2, ACU2, FC2, GV1

* **Pre-condizione:** Il pubblico amministratore si trova nella schermata di conferma della chiusura del need.

* **Flusso degli eventi:** Il Pubblico Amministratore ha cliccato sul pulsante “Conferma”.

* **Oracolo:** Il need non viene chiuso e il sistema mostra un messaggio che indica che il valore della gravità del need è inatteso. Rimanda poi il Pubblico Amministratore alla schermata di chiusura need.

#### TC_GN6_5

* **Nome:** TC_GN6_5

* **Test Frame:** QCO2, ACU2, FC2, GV2

* **Pre-condizione:** Il pubblico amministratore si trova nella schermata di conferma della chiusura del need.

* **Flusso degli eventi:** Il Pubblico Amministratore ha cliccato sul pulsante “Conferma”.

* **Oracolo:** Il need viene chiuso con successo e ai volontari assegnati vengono dati 10 punti.

#### TC_GN6_6

* **Nome:** TC_GN6_6

* **Test Frame:** QCO2, ACU2, FC2, GV3

* **Pre-condizione:** Il pubblico amministratore si trova nella schermata di conferma della chiusura del need.

* **Flusso degli eventi:** Il Pubblico Amministratore ha cliccato sul pulsante “Conferma”.

* **Oracolo:** Il need viene chiuso con successo e ai volontari assegnati vengono dati 20 punti.

#### TC_GN6_7

* **Nome:** TC_GN6_7

* **Test Frame:** QCO2, ACU2, FC2, GV4

* **Pre-condizione:** Il pubblico amministratore si trova nella schermata di conferma della chiusura del need.

* **Flusso degli eventi:** Il Pubblico Amministratore ha cliccato sul pulsante “Conferma”.

* **Oracolo:** Il need viene chiuso con successo e ai volontari assegnati vengono dati 30 punti.

## 1.3 - Gestione Profili

### 1.3.1 - Login Volontario

#### TC_GPR_1

* **Nome:** TC_GPR_1

* **Test Frame:** CM2, LE3, FE1

* **Pre-condizione:** Il Volontario ha completato la registrazione alla piattaforma, non ha effettuato l'accesso e si trova nella sezione di autenticazione (Login).

* **Flusso degli eventi:**

  1. Il Volontario inserisce nel modulo di login i seguenti input:

     | Input | Valore |
     | ----- | ----- |
     | E-mail | mario.rossi@gmail |
     | Password | Password123! |

  2. Il Volontario clicca sul pulsante "Accedi".

* **Oracolo:** L'autenticazione non va a buon fine. Il Sistema rileva che l'indirizzo e-mail inserito non rispetta il formato previsto, segnala l'errore nel relativo campo e impedisce l'accesso alla piattaforma.

#### TC_GPR_2

* **Nome:** TC_GPR_2

* **Test Frame:** CM2, LE1

* **Pre-condizione:** Il Volontario ha completato la registrazione alla piattaforma, non ha effettuato l'accesso e si trova nella sezione di autenticazione (Login).

* **Flusso degli eventi:**

  1. Il Volontario inserisce nel modulo di login i seguenti input:

     | Input | Valore |
     | ----- | ----- |
     | E-mail | a@b.c |
     | Password | Password123! |

  2. Il Volontario clicca sul pulsante "Accedi".

  3. Il Sistema verifica le credenziali inserite.

* **Oracolo:** L'autenticazione non va a buon fine. Il Sistema rileva che l'indirizzo e-mail inserito ha una lunghezza inferiore a sei caratteri e impedisce l'accesso alla piattaforma.

#### TC_GPR_3

* **Nome:** TC_GPR_3

* **Test Frame:** CM2, LE2

* **Pre-condizione:** Il Volontario ha completato la registrazione alla piattaforma, non ha effettuato l'accesso e si trova nella sezione di autenticazione (Login).

* **Flusso degli eventi:**

  1. Il Volontario inserisce nel modulo di login i seguenti input:

     | Input | Valore |
     | ----- | ----- |
     | E-mail | aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa@bbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbb.ccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccc.ddddddddddddddddddddddddddddddddddddddddddddddddddddddddddd.it |
     | Password | Password123! |

  2. Il Volontario clicca sul pulsante "Accedi".

* **Oracolo:** L'autenticazione non va a buon fine, essendo che l'indirizzo e-mail inserito è troppo lungo (superiore a 254 caratteri). Il sistema segnala l'errore di lunghezza sul campo "E-mail" e impedisce l'accesso.

#### TC_GPR_4

* **Nome:** TC_GPR_4

* **Test Frame:** CM2, LE3, FE2, LP1

* **Pre-condizione:** Il Volontario ha completato la registrazione alla piattaforma, non ha effettuato l'accesso e si trova nella sezione di autenticazione (Login).

* **Flusso degli eventi:**

  1. Il Volontario inserisce nel modulo di login i seguenti input:

     | Input | Valore |
     | ----- | ----- |
     | E-mail | mario.rossi@gmail.com |
     | Password | Pass12! |

  2. Il Volontario clicca sul pulsante "Accedi".

* **Oracolo:** L'autenticazione non va a buon fine, essendo che la password inserita è troppo corta (inferiore a 8 caratteri). Il sistema segnala l'errore di lunghezza sul campo "Password" e impedisce l'accesso.

#### TC_GPR_5

* **Nome:** TC_GPR_5

* **Test Frame:** CM2, LE3, FE2, LP2

* **Pre-condizione:** Il Volontario ha completato la registrazione alla piattaforma, non ha effettuato l'accesso e si trova nella sezione di autenticazione (Login).

* **Flusso degli eventi:**

  1. Il Volontario inserisce nel modulo di login i seguenti input:

     | Input | Valore |
     | ----- | ----- |
     | E-mail | mario.rossi@gmail.com |
     | Password | PasswordSicura123!PasswordSicura123!PasswordSicura123!PasswordSicura123! |

  2. Il Volontario clicca sul pulsante "Accedi".

* **Oracolo:** L'autenticazione non va a buon fine, essendo che la password inserita è troppo lunga (superiore a 64 caratteri). Il sistema segnala l'errore di lunghezza sul campo "Password" e impedisce l'accesso.

#### TC_GPR_6

* **Nome:** TC_GPR_6

* **Test Frame:** CM2, LE3, FE2, LP3, FP2, ERR2, EE1

* **Pre-condizione:** Il Volontario Mario Rossi ha completato la registrazione alla piattaforma utilizzando l'indirizzo «mario.rossi@gmail.com» e la password «Password123!». Il Volontario non ha effettuato l'accesso e si trova nella sezione di autenticazione. L'indirizzo «utente.non.registrato@gmail.com» non è associato ad alcun Volontario registrato nel Sistema. La verifica delle credenziali avviene senza errori tecnici.

* **Flusso degli eventi:**

  1. Il Volontario inserisce nel modulo di login i seguenti input:

     | Input | Valore |
     | ----- | ----- |
     | E-mail | utente.non.registrato@gmail.com |
     | Password | Password123! |

  2. Il Volontario clicca sul pulsante "Accedi".

  3. Il Sistema verifica la correttezza delle credenziali inserite.

* **Oracolo:** L'autenticazione non va a buon fine, poiché l'indirizzo e-mail inserito non è associato ad alcun Volontario registrato. Il Sistema mostra il messaggio «Credenziali errate», senza specificare quale delle due credenziali risulti errata, e svuota il campo Password. Il Volontario rimane nella sezione di autenticazione e può inserire nuovamente le proprie credenziali. Non viene avviata alcuna sessione autenticata.

#### TC_GPR_7

* **Nome:** TC_GPR_7

* **Test Frame:** CM2, LE3, FE2, LP3, FP2, ERR2, EE2, CP1

* **Pre-condizione:** Il Volontario Mario Rossi ha completato la registrazione alla piattaforma utilizzando l'indirizzo «mario.rossi@gmail.com» e la password «Password123!». Il Volontario non ha effettuato l'accesso e si trova nella sezione di autenticazione. La verifica delle credenziali avviene senza errori tecnici.

* **Flusso degli eventi:**

  1. Il Volontario inserisce nel modulo di login i seguenti input:

     | Input | Valore |
     | ----- | ----- |
     | E-mail | mario.rossi@gmail.com |
     | Password | PasswordSbagliata99! |

  2. Il Volontario clicca sul pulsante "Accedi".

  3. Il Sistema verifica la correttezza delle credenziali inserite.

* **Oracolo:** L'autenticazione non va a buon fine, poiché la password inserita non corrisponde a quella associata all'indirizzo e-mail registrato. Il Sistema mostra il messaggio «Credenziali errate», senza specificare quale delle due credenziali risulti errata, e svuota il campo Password. Il Volontario rimane nella sezione di autenticazione e può inserire nuovamente le proprie credenziali. Non viene avviata alcuna sessione autenticata.

#### TC_GPR_8

* **Nome:** TC_GPR_8

* **Test Frame:** CM2, LE3, FE2, LP3, FP2, ERR2, EE2, CP2

* **Pre-condizione:** Il Volontario Mario Rossi ha completato la registrazione alla piattaforma utilizzando l'indirizzo «mario.rossi@gmail.com» e la password «Password123!». Il Volontario non ha effettuato l'accesso e si trova nella sezione di autenticazione. La verifica delle credenziali avviene senza errori tecnici.

* **Flusso degli eventi:**

  1. Il Volontario inserisce nel modulo di login i seguenti input:

     | Input | Valore |
     | ----- | ----- |
     | E-mail | mario.rossi@gmail.com |
     | Password | Password123! |

  2. Il Volontario clicca sul pulsante "Accedi".

  3. Il Sistema verifica la correttezza delle credenziali inserite.

* **Oracolo:** L'autenticazione va a buon fine. Il Sistema verifica positivamente le credenziali inserite, avvia una sessione autenticata associata al Volontario Mario Rossi e lo reindirizza alla propria area personale.

#### TC_GPR_9

* **Nome:** TC_GPR_9

* **Test Frame:** CM1

* **Pre-condizione:** Il Volontario Mario Rossi è registrato alla piattaforma, non ha effettuato l'accesso e si trova nella sezione di autenticazione.

* **Flusso degli eventi:**

  1. Il Volontario inserisce nel modulo di login i seguenti input:

     | Input | Valore |
     | ----- | ----- |
     | E-mail | mario.rossi@gmail.com |
     | Password | Password123! |

  2. Il Volontario decide di non proseguire con l'autenticazione.

  3. Il Volontario clicca sul pulsante per tornare alla Home.

* **Oracolo:** Il Sistema annulla l'operazione di autenticazione e riporta il Volontario alla Home della piattaforma. Il Volontario non viene autenticato e non viene avviata alcuna sessione autenticata.

#### TC_GPR_10

* **Nome:** TC_GPR_10

* **Test Frame:** CM2, LE3, FE2, LP3, FP2, ERR1

* **Pre-condizione:** Il Volontario Mario Rossi ha completato la registrazione alla piattaforma utilizzando l'indirizzo «mario.rossi@gmail.com» e la password «Password123!». Il Volontario non ha effettuato l'accesso e si trova nella sezione di autenticazione. La dipendenza responsabile del recupero o della verifica delle credenziali è predisposta per generare un errore tecnico, senza compromettere il caricamento iniziale del modulo di login.

* **Flusso degli eventi:**

  1. Il Volontario inserisce nel modulo di login i seguenti input:

     | Input | Valore |
     | ----- | ----- |
     | E-mail | mario.rossi@gmail.com |
     | Password | Password123! |

  2. Il Volontario clicca sul pulsante «Accedi».

  3. Il Sistema tenta di verificare le credenziali inserite, ma si verifica l'errore tecnico precedentemente predisposto.

* **Oracolo:** L'autenticazione non va a buon fine. Il Sistema rileva un errore durante la verifica delle credenziali, mostra un messaggio di errore e invita il Volontario a riprovare più tardi. Il Volontario non viene autenticato e non viene avviata alcuna sessione autenticata.

#### TC_GPR_11

* **Nome:** TC_GPR_11

* **Test Frame:** CM2, LE3, FE2, LP3, FP1

* **Pre-condizione:** Il Volontario Mario Rossi ha completato la registrazione alla piattaforma utilizzando l'indirizzo «mario.rossi@gmail.com» e la password «Password123!». Il Volontario non ha effettuato l'accesso e si trova nella sezione di autenticazione.

* **Flusso degli eventi:**

  1. Il Volontario inserisce nel modulo di login i seguenti input:

     | Input | Valore |
     | ----- | ----- |
     | E-mail | mario.rossi@gmail.com |
     | Password | Password 123! |

  2. Il Volontario clicca sul pulsante «Accedi».

  3. Il Sistema verifica le credenziali inserite.

* **Oracolo:** L'autenticazione non va a buon fine. Il Sistema rileva che la password inserita contiene un carattere di spaziatura non ammesso dal formato previsto e impedisce l'accesso alla piattaforma.