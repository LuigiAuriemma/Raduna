package it.unisa.c16.raduna.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import it.unisa.c16.raduna.domain.EnteRegistrabile;
import it.unisa.c16.raduna.storage.EnteSottoscrittoreDao;
import it.unisa.c16.raduna.storage.UtenteDao;
import java.nio.charset.StandardCharsets;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@ExtendWith(MockitoExtension.class)
class RegistrazionePubblicoAmministratoreServiceTest {

    private static final String VALID_EMAIL = "mario.rossi@example.com";
    private static final String VALID_NAME = "Mario";
    private static final String VALID_SURNAME = "Rossi";
    private static final String VALID_PASSWORD = "Password123!";
    private static final String VALID_LICENSE = "LICENZA-DEMO-001";
    private static final EnteRegistrabile AVAILABLE_ENTITY =
            new EnteRegistrabile("Ente Demo", false);

    @Mock
    private EnteSottoscrittoreDao enteDao;

    @Mock
    private UtenteDao utenteDao;

    @Mock
    private PasswordEncoder passwordEncoder;

    private RegistrazionePubblicoAmministratoreService service;

    @BeforeEach
    void setUp() {
        service = new RegistrazionePubblicoAmministratoreService(
                enteDao, utenteDao, passwordEncoder);
    }

    @Test
    @DisplayName("TC_GPR7_01 email vuota")
    void tcGpr7n01EmailVuota() {
        assertRejected("", VALID_NAME, VALID_SURNAME, VALID_PASSWORD, VALID_LICENSE, "email");
    }

    @Test
    @DisplayName("TC_GPR7_02 formato email errato")
    void tcGpr7n02FormatoEmailErrato() {
        assertRejected(
                "mario.rossi@gmail", VALID_NAME, VALID_SURNAME, VALID_PASSWORD,
                VALID_LICENSE, "email");
    }

    @Test
    @DisplayName("TC_GPR7_03 email di cinque caratteri")
    void tcGpr7n03EmailTroppoCorta() {
        assertRejected(
                "a@b.c", VALID_NAME, VALID_SURNAME, VALID_PASSWORD,
                VALID_LICENSE, "email");
    }

    @Test
    @DisplayName("TC_GPR7_04 email di 46 caratteri")
    void tcGpr7n04EmailTroppoLunga() {
        assertRejected(
                "a".repeat(40) + "@b.com", VALID_NAME, VALID_SURNAME, VALID_PASSWORD,
                VALID_LICENSE, "email");
    }

    @Test
    @DisplayName("TC_GPR7_05 email valida di sei caratteri")
    void tcGpr7n05EmailMinimaValida() {
        assertValidRegistration("a@b.co", VALID_NAME, VALID_SURNAME, VALID_PASSWORD, VALID_LICENSE);
    }

    @Test
    @DisplayName("TC_GPR7_06 email valida di 45 caratteri")
    void tcGpr7n06EmailMassimaValida() {
        String email = "a".repeat(39) + "@b.com";
        assertEquals(45, email.length());
        assertValidRegistration(email, VALID_NAME, VALID_SURNAME, VALID_PASSWORD, VALID_LICENSE);
    }

    @Test
    @DisplayName("TC_GPR7_07 nome vuoto")
    void tcGpr7n07NomeVuoto() {
        assertRejected(VALID_EMAIL, "", VALID_SURNAME, VALID_PASSWORD, VALID_LICENSE, "nome");
    }

    @Test
    @DisplayName("TC_GPR7_08 nome di soli spazi")
    void tcGpr7n08NomeDiSoliSpazi() {
        assertRejected(VALID_EMAIL, "   ", VALID_SURNAME, VALID_PASSWORD, VALID_LICENSE, "nome");
    }

    @Test
    @DisplayName("TC_GPR7_09 nome di 46 caratteri")
    void tcGpr7n09NomeTroppoLungo() {
        assertRejected(
                VALID_EMAIL, "N".repeat(46), VALID_SURNAME, VALID_PASSWORD,
                VALID_LICENSE, "nome");
    }

    @Test
    @DisplayName("TC_GPR7_10 nome valido di 45 caratteri")
    void tcGpr7n10NomeMassimoValido() {
        assertValidRegistration(
                VALID_EMAIL, "N".repeat(45), VALID_SURNAME, VALID_PASSWORD, VALID_LICENSE);
    }

    @Test
    @DisplayName("TC_GPR7_11 cognome vuoto")
    void tcGpr7n11CognomeVuoto() {
        assertRejected(VALID_EMAIL, VALID_NAME, "", VALID_PASSWORD, VALID_LICENSE, "cognome");
    }

    @Test
    @DisplayName("TC_GPR7_12 cognome di soli spazi")
    void tcGpr7n12CognomeDiSoliSpazi() {
        assertRejected(
                VALID_EMAIL, VALID_NAME, "   ", VALID_PASSWORD, VALID_LICENSE, "cognome");
    }

    @Test
    @DisplayName("TC_GPR7_13 cognome di 46 caratteri")
    void tcGpr7n13CognomeTroppoLungo() {
        assertRejected(
                VALID_EMAIL, VALID_NAME, "C".repeat(46), VALID_PASSWORD,
                VALID_LICENSE, "cognome");
    }

    @Test
    @DisplayName("TC_GPR7_14 cognome valido di 45 caratteri")
    void tcGpr7n14CognomeMassimoValido() {
        assertValidRegistration(
                VALID_EMAIL, VALID_NAME, "C".repeat(45), VALID_PASSWORD, VALID_LICENSE);
    }

    @Test
    @DisplayName("TC_GPR7_15 codice licenza vuoto")
    void tcGpr7n15CodiceLicenzaVuoto() {
        assertRejected(VALID_EMAIL, VALID_NAME, VALID_SURNAME, VALID_PASSWORD, "", "codiceLicenza");
    }

    @Test
    @DisplayName("TC_GPR7_16 codice licenza di 46 caratteri")
    void tcGpr7n16CodiceLicenzaTroppoLungo() {
        assertRejected(
                VALID_EMAIL, VALID_NAME, VALID_SURNAME, VALID_PASSWORD,
                "L".repeat(46), "codiceLicenza");
    }

    @Test
    @DisplayName("TC_GPR7_17 campi testuali normalizzati prima dell'inserimento")
    void tcGpr7n17CampiNormalizzati() {
        prepareAvailableEntity();
        when(passwordEncoder.encode(VALID_PASSWORD)).thenReturn("hash-segreto");

        service.registra(
                " " + VALID_EMAIL + " ",
                " Mario ",
                " Rossi ",
                VALID_PASSWORD,
                " " + VALID_LICENSE + " ");

        verify(enteDao).findByCodiceLicenza(VALID_LICENSE);
        verify(utenteDao).insertPublicAdministrator(
                VALID_EMAIL, "Mario", "Rossi", "hash-segreto", AVAILABLE_ENTITY.nome());
    }

    @Test
    @DisplayName("TC_GPR7_18 password di sette caratteri")
    void tcGpr7n18PasswordTroppoCorta() {
        assertRejected(VALID_EMAIL, VALID_NAME, VALID_SURNAME, "Pass12!", VALID_LICENSE, "password");
    }

    @Test
    @DisplayName("TC_GPR7_19 password di 65 caratteri")
    void tcGpr7n19PasswordTroppoLunga() {
        assertRejected(
                VALID_EMAIL, VALID_NAME, VALID_SURNAME, "P".repeat(65),
                VALID_LICENSE, "password");
    }

    @Test
    @DisplayName("TC_GPR7_20 password contenente uno spazio")
    void tcGpr7n20PasswordConSpazio() {
        assertRejected(
                VALID_EMAIL, VALID_NAME, VALID_SURNAME, "Pass word123",
                VALID_LICENSE, "password");
    }

    @Test
    @DisplayName("TC_GPR7_21 password valida di otto caratteri")
    void tcGpr7n21PasswordMinimaValida() {
        assertValidRegistration(VALID_EMAIL, VALID_NAME, VALID_SURNAME, "Pass123!", VALID_LICENSE);
    }

    @Test
    @DisplayName("TC_GPR7_22 password valida di 64 caratteri")
    void tcGpr7n22PasswordMassimaValida() {
        assertValidRegistration(
                VALID_EMAIL, VALID_NAME, VALID_SURNAME, "P".repeat(64), VALID_LICENSE);
    }

    @Test
    @DisplayName("TC_GPR7_23 password oltre 72 byte UTF-8")
    void tcGpr7n23PasswordOltreLimiteUtf8() {
        assertRejected(
                VALID_EMAIL, VALID_NAME, VALID_SURNAME, "é".repeat(37),
                VALID_LICENSE, "password");
    }

    @Test
    @DisplayName("TC_GPR7_24 codice licenza inesistente")
    void tcGpr7n24CodiceLicenzaInesistente() {
        when(enteDao.findByCodiceLicenza(VALID_LICENSE)).thenReturn(Optional.empty());

        RegistrazioneException exception = assertThrows(
                RegistrazioneException.class,
                () -> service.registra(
                        VALID_EMAIL, VALID_NAME, VALID_SURNAME, VALID_PASSWORD, VALID_LICENSE));

        assertEquals("codiceLicenza", exception.getCampo());
        verify(utenteDao, never()).insertPublicAdministrator(
                anyString(), anyString(), anyString(), anyString(), anyString());
    }

    @Test
    @DisplayName("TC_GPR7_25 codice licenza già associato")
    void tcGpr7n25CodiceLicenzaGiaAssociato() {
        when(enteDao.findByCodiceLicenza(VALID_LICENSE))
                .thenReturn(Optional.of(new EnteRegistrabile("Ente Demo", true)));

        RegistrazioneException exception = assertThrows(
                RegistrazioneException.class,
                () -> service.registra(
                        VALID_EMAIL, VALID_NAME, VALID_SURNAME, VALID_PASSWORD, VALID_LICENSE));

        assertEquals("codiceLicenza", exception.getCampo());
        verify(utenteDao, never()).insertPublicAdministrator(
                anyString(), anyString(), anyString(), anyString(), anyString());
    }

    @Test
    @DisplayName("TC_GPR7_26 email già registrata")
    void tcGpr7n26EmailGiaRegistrata() {
        prepareAvailableEntity();
        when(utenteDao.existsByEmail(VALID_EMAIL)).thenReturn(true);

        RegistrazioneException exception = assertThrows(
                RegistrazioneException.class,
                () -> service.registra(
                        VALID_EMAIL, VALID_NAME, VALID_SURNAME, VALID_PASSWORD, VALID_LICENSE));

        assertEquals("email", exception.getCampo());
        verify(utenteDao, never()).insertPublicAdministrator(
                anyString(), anyString(), anyString(), anyString(), anyString());
    }

    @Test
    @DisplayName("TC_GPR7_27 registrazione valida salva hash e associa l'ente")
    void tcGpr7n27RegistrazioneValidaSalvaHash() {
        prepareAvailableEntity();
        when(passwordEncoder.encode(VALID_PASSWORD)).thenReturn("hash-segreto");

        service.registra(
                VALID_EMAIL, VALID_NAME, VALID_SURNAME, VALID_PASSWORD, VALID_LICENSE);

        verify(utenteDao).insertPublicAdministrator(
                eq(VALID_EMAIL),
                eq(VALID_NAME),
                eq(VALID_SURNAME),
                eq("hash-segreto"),
                eq(AVAILABLE_ENTITY.nome()));
        verify(utenteDao, never()).insertPublicAdministrator(
                eq(VALID_EMAIL),
                eq(VALID_NAME),
                eq(VALID_SURNAME),
                eq(VALID_PASSWORD),
                eq(AVAILABLE_ENTITY.nome()));
    }

    @Test
    @DisplayName("TC_GPR7_28 conflitto concorrente email")
    void tcGpr7n28ConflittoEmail() {
        prepareAvailableEntity();
        when(passwordEncoder.encode(VALID_PASSWORD)).thenReturn("hash-segreto");
        doThrow(new DuplicateKeyException("duplicate"))
                .when(utenteDao)
                .insertPublicAdministrator(
                        VALID_EMAIL, VALID_NAME, VALID_SURNAME, "hash-segreto",
                        AVAILABLE_ENTITY.nome());
        when(utenteDao.existsByEmail(VALID_EMAIL)).thenReturn(false, true);

        RegistrazioneException exception = assertThrows(
                RegistrazioneException.class,
                () -> service.registra(
                        VALID_EMAIL, VALID_NAME, VALID_SURNAME, VALID_PASSWORD, VALID_LICENSE));

        assertEquals("email", exception.getCampo());
    }

    @Test
    @DisplayName("TC_GPR7_29 conflitto concorrente ente")
    void tcGpr7n29ConflittoEnte() {
        prepareAvailableEntity();
        when(passwordEncoder.encode(VALID_PASSWORD)).thenReturn("hash-segreto");
        doThrow(new DuplicateKeyException("duplicate"))
                .when(utenteDao)
                .insertPublicAdministrator(
                        VALID_EMAIL, VALID_NAME, VALID_SURNAME, "hash-segreto",
                        AVAILABLE_ENTITY.nome());
        when(utenteDao.existsPublicAdministratorForEnte(AVAILABLE_ENTITY.nome()))
                .thenReturn(true);

        RegistrazioneException exception = assertThrows(
                RegistrazioneException.class,
                () -> service.registra(
                        VALID_EMAIL, VALID_NAME, VALID_SURNAME, VALID_PASSWORD, VALID_LICENSE));

        assertEquals("codiceLicenza", exception.getCampo());
    }

    @Test
    @DisplayName("TC_GPR7_30 conflitto concorrente non classificabile")
    void tcGpr7n30ConflittoNonClassificabile() {
        prepareAvailableEntity();
        when(passwordEncoder.encode(VALID_PASSWORD)).thenReturn("hash-segreto");
        doThrow(new DuplicateKeyException("duplicate"))
                .when(utenteDao)
                .insertPublicAdministrator(
                        VALID_EMAIL, VALID_NAME, VALID_SURNAME, "hash-segreto",
                        AVAILABLE_ENTITY.nome());

        RegistrazioneException exception = assertThrows(
                RegistrazioneException.class,
                () -> service.registra(
                        VALID_EMAIL, VALID_NAME, VALID_SURNAME, VALID_PASSWORD, VALID_LICENSE));

        assertEquals("", exception.getCampo());
    }

    @Test
    @DisplayName("TC_GPR7_31 BCrypt produce un hash verificabile")
    void tcGpr7n31BcryptHashVerificabile() {
        BCryptPasswordEncoder bcrypt = new BCryptPasswordEncoder();

        String hash = bcrypt.encode(VALID_PASSWORD);

        assertNotEquals(VALID_PASSWORD, hash);
        assertTrue(bcrypt.matches(VALID_PASSWORD, hash));
    }

    @Test
    @DisplayName("TC_GPR7_38 codice licenza valido di 45 caratteri")
    void tcGpr7n38CodiceLicenzaMassimoValido() {
        String codiceLicenza = "L".repeat(45);
        when(enteDao.findByCodiceLicenza(codiceLicenza))
                .thenReturn(Optional.of(AVAILABLE_ENTITY));
        when(passwordEncoder.encode(VALID_PASSWORD)).thenReturn("hash-test");

        service.registra(
                VALID_EMAIL, VALID_NAME, VALID_SURNAME, VALID_PASSWORD, codiceLicenza);

        verify(enteDao).findByCodiceLicenza(codiceLicenza);
        verify(utenteDao).insertPublicAdministrator(
                VALID_EMAIL, VALID_NAME, VALID_SURNAME, "hash-test", AVAILABLE_ENTITY.nome());
    }

    @Test
    @DisplayName("TC_GPR7_39 password valida di esattamente 72 byte UTF-8")
    void tcGpr7n39PasswordEsattamente72ByteUtf8() {
        String password = "é".repeat(36);
        assertEquals(72, password.getBytes(StandardCharsets.UTF_8).length);
        prepareAvailableEntity();
        when(passwordEncoder.encode(password)).thenReturn("hash-test");

        service.registra(
                VALID_EMAIL, VALID_NAME, VALID_SURNAME, password, VALID_LICENSE);

        verify(passwordEncoder).encode(password);
        verify(utenteDao).insertPublicAdministrator(
                VALID_EMAIL, VALID_NAME, VALID_SURNAME, "hash-test", AVAILABLE_ENTITY.nome());
    }

    private void assertRejected(
            String email,
            String nome,
            String cognome,
            String password,
            String codiceLicenza,
            String expectedField) {
        RegistrazioneException exception = assertThrows(
                RegistrazioneException.class,
                () -> service.registra(email, nome, cognome, password, codiceLicenza));

        assertEquals(expectedField, exception.getCampo());
        verify(utenteDao, never()).insertPublicAdministrator(
                anyString(), anyString(), anyString(), anyString(), anyString());
    }

    private void assertValidRegistration(
            String email,
            String nome,
            String cognome,
            String password,
            String codiceLicenza) {
        prepareAvailableEntity();
        when(passwordEncoder.encode(password)).thenReturn("hash-test");

        service.registra(email, nome, cognome, password, codiceLicenza);

        verify(utenteDao).insertPublicAdministrator(
                email, nome, cognome, "hash-test", AVAILABLE_ENTITY.nome());
    }

    private void prepareAvailableEntity() {
        when(enteDao.findByCodiceLicenza(VALID_LICENSE))
                .thenReturn(Optional.of(AVAILABLE_ENTITY));
    }
}
