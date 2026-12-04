# 9 

**_RADUNA TEST CASE SPECIFICATION DOCUMENT_** 

## **Revision History** 

|**Data**|**Versione**|**Descrizione**|**Autori**|
|---|---|---|---|
|29/11/2026|0.1|Prima stesura|EM|
|29/11/2026|0.2|Aggiunto test<br>case 1.3.1|GDC|
|29/11/2026|0.3|Prima stesura<br>dei test case 1.2.1|FS|
|30/11/2026|0.4|Aggiunti i test<br>case 1.2.3|SS|



## **Team Members** 

|**Nome**|**Ruolo**|**Acronimo**|**Contatti**|
|---|---|---|---|
|Carmine Amato|Team Member,<br>gestione<br>backend|CA|C.AMATO43@ST<br>UDENTI.UNISA.I<br>T|
|Raffaele Barbaro|Team Member,<br>gestione<br>frontend|RB|R.BARBARO2@S<br>TUDENTI.UNISA.<br>IT|
|Giuseppe Di<br>Capua|Team Member|GDC|G.DICAPUA18@S<br>TUDENTI.UNISA.<br>IT|
|Simone Soldà|Team Member|SS|S.SOLDA1@STU<br>DENTI.UNISA.IT|
|Francesco<br>Sannella|Team Member,<br>gestione<br>frontend|FS|F.SANNELLA@S<br>TUDENTI.UNISA.<br>IT|



|Enrico Marrazzo|Team<br>Member,gestion<br>e backend/<br>database|EM|E.MARRAZZO6<br>@STUDENTI.UNI<br>SA.IT|
|---|---|---|---|



## **Sommario** 

## **1 - Test case di sistema** 

### 1.1 - Gestione Scoreboard 

#### 1.1.1 - Filtraggio Scoreboard per Categoria 



<!-- Start of picture text -->
TC_GS_1_1  CM1<br>Nome  Test Frame<br>Pre-condizione<br>Il Volontario ha effettuato l'accesso alla piattaforma e il Sistema mostra<br>la Scoreboard generale.<br>Flusso degli eventi<br>1. Il Volontario interagisce con il comando di filtraggio della<br>Scoreboard.<br>2. Il sistema mostra un modulo per il filtraggio contenente il campo<br>“Categoria”, con l’elenco delle categorie di emergenza.<br>3. Il Volontario effettua la seguente scelta:<br>Input  Valore<br>Categoria  (Nessuna selezione)<br>4. Il Volontario clicca sul pulsante “Annulla”.<br>Oracolo<br>Il filtraggio viene annullato. Il sistema chiude il modulo di filtraggio e<br>mantiene visualizzata la classifica generale.<br>TC_GS_1_2  CM2, SEL1<br>Nome  Test Frame<br>Pre-condizione<br>Il Volontario ha effettuato l'accesso alla piattaforma e il Sistema mostra<br>la Scoreboard generale.<br><!-- End of picture text -->



<!-- Start of picture text -->
Flusso degli eventi<br>1. Il Volontario interagisce con il comando di filtraggio della<br>Scoreboard.<br>2. Il sistema mostra un modulo per il filtraggio contenente il campo<br>“Categoria”, con l’elenco delle categorie di emergenza.<br>3. Il Volontario effettua la seguente scelta:<br>Input  Valore<br>Categoria  (Nessuna selezione)<br>4. Il Volontario clicca sul pulsante di conferma.<br>Oracolo<br>Il filtraggio non va a buon fine. Il sistema rileva che non è stata<br>selezionata alcuna categoria, evidenzia il campo "Categoria" e chiede di<br>selezionare una categoria.<br>TC_GS_1_3  CM2, SEL2,<br>Nome  Test Frame<br>ERR1<br>Pre-condizione<br>Il Volontario ha effettuato l'accesso alla piattaforma e il Sistema mostra<br>la Scoreboard generale. La categoria «Incidenti» è presente nell'elenco<br>delle categorie disponibili. Il recupero dei punteggi relativi alla categoria<br>selezionata è predisposto per generare un errore tecnico, senza<br>compromettere la visualizzazione iniziale della Scoreboard generale.<br>Flusso degli eventi<br><!-- End of picture text -->

1. Il Volontario interagisce con il comando di filtraggio della Scoreboard. 

2. Il sistema mostra un modulo per il filtraggio contenente il campo “Categoria”, con l’elenco delle categorie di emergenza. 

3. Il Volontario effettua la seguente scelta: 

|Input|Valore|
|---|---|
|Categoria|Incidenti|



4. Il Volontario clicca sul pulsante di conferma. 

5. Il Sistema tenta di recuperare i punteggi relativi alla categoria selezionata, ma si verifica l'errore tecnico precedentemente predisposto. 

##### **Oracolo** 

Il Sistema rileva un errore durante il recupero dei punteggi, mostra un messaggio di errore e mantiene visualizzata la classifica generale, senza applicare il filtro richiesto. 



<!-- Start of picture text -->
TC_GS_1_4  CM2, SEL2,<br>Nome  Test Frame<br>ERR2, QP1<br>Pre-condizione<br>Il Volontario ha effettuato l'accesso alla piattaforma e il Sistema mostra<br>la Scoreboard generale. La categoria «Alluvioni» è presente nell'elenco<br>delle categorie disponibili e il recupero dei punteggi avviene senza errori<br>tecnici. Nel sistema sono presenti i seguenti volontari:<br>Nessun altro volontario visibile nella Scoreboard ha accumulato punti<br>nella categoria «Alluvioni».<br>Flusso degli eventi<br><!-- End of picture text -->

|**Volontario**|**Visibile nella**|**Punti Alluvioni**|**Punti**|
|---|---|---|---|
||**Scoreboard**||**Terremoti**|
|Volontario A|Sì|0|30|
|Volontario B|Sì|0|20|
|Volontario C|No|40|0|





<!-- Start of picture text -->
1. Il Volontario interagisce con il comando di filtraggio della<br>Scoreboard.<br>2. Il sistema mostra un modulo per il filtraggio contenente il campo<br>“Categoria”, con l’elenco delle categorie di emergenza.<br>3. Il Volontario effettua la seguente scelta:<br>4. Il Volontario clicca sul pulsante di conferma.<br>5. Il Sistema recupera i punteggi dei volontari visibili nella Scoreboard<br>relativi alla categoria selezionata.<br>Oracolo<br>Il Sistema applica il filtro e mostra una classifica vuota, accompagnata da<br>un messaggio informativo, poiché nessun volontario visibile nella<br>Scoreboard ha accumulato punti nella categoria «Alluvioni». Il Volontario<br>C non viene mostrato, nonostante abbia accumulato punti nella<br>categoria selezionata, poiché ha scelto di non comparire nella<br>Scoreboard.<br><!-- End of picture text -->

|Input|Valore|
|---|---|
|Categoria|Alluvioni|





<!-- Start of picture text -->
TC_GS_1_5  CM2, SEL2,<br>Nome  Test Frame<br>ERR2, QP2<br>Pre-condizione<br>Il Volontario ha effettuato l'accesso alla piattaforma e il Sistema mostra<br>la Scoreboard generale. La categoria «Terremoti» è presente nell'elenco<br>delle categorie disponibili e il recupero dei punteggi avviene senza errori<br>tecnici. Nel sistema sono presenti i seguenti volontari:<br><!-- End of picture text -->

|**Volontario**|**Visibile**<br>**nella**<br>**Scoreboard**|**Punti**<br>**Terremoti**|**Punti**<br>**Alluvioni**|**Punti totali**|
|---|---|---|---|---|
|Volontario A|Sì|30|0|30|
|Volontario B|Sì|20|50|70|
|Volontario C|Sì|0|60|60|
|Volontario D|No|40|0|40|
|Non sono|presenti altri v|olontari con p|unteggi rileva|nti per il test.|



##### **Flusso degli eventi** 

1. Il Volontario interagisce con il comando di filtraggio della Scoreboard. 

2. Il sistema mostra un modulo per il filtraggio contenente il campo “Categoria”, con l’elenco delle categorie di emergenza. 

3. Il Volontario effettua la seguente scelta: 

|Input|Valore|
|---|---|
|Categoria|Terremoti|



4. Il Volontario clicca sul pulsante di conferma. 

5. Il Sistema verifica la validità della categoria selezionata. 

6. Il Sistema recupera i punteggi dei volontari visibili nella Scoreboard relativi alla categoria «Terremoti». 

##### **Oracolo** 

Il Sistema applica correttamente il filtro e mostra esclusivamente i volontari visibili nella Scoreboard che hanno accumulato punti nella categoria «Terremoti», ordinandoli in ordine decrescente rispetto ai punti ottenuti in tale categoria. La classifica risultante è la seguente: 

|**Posizione**|**Volontario**|**Punteggio**|
|---|---|---|
|1|Volontario A|30|
|2|Volontario B|20|



Il Volontario C non viene mostrato, poiché non ha accumulato punti nella categoria selezionata. Il Volontario D non viene mostrato, poiché ha scelto di non comparire nella Scoreboard. I punti accumulati nella categoria «Alluvioni» non influenzano né il punteggio visualizzato né l'ordinamento della classifica filtrata. 

- 1.2 - Gestione Need 

- 1.2.1 - Filtraggio Need per Categoria e per distanza 

**Nome** TC_GN1_1 **Test Frame** CM1 **Pre-condizione** 

Il Volontario ha effettuato l'accesso alla piattaforma e il Sistema mostra la lista dei Need aperti. 

##### **Flusso degli eventi** 

1. Il Volontario interagisce con il comando di filtraggio della lista dei Need. 

2. Il sistema mostra un modulo per il filtraggio contenente il campo "Categoria", con l'elenco delle categorie di emergenza, e il campo "Distanza massima (km)". 

3. Il Volontario effettua la seguente scelta: 

|Input|Valore|
|---|---|
|Categoria|Alluvioni|
|Distanza massima (km)|15|



4. Il Volontario clicca sul pulsante "Annulla". 

##### **Oracolo** 

Il filtraggio non va a buon fine. Il sistema chiude il modulo di filtraggio e mantiene visualizzata la lista dei Need aperti. 

|**Nome**<br>TC_GN1_2<br>**Test Frame**<br>CM2,|SEL1, FD1|
|---|---|





<!-- Start of picture text -->
Pre-condizione<br>Il Volontario ha effettuato l'accesso alla piattaforma e il Sistema mostra la<br>lista dei Need aperti.<br>Flusso degli eventi<br>1. Il Volontario interagisce con il comando di filtraggio della lista dei<br>Need.<br>2. Il sistema mostra un modulo per il filtraggio contenente il campo<br>"Categoria", con l'elenco delle categorie di emergenza, e il campo<br>"Distanza massima (km)".<br>3. Il Volontario effettua la seguente scelta:<br>4. Il Volontario clicca sul pulsante "Applica filtri".<br>Oracolo<br>Il filtraggio non va a buon fine. Il sistema rileva che non è stato inserito<br>alcun parametro, evidenzia i campi "Categoria" e "Distanza massima<br>(km)" e chiede di inserire almeno un criterio di filtraggio.<br><!-- End of picture text -->

|Input|Valore|
|---|---|
|Categoria|(Nessuna selezione)|
|Distanza massima (km)|(Campo vuoto)|





<!-- Start of picture text -->
Nome  TC_GN1_3   Test Frame  CM2, SEL2, FD2<br>Pre-condizione<br>Il Volontario ha effettuato l'accesso alla piattaforma e il Sistema mostra la<br>lista dei Need aperti.<br>Flusso degli eventi<br><!-- End of picture text -->

|**Nome**|TC_GN1_4<br>**Test Frame**|CM2, SEL2, FD3,<br>VD1|
|---|---|---|
||**Pre-condizione**||
|Il Volontario ha|effettuato l'accesso alla piattaforma e i<br>lista dei Need aperti.|l Sistema mostra la|
||**Flusso degli eventi**||





<!-- Start of picture text -->
1. Il Volontario interagisce con il comando di filtraggio della lista dei<br>Need.<br>2. Il sistema mostra un modulo per il filtraggio contenente il campo<br>"Categoria", con l'elenco delle categorie di emergenza, e il campo<br>"Distanza massima (km)".<br>3. Il Volontario effettua la seguente scelta:<br>4. Il Volontario clicca sul pulsante "Applica filtri".<br>Oracolo<br>Il filtraggio non va a buon fine. Il sistema rileva che la distanza inserita è<br>minore o uguale a 0, evidenzia il campo "Distanza massima (km)" e<br>chiede la correzione del dato.<br><!-- End of picture text -->

|Input|Valore|
|---|---|
|Categoria|Alluvioni|
|Distanza massima (km)|-5|



|**Nome**|TC_GN1_5|**Test Frame**|CM2, SEL2, FD3,<br>VD2, ERR1|
|---|---|---|---|
||**Pre-**|**condizione**||
|Il Volontario ha e|ffettuato l'accesso<br>lista dei|alla piattaforma e i<br>Need aperti.|l Sistema mostra la|



##### **Flusso degli eventi** 

1. Il Volontario interagisce con il comando di filtraggio della lista dei Need. 

2. Il sistema mostra un modulo per il filtraggio contenente il campo "Categoria", con l'elenco delle categorie di emergenza, e il campo "Distanza massima (km)". 

3. Il Volontario effettua la seguente scelta: 

|Input|Valore|
|---|---|
|Categoria|Alluvioni|
|Distanza massima (km)|15|



4. Il Volontario clicca sul pulsante "Applica filtri". 

5. Il sistema tenta di recuperare i Need ma genera un errore tecnico (es. errore di connessione al database). 

##### **Oracolo** 

Il filtraggio non va a buon fine. Il sistema rileva un errore durante il recupero dei Need, mostra un messaggio di errore che invita il Volontario a riprovare più tardi e mantiene visualizzata la lista dei Need aperti. 

CM2, SEL2, FD3, **Nome** TC_GN1_6 **Test Frame** VD2, ERR2, QN1 **Pre-condizione** 

Il Volontario ha effettuato l'accesso alla piattaforma e il Sistema mostra la lista dei Need aperti. La posizione di riferimento del Volontario è "Via Roma 10, 47035 Gambettola". Nel sistema sono presenti i seguenti Need aperti: "Svuotamento cantine via Emilia" (Alluvioni, Via Emilia 100, 47039 Savignano sul Rubicone, 5 km); "Soccorso esondazione fiume Savio" (Alluvioni, Via Savio 20, 47023 Cesena, 8 km); "Rimozione detriti Forlimpopoli" (Alluvioni, Via Roma 5, 47034 Forlimpopoli, 19 km); "Presidio antincendio Mercato Saraceno" (Incendi, Via Roma 1, 47025 Mercato Saraceno, 19 km). 

**Flusso degli eventi** 

1. Il Volontario interagisce con il comando di filtraggio della lista dei Need. 

2. Il sistema mostra un modulo per il filtraggio contenente il campo "Categoria", con l'elenco delle categorie di emergenza, e il campo "Distanza massima (km)". 

3. Il Volontario effettua la seguente scelta: 

|Input|Valore|
|---|---|
|Categoria|Incendi|
|Distanza massima (km)|15|



4. Il Volontario clicca sul pulsante "Applica filtri". 

**Oracolo** 

- Il filtraggio va a buon fine ma non produce risultati. Il sistema rileva che nessun Need aperto della categoria "Incendi" si trova entro 15 km dalla posizione di riferimento del Volontario. Mostra quindi un messaggio 

- informativo e lascia aperto il modulo di filtraggio, così il Volontario può modificare i parametri. 

|**Nome**|TC_GN1_7<br>**Test Frame**|CM2, SEL2, FD1,<br>ERR2, QN2|
|---|---|---|
||**Pre-condizione**||



Il Volontario ha effettuato l'accesso alla piattaforma e il Sistema mostra la lista dei Need aperti. La posizione di riferimento del Volontario è "Via Roma 10, 47035 Gambettola". Nel sistema sono presenti i seguenti Need aperti: "Svuotamento cantine via Emilia" (Alluvioni, Via Emilia 100, 47039 Savignano sul Rubicone, 5 km); "Soccorso esondazione fiume Savio" (Alluvioni, Via Savio 20, 47023 Cesena, 8 km); "Rimozione detriti Forlimpopoli" (Alluvioni, Via Roma 5, 47034 Forlimpopoli, 19 km); "Presidio antincendio Mercato Saraceno" (Incendi, Via Roma 1, 47025 Mercato Saraceno, 19 km). 

**Flusso degli eventi** 

1. Il Volontario interagisce con il comando di filtraggio della lista dei Need. 

2. Il sistema mostra un modulo per il filtraggio contenente il campo "Categoria", con l'elenco delle categorie di emergenza, e il campo "Distanza massima (km)". 

3. Il Volontario effettua la seguente scelta: 

|Input|Valore|
|---|---|
|Categoria|Alluvioni|
|Distanza massima (km)|(Campo vuoto)|



4. Il Volontario clicca sul pulsante "Applica filtri". 

|**Oracolo**|
|---|



- Il filtraggio va a buon fine. Il sistema mostra esclusivamente i Need aperti appartenenti a emergenze della categoria "Alluvioni", senza vincoli di distanza. 

|**Nome**<br>TC_GN1_8<br>**Test Frame**|CM2, SEL1, FD3,<br>VD2, ERR2, QN2|
|---|---|



##### **Pre-condizione** 

Il Volontario ha effettuato l'accesso alla piattaforma e il Sistema mostra la lista dei Need aperti. La posizione di riferimento del Volontario è "Via Roma 10, 47035 Gambettola". Nel sistema sono presenti i seguenti Need aperti: "Svuotamento cantine via Emilia" (Alluvioni, Via Emilia 100, 47039 Savignano sul Rubicone, 5 km); "Soccorso esondazione fiume Savio" (Alluvioni, Via Savio 20, 47023 Cesena, 8 km); "Rimozione detriti Forlimpopoli" (Alluvioni, Via Roma 5, 47034 Forlimpopoli, 19 km); "Presidio antincendio Mercato Saraceno" (Incendi, Via Roma 1, 47025 Mercato Saraceno, 19 km). 

##### **Flusso degli eventi** 

1. Il Volontario interagisce con il comando di filtraggio della lista dei Need. 

2. Il sistema mostra un modulo per il filtraggio contenente il campo "Categoria", con l'elenco delle categorie di emergenza, e il campo "Distanza massima (km)". 

3. Il Volontario effettua la seguente scelta: 

|Input|Valore|
|---|---|
|Categoria|(Nessuna selezione)|
|Distanza massima (km)|15|



4. Il Volontario clicca sul pulsante "Applica filtri". 

##### **Oracolo** 

Il filtraggio va a buon fine. Il sistema mostra esclusivamente i Need aperti, di qualsiasi categoria, che distano non più di 15 km dalla posizione di riferimento indicata nel profilo del Volontario. 

|**Nome**<br>TC_GN1_9<br>**Test Frame**|CM2, SEL2, FD3,<br>VD2, ERR2, QN2|
|---|---|



##### **Pre-condizione** 

Il Volontario ha effettuato l'accesso alla piattaforma e il Sistema mostra la lista dei Need aperti. La posizione di riferimento del Volontario è "Via Roma 10, 47035 Gambettola". Nel sistema sono presenti i seguenti Need aperti: "Svuotamento cantine via Emilia" (Alluvioni, Via Emilia 100, 47039 Savignano sul Rubicone, 5 km); "Soccorso esondazione fiume Savio" (Alluvioni, Via Savio 20, 47023 Cesena, 8 km); "Rimozione detriti Forlimpopoli" (Alluvioni, Via Roma 5, 47034 Forlimpopoli, 19 km); "Presidio antincendio Mercato Saraceno" (Incendi, Via Roma 1, 47025 Mercato Saraceno, 19 km). 

##### **Flusso degli eventi** 

1. Il Volontario interagisce con il comando di filtraggio della lista dei Need. 

2. Il sistema mostra un modulo per il filtraggio contenente il campo "Categoria", con l'elenco delle categorie di emergenza, e il campo "Distanza massima (km)". 

3. Il Volontario effettua la seguente scelta: 

|Input|Valore|
|---|---|
|Categoria|Alluvioni|
|Distanza massima (km)|15|



4. Il Volontario clicca sul pulsante "Applica filtri". 

##### **Oracolo** 

- Il filtraggio va a buon fine. Il sistema mostra esclusivamente i Need aperti appartenenti a emergenze della categoria "Alluvioni" entro 15 km dalla posizione del Volontario: "Svuotamento cantine via Emilia" (5 km) e "Soccorso esondazione fiume Savio" (8 km). 

#### 1.2.2 - Pubblicazione Need 



<!-- Start of picture text -->
Nome  TC_GN2_1  Test Frame  CM1<br>Pre-condizione<br>Il Pubblico amministratore ha effettuato l'accesso alla piattaforma,<br>gestisce almeno un'emergenza attiva e si trova nel modulo di<br>pubblicazione di un nuovo Need.<br>Flusso degli eventi<br>1. Il pubblico amministratore ha inserito nel modulo di aggiunta i<br>seguenti input<br>2. Il pubblico amministratore clicca sul pulsante “Annulla”<br><!-- End of picture text -->

|Input|Valore|
|---|---|
|Emergenza|Esondazione Fiume Savio|
|Nome|Soccorso Esondazione Fiume Savio|
|Indirizzo|Via Ragazzena 12, 48015 Cervia|
|Descrizione|In vista dell’avvenuta esondazione<br>è richiesto supporto|
|Gravità|alta|
|Competenze richieste|Primo soccorso, Lavoro di squadra|
|Mezzi e attrezzature necessari|Sacchi di sabbia, Motopompe|
|Numero volontari richiesti|5|



|**Oracolo**|
|---|
|Il Sistema chiude il modulo senza salvare i dati inseriti e riporta il Pubblico<br>amministratore alla sezione “Needs”. Il Need inserito non viene<br>pubblicato.|



|**Nome**|TC_GN2_2<br>**Test Frame**<br>**Pre-condizione**|CM2, VE1|
|---|---|---|



- Il pubblico amministratore ha effettuato l'accesso alla piattaforma, si 

- trova nel modulo di pubblicazione di un nuovo Need e gestisce almeno un emergenza attiva salvata sulla piattaforma. 

- Circa le emergenze attive, si verifica quanto segue: 

**Emergenza attiva gestita dal pubblico amministratore:** Esondazione Fiume Savio 

**Emergenza attiva NON gestita dal pubblico amministratore:** Esondazione Fiume Sarno 

##### **Flusso degli eventi** 

3. Il pubblico amministratore ha inserito nel modulo di aggiunta i seguenti input 

|Input|Valore|
|---|---|
|Emergenza|Esondazione Fiume Sarno|
|Nome|Soccorso Esondazione Fiume Savio|
|Indirizzo|Via Ragazzena 12, 48015 Cervia|
|Descrizione|In vista dell’avvenuta esondazione<br>è richiesto supporto|
|Gravità|alta|
|Competenze richieste|Primo soccorso, Lavoro di squadra|
|Mezzi e attrezzature necessari|Sacchi di sabbia, Motopompe|
|Numero volontari richiesti|5|



4. Il pubblico amministratore clicca sul pulsante “Avanti” 

5. Il sistema verifica la validità dei dati inseriti 

**Oracolo** 

La pubblicazione del Need non prosegue, essendo che l’emergenza selezionata non è gestita dall’ente del pubblico amministratore. 

##### **Nome** 

##### TC_GN2_3 

##### **Test Frame** 

CM2,VE2,FN1 

##### **Pre-condizione** 

- Il pubblico amministratore ha effettuato l'accesso alla piattaforma, si 

- trova nel modulo di pubblicazione di un nuovo Need e gestisce almeno un emergenza attiva salvata sulla piattaforma. 

- Circa le emergenze attive, si verifica quanto segue: 

**Emergenza attiva gestita dal pubblico amministratore:** Esondazione Fiume Savio 

**Emergenza attiva NON gestita dal pubblico amministratore:** Esondazione Fiume Sarno 

##### **Flusso degli eventi** 

1. Il pubblico amministratore ha inserito nel modulo di aggiunta i seguenti input 

|Input|Valore|
|---|---|
|Emergenza|Esondazione Fiume Savio|
|Nome|Soccorso Esondazione Fiume<br>Savio2|
|Indirizzo|Via Ragazzena 12, 48015  Cervia|
|Descrizione|In vista dell’avvenuta esondazione<br>è richiesto supporto|
|Gravità|alta|
|Competenze richieste|Primo soccorso, Lavoro di squadra|
|Mezzi e attrezzature necessari|Sacchi di sabbia, Motopompe|
|Numero volontari richiesti|5|



2. Il pubblico amministratore clicca sul pulsante “Avanti” 

3. Il sistema verifica la validità dei dati inseriti 

**Oracolo** La pubblicazione del Need non prosegue, essendo che il nome del Need non rispetta il formato 

**Nome** 

TC_GN2_4 

**Test Frame** CM2,VE2,FN2,LN1 

##### **Pre-condizione** 

Il pubblico amministratore ha effettuato l'accesso alla piattaforma, si trova nel modulo di pubblicazione di un nuovo Need e gestisce almeno un emergenza attiva salvata sulla piattaforma. Circa le emergenze attive, si verifica quanto segue: 

**Emergenza attiva gestita dal pubblico amministratore:** Esondazione Fiume Savio **Emergenza attiva NON gestita dal pubblico amministratore:** Esondazione Fiume Sarno 

##### **Flusso degli eventi** 

1. Il pubblico amministratore ha inserito nel modulo di aggiunta i seguenti input 

|Input|Valore|
|---|---|
|Emergenza|Esondazione Fiume Savio|
|Nome|S|
|Indirizzo|Via Ragazzena 12, 48015  Cervia|
|Descrizione|In vista dell’avvenuta esondazione<br>è richiesto supporto|
|Gravità|alta|
|Competenze richieste|Primo soccorso, Lavoro di squadra|
|Mezzi e attrezzature necessari|Sacchi di sabbia, Motopompe|
|Numero volontari richiesti|5|
|2. Il pubblico amministratore clicc<br>3. Il sistema verifica la validità dei|a sul pulsante “Avanti”<br>i    dati inseriti|



**Oracolo** 

La pubblicazione del Need non prosegue, essendo che la lunghezza del nome del Need è troppo breve. 

##### **Nome** TC_GN2_5 **Test Frame** CM2,VE2,FN2,LN2 

##### **Pre-condizione** 

Il pubblico amministratore ha effettuato l'accesso alla piattaforma, si trova nel modulo di pubblicazione di un nuovo Need e gestisce almeno un emergenza attiva salvata sulla piattaforma. Circa le emergenze attive, si verifica quanto segue: 

**Emergenza attiva gestita dal pubblico amministratore:** Esondazione Fiume Savio **Emergenza attiva NON gestita dal pubblico amministratore:** Esondazione Fiume Sarno 

##### **Flusso degli eventi** 

1. Il pubblico amministratore ha inserito nel modulo di aggiunta i seguenti input 

|Input|Valore|
|---|---|
|Emergenza|Esondazione Fiume Savio|
|Nome|Soccorso Esondazione Fiume<br>Savioooooooooooooooo|
|Indirizzo|Via Ragazzena 12, 48015  Cervia|
|Descrizione|In vista dell’avvenuta esondazione<br>è richiesto supporto|
|Gravità|alta|
|Competenze richieste|Primo soccorso, Lavoro di squadra|
|Mezzi e attrezzature necessari|Sacchi di sabbia, Motopompe|
|Numero volontari richiesti|5|



2. Il pubblico amministratore clicca sul pulsante “Avanti” 

3. Il sistema verifica la validità dei dati inseriti 

**Oracolo** 

La pubblicazione del Need non prosegue, essendo che il nome del Need è troppo lungo 

##### **Nome** 

CM2, TC_GN2_6 **Test Frame** VE2,FN2,LN3,FI1 

##### **Pre-condizione** 

- Il pubblico amministratore ha effettuato l'accesso alla piattaforma, si 

- trova nel modulo di pubblicazione di un nuovo Need e gestisce almeno un emergenza attiva salvata sulla piattaforma. 

- Circa le emergenze attive, si verifica quanto segue: 

**Emergenza attiva gestita dal pubblico amministratore:** Esondazione Fiume Savio 

**Emergenza attiva NON gestita dal pubblico amministratore:** Esondazione Fiume Sarno 

##### **Flusso degli eventi** 

1. Il pubblico amministratore ha inserito nel modulo di aggiunta i seguenti input 

|Input|Valore|
|---|---|
|Emergenza|Esondazione Fiume Savio|
|Nome|Soccorso Esondazione Fiume<br>Savio|
|Indirizzo|Via Ragazzena, 48015 Cervia|
|Descrizione|In vista dell’avvenuta esondazione<br>è richiesto supporto|
|Gravità|alta|
|Competenze richieste|Primo soccorso, Lavoro di squadra|
|Mezzi e attrezzature necessari|Sacchi di sabbia, Motopompe|
|Numero volontari richiesti|5|



2. Il pubblico amministratore clicca sul pulsante “Avanti” 

3. Il sistema verifica la validità dei dati inseriti 

**Oracolo** La pubblicazione del Need non prosegue, essendo che il formato dell’indirizzo non è rispettato. 

##### **Nome** 

##### CM2,VE2,FN2,LN3,F TC_GN2_7 **Test Frame** I2,LCAP1 

##### **Pre-condizione** 

- Il pubblico amministratore ha effettuato l'accesso alla piattaforma, si 

- trova nel modulo di pubblicazione di un nuovo Need e gestisce almeno un emergenza attiva salvata sulla piattaforma. 

- Circa le emergenze attive, si verifica quanto segue: 

**Emergenza attiva gestita dal pubblico amministratore:** Esondazione Fiume Savio 

**Emergenza attiva NON gestita dal pubblico amministratore:** Esondazione Fiume Sarno 

##### **Flusso degli eventi** 

1. Il pubblico amministratore ha inserito nel modulo di aggiunta i seguenti input 

|Input|Valore|
|---|---|
|Emergenza|Esondazione Fiume Savio|
|Nome|Soccorso Esondazione Fiume<br>Savio|
|Indirizzo|Via Ragazzena 12, 4 Cervia|
|Descrizione|In vista dell’avvenuta esondazione<br>è richiesto supporto|
|Gravità|alta|
|Competenze richieste|Primo soccorso, Lavoro di squadra|
|Mezzi e attrezzature necessari|Sacchi di sabbia, Motopompe|
|Numero volontari richiesti|5|



2. Il pubblico amministratore clicca sul pulsante “Avanti” 

3. Il sistema verifica la validità dei dati inseriti 

**Oracolo** La pubblicazione del Need non prosegue, essendo che il CAP dell’indirizzo è troppo corto 

##### **Nome** 

CM2,VE2,FN2,LN3,F TC_GN2_8 **Test Frame** I2,LCAP2,LI1 

##### **Pre-condizione** 

Il pubblico amministratore ha effettuato l'accesso alla piattaforma, si trova nel modulo di pubblicazione di un nuovo Need e gestisce almeno un emergenza attiva salvata sulla piattaforma. Circa le emergenze attive, si verifica quanto segue: 

**Emergenza attiva gestita dal pubblico amministratore:** Esondazione Fiume Savio 

**Emergenza attiva NON gestita dal pubblico amministratore:** Esondazione Fiume Sarno 

##### **Flusso degli eventi** 

1. Il pubblico amministratore ha inserito nel modulo di aggiunta i seguenti input 

|Input|Valore|
|---|---|
|Emergenza|Esondazione Fiume Savio|
|Nome|Soccorso Esondazione Fiume<br>Savio|
|Indirizzo|VR 1, 48015 Ce|
|Descrizione|In vista dell’avvenuta esondazione<br>è richiesto supporto|
|Gravità|alta|
|Competenze richieste|Primo soccorso, Lavoro di squadra|
|Mezzi e attrezzature necessari|Sacchi di sabbia, Motopompe|
|Numero volontari richiesti|5|



2. Il pubblico amministratore clicca sul pulsante “Avanti” 3. Il sistema verifica la validità dei dati inseriti 

**Oracolo** La pubblicazione del Need non prosegue, essendo l’indirizzo è troppo corto. 

##### **Nome** 

CM2,VE2,FN2,LN3,F TC_GN2_9 **Test Frame** I2,LCAP2,LI2 

##### **Pre-condizione** 

Il pubblico amministratore ha effettuato l'accesso alla piattaforma, si trova nel modulo di pubblicazione di un nuovo Need e gestisce almeno un emergenza attiva salvata sulla piattaforma. Circa le emergenze attive, si verifica quanto segue: 

**Emergenza attiva gestita dal pubblico amministratore:** Esondazione Fiume Savio **Emergenza attiva NON gestita dal pubblico amministratore:** Esondazione Fiume Sarno 

##### **Flusso degli eventi** 

1. Il pubblico amministratore ha inserito nel modulo di aggiunta i seguenti input 

|Input|Valore|
|---|---|
|Emergenza|Esondazione Fiume Savio|
|Nome|Soccorso Esondazione Fiume<br>Savio|
|Indirizzo|Via<br>Ragazzenaaaaaaaaaaaaaaaaaaaa<br>aaaaaaaaaaaaaaaaaaaaaaaaaaaa<br>aaaaaaaaaaaaaaaaaaaaaaaaaaaa<br>aaaaaaaaaaaaaaaaaaaaaaaaaaaa<br>aaaaaaaaaaaaaaaaaaaaaaaaaaaa<br>aaaaaaaaaaaaaaaaaaaaaaaaaaaa<br>aaaaaaaaaaaaaaaaaaaaaaaaaaaa<br>aaaaaaaaaaaaaaaaaaaaaaaaaaaa<br>aaaaaaaaaaaa 12, 48015 Cervia|
|Descrizione|In vista dell’avvenuta esondazione<br>è richiesto supporto|
|Gravità|alta|
|Competenze richieste|Primo soccorso, Lavoro di squadra|
|Mezzi e attrezzature necessari|Sacchi di sabbia, Motopompe|



|Numero volontari richiesti<br>5|
|---|
|2. Il pubblico amministratore clicca sul pulsante “Avanti”<br>3. Il sistema verifica la validità dei dati inseriti|
|**Oracolo**|
|La pubblicazione del Need non prosegue, essendo che l’indirizzo è troppo<br>lungo|



##### **Nome** 

CM2,VE2,FN2,LN3,F TC_GN2_10 **Test Frame** I2,LCAP2,LI3,LD1 

##### **Pre-condizione** 

Il pubblico amministratore ha effettuato l'accesso alla piattaforma, si trova nel modulo di pubblicazione di un nuovo Need e gestisce almeno un emergenza attiva salvata sulla piattaforma. Circa le emergenze attive, si verifica quanto segue: 

**Emergenza attiva gestita dal pubblico amministratore:** Esondazione Fiume Savio **Emergenza attiva NON gestita dal pubblico amministratore:** Esondazione Fiume Sarno 

##### **Flusso degli eventi** 

1. Il pubblico amministratore ha inserito nel modulo di aggiunta i seguenti input 

|Input|Valore|
|---|---|
|Emergenza|Esondazione Fiume Savio|
|Nome|Soccorso Esondazione Fiume<br>Savio|
|Indirizzo|Via Ragazzena 12, 48015  Cervia|
|Descrizione||
|Gravità|alta|
|Competenze richieste|Primo soccorso, Lavoro di squadra|
|Mezzi e attrezzature necessari|Sacchi di sabbia, Motopompe|
|Numero volontari richiesti|5|



2. Il pubblico amministratore clicca sul pulsante “Avanti” 

3. Il sistema verifica la validità dei dati inseriti 

**Oracolo** La pubblicazione del Need non prosegue, essendo che la descrizione è troppo breve 

**Nome** 

CM2,VE2,FN2,LN3,F TC_GN2_11 **Test Frame** I2,LCAP2,LI3,LD2 

##### **Pre-condizione** 

Il pubblico amministratore ha effettuato l'accesso alla piattaforma, si trova nel modulo di pubblicazione di un nuovo Need e gestisce almeno un emergenza attiva salvata sulla piattaforma. Circa le emergenze attive, si verifica quanto segue: 

**Emergenza attiva gestita dal pubblico amministratore:** Esondazione Fiume Savio **Emergenza attiva NON gestita dal pubblico amministratore:** Esondazione Fiume Sarno 

##### **Flusso degli eventi** 

1. Il pubblico amministratore ha inserito nel modulo di aggiunta i seguenti input 

|Input|Valore|
|---|---|
|Emergenza|Esondazione Fiume Savio|
|Nome|Soccorso Esondazione Fiume<br>Savio|
|Indirizzo|Via Ragazzena 12, 48015  Cervia|
|Descrizione|In vista dell’avvenuta esondazione<br>è richiesto supporto  supporto<br>supporto supporto supporto<br>supporto supporto supporto<br>supporto supporto supporto<br>supporto supporto supporto<br>supporto supporto supporto<br>supporto supporto supporto<br>supporto supporto supporto<br>supporto supporto supporto<br>supporto supporto supporto<br>supporto supporto supporto<br>supporto supporto supporto<br>supporto supporto supporto<br>supporto supporto supporto<br>supporto supporto supporto<br>supporto supporto supporto|



||supporto supporto supporto<br>supporto supporto supporto<br>supporto supporto supporto|
|---|---|
|Gravità|alta|
|Competenze richieste|Primo soccorso, Lavoro di squadra|
|Mezzi e attrezzature necessari|Sacchi di sabbia, Motopompe|
|Numero volontari richiesti|5|
|2. Il pubblico amministratore clicc<br>3. Il sistema verifica la validità dei d<br>**Or**|a sul pulsante “Avanti”<br>i    ati inseriti<br>**acolo**|



La pubblicazione del Need non prosegue, essendo che la descrizione è troppo lunga. 

CM2,VE2,FN2,LN3,F **Nome** TC_GN2_12 **Test Frame** I2,LCAP2,LI3,LD3,V G1 

##### **Pre-condizione** 

Il pubblico amministratore ha effettuato l'accesso alla piattaforma, si trova nel modulo di pubblicazione di un nuovo Need e gestisce almeno un emergenza attiva salvata sulla piattaforma. Circa le emergenze attive, si verifica quanto segue: 

**Emergenza attiva gestita dal pubblico amministratore:** Esondazione Fiume Savio 

**Emergenza attiva NON gestita dal pubblico amministratore:** Esondazione Fiume Sarno 

##### **Flusso degli eventi** 

1. Il pubblico amministratore ha inserito nel modulo di aggiunta i seguenti input 

|Input|Valore|
|---|---|
|Emergenza|Esondazione Fiume Savio|
|Nome|Soccorso Esondazione Fiume<br>Savio|
|Indirizzo|Via Ragazzena 12, 48015  Cervia|
|Descrizione|In vista dell’avvenuta esondazione<br>è richiesto supporto|
|Gravità|Gravissima|
|Competenze richieste|Primo soccorso, Lavoro di squadra|
|Mezzi e attrezzature necessari|Sacchi di sabbia, Motopompe|
|Numero volontari richiesti|5|



2. Il pubblico amministratore clicca sul pulsante “Avanti” 

3. Il sistema verifica la validità dei dati inseriti 

**Oracolo** 

La pubblicazione del Need non prosegue, essendo il valore in gravità non è ammesso. 

CM2,VE2,FN2,LN3,F **Nome** TC_GN2_13 **Test Frame** I2,LCAP2,LI3,LD3,V G2,VC1 

##### **Pre-condizione** 

Il pubblico amministratore ha effettuato l'accesso alla piattaforma, si trova nel modulo di pubblicazione di un nuovo Need e gestisce almeno un emergenza attiva salvata sulla piattaforma. Circa le emergenze attive, si verifica quanto segue: 

**Emergenza attiva gestita dal pubblico amministratore:** Esondazione Fiume Savio 

**Emergenza attiva NON gestita dal pubblico amministratore:** Esondazione Fiume Sarno 

Circa le competenze richieste, la competenza “Bravura ai videogiochi” non è presente nell’elenco. 

##### **Flusso degli eventi** 

1. Il pubblico amministratore ha inserito nel modulo di aggiunta i seguenti input 

|Input|Valore|
|---|---|
|Emergenza|Esondazione Fiume Savio|
|Nome|Soccorso Esondazione Fiume<br>Savio|
|Indirizzo|Via Ragazzena 12, 48015  Cervia|
|Descrizione|In vista dell’avvenuta esondazione<br>è richiesto supporto|
|Gravità|alta|
|Competenze richieste|Bravura ai videogiochi|
|Mezzi e attrezzature necessari|Sacchi di sabbia, Motopompe|
|Numero volontari richiesti|5|



2. Il pubblico amministratore clicca sul pulsante “Avanti” 

3. Il sistema verifica la validità dei dati inseriti 

**Oracolo** La pubblicazione del Need non prosegue, essendo che il valore in competenze richieste non è ammesso. 

CM2,VE2,FN2,LN3,F **Nome** TC_GN2_14 **Test Frame** I2,LCAP2,LI3,LD3,V G2,VC2,VM1 **Pre-condizione** 

Il pubblico amministratore ha effettuato l'accesso alla piattaforma, si trova nel modulo di pubblicazione di un nuovo Need e gestisce almeno un emergenza attiva salvata sulla piattaforma. Circa le emergenze attive, si verifica quanto segue: 

**Emergenza attiva gestita dal pubblico amministratore:** Esondazione Fiume Savio 

**Emergenza attiva NON gestita dal pubblico amministratore:** Esondazione Fiume Sarno 

Circa i mezzi richiesti, il mezzo “Astronave” non è presente nell’elenco. 

##### **Flusso degli eventi** 

1. Il pubblico amministratore ha inserito nel modulo di aggiunta i seguenti input 

|Input|Valore|
|---|---|
|Emergenza|Esondazione Fiume Savio|
|Nome|Soccorso Esondazione Fiume<br>Savio|
|Indirizzo|Via Ragazzena 12, 48015  Cervia|
|Descrizione|In vista dell’avvenuta esondazione<br>è richiesto supporto|
|Gravità|alta|
|Competenze richieste|Primo soccorso, Lavoro di squadra|
|Mezzi e attrezzature necessari|Astronave|
|Numero volontari richiesti|5|



2. Il pubblico amministratore clicca sul pulsante “Avanti” 3. Il sistema verifica la validità dei dati inseriti 

**Oracolo** La pubblicazione del Need non prosegue, essendo che il valore in mezzi e competenze richiesti non è ammesso. 

CM2,VE2,FN2,LN3,F **Nome** TC_GN2_15 **Test Frame** I2,LCAP2,LI3,LD3,V G2,VC2,VM2,VV1 

##### **Pre-condizione** 

Il pubblico amministratore ha effettuato l'accesso alla piattaforma, si trova nel modulo di pubblicazione di un nuovo Need e gestisce almeno un emergenza attiva salvata sulla piattaforma. Circa le emergenze attive, si verifica quanto segue: 

**Emergenza attiva gestita dal pubblico amministratore:** Esondazione Fiume Savio 

**Emergenza attiva NON gestita dal pubblico amministratore:** Esondazione Fiume Sarno 

##### **Flusso degli eventi** 

1. Il pubblico amministratore ha inserito nel modulo di aggiunta i seguenti input 

|Input|Valore|
|---|---|
|Emergenza|Esondazione Fiume Savio|
|Nome|Soccorso Esondazione Fiume<br>Savio|
|Indirizzo|Via Ragazzena 12, 48015 Cervia|
|Descrizione|In vista dell’avvenuta esondazione<br>è richiesto supporto|
|Gravità|alta|
|Competenze richieste|Primo soccorso, Lavoro di squadra|
|Mezzi e attrezzature necessari|Sacchi di sabbia, Motopompe|
|Numero volontari richiesti|500|



2. Il pubblico amministratore clicca sul pulsante “Avanti” 

3. Il sistema verifica la validità dei dati inseriti 

**Oracolo** 

La pubblicazione del Need non prosegue, essendo che il valore in numero di volontari richiesti non è ammesso 

CM2,VE2,FN2,LN3,F I2,LCAP2,LI3,LD3,V **Nome** TC_GN2_16 **Test Frame** G2,VC2,VM2,VV2, EC1 

##### **Pre-condizione** 

Il pubblico amministratore ha effettuato l'accesso alla piattaforma, si trova nel modulo di pubblicazione di un nuovo Need e gestisce almeno un emergenza attiva salvata sulla piattaforma. Circa le emergenze attive, si verifica quanto segue: 

**Emergenza attiva gestita dal pubblico amministratore:** Esondazione Fiume Savio 

**Emergenza attiva NON gestita dal pubblico amministratore:** Esondazione Fiume Sarno 

**Flusso degli eventi** 

1. Il pubblico amministratore ha inserito nel modulo di aggiunta i seguenti input 

|Input|Valore|
|---|---|
|Emergenza|Esondazione Fiume Savio|
|Nome|Soccorso Esondazione Fiume<br>Savio|
|Indirizzo|Via Ragazzena 12, 00000 Cervia|
|Descrizione|In vista dell’avvenuta esondazione<br>è richiesto supporto|
|Gravità|alta|
|Competenze richieste|Primo soccorso, Lavoro di squadra|
|Mezzi e attrezzature necessari|Sacchi di sabbia, Motopompe|
|Numero volontari richiesti|5|



2. Il pubblico amministratore clicca sul pulsante “Avanti” 

3. Il sistema verifica la validità dei dati inseriti 

**Oracolo** La pubblicazione del Need non prosegue, essendo che il CAP indicato non è presente nell'elenco dei CAP. 

CM2,VE2,FN2,LN3,F I2,LCAP2,LI3,LD3,V **Nome** TC_GN2_17 **Test Frame** G2,VC2,VM2,VV2, EC2,CR1 

##### **Pre-condizione** 

Il pubblico amministratore ha effettuato l'accesso alla piattaforma, si trova nel modulo di pubblicazione di un nuovo Need e gestisce almeno un emergenza attiva salvata sulla piattaforma. Circa le emergenze attive, si verifica quanto segue: 

**Emergenza attiva gestita dal pubblico amministratore:** Esondazione Fiume Savio 

**Emergenza attiva NON gestita dal pubblico amministratore:** Esondazione Fiume Sarno 

##### **Flusso degli eventi** 

1. Il pubblico amministratore ha inserito nel modulo di aggiunta i seguenti input 

|Input|Valore|
|---|---|
|Emergenza|Esondazione Fiume Savio|
|Nome|Soccorso Esondazione Fiume<br>Savio|
|Indirizzo|Via Ragazzena 12, 48015 Cervia|
|Descrizione|In vista dell’avvenuta esondazione<br>è richiesto supporto|
|Gravità|alta|
|Competenze richieste|Primo soccorso, Lavoro di squadra|
|Mezzi e attrezzature necessari|Sacchi di sabbia, Motopompe|
|Numero volontari richiesti|5|



2. Il pubblico amministratore clicca sul pulsante “Avanti” 

3. Il sistema verifica la validità dei dati inseriti, mostrando in seguito il riepilogo dei dati inseriti 

4. Il pubblico amministratore decide di tornare al modulo e clicca sul 

pulsante “indietro”. 

**Oracolo** Il Sistema mostra nuovamente il modulo di pubblicazione del Need, mantenendo tutti i valori precedentemente inseriti e consentendo al Pubblico amministratore di modificarli. Il Need non viene pubblicato. 

CM2,VE2,FN2,LN3,F I2,LCAP2,LI3,LD3,V **Nome** TC_GN2_18 **Test Frame** G2,VC2,VM2,VV2, EC2,CR2,ES1 

##### **Pre-condizione** 

Il pubblico amministratore ha effettuato l'accesso alla piattaforma, si trova nel modulo di pubblicazione di un nuovo Need e gestisce almeno un emergenza attiva salvata sulla piattaforma. Circa le emergenze attive, si verifica quanto segue: 

**Emergenza attiva gestita dal pubblico amministratore:** Esondazione Fiume Savio **Emergenza attiva NON gestita dal pubblico amministratore:** Esondazione Fiume Sarno 

##### **Flusso degli eventi** 

1. Il pubblico amministratore ha inserito nel modulo di aggiunta i seguenti input 

|Input|Valore|
|---|---|
|Emergenza|Esondazione Fiume Savio|
|Nome|Soccorso Esondazione Fiume<br>Savio|
|Indirizzo|Via Ragazzena 12, 48015 Cervia|
|Descrizione|In vista dell’avvenuta esondazione<br>è richiesto supporto|
|Gravità|alta|
|Competenze richieste|Primo soccorso, Lavoro di squadra|
|Mezzi e attrezzature necessari|Sacchi di sabbia, Motopompe|
|Numero volontari richiesti|5|



2. Il pubblico amministratore clicca sul pulsante “Avanti” 

3. Il sistema verifica la validità dei dati inseriti, mostrando in seguito il riepilogo dei dati inseriti 

4. Il pubblico amministratore preme su “Pubblica Need 

5. Si verifica un errore imprevisto da parte del sistema. 

**Oracolo** Il Sistema rileva un errore durante il salvataggio. Il nuovo Need non risulta salvato né visibile ai volontari. 

CM2,VE2,FN2,LN3,F I2,LCAP2,LI3,LD3,V **Nome** TC_GN2_19 **Test Frame** G2,VC2,VM2,VV2, EC2,CR2,ES2 

##### **Pre-condizione** 

Il pubblico amministratore ha effettuato l'accesso alla piattaforma, si trova nel modulo di pubblicazione di un nuovo Need e gestisce almeno un emergenza attiva salvata sulla piattaforma. Circa le emergenze attive, si verifica quanto segue: 

**Emergenza attiva gestita dal pubblico amministratore:** Esondazione Fiume Savio 

**Emergenza attiva NON gestita dal pubblico amministratore:** Esondazione Fiume Sarno 

**Flusso degli eventi** 

1. Il pubblico amministratore ha inserito nel modulo di aggiunta i seguenti input 

|Input|Valore|
|---|---|
|Emergenza|Esondazione Fiume Savio|
|Nome|Soccorso Esondazione Fiume<br>Savio|
|Indirizzo|Via Ragazzena 12, 48015 Cervia|
|Descrizione|In vista dell’avvenuta esondazione<br>è richiesto supporto|
|Gravità|alta|
|Competenze richieste|Primo soccorso, Lavoro di squadra|
|Mezzi e attrezzature necessari|Sacchi di sabbia, Motopompe|
|Numero volontari richiesti|5|



2. Il pubblico amministratore clicca sul pulsante “Avanti” 

3. Il Sistema mostra il riepilogo delle informazioni, insieme ai pulsanti «Pubblica Need» e «Indietro». 

4. Il Pubblico amministratore verifica le informazioni e clicca sul pulsante «Pubblica Need» 

**Oracolo** 

La pubblicazione del Need procede e va a buon fine. 

#### 1.2.3 - Modifica Need 

**Nome** TC_GN3_1 **Test Frame** CM1 **Pre-condizione** Il Pubblico Amministratore è autenticato e si trova nel modulo precompilato di modifica del Need attivo “Sgombero fango via Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n = 10 volontari già assegnati su 10, stato “coperto” e tutti i campi precompilati con valori validi). 

|**Flusso degli eventi**|
|---|
|1. Il Pubblico Amministratore modifica nel modulo precompilato il<br>seguente campo:|
|Input<br>Valore|
|Nome<br>Sgombero fango urgente|



2. Il Pubblico Amministratore clicca sul pulsante “Annulla”. 

##### **Oracolo** 

La modifica del Need viene annullata. Il sistema chiude il modulo senza salvare le modifiche effettuate, mantiene inalterati i dati del Need e mostra la lista dei Need attivi. 

|**Nome**<br>TC_GN3_2|**Test Frame**<br>CM2, LN1<br>**Pre-condizione**|
|---|---|



Il Pubblico Amministratore è autenticato e si trova nel modulo precompilato di modifica del Need attivo “Sgombero fango via Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n = 10 volontari già assegnati su 10, stato “coperto” e tutti i campi precompilati con valori validi). 

##### **Flusso degli eventi** 



<!-- Start of picture text -->
1. Il Pubblico Amministratore modifica nel modulo precompilato il<br>seguente campo (lasciando invariati gli altri campi validi):<br>Input  Valore<br>Nome  S<br>2. Il Pubblico Amministratore clicca sul pulsante “Avanti”.<br>Oracolo<br>La modifica del Need non prosegue. Il sistema rileva che la lunghezza<br>del campo “Nome” è inferiore a 2 caratteri, evidenzia il campo, richiede<br>la correzione del dato e mantiene inalterate le informazioni precedenti<br>del Need (“Sgombero fango via Ravegnana”).<br>Nome  TC_GN3_3  Test Frame  CM2, LN2<br>Pre-condizione<br>Il Pubblico Amministratore è autenticato e si trova nel modulo<br>precompilato di modifica del Need attivo “Sgombero fango via<br>Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n =<br>10 volontari già assegnati su 10, stato “coperto” e tutti i campi<br>precompilati con valori validi).<br>Flusso degli eventi<br>1. Il Pubblico Amministratore modifica nel modulo precompilato il<br>seguente campo (lasciando invariati gli altri campi validi):<br>Input  Valore<br>Nome  Sgombero fango e messa in sicurezza<br>argini via Ravegnana Nord<br>2. Il Pubblico Amministratore clicca sul pulsante “Avanti”.<br>Oracolo<br>La modifica del Need non prosegue. Il sistema rileva che la lunghezza<br>del campo “Nome” supera il limite massimo consentito di 60 caratteri,<br>evidenzia il campo, richiede la correzione del dato e mantiene<br>inalterate le informazioni precedenti del Need.<br>Nome  TC_GN3_4  Test Frame  CM2, LN3, FN1<br><!-- End of picture text -->



<!-- Start of picture text -->
Pre-condizione<br>Il Pubblico Amministratore è autenticato e si trova nel modulo<br>precompilato di modifica del Need attivo “Sgombero fango via<br>Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n =<br>10 volontari già assegnati su 10, stato “coperto” e tutti i campi<br>precompilati con valori validi).<br>Flusso degli eventi<br>1. Il Pubblico Amministratore modifica nel modulo precompilato il<br>seguente campo (lasciando invariati gli altri campi validi):<br>Input  Valore<br>Nome  Sgombero fango 2<br>2. Il Pubblico Amministratore clicca sul pulsante “Avanti”.<br>Oracolo<br>La modifica del Need non prosegue. Il sistema rileva che il campo<br>“Nome” non rispetta il formato previsto (contiene caratteri numerici),<br>evidenzia il campo, richiede la correzione del dato e mantiene<br>inalterate le informazioni precedenti del Need.<br>Nome  TC_GN3_5  Test Frame  CM2, LN3, FN2, LI1<br>Pre-condizione<br>Il Pubblico Amministratore è autenticato e si trova nel modulo<br>precompilato di modifica del Need attivo “Sgombero fango via<br>Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n =<br>10 volontari già assegnati su 10, stato “coperto” e tutti i campi<br>precompilati con valori validi).<br>Flusso degli eventi<br>1. Il Pubblico Amministratore modifica nel modulo precompilato il<br>seguente campo (lasciando invariati gli altri campi validi):<br>Input  Valore<br>Indirizzo del luogo  Via Roma 1<br>dell’intervento<br>2. Il Pubblico Amministratore clicca sul pulsante “Avanti”.<br><!-- End of picture text -->

##### **Oracolo** 

La modifica del Need non prosegue. Il sistema rileva che la lunghezza dell’indirizzo è inferiore al minimo consentito di 15 caratteri, evidenzia il campo “Indirizzo del luogo dell’intervento”, richiede la correzione del dato e mantiene inalterate le informazioni precedenti del Need. 

|**Nome**<br>TC_GN3_6|**Test Frame**<br>**Pre-condizione**|CM2, LN3, FN2, LI2|
|---|---|---|



Il Pubblico Amministratore è autenticato e si trova nel modulo precompilato di modifica del Need attivo “Sgombero fango via Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n = 10 volontari già assegnati su 10, stato “coperto” e tutti i campi precompilati con valori validi). 

##### **Flusso degli eventi** 

1. Il Pubblico Amministratore modifica nel modulo precompilato il seguente campo (lasciando invariati gli altri campi validi): 

|Input|Valore|
|---|---|
|Indirizzo del luogo<br>dell’intervento|Via Ravegnana 12, 48018 Faenza<br>Provincia di Ravenna Regione Emilia<br>Romagna Zona Industriale Sud<br>Comparto Operativo Protezione Civile<br>Settore Logistico Comunale Area<br>Raccolta Mezzi Soccorso Piazzale<br>Emergenza Alluvione Ingresso<br>Principale Lato Fiume Lamone Civico<br>Secondario|



##### 2. Il Pubblico Amministratore clicca sul pulsante “Avanti”. 

##### **Oracolo** 

La modifica del Need non prosegue. Il sistema rileva che la lunghezza dell’indirizzo supera il limite massimo consentito di 255 caratteri, evidenzia il campo “Indirizzo del luogo dell’intervento”, richiede la correzione del dato e mantiene inalterate le informazioni precedenti del Need. 

|**Nome**|TC_GN3_7|**Test Frame**<br>CM2, LN3, FN2, LI3, FI1<br>**Pre-condizione**|
|---|---|---|



Il Pubblico Amministratore è autenticato e si trova nel modulo precompilato di modifica del Need attivo “Sgombero fango via Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n = 10 volontari già assegnati su 10, stato “coperto” e tutti i campi precompilati con valori validi). 

##### **Flusso degli eventi** 

1. Il Pubblico Amministratore modifica nel modulo precompilato il seguente campo (lasciando invariati gli altri campi validi): 



<!-- Start of picture text -->
Input  Valore<br>Indirizzo del luogo  Via Ravegnana, 48018 Faenza<br>dell’intervento<br><!-- End of picture text -->

2. Il Pubblico Amministratore clicca sul pulsante “Avanti”. 

##### **Oracolo** 

La modifica del Need non prosegue. Il sistema rileva che il formato dell’indirizzo non è rispettato (numero civico assente), evidenzia il campo “Indirizzo del luogo dell’intervento”, richiede la correzione del dato e mantiene inalterate le informazioni precedenti del Need. 



<!-- Start of picture text -->
CM2, LN3, FN2, LI3, FI2,<br>Nome  TC_GN3_8  Test Frame<br>LCAP1<br>Pre-condizione<br>Il Pubblico Amministratore è autenticato e si trova nel modulo<br>precompilato di modifica del Need attivo “Sgombero fango via<br>Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n =<br>10 volontari già assegnati su 10, stato “coperto” e tutti i campi<br>precompilati con valori validi).<br>Flusso degli eventi<br>1. Il Pubblico Amministratore modifica nel modulo precompilato il<br>seguente campo (lasciando invariati gli altri campi validi):<br>Input  Valore<br>Indirizzo del luogo  Via Ravegnana 12, 480 Faenza<br>dell’intervento<br>2. Il Pubblico Amministratore clicca sul pulsante “Avanti”.<br><!-- End of picture text -->



<!-- Start of picture text -->
CM2, LN3, FN2, LI3, FI2,<br>Nome  TC_GN3_8  Test Frame<br>LCAP1<br>Pre-condizione<br>Il Pubblico Amministratore è autenticato e si trova nel modulo<br>precompilato di modifica del Need attivo “Sgombero fango via<br>Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n =<br>10 volontari già assegnati su 10, stato “coperto” e tutti i campi<br>precompilati con valori validi).<br>Flusso degli eventi<br>1. Il Pubblico Amministratore modifica nel modulo precompilato il<br>seguente campo (lasciando invariati gli altri campi validi):<br>Input  Valore<br>Indirizzo del luogo  Via Ravegnana 12, 480 Faenza<br>dell’intervento<br>2. Il Pubblico Amministratore clicca sul pulsante “Avanti”.<br><!-- End of picture text -->

##### **Oracolo** 

La modifica del Need non prosegue. Il sistema rileva che il CAP inserito non è composto da 5 cifre, evidenzia il campo “Indirizzo del luogo dell’intervento”, richiede la correzione del dato e mantiene inalterate le informazioni precedenti del Need. 

CM2, LN3, FN2, LI3, FI2, **Nome** TC_GN3_9 **Test Frame** LCAP2, LD1 **Pre-condizione** 

Il Pubblico Amministratore è autenticato e si trova nel modulo precompilato di modifica del Need attivo “Sgombero fango via Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n = 10 volontari già assegnati su 10, stato “coperto” e tutti i campi precompilati con valori validi). 

##### **Flusso degli eventi** 

1. Il Pubblico Amministratore modifica nel modulo precompilato il seguente campo (lasciando invariati gli altri campi validi): 



<!-- Start of picture text -->
Input  Valore<br>Descrizione  (vuoto)<br><!-- End of picture text -->

2. Il Pubblico Amministratore clicca sul pulsante “Avanti”. 

##### **Oracolo** 

La modifica del Need non prosegue. Il sistema rileva che il campo “Descrizione” è vuoto, evidenzia il campo, richiede la compilazione del dato e mantiene inalterate le informazioni precedenti del Need. 



<!-- Start of picture text -->
CM2, LN3, FN2, LI3, FI2,<br>Nome  TC_GN3_10  Test Frame<br>LCAP2, LD2<br>Pre-condizione<br>Il Pubblico Amministratore è autenticato e si trova nel modulo<br>precompilato di modifica del Need attivo “Sgombero fango via<br>Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n =<br>10 volontari già assegnati su 10, stato “coperto” e tutti i campi<br>precompilati con valori validi).<br>Flusso degli eventi<br><!-- End of picture text -->



<!-- Start of picture text -->
1. Il Pubblico Amministratore modifica nel modulo precompilato il<br>seguente campo (lasciando invariati gli altri campi validi):<br>Input  Valore<br>Descrizione  In seguito all’aggravarsi dell’alluvione<br>nella zona sud del Comune di Faenza è<br>richiesto supporto urgente per lo<br>sgombero del fango lungo tutta via<br>Ravegnana, inclusi gli accessi pedonali,<br>i cortili interni, le cantine allagate e le<br>aree di sosta limitrofe al fine di<br>consentire il transito dei mezzi di<br>soccorso.<br>2. Il Pubblico Amministratore clicca sul pulsante “Avanti”.<br>Oracolo<br>La modifica del Need non prosegue. Il sistema rileva che la lunghezza<br>del campo “Descrizione” supera il limite massimo consentito di 256<br>caratteri, evidenzia il campo, richiede la correzione del dato e mantiene<br>inalterate le informazioni precedenti del Need.<br>CM2, LN3, FN2, LI3, FI2,<br>Nome  TC_GN3_11  Test Frame<br>LCAP2, LD3, VG1<br>Pre-condizione<br>Il Pubblico Amministratore è autenticato e si trova nel modulo<br>precompilato di modifica del Need attivo “Sgombero fango via<br>Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n =<br>10 volontari già assegnati su 10, stato “coperto” e tutti i campi<br>precompilati con valori validi).<br>Flusso degli eventi<br>1. Il Pubblico Amministratore lascia vuoto il campo “Gravità”,<br>mantenendo validi gli altri campi:<br>Input  Valore<br>Gravità  (vuoto)<br>2. Il Pubblico Amministratore clicca sul pulsante “Avanti”.<br>Oracolo<br><!-- End of picture text -->

La modifica del Need non prosegue. Il sistema rileva che non è stato selezionato alcun livello di gravità, evidenzia il campo “Gravità”, richiede la selezione di un valore valido e mantiene inalterate le informazioni precedenti del Need. 



<!-- Start of picture text -->
CM2, LN3, FN2, LI3, FI2,<br>Nome  TC_GN3_12  Test Frame<br>LCAP2, LD3, VG2<br>Pre-condizione<br>Il Pubblico Amministratore è autenticato e si trova nel modulo<br>precompilato di modifica del Need attivo “Sgombero fango via<br>Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n =<br>10 volontari già assegnati su 10, stato “coperto” e tutti i campi<br>precompilati con valori validi).<br>Flusso degli eventi<br>1. Il Pubblico Amministratore invia un valore di gravità non ammesso,<br>mantenendo validi gli altri campi:<br>Input  Valore<br>Gravità  gravissima<br>2. Il Pubblico Amministratore clicca sul pulsante “Avanti”.<br>Oracolo<br>La modifica del Need non prosegue. Il sistema rileva che il valore<br>indicato in “Gravità” non appartiene all’elenco consentito, evidenzia il<br>campo, richiede la correzione del dato e mantiene inalterate le<br>informazioni precedenti del Need.<br><!-- End of picture text -->



<!-- Start of picture text -->
CM2, LN3, FN2, LI3, FI2,<br>Nome  TC_GN3_13  Test Frame<br>LCAP2, LD3, VG3, QC1<br>Pre-condizione<br>Il Pubblico Amministratore è autenticato e si trova nel modulo<br>precompilato di modifica del Need attivo “Sgombero fango via<br>Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n =<br>10 volontari già assegnati su 10, stato “coperto” e tutti i campi<br>precompilati con valori validi).<br>Flusso degli eventi<br><!-- End of picture text -->



<!-- Start of picture text -->
1. Il Pubblico Amministratore modifica nel modulo precompilato il<br>seguente campo (lasciando invariati gli altri campi validi):<br>Input  Valore<br>Competenze  (nessuna selezione)<br>richieste<br><!-- End of picture text -->

2. Il Pubblico Amministratore clicca sul pulsante “Avanti”. 

##### **Oracolo** 

La modifica del Need non prosegue. Il sistema rileva che non è stata selezionata alcuna competenza richiesta, evidenzia il campo “Competenze richieste”, invita a selezionare almeno una competenza e mantiene inalterate le informazioni precedenti del Need. 



<!-- Start of picture text -->
CM2, LN3, FN2, LI3, FI2,<br>Nome  TC_GN3_14  Test Frame<br>LCAP2, LD3, VG3, QC3, VC1<br>Pre-condizione<br>Il Pubblico Amministratore è autenticato e si trova nel modulo<br>precompilato di modifica del Need attivo “Sgombero fango via<br>Ravegnana” (con n = 10 volontari già assegnati su 10, stato “coperto” e<br>tutti i campi precompilati validi). La competenza “Primo soccorso”<br>appartiene all’elenco delle competenze consentite, mentre “Bravura ai<br>videogiochi” non vi appartiene.<br>Flusso degli eventi<br>1. Il Pubblico Amministratore imposta una selezione multipla<br>contenente una competenza valida e una non ammessa, lasciando<br>invariati gli altri campi validi:<br>Input  Valore<br>Competenze  Primo soccorso, Bravura ai videogiochi<br>richieste<br>2. Il Pubblico Amministratore clicca sul pulsante “Avanti”.<br>Oracolo<br><!-- End of picture text -->

La modifica del Need non prosegue. Il sistema rileva che almeno una delle competenze indicate non appartiene all’elenco ammesso, evidenzia il campo “Competenze richieste”, richiede la correzione della selezione e mantiene inalterate le informazioni precedenti del Need. 



<!-- Start of picture text -->
CM2, LN3, FN2, LI3, FI2,<br>LCAP2, LD3, VG3, QC2, VC2,<br>Nome  TC_GN3_15  Test Frame<br>QM1, QA2, FV2, VV5, EC2,<br>CF2, ERR2<br>Pre-condizione<br>Il Pubblico Amministratore è autenticato e si trova nel modulo<br>precompilato di modifica del Need attivo “Sgombero fango via<br>Ravegnana” associato all’emergenza “Allagamento zona Sud”, nello<br>stato “aperto” con n = 10 volontari già assegnati su 15 richiesti. Il Need<br>richiede la competenza “Primo soccorso” e il mezzo “Motopompe”. Tutti<br>i campi precompilati contengono valori validi e il salvataggio avviene<br>senza errori tecnici.<br>Flusso degli eventi<br>1. Il Pubblico Amministratore modifica nel modulo precompilato il<br>seguente campo (lasciando invariati gli altri campi validi):<br>2. Il Pubblico Amministratore clicca sul pulsante “Avanti”.<br>3. Il sistema verifica la validità dei dati e mostra il riepilogo delle<br>modifiche.<br>4. Il Pubblico Amministratore clicca sul pulsante “Conferma<br>modifiche”.<br>Oracolo<br>La modifica del Need va a buon fine. Il sistema salva le modifiche<br>rimuovendo tutti i mezzi e le attrezzature precedentemente richiesti,<br>mantiene la competenza “Primo soccorso”, la copertura 10/15, lo stato<br>“aperto” e l’emergenza associata invariati, rende visibili ai volontari le<br>informazioni aggiornate e mostra un messaggio di conferma.<br><!-- End of picture text -->

|Input|Valore|
|---|---|
|Mezzi e attrezzature<br>necessari|(nessuna selezione)|



||||CM2, LN3, FN2, LI3, FI2,|
|---|---|---|---|
|**Nome**|TC_GN3_16|**Test Frame**|LCAP2, LD3, VG3, QC2, VC2,|
||||QM3, VM1|



##### **Pre-condizione** 

Il Pubblico Amministratore è autenticato e si trova nel modulo precompilato di modifica del Need attivo “Sgombero fango via Ravegnana” (con n = 10 volontari già assegnati su 10, stato “coperto” e tutti i campi precompilati validi). Il mezzo “Motopompe” appartiene all’elenco dei mezzi consentiti, mentre “Jet privato” non vi appartiene. 

##### **Flusso degli eventi** 

1. Il Pubblico Amministratore imposta una selezione multipla contenente un mezzo valido e uno non ammesso, lasciando invariati gli altri campi validi: 

|Input|Valore|
|---|---|
|Mezzi e attrezzature<br>necessari|Motopompe, Jet privato|



##### 2. Il Pubblico Amministratore clicca sul pulsante “Avanti”. 

##### **Oracolo** 

La modifica del Need non prosegue. Il sistema rileva che almeno uno dei mezzi o delle attrezzature indicati non appartiene all’elenco ammesso, evidenzia il campo “Mezzi e attrezzature necessari”, richiede la correzione della selezione e mantiene inalterate le informazioni precedenti del Need. 

CM2, LN3, FN2, LI3, FI2, **Nome** TC_GN3_17 **Test Frame** LCAP2, LD3, VG3, QC2, VC2, QM2, VM2, QA2, FV1 **Pre-condizione** 

Il Pubblico Amministratore è autenticato e si trova nel modulo precompilato di modifica del Need attivo “Sgombero fango via Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n = 10 volontari già assegnati su 10, stato “coperto” e tutti i campi precompilati con valori validi). 

##### **Flusso degli eventi** 

1. Il Pubblico Amministratore modifica nel modulo precompilato il seguente campo, lasciando invariati gli altri campi validi: 



<!-- Start of picture text -->
Input  Valore<br>Numero volontari  venti<br>richiesti<br><!-- End of picture text -->

2. Il Pubblico Amministratore clicca sul pulsante “Avanti”. 

##### **Oracolo** 

La modifica del Need non prosegue. Il sistema rileva che il campo “Numero volontari richiesti” non rispetta il formato numerico intero richiesto, evidenzia il campo, richiede la correzione del dato e mantiene inalterate le informazioni precedenti del Need. 



<!-- Start of picture text -->
CM2, LN3, FN2, LI3, FI2,<br>Nome  TC_GN3_18  Test Frame  LCAP2, LD3, VG3, QC2, VC2,<br>QM2, VM2, QA1, FV2, VV1<br>Pre-condizione<br>Il Pubblico Amministratore è autenticato e si trova nel modulo<br>precompilato di modifica del Need attivo “Sgombero fango via<br>Ravegnana” associato all’emergenza “Allagamento zona Sud”, nello<br>stato “aperto” e senza volontari ancora assegnati (n = 0 volontari<br>assegnati su 10 richiesti, tutti i campi precompilati validi).<br>Flusso degli eventi<br>1. Il Pubblico Amministratore modifica nel modulo precompilato il<br>seguente campo (lasciando invariati gli altri campi validi):<br>Input  Valore<br>Numero volontari  0<br>richiesti<br>2. Il Pubblico Amministratore clicca sul pulsante “Avanti”.<br>Oracolo<br><!-- End of picture text -->



<!-- Start of picture text -->
CM2, LN3, FN2, LI3, FI2,<br>Nome  TC_GN3_18  Test Frame  LCAP2, LD3, VG3, QC2, VC2,<br>QM2, VM2, QA1, FV2, VV1<br>Pre-condizione<br>Il Pubblico Amministratore è autenticato e si trova nel modulo<br>precompilato di modifica del Need attivo “Sgombero fango via<br>Ravegnana” associato all’emergenza “Allagamento zona Sud”, nello<br>stato “aperto” e senza volontari ancora assegnati (n = 0 volontari<br>assegnati su 10 richiesti, tutti i campi precompilati validi).<br>Flusso degli eventi<br>1. Il Pubblico Amministratore modifica nel modulo precompilato il<br>seguente campo (lasciando invariati gli altri campi validi):<br>Input  Valore<br>Numero volontari  0<br>richiesti<br>2. Il Pubblico Amministratore clicca sul pulsante “Avanti”.<br>Oracolo<br><!-- End of picture text -->

- La modifica del Need non prosegue. Il sistema rileva che il numero di volontari richiesti è inferiore a 1 (non positivo), evidenzia il campo 

- “Numero volontari richiesti”, richiede la correzione del dato e mantiene inalterate le informazioni precedenti del Need (copertura 0/10, stato “aperto”). 



<!-- Start of picture text -->
CM2, LN3, FN2, LI3, FI2,<br>Nome  TC_GN3_19  Test Frame  LCAP2, LD3, VG3, QC2, VC2,<br>QM2, VM2, QA2, FV2, VV2<br>Pre-condizione<br>Il Pubblico Amministratore è autenticato e si trova nel modulo<br>precompilato di modifica del Need attivo “Sgombero fango via<br>Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n =<br>10 volontari già assegnati su 10, stato “coperto” e tutti i campi<br>precompilati con valori validi).<br>Flusso degli eventi<br>1. Il Pubblico Amministratore modifica nel modulo precompilato il<br>seguente campo (lasciando invariati gli altri campi validi):<br>2. Il Pubblico Amministratore clicca sul pulsante “Avanti”.<br>Oracolo<br>La modifica del Need non prosegue. Il sistema rileva che il numero di<br>volontari richiesti supera il limite massimo consentito di 100, evidenzia il<br>campo “Numero volontari richiesti”, richiede la correzione del dato e<br>mantiene inalterate le informazioni precedenti del Need (copertura<br>10/10, stato “coperto”).<br><!-- End of picture text -->

|Input|Valore|
|---|---|
|Numero volontari|101|
|richiesti||



||||CM2, LN3, FN2, LI3, FI2,|
|---|---|---|---|
|**Nome**|TC_GN3_20|**Test Frame**|LCAP2, LD3, VG3, QC2, VC2,|
||||QM2, VM2, QA2, FV2, VV3|
|||**Pre-condizio**|**ne**|



Il Pubblico Amministratore è autenticato e si trova nel modulo precompilato di modifica del Need attivo “Sgombero fango via Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n = 10 volontari già assegnati su 10, stato “coperto” e tutti i campi precompilati con valori validi). 

##### **Flusso degli eventi** 

1. Il Pubblico Amministratore modifica nel modulo precompilato il seguente campo (lasciando invariati gli altri campi validi): 

|Input|Valore|
|---|---|
|Numero volontari|5|
|richiesti||



2. Il Pubblico Amministratore clicca sul pulsante “Avanti”. 

##### **Oracolo** 

La modifica del Need non prosegue. Il sistema rileva che il numero di volontari richiesti (5) è inferiore al numero di volontari già assegnati (10), evidenzia il campo “Numero volontari richiesti”, richiede la correzione del dato e mantiene inalterate le informazioni precedenti del Need. 



<!-- Start of picture text -->
CM2, LN3, FN2, LI3, FI2,<br>LCAP2, LD3, VG3, QC2, VC2,<br>Nome  TC_GN3_21  Test Frame<br>QM2, VM2, QA2, FV2, VV5,<br>EC2, CF1<br>Pre-condizione<br>Il Pubblico Amministratore è autenticato e si trova nel modulo<br>precompilato di modifica del Need attivo “Sgombero fango via<br>Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n =<br>10 volontari già assegnati su 10, stato “coperto” e tutti i campi<br>precompilati con valori validi).<br>Flusso degli eventi<br><!-- End of picture text -->

1. Il Pubblico Amministratore modifica nel modulo precompilato il seguente campo (lasciando invariati gli altri campi validi): 



<!-- Start of picture text -->
Input  Valore<br>Numero volontari  20<br>richiesti<br>2. Il Pubblico Amministratore clicca sul pulsante “Avanti”.<br>3. Il sistema verifica la validità dei dati e mostra il riepilogo delle<br>modifiche.<br>4. Il Pubblico Amministratore clicca sul pulsante “Indietro”.<br><!-- End of picture text -->

##### **Oracolo** 

Il sistema torna al modulo di modifica conservando le modifiche inserite dal Pubblico Amministratore (Numero volontari richiesti = 20), senza effettuare il salvataggio del Need. 



<!-- Start of picture text -->
CM2, LN3, FN2, LI3, FI2,<br>LCAP2, LD3, VG3, QC2, VC2,<br>Nome  TC_GN3_22  Test Frame<br>QM2, VM2, QA2, FV2, VV5,<br>EC2,CF2, ERR1<br>Pre-condizione<br>Il Pubblico Amministratore è autenticato e si trova nel modulo<br>precompilato di modifica del Need attivo “Sgombero fango via<br>Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n =<br>10 volontari già assegnati su 10, stato “coperto” e tutti i campi<br>precompilati validi). Il salvataggio delle modifiche è predisposto per<br>generare un errore tecnico (es. errore di connessione al database),<br>senza compromettere il caricamento iniziale del Need.<br>Flusso degli eventi<br><!-- End of picture text -->

1. Il Pubblico Amministratore modifica nel modulo precompilato il seguente campo (lasciando invariati gli altri campi validi): 



<!-- Start of picture text -->
Input  Valore<br>Numero volontari  20<br>richiesti<br><!-- End of picture text -->

2. Il Pubblico Amministratore clicca sul pulsante “Avanti”. 

3. Il sistema verifica la validità dei dati e mostra il riepilogo delle modifiche. 

4. Il Pubblico Amministratore clicca sul pulsante “Conferma modifiche”. 

5. Il sistema tenta di salvare le modifiche ma si verifica l’errore tecnico predisposto durante il salvataggio. 

##### **Oracolo** 

La modifica del Need non va a buon fine. Il sistema mostra un messaggio di errore e informa il Pubblico Amministratore che le informazioni precedenti sono state mantenute. Il Need conserva la copertura 10/10 e lo stato “coperto”, e nessuna modifica viene resa visibile ai volontari. 



<!-- Start of picture text -->
CM2, LN3, FN2, LI3, FI2,<br>LCAP2, LD3, VG3, QC2, VC2,<br>Nome  TC_GN3_23  Test Frame<br>QM2, VM2, QA1, FV2, VV5,<br>EC2, CF2, ERR2<br>Pre-condizione<br>Il Pubblico Amministratore è autenticato e si trova nel modulo<br>precompilato di modifica del Need attivo “Sgombero fango via<br>Ravegnana” associato all’emergenza “Allagamento zona Sud”, nello<br>stato “aperto” e senza volontari ancora assegnati (n = 0 su 10 richiesti). I<br>campi precompilati contengono valori validi e differenti da quelli che<br>verranno inseriti; il salvataggio avviene senza errori tecnici.<br>Flusso degli eventi<br><!-- End of picture text -->

1. Il Pubblico Amministratore modifica nel modulo precompilato tutti i seguenti campi (l’emergenza associata resta visibile ma non modificabile): 

|Input|Valore|
|---|---|
|Nome|Messa in sicurezza argine Lamone|
|Indirizzo del luogo<br>dell’intervento|Via Argine 4, 48018 Faenza|
|Descrizione|Rinforzo argine e presidio con<br>motopompe.|
|Gravità|Alta|
|Competenze<br>richieste|Primo soccorso|
|Mezzi e attrezzature<br>necessari|Motopompe|
|Numero volontari<br>richiesti|15|



2. Il Pubblico Amministratore clicca sul pulsante “Avanti”. 

3. Il sistema verifica la validità dei dati e mostra il riepilogo delle modifiche. 

4. Il Pubblico Amministratore clicca sul pulsante “Conferma modifiche”. 

##### **Oracolo** 

La modifica del Need va a buon fine. Il sistema salva tutte le modifiche effettuate sui campi del Need (aggiornando il nome a “Messa in sicurezza argine Lamone” e lasciando invariata l’emergenza associata “Allagamento zona Sud”), aggiorna la copertura a 0/15 mantenendo lo stato “aperto”, rende visibili le informazioni aggiornate ai volontari e mostra un messaggio di conferma. 



<!-- Start of picture text -->
CM2, LN3, FN2, LI3, FI2,<br>LCAP2, LD3, VG3, QC2, VC2,<br>Nome  TC_GN3_24  Test Frame<br>QM2, VM2, QA2, FV2, VV4,<br>EC2, CF2, ERR2<br>Pre-condizione<br><!-- End of picture text -->

Il Pubblico Amministratore è autenticato e si trova nel modulo precompilato di modifica del Need attivo “Sgombero fango via Ravegnana” associato all’emergenza “Allagamento zona Sud”, nello stato “aperto” (con n = 10 volontari già assegnati su 15 richiesti, tutti i campi precompilati validi e salvataggio senza errori tecnici). 

##### **Flusso degli eventi** 

1. Il Pubblico Amministratore modifica nel modulo precompilato il seguente campo (lasciando invariati gli altri campi validi): 

|Input|Valore|
|---|---|
|Numero volontari|10|
|richiesti||



2. Il Pubblico Amministratore clicca sul pulsante “Avanti”. 

3. Il sistema verifica la validità dei dati e mostra il riepilogo delle modifiche. 

4. Il Pubblico Amministratore clicca sul pulsante “Conferma modifiche”. 

##### **Oracolo** 

La modifica del Need va a buon fine. Il sistema salva le modifiche, aggiorna la copertura a 10/10 impostando lo stato del Need da “aperto” a “coperto”, lascia invariata l’emergenza associata, rende visibili le informazioni aggiornate ai volontari e mostra un messaggio di conferma. 

|**Nome**|TC_GN3_25|**Test Frame**|CM2, LN3, FN2, LI3, FI2,<br>LCAP2, LD3, VG3, QC3, VC2,<br>QM3, VM2, QA2, FV2, VV5,|
|---|---|---|---|
||||EC2,CF2, ERR2|
|||**Pre-condizio**|**ne**|



Il Pubblico Amministratore è autenticato e si trova nel modulo precompilato di modifica del Need attivo “Sgombero fango via Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n = 10 volontari già assegnati su 10, stato “coperto”, tutti i campi precompilati validi e salvataggio senza errori tecnici). 

##### **Flusso degli eventi** 

1. Il Pubblico Amministratore modifica nel modulo precompilato i seguenti campi (lasciando invariati gli altri campi validi): 



<!-- Start of picture text -->
Input  Valore<br>Competenze  Primo soccorso, Lavoro di squadra<br>richieste<br>Mezzi e attrezzature  Sacchi di sabbia, Motopompe<br>necessari<br>Numero volontari  20<br>richiesti<br><!-- End of picture text -->

2. Il Pubblico Amministratore clicca sul pulsante “Avanti”. 

3. Il sistema verifica la validità dei dati e mostra il riepilogo delle modifiche. 

4. Il Pubblico Amministratore clicca sul pulsante “Conferma modifiche”. 

##### **Oracolo** 

La modifica del Need va a buon fine. Il sistema salva le modifiche (competenze “Primo soccorso” e “Lavoro di squadra”, mezzi “Sacchi di sabbia” e “Motopompe”, 20 volontari richiesti), aggiorna la copertura da 10/10 a 10/20 riportando il Need dallo stato “coperto” allo stato “aperto”, lascia invariata l’emergenza associata, rende visibili le informazioni aggiornate ai volontari e mostra un messaggio di conferma. 



<!-- Start of picture text -->
CM2, LN3, FN2, LI3, FI2,<br>LCAP2, LD3, VG3, QC2, VC2,<br>Nome  TC_GN3_26  Test Frame<br>QM2, VM2, QA2, FV2, VV5,<br>EC1<br>Pre-condizione<br>Il Pubblico Amministratore è autenticato e si trova nel modulo<br>precompilato di modifica del Need attivo “Sgombero fango via<br>Ravegnana” associato all’emergenza “Allagamento zona Sud”, nello<br>stato “aperto” (con n = 10 volontari già assegnati su 15 richiesti). Il Need<br>richiede la competenza “Primo soccorso” e il mezzo “Motopompe”. Tutti<br>i campi precompilati contengono valori validi. Il CAP 00000 non è<br>presente nell’elenco dei CAP.<br>Flusso degli eventi<br><!-- End of picture text -->



<!-- Start of picture text -->
1. Il Pubblico Amministratore modifica nel modulo precompilato il<br>seguente campo (lasciando invariati gli altri campi validi):<br>Input  Valore<br>Indirizzo del luogo  Via Ravegnana 12, 00000 Faenza<br>dell’intervento<br>2. Il Pubblico Amministratore clicca sul pulsante “Avanti”.<br>Oracolo<br>La modifica del Need non prosegue. Il sistema rileva che il CAP indicato<br>non è presente nell’elenco dei CAP, evidenzia il campo “Indirizzo del<br>luogo dell’intervento”, richiede la correzione del dato e mantiene<br>inalterate le informazioni precedenti del Need.<br><!-- End of picture text -->

#### 1.2.4 - Chiusura Need 



<!-- Start of picture text -->
TC_GN6_1  QCO1<br>Nome  Test Frame<br>Pre-condizione<br>Il pubblico amministratore si trova nella lista dei need da lui pubblicati.<br>Flusso degli eventi<br>1. Il pubblico amministratore clicca sul pulsante “Chiudi Need”.<br>Oracolo<br>La chiusura non occorre e il Sistema segnala al Pubblico Amministratore<br>che non tutti i volontari assegnati hanno effettuato il check-out.<br>TC_GN6_2<br>Nome  Test Frame  QCO2, ACU1<br>Pre-condizione<br><!-- End of picture text -->



<!-- Start of picture text -->
Il pubblico amministratore si trova nella schermata di conferma della<br>chiusura del need<br>Flusso degli eventi<br>1. Il pubblico amministratore clicca sul pulsante “Annulla”.<br>Oracolo<br>   Il need non viene chiuso e si torna alla schermata di chiusura precedente.<br><!-- End of picture text -->



<!-- Start of picture text -->
TC_GN6_3  QCO2, ACU2, FC1<br>Nome  Test Frame<br>Pre-condizione<br>Il pubblico amministratore si trova nella schermata di conferma della<br>chiusura del need.<br>Flusso degli eventi<br>1. Il Pubblico Amministratore ha cliccato sul pulsante “Conferma”<br>Oracolo<br>  Il need non viene chiuso e il Sistema mostra un messaggio di errore<br>generale. Rimanda poi il Pubblico Amministratore alla schermata di<br>chiusura need.<br>TC_GN6_4  QCO2, ACU2, FC2,<br>Nome  Test Frame<br>GV1<br>Pre-condizione<br>Il pubblico amministratore si trova nella schermata di conferma della<br>chiusura del need.<br><!-- End of picture text -->

**Flusso degli eventi** 1. Il Pubblico Amministratore ha cliccato sul pulsante “Conferma”. **Oracolo** Il need non viene chiuso e il sistema mostra un messaggio che indica che il valore della gravità del need è inatteso. Rimanda poi il Pubblico Amministratore alla schermata di chiusura need. 

|**Nome**|TC_GN6_5<br>**Test Frame**|QCO2, ACU2, FC2,<br>GV2|
|---|---|---|
||**Pre-condizione**||
|Il pubblico a|mministratore si trova nella schermata<br>chiusura del need.|di conferma della|
||**Flusso degli eventi**||
|1. Il Pubblico|Amministratore ha cliccato sul pulsan|te “Conferma”.|
||**Oracolo**||
|Il need viene ch<br>punti.|iuso con successo e ai volontari asseg|nati vengono dati 10|
|**Nome**|TC_GN6_6<br>**Test Frame**|QCO2, ACU2, FC2,<br>GV3|
|Il pubblico a|mministratore si trova nella schermata<br>chiusura del need.|di conferma della|
||**Flusso degli eventi**||



1. Il Pubblico Amministratore ha cliccato sul pulsante “Conferma”. 2. **Oracolo** Il need viene chiuso con successo e ai volontari assegnati vengono dati 20 punti. Il pubblico amministratore si trova nella schermata di conferma della chiusura del need. 

|**Nome**<br>TC_GN6_7<br>**Test Frame**<br>QCO2, ACU2, FC2,<br>GV4|
|---|
|**Pre-condizione**|
|Il pubblico amministratore si trova nella schermata di conferma della<br>chiusura del need.|
|**Flusso degli eventi**|
|1. Il Pubblico Amministratore ha cliccato sul pulsante “Conferma”.|
|**Oracolo**|
|Il need viene chiuso con successo e ai volontari assegnati vengono dati<br>30 punti.|



1.3 - Gestione Profili 

1.3.1 Login Volontario 

|**Nome**|TC_GPR_1<br>**Test Frame**<br>**Pre-condizione**|FE1|
|---|---|---|



Il Volontario ha completato la registrazione alla piattaforma, non ha effettuato l'accesso e si trova nella sezione di autenticazione (Login). 

**Flusso degli eventi** 

|1. Il Volontario inserisce nel modulo di login i seguenti input:<br>**Input**<br>**Valore**|
|---|
|E-mail<br>mario.rossi@gmail|
|Password<br>Password123!|
|2. Il Volontario clicca sul pulsante "Accedi".<br>**Oracolo**|



L'autenticazione non va a buon fine, essendo che l'indirizzo e-mail inserito non rispetta il formato previsto. Il sistema evidenzia l'errore nel campo "E-mail" e impedisce l'accesso. 

|**Nome**|TC_GPR_2<br>**Test Frame**<br>FE2, LE1<br>**Pre-condizione**|
|---|---|



Il Volontario ha completato la registrazione alla piattaforma, non ha effettuato l'accesso e si trova nella sezione di autenticazione (Login). 

|**Fluss**|**o degli eventi**|
|---|---|
|1. Il Volontario inserisce nel modulo di|login i seguenti input:|
|**Input**|**Valore**|
|E-mail|a@b.c|



Password Password123! 

2. Il Volontario clicca sul pulsante "Accedi". 

**Oracolo** 

L'autenticazione non va a buon fine, essendo che l'indirizzo e-mail inserito è troppo corto (inferiore a 6 caratteri). Il sistema segnala l'errore di lunghezza sul campo "Email" e impedisce l'accesso. 

|**Nome**<br>TC_GPR_3<br>**Test Frame**<br>FE2, LE2|
|---|
|**Pre-condizione**|
|Il Volontario ha completato la registrazione alla piattaforma, non ha effettuato<br>l'accesso e si trova nella sezione di autenticazione (Login).<br>**Flusso degli eventi**|
|1. Il Volontario inserisce nel modulo di login i seguenti input:|
|**Input**<br>**Valore**|
|E-mail<br>mario.rossi.volontario.protezione.civile.c<br>ampania.emergenza.raduna.piattaform<br>a.nazionale.soccorso.volontariato.organi<br>zzazione.territoriale.italiana.comune.di.s<br>alerno.servizio.emergenze.ambientali.c<br>oordinamento.risorse.operative.italia.lu<br>ngo255@raduna.it|
|Password<br>Password123!|
|2. Il Volontario clicca sul pulsante "Accedi".<br>**Oracolo**|



L'autenticazione non va a buon fine, essendo che l'indirizzo e-mail inserito è troppo lungo (superiore a 254 caratteri). Il sistema segnala l'errore di lunghezza sul campo "E-mail" e impedisce l'accesso. 



<!-- Start of picture text -->
Nome TC_GPR_4  Test Frame FE2, LE3, LP1<br>Pre-condizione<br>Il Volontario ha completato la registrazione alla piattaforma, non ha effettuato<br>l'accesso e si trova nella sezione di autenticazione (Login).<br>Flusso degli eventi<br>1. Il Volontario inserisce nel modulo di login i seguenti input: gin i seguenti input: in i seguenti input: guenti input: uenti input: put: ut:<br>L'autenticazione non va a buon fine, essendo che la password inserita è troppo corta<br>(inferiore a 8 caratteri). Il sistema segnala l'errore di lunghezza sul campo "Password"<br>e impedisce l'accesso.<br><!-- End of picture text -->



<!-- Start of picture text -->
Nome TC_GPR_4  Test Frame FE2, LE3, LP1<br>Pre-condizione<br>Il Volontario ha completato la registrazione alla piattaforma, non ha effettuato<br>l'accesso e si trova nella sezione di autenticazione (Login).<br>Flusso degli eventi<br>1. Il Volontario inserisce nel modulo di login i seguenti input: gin i seguenti input: in i seguenti input: guenti input: uenti input: put: ut:<br>L'autenticazione non va a buon fine, essendo che la password inserita è troppo corta<br>(inferiore a 8 caratteri). Il sistema segnala l'errore di lunghezza sul campo "Password"<br>e impedisce l'accesso.<br><!-- End of picture text -->

|**Input**<br>**Valore**|
|---|
|E-mail<br>mario.rossi@gmail.com|
|Password<br>Pass12!|
|lontario clicca sul pulsante "Accedi".<br>**Oracolo**|



**Nome** TC_GPR_5 **Test Frame** FE2, LE3, LP2 



<!-- Start of picture text -->
Pre-condizione<br>Il Volontario ha completato la registrazione alla piattaforma, non ha effettuato<br>l'accesso e si trova nella sezione di autenticazione (Login).<br>Flusso degli eventi<br>1. Il Volontario inserisce nel modulo di login i seguenti input:<br>Input Valore<br>E-mail  mario.rossi@gmail.com<br>PasswordSicura123!PasswordSicura123!<br>Password<br>PasswordSicura123!PasswordSicura123!<br>2. Il Volontario clicca sul pulsante "Accedi".<br>Oracolo<br>L'autenticazione non va a buon fine, essendo che la password inserita è troppo lunga<br>(superiore a 64 caratteri). Il sistema segnala l'errore di lunghezza sul campo<br>"Password" e impedisce l'accesso.<br><!-- End of picture text -->

|**Nome**|TC_GPR_6<br>**Test Frame**<br>**Pre-condizione**|FE2, LE3, LP3, EE1|
|---|---|---|



Il Volontario ha completato la registrazione alla piattaforma, non ha effettuato l'accesso e si trova nella sezione di autenticazione (Login). 

|**Flusso degli eventi**|
|---|
|1. Il Volontario inserisce nel modulo di login i seguenti input:|
|**Input**<br>**Valore**|
|E-mail<br>utente.non.registrato@gmail.com|
|Password<br>Password123!|



2. Il Volontario clicca sul pulsante "Accedi". 

**Oracolo** L'autenticazione non va a buon fine, essendo che l'e-mail inserita non è associata ad alcun volontario registrato nel sistema. Il sistema mostra il messaggio generico "Credenziali errate" senza rivelare quale campo sia errato. 



<!-- Start of picture text -->
FE2, LE3, LP3, EE2,<br>Nome TC_GPR_7  Test Frame<br>CP1<br>Pre-condizione<br>Il Volontario ha completato la registrazione alla piattaforma, non ha effettuato<br>l'accesso e si trova nella sezione di autenticazione (Login).<br>Flusso degli eventi<br>1. Il Volontario inserisce nel modulo di login i seguenti input: gin i seguenti input: in i seguenti input: guenti input: uenti input:<br>Input Valore<br>E-mail  mario.rossi@gmail.com<br>Password  PasswordSbagliata99!<br>2. Il Volontario clicca sul pulsante "Accedi".<br>Oracolo<br>L'autenticazione non va a buon fine, essendo che la password inserita non<br>corrisponde all'e-mail del volontario registrato. Il sistema mostra il messaggio<br>generico "Credenziali errate" senza rivelare quale campo sia errato.<br><!-- End of picture text -->



<!-- Start of picture text -->
FE2, LE3, LP3, EE2,<br>Nome TC_GPR_7  Test Frame<br>CP1<br>Pre-condizione<br>Il Volontario ha completato la registrazione alla piattaforma, non ha effettuato<br>l'accesso e si trova nella sezione di autenticazione (Login).<br>Flusso degli eventi<br>1. Il Volontario inserisce nel modulo di login i seguenti input: gin i seguenti input: in i seguenti input: guenti input: uenti input:<br>Input Valore<br>E-mail  mario.rossi@gmail.com<br>Password  PasswordSbagliata99!<br>2. Il Volontario clicca sul pulsante "Accedi".<br>Oracolo<br>L'autenticazione non va a buon fine, essendo che la password inserita non<br>corrisponde all'e-mail del volontario registrato. Il sistema mostra il messaggio<br>generico "Credenziali errate" senza rivelare quale campo sia errato.<br><!-- End of picture text -->

|**Nome**|TC_GPR_8<br>**Test Frame**<br>**Pre-condizione**|FE2, LE3, LP3, EE2,<br>CP2|
|---|---|---|



Il Volontario ha completato la registrazione alla piattaforma, non ha effettuato l'accesso e si trova nella sezione di autenticazione (Login). 

|**Flusso degli eventi**|
|---|



1. Il Volontario inserisce nel modulo di login i seguenti input: 

|**Input**|**Valore**|
|---|---|
|E-mail|mario.rossi@gmail.com|
|Password|Password123!|



2. Il Volontario clicca sul pulsante "Accedi". 

##### **Oracolo** 

L'autenticazione procede e va a buon fine. Il sistema verifica positivamente le credenziali, avvia la sessione autenticando il Volontario e lo reindirizza alla propria area personale. 

