package it.unisa.c16.raduna.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import it.unisa.c16.raduna.model.EmergenzaAttiva;
import it.unisa.c16.raduna.model.NeedDaPubblicare;
import it.unisa.c16.raduna.service.PubblicazioneNeedService.NeedPubblicazioneFormData;
import it.unisa.c16.raduna.storage.EmergenzaDao;
import it.unisa.c16.raduna.storage.NeedDao;
import it.unisa.c16.raduna.storage.UtenteDao;
import it.unisa.c16.raduna.storage.ZonaCapDao;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

class PubblicazioneNeedServiceTest {

    private static final String EMAIL_AMMINISTRATORE = "admin@example.invalid";
    private static final long ID_EMERGENZA = 31L;
    private static final long ID_EMERGENZA_NON_GESTITA = 32L;
    private static final long ID_NEED = 101L;
    private static final String NOME_EMERGENZA = "Esondazione Fiume Savio";
    private static final String NOME_NEED = "Soccorso Esondazione Fiume Savio";
    private static final String INDIRIZZO = "Via Ragazzena 12, 48015 Cervia";
    private static final String DESCRIZIONE =
            "In vista dell’avvenuta esondazione è richiesto supporto";
    private static final String CAP_VALIDO = "48015";

    private UtenteDao utenteDao;
    private EmergenzaDao emergenzaDao;
    private NeedDao needDao;
    private ZonaCapDao zonaCapDao;
    private PubblicazioneNeedService service;

    @BeforeEach
    void setUp() {
        utenteDao = mock(UtenteDao.class);
        emergenzaDao = mock(EmergenzaDao.class);
        needDao = mock(NeedDao.class);
        zonaCapDao = mock(ZonaCapDao.class);
        service = new PubblicazioneNeedService(
                utenteDao,
                emergenzaDao,
                needDao,
                new ValidazioneDatiNeed(zonaCapDao));

        lenient().when(utenteDao.existsPublicAdministratorByEmail(EMAIL_AMMINISTRATORE))
                .thenReturn(true);
        lenient().when(emergenzaDao.findActiveByIdAndAdminEmail(
                        ID_EMERGENZA, EMAIL_AMMINISTRATORE))
                .thenReturn(Optional.of(new EmergenzaAttiva(
                        ID_EMERGENZA, NOME_EMERGENZA)));
        lenient().when(emergenzaDao.findActiveByIdAndAdminEmailForUpdate(
                        ID_EMERGENZA, EMAIL_AMMINISTRATORE))
                .thenReturn(Optional.of(new EmergenzaAttiva(
                        ID_EMERGENZA, NOME_EMERGENZA)));
        lenient().when(emergenzaDao.findActiveByIdAndAdminEmail(
                        ID_EMERGENZA_NON_GESTITA, EMAIL_AMMINISTRATORE))
                .thenReturn(Optional.empty());
        lenient().when(zonaCapDao.existsByCap(CAP_VALIDO)).thenReturn(true);
    }

    @Test
    @DisplayName("TC_GN2_2: Esondazione Fiume Sarno attiva ma non gestita")
    void emergenzaNonGestitaNonConsenteLaPubblicazione() {
        final NeedPubblicazioneFormData form =
                formForEmergency(ID_EMERGENZA_NON_GESTITA);

        assertThrows(
                PubblicazioneNeedException.class,
                () -> service.prepara(EMAIL_AMMINISTRATORE, form));
        verify(needDao, never()).insertPublished(any(NeedDaPubblicare.class));
    }

    @Test
    @DisplayName("TC_GN2_3: nome con formato non ammesso")
    void nomeConFormatoNonValidoNonConsenteLaPubblicazione() {
        assertInvalid(form(
                NOME_NEED + "2", INDIRIZZO, DESCRIZIONE, "alta",
                competenzeValide(), mezziValidi(), "5"));
    }

    @Test
    @DisplayName("TC_GN2_4: nome troppo breve")
    void nomeTroppoBreveNonConsenteLaPubblicazione() {
        assertInvalid(form(
                "S", INDIRIZZO, DESCRIZIONE, "alta",
                competenzeValide(), mezziValidi(), "5"));
    }

    @Test
    @DisplayName("TC_GN2_5: nome troppo lungo")
    void nomeTroppoLungoNonConsenteLaPubblicazione() {
        assertInvalid(form(
                "Soccorso Esondazione Fiume Savioooooooooooooooo",
                INDIRIZZO, DESCRIZIONE, "alta",
                competenzeValide(), mezziValidi(), "5"));
    }

    @Test
    @DisplayName("TC_GN2_6: indirizzo con formato non valido")
    void indirizzoConFormatoNonValidoNonConsenteLaPubblicazione() {
        assertInvalid(form(
                NOME_NEED, "Via Ragazzena, 48015 Cervia", DESCRIZIONE, "alta",
                competenzeValide(), mezziValidi(), "5"));
    }

    @Test
    @DisplayName("TC_GN2_7: CAP con lunghezza non valida")
    void capTroppoCortoNonConsenteLaPubblicazione() {
        assertInvalid(form(
                NOME_NEED, "Via Ragazzena 12, 4 Cervia", DESCRIZIONE, "alta",
                competenzeValide(), mezziValidi(), "5"));
    }

    @Test
    @DisplayName("TC_GN2_8: indirizzo troppo corto")
    void indirizzoTroppoCortoNonConsenteLaPubblicazione() {
        assertInvalid(form(
                NOME_NEED, "VR 1, 48015 Ce", DESCRIZIONE, "alta",
                competenzeValide(), mezziValidi(), "5"));
    }

    @Test
    @DisplayName("TC_GN2_9: indirizzo troppo lungo")
    void indirizzoTroppoLungoNonConsenteLaPubblicazione() {
        final String indirizzoLungo = "Via " + "R".repeat(260)
                + " 12, 48015 Cervia";

        assertInvalid(form(
                NOME_NEED, indirizzoLungo, DESCRIZIONE, "alta",
                competenzeValide(), mezziValidi(), "5"));
    }

    @Test
    @DisplayName("TC_GN2_10: descrizione vuota")
    void descrizioneVuotaNonConsenteLaPubblicazione() {
        assertInvalid(form(
                NOME_NEED, INDIRIZZO, "", "alta",
                competenzeValide(), mezziValidi(), "5"));
    }

    @Test
    @DisplayName("TC_GN2_11: descrizione troppo lunga")
    void descrizioneTroppoLungaNonConsenteLaPubblicazione() {
        assertInvalid(form(
                NOME_NEED, INDIRIZZO, "D".repeat(257), "alta",
                competenzeValide(), mezziValidi(), "5"));
    }

    @Test
    @DisplayName("TC_GN2_12: gravità non ammessa")
    void gravitaNonAmmessaNonConsenteLaPubblicazione() {
        assertInvalid(form(
                NOME_NEED, INDIRIZZO, DESCRIZIONE, "Gravissima",
                competenzeValide(), mezziValidi(), "5"));
    }

    @Test
    @DisplayName("TC_GN2_13: competenza non presente nell'elenco")
    void competenzaNonAmmessaNonConsenteLaPubblicazione() {
        assertInvalid(form(
                NOME_NEED, INDIRIZZO, DESCRIZIONE, "alta",
                List.of("Bravura ai videogiochi"), mezziValidi(), "5"));
    }

    @Test
    @DisplayName("TC_GN2_14: mezzo non presente nell'elenco")
    void mezzoNonAmmessoNonConsenteLaPubblicazione() {
        assertInvalid(form(
                NOME_NEED, INDIRIZZO, DESCRIZIONE, "alta",
                competenzeValide(), List.of("Astronave"), "5"));
    }

    @Test
    @DisplayName("TC_GN2_15: numero volontari oltre il limite")
    void numeroVolontariOltreIlLimiteNonConsenteLaPubblicazione() {
        assertInvalid(form(
                NOME_NEED, INDIRIZZO, DESCRIZIONE, "alta",
                competenzeValide(), mezziValidi(), "500"));
    }

    @Test
    @DisplayName("TC_GN2_16: CAP non presente nell'elenco")
    void capNonPresenteNonConsenteLaPubblicazione() {
        assertInvalid(form(
                NOME_NEED, "Via Ragazzena 12, 00000 Cervia", DESCRIZIONE, "alta",
                competenzeValide(), mezziValidi(), "5"));
    }

    @Test
    @DisplayName("TC_GN2_19: Need valido salvato con i dati richiesti")
    void pubblicazioneValidaSalvaIlNeedAssociatoAllEmergenza() {
        when(needDao.insertPublished(any(NeedDaPubblicare.class))).thenReturn(ID_NEED);

        final long idSalvato = service.pubblica(
                EMAIL_AMMINISTRATORE, formValido());

        assertEquals(ID_NEED, idSalvato);
        final ArgumentCaptor<NeedDaPubblicare> needCaptor =
                ArgumentCaptor.forClass(NeedDaPubblicare.class);
        verify(needDao).insertPublished(needCaptor.capture());

        final NeedDaPubblicare needSalvato = needCaptor.getValue();
        assertEquals(ID_EMERGENZA, needSalvato.idEmergenza());
        assertEquals(NOME_EMERGENZA, needSalvato.nomeEmergenza());
        assertEquals(NOME_NEED, needSalvato.nome());
        assertEquals(INDIRIZZO, needSalvato.indirizzoIntervento());
        assertEquals(CAP_VALIDO, needSalvato.cap());
        assertEquals(DESCRIZIONE, needSalvato.descrizione());
        assertEquals("alta", needSalvato.gravita());
        assertEquals(competenzeValide(), needSalvato.competenzeRichieste());
        assertEquals(mezziValidi(), needSalvato.mezziRichiesti());
        assertEquals(5, needSalvato.numeroVolontariRichiesti());
    }

    private void assertInvalid(final NeedPubblicazioneFormData form) {
        assertThrows(
                PubblicazioneNeedException.class,
                () -> service.prepara(EMAIL_AMMINISTRATORE, form));
        verify(needDao, never()).insertPublished(any(NeedDaPubblicare.class));
    }

    private NeedPubblicazioneFormData formValido() {
        return form(
                NOME_NEED, INDIRIZZO, DESCRIZIONE, "alta",
                competenzeValide(), mezziValidi(), "5");
    }

    private NeedPubblicazioneFormData formForEmergency(final long idEmergenza) {
        return new NeedPubblicazioneFormData(
                idEmergenza,
                NOME_NEED,
                INDIRIZZO,
                DESCRIZIONE,
                "alta",
                competenzeValide(),
                mezziValidi(),
                "5");
    }

    private NeedPubblicazioneFormData form(
            final String nome,
            final String indirizzo,
            final String descrizione,
            final String gravita,
            final List<String> competenze,
            final List<String> mezzi,
            final String numeroVolontari) {
        return new NeedPubblicazioneFormData(
                ID_EMERGENZA,
                nome,
                indirizzo,
                descrizione,
                gravita,
                competenze,
                mezzi,
                numeroVolontari);
    }

    private List<String> competenzeValide() {
        return List.of("Primo soccorso", "Lavoro di squadra");
    }

    private List<String> mezziValidi() {
        return List.of("Sacchi di sabbia", "Motopompe");
    }
}
