Q **_RADUNA TEST CASE SPECIFICATION DOCUMENT_** 

# **Revision History** 

|**Data**|**Versione**|**Descrizione**|**Autori**|
|---|---|---|---|
|29/11/2026|0.1|Prima stesura|EM|
|29/11/2026|0.2|Aggiunto test<br>case 1.3.1|GDC|
|29/11/2026|0.3|Prima stesura<br>dei test case 1.2.1|FS|
|30/11/2026|0.4|Aggiunti i test<br>case 1.2.3|SS|



# **Team Members** 

|**Nome**|**Ruolo**|**Acronimo**|**Contatti**|
|---|---|---|---|
|Carmine Amato|Team Member,<br>gestione<br>backend|CA|C.AMATO43@ST<br>UDENTI.UNISA.IT|
|Raffaele Barbaro|Team Member,<br>gestione<br>frontend|RB|R.BARBARO2@S<br>TUDENTI.UNISA.I<br>T|
|Giuseppe Di<br>Capua|Team Member|GDC|G.DICAPUA18@S<br>TUDENTI.UNISA.I<br>T|
|Simone Soldà|Team Member|SS|S.SOLDA1@STU<br>DENTI.UNISA.IT|
|Francesco<br>Sannella|Team Member,<br>gestione<br>frontend|FS|F.SANNELLA@S<br>TUDENTI.UNISA.I<br>T|



||Team<br>Member,gestion||E.MARRAZZO6@|
|---|---|---|---|
|Enrico Marrazzo|e|EM|STUDENTI.UNIS|
||backend/databa||A.IT|
||se|||



# **Sommario** 

# **1 - Test case di sistema** 



<!-- Start of picture text -->
Nome  Test Frame<br>Pre-condizione<br>Flusso degli eventi<br>Inp Val<br>ut  ore<br>Oracolo<br><!-- End of picture text -->

## 1.1 - Gestione Scoreboard 



<!-- Start of picture text -->
TC_GS_1_1  CM1<br>Nome  Test Frame<br>Pre-condizione<br>Il Volontario ha effettuato l'accesso alla piattaforma e il Sistema mostra<br>la Scoreboard generale.<br>Flusso degli eventi<br>1. Il Volontario interagisce con il comando di filtraggio della<br>Scoreboard.<br>2. Il sistema mostra un modulo per il filtraggio contenente il campo<br>“Categoria”, con l’elenco delle categorie di emergenza.<br>3. Il Volontario effettua la seguente scelta:<br>Inp Val<br>ut  ore<br>Cat (Ne<br>eg ssu<br>ori na<br>a  sel<br>ezi<br>on<br>e)<br>4. Il Volontario clicca sul pulsante “Annulla”.<br>Oracolo<br>Il filtraggio non va a buon fine. Il sistema chiude il modulo di filtraggio e<br>mantiene visualizzata la classifica generale.<br><!-- End of picture text -->

1.1.1 - FIltraggio Scoreboard per Categoria 



<!-- Start of picture text -->
TC_GS_1_2  CM2, SEL1<br>Nome  Test Frame<br>Pre-condizione<br>Il Volontario ha effettuato l'accesso alla piattaforma e il Sistema mostra<br>la Scoreboard generale.<br>Flusso degli eventi<br>1. Il Volontario interagisce con il comando di filtraggio della<br>Scoreboard.<br>2. Il sistema mostra un modulo per il filtraggio contenente il campo<br>“Categoria”, con l’elenco delle categorie di emergenza.<br>3. Il Volontario effettua la seguente scelta:<br>Inp Val<br>ut  ore<br>Cat (Ne<br>eg ssu<br>ori na<br>a  sel<br>ezi<br>on<br>e)<br>4. Il Volontario clicca sul pulsante di conferma.<br>Oracolo<br>Il filtraggio non va a buon fine. Il sistema rileva che non è stata<br>selezionata alcuna categoria, evidenzia il campo "Categoria" e chiede di<br>selezionare una categoria.<br><!-- End of picture text -->



<!-- Start of picture text -->
TC_GS_1_3  CM2, SEL2, ERR1<br>Nome  Test Frame<br>Pre-condizione<br>Il Volontario ha effettuato l'accesso alla piattaforma e il Sistema mostra<br>la Scoreboard generale.<br>Flusso degli eventi<br>1. Il Volontario interagisce con il comando di filtraggio della<br>Scoreboard.<br>2. Il sistema mostra un modulo per il filtraggio contenente il campo<br>“Categoria”, con l’elenco delle categorie di emergenza.<br>3. Il Volontario effettua la seguente scelta:<br>Inp Val<br>ut  ore<br>Cat Inci<br>eg de<br>ori nti<br>a<br>4. Il Volontario clicca sul pulsante di conferma.<br>5. Il sistema tenta di recuperare i punteggi ma genera un errore<br>tecnico (es. errore di connessione al database).<br>Oracolo<br>Il filtraggio non va a buon fine. Il sistema rileva un errore durante il<br>recupero dei punteggi, mostra un messaggio di errore e mantiene<br>visualizzata la classifica generale.<br><!-- End of picture text -->



<!-- Start of picture text -->
TC_GS_1_4  CM2, SEL2,<br>Nome  Test Frame  ERR2, QP1<br>Pre-condizione<br>Il Volontario ha effettuato l'accesso alla piattaforma e il Sistema mostra<br>la Scoreboard generale.<br>Flusso degli eventi<br>1. Il Volontario interagisce con il comando di filtraggio della<br>Scoreboard.<br>2. Il sistema mostra un modulo per il filtraggio contenente il campo<br>“Categoria”, con l’elenco delle categorie di emergenza.<br>3. Il Volontario effettua la seguente scelta:<br>Inp Val<br>ut  ore<br>Cat All<br>eg uvi<br>ori oni<br>a<br>4. Il Volontario clicca sul pulsante di conferma.<br>Oracolo<br>Il filtraggio va a buon fine ma la classifica è vuota. Il sistema rileva che<br>nessun volontario visibile nella Scoreboard ha ancora accumulato punti<br>per la categoria selezionata e mostra una classifica vuota accompagnata<br>da un messaggio informativo.<br><!-- End of picture text -->



<!-- Start of picture text -->
TC_GS_1_5  CM2, SEL2,<br>Nome  Test Frame  ERR2, QP2<br>Pre-condizione<br>Il Volontario ha effettuato l'accesso alla piattaforma e il Sistema mostra<br>la Scoreboard generale.<br>Flusso degli eventi<br>1. Il Volontario interagisce con il comando di filtraggio della<br>Scoreboard.<br>2. Il sistema mostra un modulo per il filtraggio contenente il campo<br>“Categoria”, con l’elenco delle categorie di emergenza.<br>3. Il Volontario effettua la seguente scelta:<br>Inp Val<br>ut  ore<br>Cat Ter<br>eg re<br>ori mo<br>a  ti<br>4. Il Volontario clicca sul pulsante di conferma.<br>Oracolo<br>Il filtraggio va a buon fine. Il sistema recupera i punteggi dei volontari<br>visibili nella Scoreboard relativi alla categoria selezionata e mostra la<br>classifica in ordine decrescente di punteggio.<br><!-- End of picture text -->

## 1.2 - Gestione Need 

- 1.2.1 - Filtraggio Need per Categoria e per distanza 



<!-- Start of picture text -->
Nome  TC_GN1_1   Test Frame  CM1<br>Pre-condizione<br>Il Volontario ha effettuato l'accesso alla piattaforma e il Sistema mostra la<br>lista dei Need aperti.<br>Flusso degli eventi<br>1. Il Volontario interagisce con il comando di filtraggio della lista dei<br>Need.<br>2. Il sistema mostra un modulo per il filtraggio contenente il campo<br>"Categoria", con l'elenco delle categorie di emergenza, e il campo<br>"Distanza massima (km)".<br>3. Il Volontario effettua la seguente scelta:<br>Inp Val<br>ut  ore<br>Cat All<br>eg uvi<br>ori oni<br>a<br>Dis 15<br>tan<br>za<br>ma<br>ssi<br>ma<br>(k<br>m)<br>4. Il Volontario clicca sul pulsante "Annulla".<br>Oracolo<br><!-- End of picture text -->

Il filtraggio non va a buon fine. Il sistema chiude il modulo di filtraggio e mantiene visualizzata la lista dei Need aperti. 



<!-- Start of picture text -->
Nome  TC_GN1_2   Test Frame  CM2, SEL1, FD1<br>Pre-condizione<br>Il Volontario ha effettuato l'accesso alla piattaforma e il Sistema mostra la<br>lista dei Need aperti.<br>Flusso degli eventi<br>1. Il Volontario interagisce con il comando di filtraggio della lista dei<br>Need.<br>2. Il sistema mostra un modulo per il filtraggio contenente il campo<br>"Categoria", con l'elenco delle categorie di emergenza, e il campo<br>"Distanza massima (km)".<br>3. Il Volontario effettua la seguente scelta:<br>Inp Val<br>ut  ore<br>Cat (Ne<br>eg ssu<br>ori na<br>a  sel<br>ezi<br>on<br>e)<br>Dis (Ca<br>tan mp<br>za  o<br>ma vuo<br>ssi to)<br>ma<br>(k<br>m)<br>4. Il Volontario clicca sul pulsante "Applica filtri".<br>Oracolo<br><!-- End of picture text -->

Il filtraggio non va a buon fine. Il sistema rileva che non è stato inserito alcun parametro, evidenzia i campi "Categoria" e "Distanza massima (km)" e chiede di inserire almeno un criterio di filtraggio. 



<!-- Start of picture text -->
Nome  TC_GN1_3   Test Frame  CM2, SEL2, FD2<br>Pre-condizione<br>Il Volontario ha effettuato l'accesso alla piattaforma e il Sistema mostra la<br>lista dei Need aperti.<br>Flusso degli eventi<br>1. Il Volontario interagisce con il comando di filtraggio della lista dei<br>Need.<br>2. Il sistema mostra un modulo per il filtraggio contenente il campo<br>"Categoria", con l'elenco delle categorie di emergenza, e il campo<br>"Distanza massima (km)".<br>3. Il Volontario effettua la seguente scelta:<br>Inp Val<br>ut  ore<br>Cat All<br>eg uvi<br>ori oni<br>a<br>Dis qui<br>tan ndi<br>za  ci<br>ma<br>ssi<br>ma<br>(k<br>m)<br>4. Il Volontario clicca sul pulsante "Applica filtri".<br>Oracolo<br>Il filtraggio non va a buon fine. Il sistema rileva che la distanza inserita<br>non è un valore numerico, evidenzia il campo "Distanza massima (km)" e<br>chiede la correzione del dato.<br><!-- End of picture text -->



<!-- Start of picture text -->
CM2, SEL2, FD3,<br>Nome  TC_GN1_4   Test Frame<br>VD1<br>Pre-condizione<br>Il Volontario ha effettuato l'accesso alla piattaforma e il Sistema mostra la<br>lista dei Need aperti.<br>Flusso degli eventi<br>1. Il Volontario interagisce con il comando di filtraggio della lista dei<br>Need.<br>2. Il sistema mostra un modulo per il filtraggio contenente il campo<br>"Categoria", con l'elenco delle categorie di emergenza, e il campo<br>"Distanza massima (km)".<br>3. Il Volontario effettua la seguente scelta:<br>Inp Val<br>ut  ore<br>Cat All<br>eg uvi<br>ori oni<br>a<br>Dis -5<br>tan<br>za<br>ma<br>ssi<br>ma<br>(k<br>m)<br>4. Il Volontario clicca sul pulsante "Applica filtri".<br>Oracolo<br>Il filtraggio non va a buon fine. Il sistema rileva che la distanza inserita è<br>minore o uguale a 0, evidenzia il campo "Distanza massima (km)" e<br>chiede la correzione del dato.<br><!-- End of picture text -->

CM2, SEL2, FD3, **Nome** TC_GN1_5 **Test Frame** VD2, ERR1 **Pre-condizione** 

Il Volontario ha effettuato l'accesso alla piattaforma e il Sistema mostra la lista dei Need aperti. 

**Flusso degli eventi** 

1. Il Volontario interagisce con il comando di filtraggio della lista dei Need. 

2. Il sistema mostra un modulo per il filtraggio contenente il campo "Categoria", con l'elenco delle categorie di emergenza, e il campo "Distanza massima (km)". 

3. Il Volontario effettua la seguente scelta: 

|Inp<br>ut|Val<br>ore|
|---|---|
|Cat<br>eg<br>ori<br>a|All<br>uvi<br>oni|
|Dis<br>tan<br>za|15|
|ma<br>ssi<br>ma<br>(k<br>m)||



4. Il Volontario clicca sul pulsante "Applica filtri". 

5. Il sistema tenta di recuperare i Need ma genera un errore tecnico (es. errore di connessione al database). 

**Oracolo** 

Il filtraggio non va a buon fine. Il sistema rileva un errore durante il recupero dei Need, mostra un messaggio di errore che invita il Volontario a riprovare più tardi e mantiene visualizzata la lista dei Need aperti. 



<!-- Start of picture text -->
CM2, SEL2, FD3,<br>Nome  TC_GN1_6   Test Frame<br>VD2, ERR2, QN1<br>Pre-condizione<br>Il Volontario ha effettuato l'accesso alla piattaforma e il Sistema mostra la<br>lista dei Need aperti.<br>Flusso degli eventi<br>1. Il Volontario interagisce con il comando di filtraggio della lista dei<br>Need.<br>2. Il sistema mostra un modulo per il filtraggio contenente il campo<br>"Categoria", con l'elenco delle categorie di emergenza, e il campo<br>"Distanza massima (km)".<br>3. Il Volontario effettua la seguente scelta:<br>4. Il Volontario clicca sul pulsante "Applica filtri".<br>Oracolo<br>Il filtraggio va a buon fine ma non produce risultati. Il sistema rileva che<br>nessun Need aperto della categoria "Incendi" si trova entro 15 km dalla<br>posizione di riferimento del Volontario. Mostra quindi un messaggio<br><!-- End of picture text -->

|Inp<br>ut|Val<br>ore|
|---|---|
|Cat<br>eg<br>ori<br>a|Inc<br>en<br>di|
|Dis<br>tan<br>za|15|
|ma<br>ssi||
|ma<br>(k<br>m)||



informativo e lascia aperto il modulo di filtraggio, così il Volontario può modificare i parametri. 



<!-- Start of picture text -->
CM2, SEL2, FD1,<br>Nome  TC_GN1_7   Test Frame<br>ERR2, QN2<br>Pre-condizione<br>Il Volontario ha effettuato l'accesso alla piattaforma e il Sistema mostra la<br>lista dei Need aperti.<br>Flusso degli eventi<br>1. Il Volontario interagisce con il comando di filtraggio della lista dei<br>Need.<br>2. Il sistema mostra un modulo per il filtraggio contenente il campo<br>"Categoria", con l'elenco delle categorie di emergenza, e il campo<br>"Distanza massima (km)".<br>3. Il Volontario effettua la seguente scelta:<br>Inp Val<br>ut  ore<br>Cat All<br>eg uvi<br>ori oni<br>a<br>Dis (Ca<br>tan mp<br>za  o<br>ma vuo<br>ssi to)<br>ma<br>(k<br>m)<br>4. Il Volontario clicca sul pulsante "Applica filtri".<br>Oracolo<br>Il filtraggio va a buon fine. Il sistema mostra esclusivamente i Need aperti<br>appartenenti a emergenze della categoria "Alluvioni", senza vincoli di<br>distanza.<br><!-- End of picture text -->



<!-- Start of picture text -->
CM2, SEL1, FD3,<br>Nome  TC_GN1_8   Test Frame<br>VD2, ERR2, QN2<br>Pre-condizione<br>Il Volontario ha effettuato l'accesso alla piattaforma e il Sistema mostra la<br>lista dei Need aperti.<br>Flusso degli eventi<br>1. Il Volontario interagisce con il comando di filtraggio della lista dei<br>Need.<br>2. Il sistema mostra un modulo per il filtraggio contenente il campo<br>"Categoria", con l'elenco delle categorie di emergenza, e il campo<br>"Distanza massima (km)".<br>3. Il Volontario effettua la seguente scelta:<br>Inp Val<br>ut  ore<br>Cat (Ne<br>eg ssu<br>ori na<br>a  sel<br>ezi<br>on<br>e)<br>Dis 15<br>tan<br>za<br>ma<br>ssi<br>ma<br>(k<br>m)<br>4. Il Volontario clicca sul pulsante "Applica filtri".<br>Oracolo<br><!-- End of picture text -->

Il filtraggio va a buon fine. Il sistema mostra esclusivamente i Need aperti, di qualsiasi categoria, che distano non più di 15 km dalla posizione di riferimento indicata nel profilo del Volontario. 



<!-- Start of picture text -->
CM2, SEL2, FD3,<br>Nome  TC_GN1_9   Test Frame<br>VD2, ERR2, QN2<br>Pre-condizione<br>Il Volontario ha effettuato l'accesso alla piattaforma e il Sistema mostra la<br>lista dei Need aperti.<br>Flusso degli eventi<br>1. Il Volontario interagisce con il comando di filtraggio della lista dei<br>Need.<br>2. Il sistema mostra un modulo per il filtraggio contenente il campo<br>"Categoria", con l'elenco delle categorie di emergenza, e il campo<br>"Distanza massima (km)".<br>3. Il Volontario effettua la seguente scelta:<br>4. Il Volontario clicca sul pulsante "Applica filtri".<br>Oracolo<br>Il filtraggio va a buon fine. Il sistema mostra esclusivamente i Need aperti<br>appartenenti a emergenze della categoria "Alluvioni" entro 15 km dalla<br>posizione del Volontario: "Svuotamento cantine via Emilia" (4 km) e<br><!-- End of picture text -->

|Inp<br>ut|Val<br>ore|
|---|---|
|Cat<br>eg<br>ori<br>a|All<br>uvi<br>oni|
|Dis<br>tan<br>za|15|
|ma<br>ssi<br>ma<br>(k<br>m)||



"Soccorso esondazione fiume Savio" (11 km). 

1.2.2 - Pubblicazione Need 



<!-- Start of picture text -->
Nome  TC_GN2_1  Test Frame  VE1<br>Pre-condizione<br><!-- End of picture text -->

|Il p|ubblico amministratore si trova nella sezione “Aggiungi un nuovo<br>Need”|
|---|---|
||**Flusso degli eventi**|
|1. Il<br>s|pubblico amministratore ha inserito nel modulo di aggiunta i<br>eguenti input|
|Input|Valor<br>e|
|Emer<br>genz<br>a|Eson<br>dazio<br>ne<br>Fium<br>e<br>Sarn<br>o|
|Nom<br>e|Socc<br>orso<br>Eson<br>dazio<br>ne<br>Fium<br>e<br>Savio|
|Indiri<br>zzo|Via<br>Raga<br>zzen<br>a 12,<br>4801<br>5<br>Cervi<br>a|



|Desc|In|
|---|---|
|rizion<br>e|vist<br>a<br>dell<br>’av<br>ven<br>uta<br>eso<br>nd<br>azi<br>on<br>e è<br>ric<br>hie<br>sto<br>sup<br>por<br>to|
|Gravi<br>tà|Eleva<br>ta|
|Com|Prim|
|pete<br>nze<br>richie<br>ste|o<br>socco<br>rso,<br>lavor<br>o di<br>squa<br>dra|
|Mezzi|Sacc|
|e|hi di|
|attre|sabbi|
|zzatu<br>re|a,<br>moto|
|nece<br>ssari|pom<br>pe|
|Num<br>ero|5|
|volon<br>tari||
|richie<br>sti||





<!-- Start of picture text -->
2. Il pubblico amministratore clicca sul pulsante “Avanti”<br><!-- End of picture text -->



<!-- Start of picture text -->
Oracolo<br>La pubblicazione del Need non prosegue, essendo che l’emergenza<br>selezionata non è gestita dall’ente del pubblico amministratore.<br><!-- End of picture text -->

|**No**|**me**<br>TC_GN2_2<br>**Test Frame**<br>VE2,FN1|
|---|---|
||**Pre-condizione**|
|Il p|ubblico amministratore si trova nella sezione “Aggiungi un nuovo<br>Need”|
||**Flusso degli eventi**|
|1. Il p<br>se|ubblico amministratore ha inserito nel modulo di aggiunta i<br>guenti input|
|Inp<br>ut|Val<br>ore|
|Em|Eso|
|erg<br>|nd<br>|
|enz|azi|
|a|on<br>e<br>Fiu<br>me<br>Sav<br>io|
|No|Soc|
|me|cor<br>so|
||Eso<br>nd<br>azi<br>on<br>e<br>Fiu<br>me<br>Sav<br>io2|
|Ind<br>|Via|
|iriz|Ra|
|zo|gaz|



||zen<br>a<br>12,<br>48<br>015<br>Cer<br>via|
|---|---|
|De<br>scri<br>zio<br>ne|In<br>vist<br>a<br>dell<br>’av<br>ven<br>uta<br>eso<br>nd<br>azi<br>on<br>e è<br>ric<br>hie<br>sto<br>sup<br>por<br>to|
|Gra|Ele|
|vità|vat<br>a|
|Co|Pri|
|mp<br>ete|mo<br>soc|
|nze|cor|
|ric<br>hie<br>ste|so,<br>lav<br>oro<br>di<br>squ<br>adr<br>a|
|Me|Sac|
|zzi<br>|chi<br>|
|e|di|
|attr|sab|





<!-- Start of picture text -->
ezz bia,<br>atu mo<br>re  top<br>nec om<br>ess pe<br>ari<br>Nu 5<br>me<br>ro<br>vol<br>ont<br>ari<br>ric<br>hie<br>sti<br>2. Il pubblico amministratore clicca sul pulsante “Avanti”<br><!-- End of picture text -->

**Oracolo** La pubblicazione del Need non prosegue, essendo che il nome del Need non rispetta il formato 

|**No**|**me**<br>TC_GN2_3<br>**Test Frame**<br>VE2,FN2,LN1|
|---|---|
||**Pre-condizione**|
|Il p|ubblico amministratore si trova nella sezione “Aggiungi un nuovo<br>Need”|
||**Flusso degli eventi**|
|1. Il p<br>se|ubblico amministratore ha inserito nel modulo di aggiunta i<br>guenti input|
|Inp<br>ut|Val<br>ore|
|Em<br>erg<br>enz<br>a|Eso<br>nd<br>azi<br>on<br>e<br>Fiu<br>me<br>Sav<br>io|
|No<br>me|S|
|Ind<br>iriz|Via<br>Ra|
|zo|gaz<br>zen<br>a<br>12,<br>48<br>015<br>Cer<br>via|
|De<br>scri|In<br>vist|



|zio|a|
|---|---|
|ne|dell|
||’av<br>ven<br>uta<br>eso<br>nd<br>azi<br>on<br>e è<br>ric<br>hie<br>sto<br>sup<br>por<br>to|
|Gra|Ele|
|vità|vat<br>a|
|Co|Pri|
|mp|mo|
|ete|soc|
|nze|cor|
|ric|so,|
|hie|lav|
|ste|oro|
||di<br>squ<br>adr<br>a|
|Me|Sac|
|zzi|chi|
|e|di|
|attr|sab|
|ezz|bia,|
|atu|mo|
|re|top|
|nec|om|
|ess|pe|
|ari||
|Nu|5|
|me||
|ro||





<!-- Start of picture text -->
vol<br>ont<br>ari<br>ric<br>hie<br>sti<br>2. Il pubblico amministratore clicca sul pulsante “Avanti”<br><!-- End of picture text -->



<!-- Start of picture text -->
Oracolo<br>La pubblicazione del Need non prosegue, essendo che la lunghezza del<br>nome del Need è troppo breve.<br><!-- End of picture text -->

|**No**|**me**<br>TC_GN2_4<br>**Test Frame**<br>VE2,FN2,LN2|
|---|---|
||**Pre-condizione**|
|Il p|ubblico amministratore si trova nella sezione “Aggiungi un nuovo<br>Need”|
||**Flusso degli eventi**|
|1. Il p<br>se|ubblico amministratore ha inserito nel modulo di aggiunta i<br>guenti input|
|Inp<br>ut|Val<br>ore|
|Em<br>erg<br>enz|Eso<br>nd<br>azi|
|a|on<br>e<br>Fiu<br>me<br>Sav<br>io|
|No<br>me|Soc<br>cor<br>so<br>Eso<br>nd<br>azi<br>on<br>e<br>Fiu<br>me<br>Sav<br>ioo<br>oo<br>oo|
||oo<br>oo|



||oo|
|---|---|
||oo<br>oo|
|Ind<br>iriz<br>zo|Via<br>Ra<br>gaz<br>zen<br>a<br>12,<br>48<br>015<br>Cer<br>via|
|De<br>scri<br>zio<br>ne|In<br>vist<br>a<br>dell<br>’av<br>ven<br>uta<br>eso<br>nd<br>azi<br>on<br>e è<br>ric<br>hie<br>sto<br>sup<br>por<br>to|
|Gra|Ele|
|vità|vat<br>a|
|Co<br>mp|Pri<br>mo|
|ete|soc|
|nze<br>ric<br>hie<br>ste|cor<br>so,<br>lav<br>oro<br>di|
||squ|



||adr<br>a|
|---|---|
|Me|Sac|
|zzi<br>e|chi<br>di|
|attr<br>ezz|sab<br>bia,|
|atu|mo|
|re|top|
|nec|om|
|ess<br>ari|pe|
|Nu|5|
|me<br>ro<br>vol<br>ont<br>ari<br>ric<br>hie<br>sti||



2. Il pubblico amministratore clicca sul pulsante “Avanti” 

**Oracolo** La pubblicazione del Need non prosegue, essendo che il nome del Need è troppo lungo 

|**No**|**me**<br>TC_GN2_5<br>**Test Frame**<br>VE2,FN2,LN3,FI1|
|---|---|
||**Pre-condizione**|
|Il p|ubblico amministratore si trova nella sezione “Aggiungi un nuovo<br>Need”|
||**Flusso degli eventi**|
|1. Il p<br>se|ubblico amministratore ha inserito nel modulo di aggiunta i<br>guenti input|
|Inp<br>ut|Val<br>ore|
|Em<br>erg<br>enz|Eso<br>nd<br>azi|
|a|on<br>e<br>Fiu<br>me<br>Sav<br>io|
|No|Soc|
|me|cor<br>so<br>Eso<br>nd<br>azi<br>on<br>e<br>Fiu<br>me<br>Sav<br>io|
|Ind<br>|Via|
|iriz|Ra|
|zo|gaz|



||zen|
|---|---|
||a,<br>48<br>015<br>Cer<br>via|
|De<br>scri<br>zio<br>ne|In<br>vist<br>a<br>dell<br>’av<br>ven<br>uta<br>eso<br>nd<br>azi<br>on<br>e è<br>ric<br>hie<br>sto<br>sup<br>por<br>to|
|Gra|Ele|
|vità|vat|
||a|
|Co|Pri|
|mp|mo|
|ete|soc|
|nze|cor|
|ric|so,|
|hie<br>ste|lav<br>oro<br>di<br>squ<br>adr<br>a|
|Me|Sac|
|zzi|chi|
|e|di|
|attr|sab|
|ezz|bia,|





<!-- Start of picture text -->
atu mo<br>re  top<br>nec om<br>ess pe<br>ari<br>Nu 5<br>me<br>ro<br>vol<br>ont<br>ari<br>ric<br>hie<br>sti<br>2. Il pubblico amministratore clicca sul pulsante “Avanti”<br>Oracolo<br>La pubblicazione del Need non prosegue, essendo che il formato<br>dell’indirizzo non è rispettato.<br><!-- End of picture text -->

|**No**|**me**<br>TC_GN2_6<br>**Test Frame**|VE2,FN2,LN3,FI2,<br>LCAP1|
|---|---|---|
||**Pre-condizione**||
|Il p|ubblico amministratore si trova nella sezione “A<br>Need”|ggiungi un nuovo|
||**Flusso degli eventi**||
|1. Il p<br>se|ubblico amministratore ha inserito nel modulo<br>guenti input|di aggiunta i|
|Inp<br>ut|Val<br>ore||
|Em|Eso||
|erg|nd||
|enz|azi||
|a|on<br>e<br>Fiu<br>me<br>Sav<br>io||
|No|Soc||
|me|cor<br>so||
||Eso<br>nd<br>azi<br>on<br>e<br>Fiu<br>me<br>Sav<br>io||
|Ind|Via||
|iriz|Ra||
|zo|gaz||



||zen<br>a<br>12,<br>4<br>Cer<br>via|
|---|---|
|De<br>scri<br>zio<br>ne|In<br>vist<br>a<br>dell<br>’av<br>ven<br>uta<br>eso<br>nd<br>azi<br>on<br>e è<br>ric<br>hie<br>sto<br>sup<br>por<br>to|
|Gra|Ele|
|vità|vat|
||a|
|Co|Pri|
|mp|mo|
|ete|soc|
|nze|cor|
|ric|so,|
|hie<br>ste|lav<br>oro<br>di<br>squ<br>adr<br>a|
|Me|Sac|
|zzi|chi|
|e|di|
|attr|sab|
|ezz|bia,|





<!-- Start of picture text -->
atu mo<br>re  top<br>nec om<br>ess pe<br>ari<br>Nu 5<br>me<br>ro<br>vol<br>ont<br>ari<br>ric<br>hie<br>sti<br>2. Il pubblico amministratore clicca sul pulsante “Avanti”<br>Oracolo<br>La pubblicazione del Need non prosegue, essendo che il CAP<br>dell’indirizzo è troppo corto<br><!-- End of picture text -->

|**No**|**me**<br>TC_GN2_7<br>**Test Frame**<br>VE2,FN2,LN3,FI2,<br>LCAP2LI1|
|---|---|
||,|
||**Pre-condizione**|
|Il p|ubblico amministratore si trova nella sezione “Aggiungi un nuovo<br>Need”|
||**Flusso degli eventi**|
|1. Il p<br>se|ubblico amministratore ha inserito nel modulo di aggiunta i<br>guenti input|
|Inp<br>ut|Val<br>ore|
|Em|Eso|
|erg|nd|
|enz<br>a|azi<br>on<br>e<br>Fiu<br>me<br>Sav<br>io|
|No<br>me|Soc<br>cor<br>so<br>Eso<br>nd<br>azi<br>on<br>e<br>Fiu<br>me<br>Sav<br>io|
|Ind|Via|
|iriz<br>zo|Ra|



|De|In|
|---|---|
|scri|vist|
|zio|a|
|ne|dell|
||’av<br>ven<br>uta<br>eso<br>nd<br>azi<br>on<br>e è<br>ric<br>hie<br>sto<br>sup<br>por<br>to|
|Gra|Ele|
|vità|vat|
||a|
|Co|Pri|
|mp|mo|
|ete|soc|
|nze|cor|
|ric|so,|
|hie|lav|
|ste|oro|
||di<br>squ<br>adr<br>a|
|Me|Sac|
|zzi|chi|
|e|di<br>|
|attr|sab|
|ezz|bia,|
|atu|mo|
|re|top|
|nec|om|
|ess<br>|pe|
|ari||
|Nu|5|





<!-- Start of picture text -->
me<br>ro<br>vol<br>ont<br>ari<br>ric<br>hie<br>sti<br>2. Il pubblico amministratore clicca sul pulsante “Avanti”<br>Oracolo<br>La pubblicazione del Need non prosegue, essendo l’indirizzo è troppo<br>corto.<br><!-- End of picture text -->

|**No**|**me**<br>TC_GN2_8<br>**Test Frame**|VE2,FN2,LN3,FI2,<br>LCAP2LI2|
|---|---|---|
|||,|
||**Pre-condizione**||
|Il p|ubblico amministratore si trova nella sezione “A<br>Need”|ggiungi un nuovo|
||**Flusso degli eventi**||
|1. Il p<br>se|ubblico amministratore ha inserito nel modulo<br>guenti input|di aggiunta i|
|Inp<br>ut|Val<br>ore||
|Em|Eso||
|erg|nd||
|enz|azi||
|a|on<br>e<br>Fiu<br>me<br>Sav<br>io||
|No|Soc||
|me|cor<br>so||
||Eso<br>nd<br>azi<br>on<br>e<br>Fiu<br>me<br>Sav<br>io||
|Ind|Via||
|iriz|Ra||
|zo|gaz||



zen a 12, 48 015 Cer via Cer via Cer via Cer via Cer via Cer via Cer via Cer via Cer via Cer via Cer via Cer via Cer via Cer via Cer via Cer via Cer via Cer via Cer via Cer via Cer 

|via<br>Cer<br>via<br>|
|---|
|Cer<br>via<br>Cer<br>via<br>C|
|er<br>via<br>Cer<br>via<br>|
|Cer<br>via|
|Cer<br>via<br>|
|Cer<br>via<br>|
|Cer<br>via<br>C|
|er<br>via<br>|
|Cer<br>via<br>|
|Cer|
|via|
|Cer|
|via<br>|
|Cer<br>via<br>|
|Cer<br>via|
|Cer<br>via<br>|
|Cer<br>via<br>|
|Cer<br>via|
|C|
|er<br>via<br>|
|Cer<br>via<br>|
|Cer|
|via|
|Cer|
|via<br>Cer|



||via|
|---|---|
||Cer<br>via<br>Cer<br>via<br>Cer<br>via<br>Cer<br>via|
|De<br>scri<br>zio<br>ne|In<br>vist<br>a<br>dell<br>’av<br>ven<br>uta<br>eso<br>nd<br>azi<br>on<br>e è<br>ric<br>hie<br>sto<br>sup<br>por<br>to|
|Gra|Ele|
|vità|vat|
||a|
|Co|Pri|
|mp|mo|
|ete|soc|
|nze|cor|
|ric<br>hie|so,<br>lav|
|ste|oro<br>di<br>squ<br>adr<br>a|
|Me|Sac|
|zzi|chi|





<!-- Start of picture text -->
e  di<br>attr sab<br>ezz bia,<br>atu mo<br>re  top<br>nec om<br>ess pe<br>ari<br>Nu 5<br>me<br>ro<br>vol<br>ont<br>ari<br>ric<br>hie<br>sti<br>2. Il pubblico amministratore clicca sul pulsante “Avanti”<br><!-- End of picture text -->

**Oracolo** 

La pubblicazione del Need non prosegue, essendo che l’indirizzo è troppo lungo 

|**No**|**me**<br>TC_GN2_9<br>**Test Frame**|VE2,FN2,LN3,FI2,LC<br>AP2LI3LD1|
|---|---|---|
|||,,|
||**Pre-condizione**||
|Il p|ubblico amministratore si trova nella sezione “<br>Need”|Aggiungi un nuovo|
||**Flusso degli eventi**||
|1. Il p<br>se|ubblico amministratore ha inserito nel modul<br>guenti input|o di aggiunta i|
|Inp<br>ut|Val<br>ore||
|Em|Eso||
|erg|nd||
|enz|azi||
|a|on<br>e<br>Fiu<br>me<br>Sav<br>io||
|No|Soc||
|me|cor<br>so||
||Eso<br>nd<br>azi<br>on<br>e<br>Fiu<br>me<br>Sav<br>io||
|Ind|Via||
|iriz|Ra||
|zo|gaz||



||zen<br>a<br>12,<br>48<br>015<br>Cer<br>via|
|---|---|
|De<br>scri<br>zio<br>ne||
|Gra|Ele|
|vità|vat<br>a|
|Co|Pri|
|mp|mo|
|ete|soc|
|nze|cor|
|ric<br>hie|so,<br>lav|
|ste|oro<br>di<br>squ<br>adr<br>a|
|Me|Sac|
|zzi|chi|
|e<br>|di<br>|
|attr|sab|
|ezz|bia,|
|atu|mo|
|re|top|
|nec|om|
|ess|pe|
|ari||
|Nu<br>me<br>ro<br>vol<br>ont|5|
|ari||
|ric||





<!-- Start of picture text -->
hie<br>sti<br>2. Il pubblico amministratore clicca sul pulsante “Avanti”<br><!-- End of picture text -->



<!-- Start of picture text -->
Oracolo<br>La pubblicazione del Need non prosegue, essendo che la descrizione è<br>troppo breve<br><!-- End of picture text -->

|**No**|**me**<br>TC_GN2_10<br>**Test Frame**|VE2,FN2,LN3,FI2,LC<br>AP2LI3LD2|
|---|---|---|
|||,,|
||**Pre-condizione**||
|Il p|ubblico amministratore si trova nella sezione “<br>Need”|Aggiungi un nuovo|
||**Flusso degli eventi**||
|1. Il p<br>se|ubblico amministratore ha inserito nel modul<br>guenti input|o di aggiunta i|
|Inp<br>ut|Val<br>ore||
|Em|Eso||
|erg|nd||
|enz|azi||
|a|on<br>e<br>Fiu<br>me<br>Sav<br>io||
|No|Soc||
|me|cor<br>so||
||Eso<br>nd<br>azi<br>on<br>e<br>Fiu<br>me<br>Sav<br>io||
|Ind|Via||
|iriz|Ra||
|zo|gaz||



||zen<br>a<br>12,<br>48<br>015<br>|
|---|---|
||Cer<br>|
||via|
|De<br>scri|In<br>vist|
|zio<br>ne|a<br>dell<br>’av<br>ven<br>uta<br>eso|
||nd<br>azi<br>on<br>e è<br>ric<br>hie<br>sto<br>sup<br>por<br>to<br>sup|
||por|
||to<br>sup<br>por|
||to|
||sup|
||por|
||to|
||sup|
||por|
||to|
||sup|
||por<br>to|
||sup<br>por<br>to|
||sup|
||por|



to sup por to sup por to sup por to sup por to sup por to sup por to sup por to sup por to sup por to sup por to sup por to sup por to sup por to sup por to sup por to 

|sup<br>por<br>to<br>sup<br>por<br>to<br>sup<br>por<br>to<br>sup<br>por<br>to<br>sup<br>por<br>to<br>sup<br>por<br>to<br>sup<br>por<br>to<br>sup<br>por<br>to<br>sup<br>por<br>to<br>sup<br>por<br>to<br>sup<br>por<br>to<br>sup<br>por<br>to<br>sup<br>por<br>to<br>sup<br>por<br>to<br>sup<br>por<br>to<br>sup|
|---|



|por<br>to<br>sup<br>por<br>to<br>sup<br>por<br>to<br>sup<br>por<br>to<br>sup<br>por<br>to<br>sup<br>por<br>to<br>sup<br>por<br>to<br>sup<br>por<br>to|
|---|
|sup<br>por<br>to<br>sup<br>por<br>to<br>sup<br>por<br>to<br>sup<br>por<br>to<br>sup<br>por<br>to<br>sup<br>|
|por<br>|
|to<br>sup<br>por<br>to<br>sup<br>por|



||to|
|---|---|
||sup<br>|
||por<br>to<br>sup<br>por<br>to|
|Gra|Ele|
|vità|vat<br>a|
|Co|Pri|
|mp|mo|
|ete|soc|
|nze<br>ric<br>hie|cor<br>so,<br>lav|
|ste|oro<br>di<br>squ<br>adr<br>a|
|Me<br>zzi|Sac<br>chi|
|e|di<br>|
|attr|sab|
|ezz|bia,|
|atu|mo|
|re|top|
|nec|om|
|ess<br>|pe|
|ari||
|Nu|5|
|me<br>ro<br>vol<br>ont<br>ari<br>ric||
|hie<br>sti||



2. Il pubblico amministratore clicca sul pulsante “Avanti” 

**Oracolo** 

La pubblicazione del Need non prosegue, essendo che la descrizione è troppo lunga. 

|**No**|**me**<br>TC_GN2_11<br>**Test Frame**|VE2,FN2,LN3,FI2,LC<br>AP2LI3LD3VG1|
|---|---|---|
|||,,,|
||**Pre-condizione**||
|Il p|ubblico amministratore si trova nella sezione “<br>Need”|Aggiungi un nuovo|
||**Flusso degli eventi**||
|1. Il p<br>se|ubblico amministratore ha inserito nel modul<br>guenti input|o di aggiunta i|
|Inp<br>ut|Val<br>ore||
|Em|Eso||
|erg|nd||
|enz|azi||
|a|on<br>e<br>Fiu<br>me<br>Sav<br>io||
|No|Soc||
|me|cor<br>so||
||Eso<br>nd<br>azi<br>on<br>e<br>Fiu<br>me<br>Sav<br>io||
|Ind|Via||
|iriz|Ra||
|zo|gaz||



||zen<br>a<br>12,<br>48<br>015<br>Cer<br>via|
|---|---|
|De<br>scri<br>zio<br>ne|In<br>vist<br>a<br>dell<br>’av<br>ven<br>uta<br>eso<br>nd<br>azi<br>on<br>e è<br>ric<br>hie<br>sto<br>sup<br>por<br>to|
|Gra|Gra|
|vità|viss|
||im<br>a|
|Co|Pri|
|mp|mo|
|ete|soc|
|nze<br>ric<br>hie<br>ste|cor<br>so,<br>lav<br>oro<br>di<br>squ<br>adr<br>a|
|Me|Sac|
|zzi|chi|
|e|di|





<!-- Start of picture text -->
attr sab<br>ezz bia,<br>atu mo<br>re  top<br>nec om<br>ess pe<br>ari<br>Nu 5<br>me<br>ro<br>vol<br>ont<br>ari<br>ric<br>hie<br>sti<br>2. Il pubblico amministratore clicca sul pulsante “Avanti”<br><!-- End of picture text -->



<!-- Start of picture text -->
Oracolo<br>La pubblicazione del Need non prosegue, essendo il valore in gravità non<br>è ammesso.<br><!-- End of picture text -->

|**No**|**me**<br>TC_GN2_12<br>**Test Frame**<br>VE2,FN2,LN3,FI2,LC<br>AP2,LI3,LD3,VG2,V<br>C1|
|---|---|
||**Pre-condizione**|
|Il p|ubblico amministratore si trova nella sezione “Aggiungi un nuovo<br>Need”|
||**Flusso degli eventi**|
|1. Il p<br>se|ubblico amministratore ha inserito nel modulo di aggiunta i<br>guenti input|
|Inp<br>ut|Val<br>ore|
|Em<br>erg|Eso<br>nd<br>|
|enz|azi|
|a|on<br>e<br>Fiu<br>me<br>Sav<br>io|
|No<br>me|Soc<br>cor<br>so<br>Eso<br>nd<br>azi<br>on<br>e<br>Fiu<br>me<br>Sav<br>io|
|Ind|Via|
|iriz|Ra|
|zo|gaz|



||zen<br>a<br>12,<br>48<br>015<br>Cer<br>via|
|---|---|
|De<br>scri<br>zio<br>ne|In<br>vist<br>a<br>dell<br>’av<br>ven<br>uta<br>eso<br>nd<br>azi<br>on<br>e è<br>ric<br>hie<br>sto<br>sup<br>por<br>to|
|Gra|Ele|
|vità|vat<br>a|
|Co|Bra|
|mp|vur|
|ete|a ai|
|nze|vid|
|ric|eo|
|hie|gio|
|ste|chi|
|Me|Sac|
|zzi|chi|
|e|di<br>|
|attr|sab|
|ezz|bia,|
|atu|mo|
|re|top|
|nec|om|





<!-- Start of picture text -->
ess pe<br>ari<br>Nu 5<br>me<br>ro<br>vol<br>ont<br>ari<br>ric<br>hie<br>sti<br>2. Il pubblico amministratore clicca sul pulsante “Avanti”<br>Oracolo<br>La pubblicazione del Need non prosegue, essendo che il valore in<br>competenze richieste non è ammesso.<br><!-- End of picture text -->

|**No**|**me**<br>TC_GN2_13<br>**Test Frame**<br>VE2,FN2,LN3,FI2,LC<br>AP2,LI3,LD3,VG2,V<br>C2,VM1|
|---|---|
||**Pre-condizione**|
|Il p|ubblico amministratore si trova nella sezione “Aggiungi un nuovo<br>Need”|
||**Flusso degli eventi**|
|1. Il p<br>se|ubblico amministratore ha inserito nel modulo di aggiunta i<br>guenti input|
|Inp<br>ut|Val<br>ore|
|Em<br>erg|Eso<br>nd<br>|
|enz|azi|
|a|on<br>e<br>Fiu<br>me<br>Sav<br>io|
|No<br>me|Soc<br>cor<br>so<br>Eso<br>nd<br>azi<br>on<br>e<br>Fiu<br>me<br>Sav<br>io|
|Ind|Via|
|iriz|Ra|
|zo|gaz|



||zen<br>a<br>12,<br>48<br>015<br>Cer<br>via|
|---|---|
|De<br>scri<br>zio<br>ne|In<br>vist<br>a<br>dell<br>’av<br>ven<br>uta<br>eso<br>nd<br>azi<br>on<br>e è<br>ric<br>hie<br>sto<br>sup<br>por<br>to|
|Gra|Ele|
|vità|vat<br>a|
|Co|Pri|
|mp<br>ete|mo<br>soc|
|nze<br>ric<br>hie<br>ste|cor<br>so,<br>lav<br>oro<br>di<br>squ<br>adr<br>a|
|Me|Ast|
|zzi<br>e<br>attr|ron<br>ave|





<!-- Start of picture text -->
ezz<br>atu<br>re<br>nec<br>ess<br>ari<br>Nu 5<br>me<br>ro<br>vol<br>ont<br>ari<br>ric<br>hie<br>sti<br><!-- End of picture text -->

2. Il pubblico amministratore clicca sul pulsante “Avanti” **Oracolo** 

La pubblicazione del Need non prosegue, essendo che il valore in mezzi e competenze richiesti non è ammesso. 

|**No**|**me**<br>TC_GN2_14<br>**Test Frame**<br>VE2,FN2,LN3,FI2,LC<br>AP2,LI3,LD3,VG2,V<br>C2,VM2,VV1|
|---|---|
||**Pre-condizione**|
|Il p|ubblico amministratore si trova nella sezione “Aggiungi un nuovo<br>Need”|
||**Flusso degli eventi**|
|1. Il p<br>se|ubblico amministratore ha inserito nel modulo di aggiunta i<br>guenti input|
|Inp<br>ut|Val<br>ore|
|Em<br>erg|Eso<br>nd<br>|
|enz<br>a|azi<br>on<br>e<br>Fiu<br>me<br>Sav<br>io|
|No<br>me|Soc<br>cor<br>so<br>Eso<br>nd<br>azi<br>on<br>e<br>Fiu<br>me<br>Sav<br>io|
|Ind|Via|
|iriz|Ra|
|zo|gaz|



||zen<br>a<br>12,<br>48<br>015<br>Cer<br>via|
|---|---|
|De<br>scri<br>zio<br>ne|In<br>vist<br>a<br>dell<br>’av<br>ven<br>uta<br>eso<br>nd<br>azi<br>on<br>e è<br>ric<br>hie<br>sto<br>sup<br>por<br>to|
|Gra|Ele|
|vità|vat<br>a|
|Co|Pri|
|mp|mo|
|ete|soc|
|nze|cor|
|ric<br>hie|so,<br>lav|
|ste|oro<br>di<br>squ<br>adr<br>a|
|Me|Sac|
|zzi|chi|
|e|di|
|attr|sab|





<!-- Start of picture text -->
ezz bia,<br>atu mo<br>re  top<br>nec om<br>ess pe<br>ari<br>Nu 50<br>me 0<br>ro<br>vol<br>ont<br>ari<br>ric<br>hie<br>sti<br>2. Il pubblico amministratore clicca sul pulsante “Avanti”<br><!-- End of picture text -->



<!-- Start of picture text -->
Oracolo<br>La pubblicazione del Need non prosegue, essendo che il valore in numero<br>di volontari richiesti non è ammesso<br><!-- End of picture text -->

|**No**|**me**<br>TC_GN2_15<br>**Test Frame**<br>VE2,FN2,LN3,FI2,LC<br>AP2,LI3,LD3,VG2,V<br>C2,VM2,VV2|
|---|---|
||**Pre-condizione**|
|Il p|ubblico amministratore si trova nella sezione “Aggiungi un nuovo<br>Need”|
||**Flusso degli eventi**|
|1. Il p<br>se|ubblico amministratore ha inserito nel modulo di aggiunta i<br>guenti input|
|Inp<br>ut|Val<br>ore|
|Em<br>erg|Eso<br>nd<br>|
|enz|azi|
|a|on<br>e<br>Fiu<br>me<br>Sav<br>io|
|No<br>me|Soc<br>cor<br>so<br>Eso<br>nd<br>azi<br>on<br>e<br>Fiu<br>me<br>Sav<br>io|
|Ind|Via|
|iriz|Ra|
|zo|gaz|



||zen<br>a<br>12,<br>48<br>015<br>Cer<br>via|
|---|---|
|De<br>scri<br>zio<br>ne|In<br>vist<br>a<br>dell<br>’av<br>ven<br>uta<br>eso<br>nd<br>azi<br>on<br>e è<br>ric<br>hie<br>sto<br>sup<br>por<br>to|
|Gra|Ele|
|vità|vat<br>a|
|Co|Pri|
|mp|mo|
|ete|soc|
|nze|cor|
|ric<br>hie|so,<br>lav|
|ste|oro<br>di<br>squ<br>adr<br>a|
|Me|Sac|
|zzi|chi|
|e|di|
|attr|sab|





<!-- Start of picture text -->
ezz bia,<br>atu mo<br>re  top<br>nec om<br>ess pe<br>ari<br>Nu 5<br>me<br>ro<br>vol<br>ont<br>ari<br>ric<br>hie<br>sti<br>2. Il pubblico amministratore clicca sul pulsante “Avanti”<br>Oracolo<br>La pubblicazione del Need procede e va a buon fine.<br><!-- End of picture text -->

1.2.3 - Modifica Need 



<!-- Start of picture text -->
Nome  TC_GN3_1  Test Frame  CM1<br>Pre-condizione<br>Il Pubblico Amministratore è autenticato e si trova nel modulo<br>precompilato di modifica del Need attivo “Sgombero fango via<br>Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n =<br>10 volontari già assegnati su 10, stato “coperto” e tutti i campi<br>precompilati con valori validi).<br>Flusso degli eventi<br>1. Il Pubblico Amministratore modifica nel modulo precompilato il<br>seguente campo:<br>Input  Valore<br>Nome  Sgombero fango urgente<br>2. Il Pubblico Amministratore clicca sul pulsante “Annulla”.<br>Oracolo<br>La modifica del Need viene annullata. Il sistema chiude il modulo senza<br>salvare le modifiche effettuate, mantiene inalterati i dati del Need e<br>mostra la lista dei Need attivi.<br><!-- End of picture text -->



<!-- Start of picture text -->
Nome  TC_GN3_2  Test Frame  CM2, LN1<br>Pre-condizione<br>Il Pubblico Amministratore è autenticato e si trova nel modulo<br>precompilato di modifica del Need attivo “Sgombero fango via<br>Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n =<br>10 volontari già assegnati su 10, stato “coperto” e tutti i campi<br>precompilati con valori validi).<br>Flusso degli eventi<br>1. Il Pubblico Amministratore modifica nel modulo precompilato il<br>seguente campo (lasciando invariati gli altri campi validi):<br>Input  Valore<br>Nome  S<br>2. Il Pubblico Amministratore clicca sul pulsante “Avanti”.<br>Oracolo<br>La modifica del Need non prosegue. Il sistema rileva che la lunghezza<br>del campo “Nome” è inferiore a 2 caratteri, evidenzia il campo, richiede<br>la correzione del dato e mantiene inalterate le informazioni precedenti<br>del Need (“Sgombero fango via Ravegnana”).<br><!-- End of picture text -->



<!-- Start of picture text -->
Nome  TC_GN3_3  Test Frame  CM2, LN2<br>Pre-condizione<br>Il Pubblico Amministratore è autenticato e si trova nel modulo<br>precompilato di modifica del Need attivo “Sgombero fango via<br>Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n =<br>10 volontari già assegnati su 10, stato “coperto” e tutti i campi<br>precompilati con valori validi).<br>Flusso degli eventi<br>1. Il Pubblico Amministratore modifica nel modulo precompilato il<br>seguente campo (lasciando invariati gli altri campi validi):<br>Input  Valore<br>Nome  Sgombero fango e messa in sicurezza<br>argini via Ravegnana Nord<br>2. Il Pubblico Amministratore clicca sul pulsante “Avanti”.<br>Oracolo<br>La modifica del Need non prosegue. Il sistema rileva che la lunghezza<br>del campo “Nome” supera il limite massimo consentito di 60 caratteri,<br>evidenzia il campo, richiede la correzione del dato e mantiene<br>inalterate le informazioni precedenti del Need.<br><!-- End of picture text -->



<!-- Start of picture text -->
Nome  TC_GN3_4  Test Frame  CM2, LN3, FN1<br>Pre-condizione<br>Il Pubblico Amministratore è autenticato e si trova nel modulo<br>precompilato di modifica del Need attivo “Sgombero fango via<br>Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n =<br>10 volontari già assegnati su 10, stato “coperto” e tutti i campi<br>precompilati con valori validi).<br>Flusso degli eventi<br>1. Il Pubblico Amministratore modifica nel modulo precompilato il<br>seguente campo (lasciando invariati gli altri campi validi):<br>Input  Valore<br>Nome  Sgombero fango 2<br>2. Il Pubblico Amministratore clicca sul pulsante “Avanti”.<br>Oracolo<br>La modifica del Need non prosegue. Il sistema rileva che il campo<br>“Nome” non rispetta il formato previsto (contiene caratteri numerici),<br>evidenzia il campo, richiede la correzione del dato e mantiene<br>inalterate le informazioni precedenti del Need.<br><!-- End of picture text -->

|**Nome**|TC_GN3_5|**Test Frame**<br>**Pre-condizione**|CM2, LN3, FN2, LI1|
|---|---|---|---|



Il Pubblico Amministratore è autenticato e si trova nel modulo precompilato di modifica del Need attivo “Sgombero fango via Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n = 10 volontari già assegnati su 10, stato “coperto” e tutti i campi precompilati con valori validi). **Flusso degli eventi** 1. Il Pubblico Amministratore modifica nel modulo precompilato il seguente campo (lasciando invariati gli altri campi validi): Input Valore Indirizzo del luogo Via Roma 1 dell’intervento 

2. Il Pubblico Amministratore clicca sul pulsante “Avanti”. 

**Oracolo** La modifica del Need non prosegue. Il sistema rileva che la lunghezza dell’indirizzo è inferiore al minimo consentito di 15 caratteri, evidenzia il campo “Indirizzo del luogo dell’intervento”, richiede la correzione del dato e mantiene inalterate le informazioni precedenti del Need. 

|**Nome**|TC_GN3_6|**Test Frame**<br>CM2, LN3, FN2, LI2<br>**Pre-condizione**|
|---|---|---|



Il Pubblico Amministratore è autenticato e si trova nel modulo precompilato di modifica del Need attivo “Sgombero fango via Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n = 10 volontari già assegnati su 10, stato “coperto” e tutti i campi precompilati con valori validi). 

#### **Flusso degli eventi** 

1. Il Pubblico Amministratore modifica nel modulo precompilato il seguente campo (lasciando invariati gli altri campi validi): 

|Input|Valore|
|---|---|
|Indirizzo del luogo<br>dell’intervento|Via Ravegnana 12, 48018 Faenza<br>Provincia di Ravenna Regione Emilia<br>Romagna Zona Industriale Sud<br>Comparto Operativo Protezione Civile<br>Settore Logistico Comunale Area<br>Raccolta Mezzi Soccorso Piazzale<br>Emergenza Alluvione Ingresso<br>Principale Lato Fiume Lamone Civico<br>Secondario|



#### 2. Il Pubblico Amministratore clicca sul pulsante “Avanti”. 

|**Oracolo**|
|---|
|La modifica del Need non prosegue. Il sistema rileva che la lunghezza<br>dell’indirizzo supera il limite massimo consentito di 255 caratteri,|
|evidenzia il campo “Indirizzo del luogo dell’intervento”, richiede la|
|correzione del dato e mantiene inalterate le informazioni precedenti<br>del Need.|



|**Nome**<br>TC_GN3_7|**Test Frame**<br>CM2, LN3, FN2, LI3, FI1<br>**Pre-condizione**|
|---|---|



Il Pubblico Amministratore è autenticato e si trova nel modulo precompilato di modifica del Need attivo “Sgombero fango via Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n = 10 volontari già assegnati su 10, stato “coperto” e tutti i campi precompilati con valori validi). 

- **Flusso degli eventi** 

- 1. Il Pubblico Amministratore modifica nel modulo precompilato il seguente campo (lasciando invariati gli altri campi validi): Input Valore 

- Indirizzo del luogo Via Ravegnana, 48018 Faenza dell’intervento 

2. Il Pubblico Amministratore clicca sul pulsante “Avanti”. 

**Oracolo** La modifica del Need non prosegue. Il sistema rileva che il formato dell’indirizzo non è rispettato (numero civico assente), evidenzia il campo “Indirizzo del luogo dell’intervento”, richiede la correzione del dato e mantiene inalterate le informazioni precedenti del Need. 



<!-- Start of picture text -->
CM2, LN3, FN2, LI3, FI2,<br>Nome  TC_GN3_8  Test Frame<br>LCAP1<br>Pre-condizione<br>Il Pubblico Amministratore è autenticato e si trova nel modulo<br>precompilato di modifica del Need attivo “Sgombero fango via<br>Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n =<br>10 volontari già assegnati su 10, stato “coperto” e tutti i campi<br>precompilati con valori validi).<br>Flusso degli eventi<br>1. Il Pubblico Amministratore modifica nel modulo precompilato il<br>seguente campo (lasciando invariati gli altri campi validi):<br>Input  Valore<br>Indirizzo del luogo  Via Ravegnana 12, 480 Faenza<br>dell’intervento<br>2. Il Pubblico Amministratore clicca sul pulsante “Avanti”.<br>Oracolo<br>La modifica del Need non prosegue. Il sistema rileva che il CAP inserito<br>non è composto da 5 cifre, evidenzia il campo “Indirizzo del luogo<br>dell’intervento”, richiede la correzione del dato e mantiene inalterate le<br>informazioni precedenti del Need.<br><!-- End of picture text -->



<!-- Start of picture text -->
CM2, LN3, FN2, LI3, FI2,<br>Nome  TC_GN3_9  Test Frame<br>LCAP2, LD1<br>Pre-condizione<br>Il Pubblico Amministratore è autenticato e si trova nel modulo<br>precompilato di modifica del Need attivo “Sgombero fango via<br>Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n =<br>10 volontari già assegnati su 10, stato “coperto” e tutti i campi<br>precompilati con valori validi).<br>Flusso degli eventi<br>1. Il Pubblico Amministratore modifica nel modulo precompilato il<br>seguente campo (lasciando invariati gli altri campi validi):<br>Input  Valore<br>Descrizione  (vuoto)<br>2. Il Pubblico Amministratore clicca sul pulsante “Avanti”.<br>Oracolo<br>La modifica del Need non prosegue. Il sistema rileva che il campo<br>“Descrizione” è vuoto, evidenzia il campo, richiede la compilazione del<br>dato e mantiene inalterate le informazioni precedenti del Need.<br><!-- End of picture text -->

CM2, LN3, FN2, LI3, FI2, **Nome** TC_GN3_10 **Test Frame** LCAP2, LD2 **Pre-condizione** 

Il Pubblico Amministratore è autenticato e si trova nel modulo precompilato di modifica del Need attivo “Sgombero fango via Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n = 10 volontari già assegnati su 10, stato “coperto” e tutti i campi precompilati con valori validi). 

#### **Flusso degli eventi** 

1. Il Pubblico Amministratore modifica nel modulo precompilato il seguente campo (lasciando invariati gli altri campi validi): 

|Input|Valore|
|---|---|
|Descrizione|In seguito all’aggravarsi dell’alluvione<br>nella zona sud del Comune di Faenza è<br>richiesto supporto urgente per lo<br>sgombero del fango lungo tutta via<br>Ravegnana, inclusi gli accessi pedonali,<br>i cortili interni, le cantine allagate e le<br>aree di sosta limitrofe al fine di<br>consentire il transito dei mezzi di<br>soccorso.|



#### 2. Il Pubblico Amministratore clicca sul pulsante “Avanti”. 

**Oracolo** La modifica del Need non prosegue. Il sistema rileva che la lunghezza del campo “Descrizione” supera il limite massimo consentito di 256 caratteri, evidenzia il campo, richiede la correzione del dato e mantiene inalterate le informazioni precedenti del Need. 

CM2, LN3, FN2, LI3, FI2, **Nome** TC_GN3_11 **Test Frame** LCAP2, LD3, VG1 **Pre-condizione** 

Il Pubblico Amministratore è autenticato e si trova nel modulo precompilato di modifica del Need attivo “Sgombero fango via Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n = 10 volontari già assegnati su 10, stato “coperto” e tutti i campi precompilati con valori validi). **Flusso degli eventi** 1. Il Pubblico Amministratore lascia vuoto il campo “Gravità”, mantenendo validi gli altri campi: Input Valore Gravità (vuoto) 

2. Il Pubblico Amministratore clicca sul pulsante “Avanti”. 

#### **Oracolo** 

La modifica del Need non prosegue. Il sistema rileva che non è stato selezionato alcun livello di gravità, evidenzia il campo “Gravità”, richiede la selezione di un valore valido e mantiene inalterate le informazioni precedenti del Need. 



<!-- Start of picture text -->
CM2, LN3, FN2, LI3, FI2,<br>Nome  TC_GN3_12  Test Frame<br>LCAP2, LD3, VG2<br>Pre-condizione<br>Il Pubblico Amministratore è autenticato e si trova nel modulo<br>precompilato di modifica del Need attivo “Sgombero fango via<br>Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n =<br>10 volontari già assegnati su 10, stato “coperto” e tutti i campi<br>precompilati con valori validi).<br>Flusso degli eventi<br>1. Il Pubblico Amministratore invia un valore di gravità non ammesso,<br>mantenendo validi gli altri campi:<br>Input  Valore<br>Gravità  gravissima<br>2. Il Pubblico Amministratore clicca sul pulsante “Avanti”.<br>Oracolo<br>La modifica del Need non prosegue. Il sistema rileva che il valore<br>indicato in “Gravità” non appartiene all’elenco consentito, evidenzia il<br>campo, richiede la correzione del dato e mantiene inalterate le<br>informazioni precedenti del Need.<br><!-- End of picture text -->

CM2, LN3, FN2, LI3, FI2, **Nome** TC_GN3_13 **Test Frame** LCAP2, LD3, VG3, QC1 **Pre-condizione** Il Pubblico Amministratore è autenticato e si trova nel modulo precompilato di modifica del Need attivo “Sgombero fango via Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n = 10 volontari già assegnati su 10, stato “coperto” e tutti i campi precompilati con valori validi). **Flusso degli eventi** 1. Il Pubblico Amministratore modifica nel modulo precompilato il seguente campo (lasciando invariati gli altri campi validi): Input Valore Competenze (nessuna selezione) richieste 

2. Il Pubblico Amministratore clicca sul pulsante “Avanti”. 

**Oracolo** La modifica del Need non prosegue. Il sistema rileva che non è stata selezionata alcuna competenza richiesta, evidenzia il campo “Competenze richieste”, invita a selezionare almeno una competenza e mantiene inalterate le informazioni precedenti del Need. 

CM2, LN3, FN2, LI3, FI2, **Nome** TC_GN3_14 **Test Frame** LCAP2, LD3, VG3, QC3, VC1 

**Pre-condizione** 

Il Pubblico Amministratore è autenticato e si trova nel modulo precompilato di modifica del Need attivo “Sgombero fango via Ravegnana” (con n = 10 volontari già assegnati su 10, stato “coperto” e tutti i campi precompilati validi). La competenza “Primo soccorso” appartiene all’elenco delle competenze consentite, mentre “Bravura ai videogiochi” non vi appartiene. 

#### **Flusso degli eventi** 

1. Il Pubblico Amministratore imposta una selezione multipla contenente una competenza valida e una non ammessa, lasciando invariati gli altri campi validi: 

|Input|Valore|
|---|---|
|Competenze<br>richieste|Primo soccorso, Bravura ai videogiochi|



2. Il Pubblico Amministratore clicca sul pulsante “Avanti”. 

#### **Oracolo** 

La modifica del Need non prosegue. Il sistema rileva che almeno una delle competenze indicate non appartiene all’elenco ammesso, evidenzia il campo “Competenze richieste”, richiede la correzione della selezione e mantiene inalterate le informazioni precedenti del Need. 

CM2, LN3, FN2, LI3, FI2, LCAP2, LD3, VG3, QC2, VC2, **Nome** TC_GN3_15 **Test Frame** QM1, QA2, FV2, VV5, CF2, ERR2 **Pre-condizione** 

Il Pubblico Amministratore è autenticato e si trova nel modulo precompilato di modifica del Need attivo “Sgombero fango via Ravegnana” associato all’emergenza “Allagamento zona Sud”, nello stato “aperto” con n = 10 volontari già assegnati su 15 richiesti. Il Need richiede la competenza “Primo soccorso” e il mezzo “Motopompe”. Tutti i campi precompilati contengono valori validi e il salvataggio avviene senza errori tecnici. 

#### **Flusso degli eventi** 

1. Il Pubblico Amministratore modifica nel modulo precompilato il seguente campo (lasciando invariati gli altri campi validi): 

|Input|Valore|
|---|---|
|Mezzi e attrezzature<br>necessari|(nessuna selezione)|



2. Il Pubblico Amministratore clicca sul pulsante “Avanti”. 

3. Il sistema verifica la validità dei dati e mostra il riepilogo delle modifiche. 

4. Il Pubblico Amministratore clicca sul pulsante “Conferma modifiche”. 

#### **Oracolo** 

La modifica del Need va a buon fine. Il sistema salva le modifiche rimuovendo tutti i mezzi e le attrezzature precedentemente richiesti, mantiene la competenza “Primo soccorso”, la copertura 10/15, lo stato “aperto” e l’emergenza associata invariati, rende visibili ai volontari le informazioni aggiornate e mostra un messaggio di conferma. 

CM2, LN3, FN2, LI3, FI2, **Nome** TC_GN3_16 **Test Frame** LCAP2, LD3, VG3, QC2, VC2, QM3, VM1 **Pre-condizione** 

Il Pubblico Amministratore è autenticato e si trova nel modulo precompilato di modifica del Need attivo “Sgombero fango via Ravegnana” (con n = 10 volontari già assegnati su 10, stato “coperto” e tutti i campi precompilati validi). Il mezzo “Motopompe” appartiene all’elenco dei mezzi consentiti, mentre “Jet privato” non vi appartiene. 

#### **Flusso degli eventi** 

1. Il Pubblico Amministratore imposta una selezione multipla contenente un mezzo valido e uno non ammesso, lasciando invariati gli altri campi validi: 

|Input|Valore|
|---|---|
|Mezzi e attrezzature<br>necessari|Motopompe, Jet privato|



2. Il Pubblico Amministratore clicca sul pulsante “Avanti”. 

#### **Oracolo** 

La modifica del Need non prosegue. Il sistema rileva che almeno uno dei mezzi o delle attrezzature indicati non appartiene all’elenco ammesso, evidenzia il campo “Mezzi e attrezzature necessari”, richiede la correzione della selezione e mantiene inalterate le informazioni precedenti del Need. 

CM2, LN3, FN2, LI3, FI2, **Nome** TC_GN3_17 **Test Frame** LCAP2, LD3, VG3, QC2, VC2, QM2, VM2, QA2, FV1 **Pre-condizione** 

Il Pubblico Amministratore è autenticato e si trova nel modulo precompilato di modifica del Need attivo “Sgombero fango via Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n = 10 volontari già assegnati su 10, stato “coperto” e tutti i campi precompilati con valori validi). 

#### **Flusso degli eventi** 

1. Il Pubblico Amministratore modifica nel modulo precompilato il seguente campo, lasciando invariati gli altri campi validi: 

Input Valore Numero volontari venti richiesti 

2. Il Pubblico Amministratore clicca sul pulsante “Avanti”. 

#### **Oracolo** 

La modifica del Need non prosegue. Il sistema rileva che il campo “Numero volontari richiesti” non rispetta il formato numerico intero richiesto, evidenzia il campo, richiede la correzione del dato e mantiene inalterate le informazioni precedenti del Need. 

CM2, LN3, FN2, LI3, FI2, **Nome** TC_GN3_18 **Test Frame** LCAP2, LD3, VG3, QC2, VC2, QM2, VM2, QA1, FV2, VV1 **Pre-condizione** 

Il Pubblico Amministratore è autenticato e si trova nel modulo precompilato di modifica del Need attivo “Sgombero fango via Ravegnana” associato all’emergenza “Allagamento zona Sud”, nello stato “aperto” e senza volontari ancora assegnati (n = 0 volontari assegnati su 10 richiesti, tutti i campi precompilati validi). 

#### **Flusso degli eventi** 

1. Il Pubblico Amministratore modifica nel modulo precompilato il seguente campo (lasciando invariati gli altri campi validi): 

|Input|Valore|
|---|---|
|Numero volontari|0|
|richiesti||



2. Il Pubblico Amministratore clicca sul pulsante “Avanti”. 

- **Oracolo** 

- La modifica del Need non prosegue. Il sistema rileva che il numero di volontari richiesti è inferiore a 1 (non positivo), evidenzia il campo 

- “Numero volontari richiesti”, richiede la correzione del dato e mantiene inalterate le informazioni precedenti del Need (copertura 0/10, stato “aperto”). 

CM2, LN3, FN2, LI3, FI2, **Nome** TC_GN3_19 **Test Frame** LCAP2, LD3, VG3, QC2, VC2, QM2, VM2, QA2, FV2, VV2 **Pre-condizione** 

Il Pubblico Amministratore è autenticato e si trova nel modulo precompilato di modifica del Need attivo “Sgombero fango via Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n = 10 volontari già assegnati su 10, stato “coperto” e tutti i campi precompilati con valori validi). 

#### **Flusso degli eventi** 

1. Il Pubblico Amministratore modifica nel modulo precompilato il seguente campo (lasciando invariati gli altri campi validi): 

|Input|Valore|
|---|---|
|Numero volontari|101|
|richiesti||



2. Il Pubblico Amministratore clicca sul pulsante “Avanti”. 

#### **Oracolo** 

La modifica del Need non prosegue. Il sistema rileva che il numero di volontari richiesti supera il limite massimo consentito di 100, evidenzia il campo “Numero volontari richiesti”, richiede la correzione del dato e mantiene inalterate le informazioni precedenti del Need (copertura 10/10, stato “coperto”). 

CM2, LN3, FN2, LI3, FI2, **Nome** TC_GN3_20 **Test Frame** LCAP2, LD3, VG3, QC2, VC2, QM2, VM2, QA2, FV2, VV3 **Pre-condizione** 

Il Pubblico Amministratore è autenticato e si trova nel modulo precompilato di modifica del Need attivo “Sgombero fango via Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n = 10 volontari già assegnati su 10, stato “coperto” e tutti i campi precompilati con valori validi). 

#### **Flusso degli eventi** 

1. Il Pubblico Amministratore modifica nel modulo precompilato il seguente campo (lasciando invariati gli altri campi validi): 



<!-- Start of picture text -->
Input  Valore<br>Numero volontari  5<br>richiesti<br><!-- End of picture text -->

2. Il Pubblico Amministratore clicca sul pulsante “Avanti”. 

#### **Oracolo** 

La modifica del Need non prosegue. Il sistema rileva che il numero di volontari richiesti (5) è inferiore al numero di volontari già assegnati (10), evidenzia il campo “Numero volontari richiesti”, richiede la correzione del dato e mantiene inalterate le informazioni precedenti del Need. 

CM2, LN3, FN2, LI3, FI2, LCAP2, LD3, VG3, QC2, VC2, **Nome** TC_GN3_21 **Test Frame** QM2, VM2, QA2, FV2, VV5, CF1 

#### **Pre-condizione** 

Il Pubblico Amministratore è autenticato e si trova nel modulo precompilato di modifica del Need attivo “Sgombero fango via Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n = 10 volontari già assegnati su 10, stato “coperto” e tutti i campi precompilati con valori validi). 

#### **Flusso degli eventi** 

1. Il Pubblico Amministratore modifica nel modulo precompilato il seguente campo (lasciando invariati gli altri campi validi): 



<!-- Start of picture text -->
Input  Valore<br>Numero volontari  20<br>richiesti<br><!-- End of picture text -->

2. Il Pubblico Amministratore clicca sul pulsante “Avanti”. 

3. Il sistema verifica la validità dei dati e mostra il riepilogo delle modifiche. 

4. Il Pubblico Amministratore clicca sul pulsante “Indietro”. 

#### **Oracolo** 

Il sistema torna al modulo di modifica conservando le modifiche inserite dal Pubblico Amministratore (Numero volontari richiesti = 20), senza effettuare il salvataggio del Need. 

CM2, LN3, FN2, LI3, FI2, LCAP2, LD3, VG3, QC2, VC2, **Nome** TC_GN3_22 **Test Frame** QM2, VM2, QA2, FV2, VV5, CF2, ERR1 

#### **Pre-condizione** 

Il Pubblico Amministratore è autenticato e si trova nel modulo precompilato di modifica del Need attivo “Sgombero fango via Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n = 10 volontari già assegnati su 10, stato “coperto” e tutti i campi precompilati validi). Il salvataggio delle modifiche è predisposto per generare un errore tecnico (es. errore di connessione al database), senza compromettere il caricamento iniziale del Need. 

#### **Flusso degli eventi** 

1. Il Pubblico Amministratore modifica nel modulo precompilato il seguente campo (lasciando invariati gli altri campi validi): 

|Input|Valore|
|---|---|
|Numero volontari|20|
|richiesti||



2. Il Pubblico Amministratore clicca sul pulsante “Avanti”. 

3. Il sistema verifica la validità dei dati e mostra il riepilogo delle modifiche. 

4. Il Pubblico Amministratore clicca sul pulsante “Conferma modifiche”. 

5. Il sistema tenta di salvare le modifiche ma si verifica l’errore tecnico predisposto durante il salvataggio. 

#### **Oracolo** 

La modifica del Need non va a buon fine. Il sistema mostra un messaggio di errore e informa il Pubblico Amministratore che le informazioni precedenti sono state mantenute. Il Need conserva la copertura 10/10 e lo stato “coperto”, e nessuna modifica viene resa visibile ai volontari. 

CM2, LN3, FN2, LI3, FI2, LCAP2, LD3, VG3, QC2, VC2, **Nome** TC_GN3_23 **Test Frame** QM2, VM2, QA1, FV2, VV5, CF2, ERR2 **Pre-condizione** 

Il Pubblico Amministratore è autenticato e si trova nel modulo precompilato di modifica del Need attivo “Sgombero fango via Ravegnana” associato all’emergenza “Allagamento zona Sud”, nello stato “aperto” e senza volontari ancora assegnati (n = 0 su 10 richiesti). I campi precompilati contengono valori validi e differenti da quelli che verranno inseriti; il salvataggio avviene senza errori tecnici. 



<!-- Start of picture text -->
Flusso degli eventi<br>1. Il Pubblico Amministratore modifica nel modulo precompilato tutti<br>i seguenti campi (l’emergenza associata resta visibile ma non<br>modificabile):<br>2. Il Pubblico Amministratore clicca sul pulsante “Avanti”.<br>3. Il sistema verifica la validità dei dati e mostra il riepilogo delle<br>modifiche.<br>4. Il Pubblico Amministratore clicca sul pulsante “Conferma<br>modifiche”.<br>Oracolo<br><!-- End of picture text -->

|Input|Valore|
|---|---|
|Nome|Messa in sicurezza argine Lamone|
|Indirizzo del luogo<br>dell’intervento|Via Argine 4, 48018 Faenza|
|Descrizione|Rinforzo argine e presidio con<br>motopompe.|
|Gravità|Alta|
|Competenze<br>richieste|Primo soccorso|
|Mezzi e attrezzature<br>necessari|Motopompe|
|Numero volontari<br>richiesti|15|



- La modifica del Need va a buon fine. Il sistema salva tutte le modifiche effettuate sui campi del Need (aggiornando il nome a “Messa in 

- sicurezza argine Lamone” e lasciando invariata l’emergenza associata “Allagamento zona Sud”), aggiorna la copertura a 0/15 mantenendo lo stato “aperto”, rende visibili le informazioni aggiornate ai volontari e mostra un messaggio di conferma. 



<!-- Start of picture text -->
CM2, LN3, FN2, LI3, FI2,<br>LCAP2, LD3, VG3, QC2, VC2,<br>Nome  TC_GN3_24  Test Frame<br>QM2, VM2, QA2, FV2, VV4,<br>CF2, ERR2<br>Pre-condizione<br>Il Pubblico Amministratore è autenticato e si trova nel modulo<br>precompilato di modifica del Need attivo “Sgombero fango via<br>Ravegnana” associato all’emergenza “Allagamento zona Sud”, nello<br>stato “aperto” (con n = 10 volontari già assegnati su 15 richiesti, tutti i<br>campi precompilati validi e salvataggio senza errori tecnici).<br>Flusso degli eventi<br>1. Il Pubblico Amministratore modifica nel modulo precompilato il<br>seguente campo (lasciando invariati gli altri campi validi):<br>Input  Valore<br>Numero volontari  10<br>richiesti<br>2. Il Pubblico Amministratore clicca sul pulsante “Avanti”.<br>3. Il sistema verifica la validità dei dati e mostra il riepilogo delle<br>modifiche.<br>4. Il Pubblico Amministratore clicca sul pulsante “Conferma<br>modifiche”.<br>Oracolo<br>La modifica del Need va a buon fine. Il sistema salva le modifiche,<br>aggiorna la copertura a 10/10 impostando lo stato del Need da “aperto”<br>a “coperto”, lascia invariata l’emergenza associata, rende visibili le<br>informazioni aggiornate ai volontari e mostra un messaggio di<br>conferma.<br><!-- End of picture text -->

CM2, LN3, FN2, LI3, FI2, LCAP2, LD3, VG3, QC3, VC2, **Nome** TC_GN3_25 **Test Frame** QM3, VM2, QA2, FV2, VV5, CF2, ERR2 

#### **Pre-condizione** 

Il Pubblico Amministratore è autenticato e si trova nel modulo precompilato di modifica del Need attivo “Sgombero fango via Ravegnana” associato all’emergenza “Allagamento zona Sud” (con n = 10 volontari già assegnati su 10, stato “coperto”, tutti i campi precompilati validi e salvataggio senza errori tecnici). 

#### **Flusso degli eventi** 

1. Il Pubblico Amministratore modifica nel modulo precompilato i seguenti campi (lasciando invariati gli altri campi validi): 



<!-- Start of picture text -->
Input  Valore<br>Competenze  Primo soccorso, Lavoro di squadra<br>richieste<br>Mezzi e attrezzature  Sacchi di sabbia, Motopompe<br>necessari<br>Numero volontari  20<br>richiesti<br><!-- End of picture text -->

2. Il Pubblico Amministratore clicca sul pulsante “Avanti”. 

3. Il sistema verifica la validità dei dati e mostra il riepilogo delle modifiche. 

4. Il Pubblico Amministratore clicca sul pulsante “Conferma modifiche”. 

#### **Oracolo** 

La modifica del Need va a buon fine. Il sistema salva le modifiche (competenze “Primo soccorso” e “Lavoro di squadra”, mezzi “Sacchi di sabbia” e “Motopompe”, 20 volontari richiesti), aggiorna la copertura da 10/10 a 10/20 riportando il Need dallo stato “coperto” allo stato “aperto”, lascia invariata l’emergenza associata, rende visibili le informazioni aggiornate ai volontari e mostra un messaggio di conferma. 

### 1.2.4 - Chiusura Need 



<!-- Start of picture text -->
TC_GN4_1  QCO1<br>Nome  Test Frame<br>Pre-condizione<br>Il pubblico amministratore si trova nella lista dei need da lui pubblicati.<br>Flusso degli eventi<br>1. Il pubblico amministratore clicca sul pulsante “Chiudi Need”.<br>Oracolo<br>La chiusura non occorre e il Sistema segnala al Pubblico Amministratore<br>che non tutti i volontari assegnati hanno effettuato il check-out.<br><!-- End of picture text -->



<!-- Start of picture text -->
TC_GN4_2  QCO2<br>Nome  Test Frame<br>Pre-condizione<br>Il pubblico amministratore si trova nella lista dei need da lui pubblicati<br>Flusso degli eventi<br>1. Il pubblico amministratore clicca sul pulsante “Chiudi Need”.<br>Oracolo<br>   Il need viene chiuso con successo.<br><!-- End of picture text -->



<!-- Start of picture text -->
1.3 - Gestione Profili<br><!-- End of picture text -->



<!-- Start of picture text -->
1.3.1 Login Volontario<br><!-- End of picture text -->



<!-- Start of picture text -->
Nome TC_GPR_1  Test Frame FE1<br>Pre-condizione<br><!-- End of picture text -->

Il Volontario ha completato la registrazione alla piattaforma, non ha effettuato l'accesso e si trova nella sezione di autenticazione (Login). 



<!-- Start of picture text -->
Flusso degli eventi<br>1. Il Volontario inserisce nel modulo di login i seguenti input:<br>Input Valore<br>E-mail  mario.rossi@gmail<br>Password  Password123!<br>2. Il Volontario clicca sul pulsante "Accedi".<br>Oracolo<br>L'autenticazione non va a buon fine, essendo che l'indirizzo e-mail inserito non<br>rispetta il formato previsto. Il sistema evidenzia l'errore nel campo "E-mail" e<br>impedisce l'accesso.<br><!-- End of picture text -->

|**Nome**<br>TC_GPR_2<br>**Test Frame**<br>FE2, LE1|
|---|
|**Pre-condizione**|
|Il Volontario ha completato la registrazione alla piattaforma, non ha effettuato<br>l'accesso e si trova nella sezione di autenticazione (Login).|
|**Flusso degli eventi**|
|1. Il Volontario inserisce nel modulo di login i seguenti input:|
|**Input**<br>**Valore**|
|E-mail<br>a@b.c|
|Password<br>Password123!|
|2. Il Volontario clicca sul pulsante "Accedi".|



#### **Oracolo** 

L'autenticazione non va a buon fine, essendo che l'indirizzo e-mail inserito è troppo corto (inferiore a 6 caratteri). Il sistema segnala l'errore di lunghezza sul campo "Email" e impedisce l'accesso. 



<!-- Start of picture text -->
Nome TC_GPR_3  Test Frame FE2, LE2<br>Pre-condizione<br>Il Volontario ha completato la registrazione alla piattaforma, non ha effettuato<br>l'accesso e si trova nella sezione di autenticazione (Login).<br>2. Il Volontario clicca sul pulsante "Accedi".<br>Oracolo<br>L'autenticazione non va a buon fine, essendo che l'indirizzo e-mail inserito è troppo<br>lungo (superiore a 254 caratteri). Il sistema segnala l'errore di lunghezza sul campo<br>"E-mail" e impedisce l'accesso.<br><!-- End of picture text -->

|**Flusso degli eventi**|
|---|
|1. Il Volontario inserisce nel modulo di login i seguenti input:|
|**Input**<br>**Valore**|
|E-mail<br>mario.rossi.volontario.protezione.civile.c<br>ampania.emergenza.raduna.piattaform<br>a.nazionale.soccorso.volontariato.organ<br>izzazione.territoriale.italiana.comune.di.<br>salerno.servizio.emergenze.ambientali.<br>coordinamento.risorse.operative.italia.l<br>ungo255@raduna.it|
|Password<br>Password123!|



|**Nome**<br>TC_GPR_4<br>**Test Frame**<br>FE2, LE3, LP1|
|---|
|**Pre-condizione**|
|Il Volontario ha completato la registrazione alla piattaforma, non ha effettuato<br>l'accesso e si trova nella sezione di autenticazione (Login).<br>**Flusso degli eventi**|
|1. Il Volontario inserisce nel modulo di login i seguenti input:<br><br>|
|**Input**<br>**Valore**|
|E-mail<br>mario.rossi@gmail.com|
|Password<br>Pass12!|
|2. Il Volontario clicca sul pulsante "Accedi".|



|**Oracolo**|
|---|



L'autenticazione non va a buon fine, essendo che la password inserita è troppo corta (inferiore a 8 caratteri). Il sistema segnala l'errore di lunghezza sul campo "Password" e impedisce l'accesso. 

|**Nome**<br>TC_GPR_5<br>**Test Frame**|FE2, LE3, LP2|
|---|---|
|**Pre-condizione**||
|Il Volontario ha completato la registrazione alla piattaforma, non h<br>l'accesso e si trova nella sezione di autenticazione (Login).|a effettuato|



|**Flusso degli eventi**|
|---|
|1. Il Volontario inserisce nel modulo di login i seguenti input:|
|**Input**<br>**Valore**|
|E-mail<br>mario.rossi@gmail.com|
|Password<br>PasswordSicura123!PasswordSicura123!<br>PasswordSicura123!PasswordSicura123!|
|2. Il Volontario clicca sul pulsante "Accedi".|
|**Oracolo**|



L'autenticazione non va a buon fine, essendo che la password inserita è troppo lunga (superiore a 64 caratteri). Il sistema segnala l'errore di lunghezza sul campo "Password" e impedisce l'accesso. 



<!-- Start of picture text -->
Nome TC_GPR_6  Test Frame FE2, LE3, LP3, EE1<br>Pre-condizione<br>Il Volontario ha completato la registrazione alla piattaforma, non ha effettuato<br>l'accesso e si trova nella sezione di autenticazione (Login).<br>Oracolo<br><!-- End of picture text -->

|**Flusso degli eventi**|
|---|
|1. Il Volontario inserisce nel modulo di login i seguenti input:|
|**Input**<br>**Valore**|
|E-mail<br>utente.non.registrato@gmail.com|
|Password<br>Password123!|
|2. Il Volontario clicca sul pulsante "Accedi".|



L'autenticazione non va a buon fine, essendo che l'e-mail inserita non è associata ad alcun volontario registrato nel sistema. Il sistema mostra il messaggio generico "Credenziali errate" senza rivelare quale campo sia errato. 

|**Nome**<br>TC_GPR_7<br>**Test Frame**|FE2, LE3, LP3, EE2,<br>CP1|
|---|---|
|**Pre-condizione**||
|Il Volontario ha completato la registrazione alla piattaforma, non<br>l'accesso e si trova nella sezione di autenticazione (Login).<br>**Flusso degli eventi**|ha effettuato|
|1. Il Volontario inserisce nel modulo di login i seguenti input:<br><br>||
|**Input**<br>**Valore**||
|E-mail<br>mario.rossi@gmail.com||
|Password<br>PasswordSbagliata99!||
|2. Il Volontario clicca sul pulsante "Accedi".||



#### **Oracolo** 

L'autenticazione non va a buon fine, essendo che la password inserita non corrisponde all'e-mail del volontario registrato. Il sistema mostra il messaggio generico "Credenziali errate" senza rivelare quale campo sia errato. 



<!-- Start of picture text -->
FE2, LE3, LP3, EE2,<br>Nome TC_GPR_8  Test Frame<br>CP2<br>Pre-condizione<br>Il Volontario ha completato la registrazione alla piattaforma, non ha effettuato<br>l'accesso e si trova nella sezione di autenticazione (Login).<br>Oracolo<br>L'autenticazione procede e va a buon fine. Il sistema verifica positivamente le<br>credenziali, avvia la sessione autenticando il Volontario e lo reindirizza alla propria<br>area personale.<br><!-- End of picture text -->

|**Fluss**|**o degli eventi**|
|---|---|
|1. Il Volontario inserisce nel modulo di|login i seguenti input:|
|**Input**|**Valore**|
|E-mail|mario.rossi@gmail.com|
|Password|Password123!|
|2. Il Volontario clicca sul pulsante "Acc|edi".|



