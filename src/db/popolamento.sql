-- Dati di prova per lo sviluppo locale: non contiene dati personali reali.
-- Eseguire una sola volta, dopo database.sql, zona_cap.sql e seed.sql.
-- Tutti gli utenti hanno password: Password123!

SET NAMES utf8mb4;

START TRANSACTION;

-- Enti dedicati agli amministratori di prova (quelli di seed.sql restano liberi
-- per provare la registrazione di un pubblico amministratore).
INSERT INTO ente_sottoscrittore (nome, tipologia, codiceLicenza) VALUES
    ('Comune di Prova Salerno', 'Comune', 'LICENZA-TEST-001'),
    ('Comune di Prova Napoli', 'Comune', 'LICENZA-TEST-002');

    SET @pwd = '$2a$10$k7zg4q9VNtENHwLxceTk6uwTmXj/fC7YpBHVWnsR3nu2YFEkbVgNO';

-- Pubblici amministratori
INSERT INTO utente (email, nome, cognome, password, tipoUtente, nomeEnteSottoscrittore) VALUES
    ('admin.salerno@raduna.test', 'Anna', 'Esempio', @pwd,
        'PUBBLICO_AMMINISTRATORE', 'Comune di Prova Salerno'),
    ('admin.napoli@raduna.test', 'Marco', 'Esempio', @pwd,
        'PUBBLICO_AMMINISTRATORE', 'Comune di Prova Napoli');

-- Volontari
INSERT INTO utente (email, nome, cognome, password, tipoUtente,
    contattoEmergenza, recapitoTelefonico, raggioDisponibilita,
    posizioneRiferimento, disponibilitaSolleciti, visibilitaScoreboard) VALUES
    ('luca.prova@raduna.test', 'Luca', 'Prova', @pwd, 'VOLONTARIO',
        '000 0000001', '000 1000001', 20, 'Via Roma 1, 84084 Fisciano', TRUE, TRUE),
    ('sara.prova@raduna.test', 'Sara', 'Collaudo', @pwd, 'VOLONTARIO',
        '000 0000002', '000 1000002', 30, 'Via Mazzini 12, 84121 Salerno', TRUE, TRUE),
    ('paolo.prova@raduna.test', 'Paolo', 'Fittizio', @pwd, 'VOLONTARIO',
        '000 0000003', '000 1000003', 50, 'Via Toledo 100, 80121 Napoli', FALSE, TRUE),
    ('giulia.prova@raduna.test', 'Giulia', 'Modello', @pwd, 'VOLONTARIO',
        '000 0000004', '000 1000004', 15, 'Via Dante 5, 83100 Avellino', TRUE, TRUE),
    ('davide.prova@raduna.test', 'Davide', 'Campione', @pwd, 'VOLONTARIO',
        '000 0000005', '000 1000005', 100, 'Via Cavour 8, 00184 Roma', FALSE, FALSE),
    ('elena.prova@raduna.test', 'Elena', 'Simulata', @pwd, 'VOLONTARIO',
        '000 0000006', '000 1000006', 25, 'Via Napoli 33, 84121 Salerno', TRUE, TRUE);

INSERT INTO volontario_competenza_posseduta (emailVolontario, competenza) VALUES
    ('luca.prova@raduna.test', 'Primo soccorso'),
    ('luca.prova@raduna.test', 'Lavoro di squadra'),
    ('sara.prova@raduna.test', 'Primo soccorso'),
    ('paolo.prova@raduna.test', 'Lavoro di squadra'),
    ('giulia.prova@raduna.test', 'Primo soccorso'),
    ('davide.prova@raduna.test', 'Lavoro di squadra'),
    ('elena.prova@raduna.test', 'Primo soccorso');

INSERT INTO volontario_mezzo_posseduto (emailVolontario, mezzo) VALUES
    ('luca.prova@raduna.test', 'Automobili'),
    ('paolo.prova@raduna.test', 'Camion'),
    ('giulia.prova@raduna.test', 'Motopompe'),
    ('davide.prova@raduna.test', 'Automobili'),
    ('elena.prova@raduna.test', 'Sacchi di sabbia');

-- Emergenze
INSERT INTO emergenza (nome, areaGeografica, dataInizio, dataChiusura, stato,
    nomeCategoria, emailCreatore)
VALUES ('Alluvione Valle del Sarno', 'Provincia di Salerno', '2026-11-20', NULL,
    'attiva', 'Alluvione', 'admin.salerno@raduna.test');
SET @alluvione = LAST_INSERT_ID();

INSERT INTO emergenza (nome, areaGeografica, dataInizio, dataChiusura, stato,
    nomeCategoria, emailCreatore)
VALUES ('Incendio del Vesuvio', 'Area vesuviana', '2026-11-28', NULL,
    'attiva', 'Incendio boschivo', 'admin.napoli@raduna.test');
SET @incendio = LAST_INSERT_ID();

INSERT INTO emergenza (nome, areaGeografica, dataInizio, dataChiusura, stato,
    nomeCategoria, emailCreatore)
VALUES ('Terremoto in Irpinia', 'Provincia di Avellino', '2026-10-05', '2026-10-30',
    'chiusa', 'Terremoto', 'admin.salerno@raduna.test');
SET @terremoto = LAST_INSERT_ID();

-- Need: numeroVolontariAssegnati coincide con le candidature accettate.
INSERT INTO need (nome, descrizione, indirizzoIntervento, cap, gravita,
    numeroVolontariRichiesti, numeroVolontariAssegnati, stato, idEmergenza)
VALUES ('Svuotamento cantine', 'Rimozione di acqua e fango dagli scantinati',
    'Via Roma 25, 84084 Fisciano', '84084', 'alta', 5, 2, 'aperto', @alluvione);
SET @cantine = LAST_INSERT_ID();

INSERT INTO need (nome, descrizione, indirizzoIntervento, cap, gravita,
    numeroVolontariRichiesti, numeroVolontariAssegnati, stato, idEmergenza)
VALUES ('Distribuzione sacchi', 'Posa di sacchi di sabbia lungo gli argini',
    'Via Mazzini 40, 84121 Salerno', '84121', 'media', 2, 2, 'coperto', @alluvione);
SET @sacchi = LAST_INSERT_ID();

INSERT INTO need (nome, descrizione, indirizzoIntervento, cap, gravita,
    numeroVolontariRichiesti, numeroVolontariAssegnati, stato, idEmergenza)
VALUES ('Assistenza sfollati', 'Accoglienza e supporto alle famiglie evacuate',
    'Via Toledo 200, 80121 Napoli', '80121', 'alta', 8, 0, 'aperto', @incendio);
SET @sfollati = LAST_INSERT_ID();

INSERT INTO need (nome, descrizione, indirizzoIntervento, cap, gravita,
    numeroVolontariRichiesti, numeroVolontariAssegnati, stato, idEmergenza)
VALUES ('Rimozione macerie', 'Sgombero delle macerie dalle strade',
    'Via Dante 18, 83100 Avellino', '83100', 'bassa', 3, 2, 'chiuso', @terremoto);
SET @macerie = LAST_INSERT_ID();

INSERT INTO need_competenza_richiesta (idNeed, competenza) VALUES
    (@cantine, 'Lavoro di squadra'),
    (@sacchi, 'Lavoro di squadra'),
    (@sfollati, 'Primo soccorso'),
    (@sfollati, 'Mantenimento calma sotto stress'),
    (@macerie, 'Lavoro di squadra');

INSERT INTO need_mezzo_richiesto (idNeed, mezzo) VALUES
    (@cantine, 'Motopompe'),
    (@sacchi, 'Sacchi di sabbia'),
    (@sacchi, 'Camion'),
    (@sfollati, 'Automobili'),
    (@macerie, 'Camion');

-- Candidature
INSERT INTO candidatura (stato, dataOraCheckIn, dataOraCheckOut, puntiOttenuti,
    emailVolontario, idNeed) VALUES
    -- Need aperto: un volontario in servizio (senza check-out) e uno non ancora arrivato
    ('Accettata', '2026-12-01 09:00:00', NULL, 0, 'luca.prova@raduna.test', @cantine),
    ('Accettata', NULL, NULL, 0, 'giulia.prova@raduna.test', @cantine),
    ('In attesa di valutazione', NULL, NULL, 0, 'sara.prova@raduna.test', @cantine),
    -- Need coperto
    ('Accettata', '2026-11-22 08:30:00', '2026-11-22 14:00:00', 0,
        'elena.prova@raduna.test', @sacchi),
    ('Accettata', '2026-11-22 08:45:00', NULL, 0, 'paolo.prova@raduna.test', @sacchi),
    ('Rifiutata', NULL, NULL, 0, 'davide.prova@raduna.test', @sacchi),
    -- Need aperto con sole richieste da valutare
    ('In attesa di valutazione', NULL, NULL, 0, 'paolo.prova@raduna.test', @sfollati),
    ('Annullata', NULL, NULL, 0, 'luca.prova@raduna.test', @sfollati),
    -- Need chiuso: punti assegnati (bassa = 10) per popolare la scoreboard
    ('Accettata', '2026-10-10 09:00:00', '2026-10-10 17:00:00', 10,
        'sara.prova@raduna.test', @macerie),
    ('Accettata', '2026-10-10 09:15:00', '2026-10-10 16:30:00', 10,
        'luca.prova@raduna.test', @macerie);

-- Avvisi
INSERT INTO avviso (titolo, testo, dataPubblicazione, idEmergenza) VALUES
    ('Punto di raccolta', 'I volontari si ritrovano in piazza alle 8:00.',
        '2026-11-21 18:00:00', @alluvione),
    ('Equipaggiamento', 'Portare stivali, guanti e mascherina.',
        '2026-11-29 10:00:00', @incendio);

COMMIT;
