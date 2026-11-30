-- Memorizzare in Utente.password esclusivamente hash, mai password in chiaro.
-- Aggiornare Need.numeroVolontariAssegnati insieme alle candidature nella stessa transazione.

-- Ricrea lo schema eliminando prima i dati e le tabelle esistenti.
DROP TABLE IF EXISTS avviso;
DROP TABLE IF EXISTS candidatura;
DROP TABLE IF EXISTS need_competenza_richiesta;
DROP TABLE IF EXISTS volontario_mezzo_posseduto;
DROP TABLE IF EXISTS volontario_competenza_posseduta;
DROP TABLE IF EXISTS need;
DROP TABLE IF EXISTS emergenza;
DROP TABLE IF EXISTS utente;
DROP TABLE IF EXISTS categoria;
DROP TABLE IF EXISTS ente_sottoscrittore;

CREATE TABLE ente_sottoscrittore (
    nome VARCHAR(45) NOT NULL,
    tipologia VARCHAR(45) NOT NULL,
    codiceLicenza VARCHAR(45) NOT NULL,
    PRIMARY KEY (nome)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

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
    nome VARCHAR(45) NOT NULL,
    areaGeografica LONGTEXT NOT NULL,
    dataInizio DATE NOT NULL,
    dataChiusura DATE NULL,
    stato VARCHAR(45) NOT NULL,
    nomeCategoria VARCHAR(45) NOT NULL,
    emailCreatore VARCHAR(45) NOT NULL,
    tipoCreatore VARCHAR(45) NOT NULL DEFAULT 'PUBBLICO_AMMINISTRATORE',
    PRIMARY KEY (nome),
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

CREATE TABLE need (
    nome VARCHAR(45) NOT NULL,
    descrizione LONGTEXT NOT NULL,
    indirizzoIntervento VARCHAR(45) NOT NULL,
    posizioneGeografica LONGTEXT NOT NULL,
    mezziRichiesti VARCHAR(45) NULL,
    gravita VARCHAR(45) NOT NULL,
    numeroVolontariRichiesti INT UNSIGNED NOT NULL,
    numeroVolontariAssegnati INT UNSIGNED NOT NULL DEFAULT 0,
    stato VARCHAR(45) NOT NULL,
    nomeEmergenza VARCHAR(45) NOT NULL,
    PRIMARY KEY (nome),
    CONSTRAINT fk_need_emergenza
        FOREIGN KEY (nomeEmergenza) REFERENCES emergenza (nome)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE candidatura (
    idCandidatura INT UNSIGNED NOT NULL AUTO_INCREMENT,
    stato VARCHAR(45) NOT NULL,
    dataOraCheckIn DATETIME NULL,
    dataOraCheckOut DATETIME NULL,
    puntiOttenuti INT UNSIGNED NOT NULL DEFAULT 0,
    emailVolontario VARCHAR(45) NOT NULL,
    tipoVolontario VARCHAR(45) NOT NULL DEFAULT 'VOLONTARIO',
    nomeNeed VARCHAR(45) NOT NULL,
    PRIMARY KEY (idCandidatura),
    KEY idx_candidatura_volontario (emailVolontario, tipoVolontario),
    KEY idx_candidatura_need (nomeNeed),
    CONSTRAINT chk_candidatura_tipo_volontario
        CHECK (tipoVolontario = 'VOLONTARIO'),
    CONSTRAINT fk_candidatura_volontario
        FOREIGN KEY (emailVolontario, tipoVolontario)
        REFERENCES utente (email, tipoUtente)
        ON UPDATE RESTRICT
        ON DELETE RESTRICT,
    CONSTRAINT fk_candidatura_need
        FOREIGN KEY (nomeNeed) REFERENCES need (nome)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE avviso (
    titolo VARCHAR(45) NOT NULL,
    testo LONGTEXT NOT NULL,
    dataPubblicazione DATETIME NOT NULL,
    nomeEmergenza VARCHAR(45) NOT NULL,
    emailCreatore VARCHAR(45) NOT NULL,
    tipoCreatore VARCHAR(45) NOT NULL DEFAULT 'PUBBLICO_AMMINISTRATORE',
    PRIMARY KEY (titolo),
    KEY idx_avviso_creatore (emailCreatore, tipoCreatore),
    CONSTRAINT chk_avviso_tipo_creatore
        CHECK (tipoCreatore = 'PUBBLICO_AMMINISTRATORE'),
    CONSTRAINT fk_avviso_emergenza
        FOREIGN KEY (nomeEmergenza) REFERENCES emergenza (nome)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,
    CONSTRAINT fk_avviso_creatore
        FOREIGN KEY (emailCreatore, tipoCreatore)
        REFERENCES utente (email, tipoUtente)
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
    nomeNeed VARCHAR(45) NOT NULL,
    competenza VARCHAR(30) NOT NULL,
    PRIMARY KEY (nomeNeed, competenza),
    CONSTRAINT fk_competenza_need
        FOREIGN KEY (nomeNeed) REFERENCES need (nome)
        ON UPDATE CASCADE
        ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;