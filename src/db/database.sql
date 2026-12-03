-- Memorizzare in password esclusivamente hash, mai password in chiaro.
-- Aggiornare need.numeroVolontariAssegnati insieme alle candidature nella stessa transazione.
-- Cancellazione account:
--   - pubblico amministratore: prima di cancellarlo, impostare a NULL il creatore delle emergenze;
--     l'autore degli avvisi si ricava dall'emergenza associata;
--   - volontario: il servizio annulla prima le candidature in attesa e in corso aggiornando
--     la copertura dei Need, poi imposta a NULL emailVolontario nelle candidature storiche
--     prima di cancellare l'account. Competenze e mezzi vengono eliminati.

-- Ricrea lo schema eliminando prima i dati e le tabelle esistenti.
DROP TABLE IF EXISTS avviso;
DROP TABLE IF EXISTS candidatura;
DROP TABLE IF EXISTS need_mezzo_richiesto;
DROP TABLE IF EXISTS need_competenza_richiesta;
DROP TABLE IF EXISTS volontario_mezzo_posseduto;
DROP TABLE IF EXISTS volontario_competenza_posseduta;
DROP TABLE IF EXISTS need;
DROP TABLE IF EXISTS zona_cap;
DROP TABLE IF EXISTS emergenza;
DROP TABLE IF EXISTS volontario;
DROP TABLE IF EXISTS pubblico_amministratore;
DROP TABLE IF EXISTS utente;
DROP TABLE IF EXISTS categoria;
DROP TABLE IF EXISTS ente_sottoscrittore;

CREATE TABLE ente_sottoscrittore (
    nome VARCHAR(45) NOT NULL,
    tipologia VARCHAR(45) NOT NULL,
    codiceLicenza VARCHAR(45) NOT NULL,
    PRIMARY KEY (nome),
    UNIQUE KEY uq_ente_codice_licenza (codiceLicenza)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Utente modella la superclasse; il CHECK impone una specializzazione obbligatoria ed esclusiva.
CREATE TABLE utente (
    email VARCHAR(45) NOT NULL,
    nome VARCHAR(45) NOT NULL,
    cognome VARCHAR(45) NOT NULL,
    password LONGTEXT NOT NULL,
    tipoUtente VARCHAR(45) NOT NULL,
    contattoEmergenza VARCHAR(45) NULL,
    recapitoTelefonico VARCHAR(45) NULL,
    raggioDisponibilita INT UNSIGNED NULL,
    posizioneRiferimento LONGTEXT NULL,
    disponibilitaSolleciti BOOLEAN NULL,
    visibilitaScoreboard BOOLEAN NULL,
    nomeEnteSottoscrittore VARCHAR(45) NULL,
    PRIMARY KEY (email),
    UNIQUE KEY uq_utente_email_tipo (email, tipoUtente),
    UNIQUE KEY uq_utente_ente (nomeEnteSottoscrittore),
    CONSTRAINT chk_utente_ruolo CHECK (
        (tipoUtente = 'VOLONTARIO'
            AND contattoEmergenza IS NOT NULL
            AND recapitoTelefonico IS NOT NULL
            AND raggioDisponibilita IS NOT NULL
            AND posizioneRiferimento IS NOT NULL
            AND disponibilitaSolleciti IS NOT NULL
            AND visibilitaScoreboard IS NOT NULL
            AND nomeEnteSottoscrittore IS NULL)
        OR
        (tipoUtente = 'PUBBLICO_AMMINISTRATORE'
            AND contattoEmergenza IS NULL
            AND recapitoTelefonico IS NULL
            AND raggioDisponibilita IS NULL
            AND posizioneRiferimento IS NULL
            AND disponibilitaSolleciti IS NULL
            AND visibilitaScoreboard IS NULL
            AND nomeEnteSottoscrittore IS NOT NULL)
    ),
    CONSTRAINT fk_utente_ente
        FOREIGN KEY (nomeEnteSottoscrittore) REFERENCES ente_sottoscrittore (nome)
        ON UPDATE RESTRICT
        ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE categoria (
    nome VARCHAR(45) NOT NULL,
    PRIMARY KEY (nome)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE emergenza (
    idEmergenza INT UNSIGNED NOT NULL AUTO_INCREMENT,
    nome VARCHAR(45) NOT NULL,
    areaGeografica LONGTEXT NOT NULL,
    dataInizio DATE NOT NULL,
    dataChiusura DATE NULL,
    stato VARCHAR(45) NOT NULL,
    nomeCategoria VARCHAR(45) NOT NULL,
    emailCreatore VARCHAR(45) NULL,
    tipoCreatore VARCHAR(45) NOT NULL DEFAULT 'PUBBLICO_AMMINISTRATORE',
    PRIMARY KEY (idEmergenza),
    KEY idx_emergenza_creatore (emailCreatore, tipoCreatore),
    CONSTRAINT chk_emergenza_tipo_creatore
        CHECK (tipoCreatore = 'PUBBLICO_AMMINISTRATORE'),
    CONSTRAINT fk_emergenza_categoria
        FOREIGN KEY (nomeCategoria) REFERENCES categoria (nome)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,
    CONSTRAINT fk_emergenza_creatore
        FOREIGN KEY (emailCreatore, tipoCreatore)
        REFERENCES utente (email, tipoUtente)
        ON UPDATE RESTRICT
        ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE zona_cap (
    cap CHAR(5) NOT NULL,
    localita VARCHAR(100) NOT NULL,
    latitudine DECIMAL(9, 6) NOT NULL,
    longitudine DECIMAL(9, 6) NOT NULL,
    PRIMARY KEY (cap),
    CONSTRAINT chk_zona_cap_formato
        CHECK (cap REGEXP '^[0-9]{5}$'),
    CONSTRAINT chk_zona_cap_latitudine
        CHECK (latitudine BETWEEN -90 AND 90),
    CONSTRAINT chk_zona_cap_longitudine
        CHECK (longitudine BETWEEN -180 AND 180)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE need (
    idNeed INT UNSIGNED NOT NULL AUTO_INCREMENT,
    nome VARCHAR(40) NOT NULL,
    descrizione VARCHAR(256) NOT NULL,
    indirizzoIntervento VARCHAR(255) NOT NULL,
    cap CHAR(5) NOT NULL,
    gravita VARCHAR(45) NOT NULL,
    numeroVolontariRichiesti INT UNSIGNED NOT NULL,
    numeroVolontariAssegnati INT UNSIGNED NOT NULL DEFAULT 0,
    stato VARCHAR(45) NOT NULL,
    idEmergenza INT UNSIGNED NOT NULL,
    PRIMARY KEY (idNeed),
    KEY idx_need_emergenza (idEmergenza),
    KEY idx_need_cap (cap),
    CONSTRAINT chk_need_nome_lunghezza
        CHECK (CHAR_LENGTH(nome) BETWEEN 2 AND 40),
    CONSTRAINT chk_need_descrizione_lunghezza
        CHECK (CHAR_LENGTH(descrizione) BETWEEN 1 AND 256),
    CONSTRAINT chk_need_indirizzo_lunghezza
        CHECK (CHAR_LENGTH(indirizzoIntervento) BETWEEN 15 AND 255),
    CONSTRAINT chk_need_volontari_richiesti
        CHECK (numeroVolontariRichiesti BETWEEN 1 AND 100),
    CONSTRAINT chk_need_volontari_assegnati
        CHECK (numeroVolontariAssegnati <= numeroVolontariRichiesti),
    CONSTRAINT fk_need_zona_cap
        FOREIGN KEY (cap) REFERENCES zona_cap (cap)
        ON UPDATE RESTRICT
        ON DELETE RESTRICT,
    CONSTRAINT fk_need_emergenza
        FOREIGN KEY (idEmergenza) REFERENCES emergenza (idEmergenza)
        ON UPDATE RESTRICT
        ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE candidatura (
    idCandidatura INT UNSIGNED NOT NULL AUTO_INCREMENT,
    stato VARCHAR(45) NOT NULL,
    dataOraCheckIn DATETIME NULL,
    dataOraCheckOut DATETIME NULL,
    puntiOttenuti INT UNSIGNED NOT NULL DEFAULT 0,
    emailVolontario VARCHAR(45) NULL,
    tipoVolontario VARCHAR(45) NOT NULL DEFAULT 'VOLONTARIO',
    idNeed INT UNSIGNED NOT NULL,
    PRIMARY KEY (idCandidatura),
    UNIQUE KEY uq_candidatura_volontario_need (emailVolontario, idNeed),
    KEY idx_candidatura_volontario (emailVolontario, tipoVolontario),
    KEY idx_candidatura_need (idNeed),
    CONSTRAINT chk_candidatura_tipo_volontario
        CHECK (tipoVolontario = 'VOLONTARIO'),
    CONSTRAINT fk_candidatura_volontario
        FOREIGN KEY (emailVolontario, tipoVolontario)
        REFERENCES utente (email, tipoUtente)
        ON UPDATE RESTRICT
        ON DELETE RESTRICT,
    CONSTRAINT fk_candidatura_need
        FOREIGN KEY (idNeed) REFERENCES need (idNeed)
        ON UPDATE RESTRICT
        ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- L'autore dell'avviso si ricava dal pubblico amministratore che ha creato l'emergenza associata.
CREATE TABLE avviso (
    idAvviso INT UNSIGNED NOT NULL AUTO_INCREMENT,
    titolo VARCHAR(45) NOT NULL,
    testo LONGTEXT NOT NULL,
    dataPubblicazione DATETIME NOT NULL,
    idEmergenza INT UNSIGNED NOT NULL,
    PRIMARY KEY (idAvviso),
    KEY idx_avviso_emergenza (idEmergenza),
    CONSTRAINT fk_avviso_emergenza
        FOREIGN KEY (idEmergenza) REFERENCES emergenza (idEmergenza)
        ON UPDATE RESTRICT
        ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE volontario_competenza_posseduta (
    emailVolontario VARCHAR(45) NOT NULL,
    tipoVolontario VARCHAR(45) NOT NULL DEFAULT 'VOLONTARIO',
    competenza VARCHAR(30) NOT NULL,
    PRIMARY KEY (emailVolontario, competenza),
    KEY idx_competenza_volontario (emailVolontario, tipoVolontario),
    CONSTRAINT chk_competenza_tipo_volontario
        CHECK (tipoVolontario = 'VOLONTARIO'),
    CONSTRAINT fk_competenza_volontario
        FOREIGN KEY (emailVolontario, tipoVolontario)
        REFERENCES utente (email, tipoUtente)
        ON UPDATE RESTRICT
        ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE volontario_mezzo_posseduto (
    emailVolontario VARCHAR(45) NOT NULL,
    tipoVolontario VARCHAR(45) NOT NULL DEFAULT 'VOLONTARIO',
    mezzo VARCHAR(30) NOT NULL,
    PRIMARY KEY (emailVolontario, mezzo),
    KEY idx_mezzo_volontario (emailVolontario, tipoVolontario),
    CONSTRAINT chk_mezzo_tipo_volontario
        CHECK (tipoVolontario = 'VOLONTARIO'),
    CONSTRAINT fk_mezzo_volontario
        FOREIGN KEY (emailVolontario, tipoVolontario)
        REFERENCES utente (email, tipoUtente)
        ON UPDATE RESTRICT
        ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE need_competenza_richiesta (
    idNeed INT UNSIGNED NOT NULL,
    competenza VARCHAR(45) NOT NULL,
    PRIMARY KEY (idNeed, competenza),
    CONSTRAINT fk_competenza_need
        FOREIGN KEY (idNeed) REFERENCES need (idNeed)
        ON UPDATE RESTRICT
        ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE need_mezzo_richiesto (
    idNeed INT UNSIGNED NOT NULL,
    mezzo VARCHAR(45) NOT NULL,
    PRIMARY KEY (idNeed, mezzo),
    CONSTRAINT fk_mezzo_need
        FOREIGN KEY (idNeed) REFERENCES need (idNeed)
        ON UPDATE RESTRICT
        ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
