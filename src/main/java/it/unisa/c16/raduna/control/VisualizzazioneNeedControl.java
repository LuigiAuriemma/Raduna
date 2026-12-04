package it.unisa.c16.raduna.control;

import it.unisa.c16.raduna.model.DettaglioNeed;
import it.unisa.c16.raduna.model.NeedInLista;
import it.unisa.c16.raduna.service.FiltroNeedException;
import it.unisa.c16.raduna.service.VisualizzazioneNeedService;
import java.util.List;
import java.util.Set;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.TransactionException;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;

@Controller
public class VisualizzazioneNeedControl {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(VisualizzazioneNeedControl.class);
    private static final String NEED_LIST_PATH = "/volontario/needs";
    private static final String NEED_LIST_VIEW = "lista-need";
    private static final String NEED_DETAILS_VIEW = "dettagli-need";
    private static final String DATA_ERROR_MESSAGE =
            "Non è stato possibile recuperare i Need. Riprova più tardi.";
    private static final String NEED_DETAILS_ERROR_MESSAGE =
            "Non è stato possibile recuperare i dettagli del Need. Riprova più tardi.";
    private static final String FILTER_ERROR_MESSAGE =
            "Non è stato possibile applicare il filtro. Riprova più tardi.";
    private static final String FILTER_OPEN_ERROR_MESSAGE =
            "Non è stato possibile aprire il filtro. Riprova più tardi.";

    private final VisualizzazioneNeedService service;

    public VisualizzazioneNeedControl(final VisualizzazioneNeedService service) {
        this.service = service;
    }

    @GetMapping(NEED_LIST_PATH + "/{idNeed}")
    public String mostraDettagliNeed(
            @PathVariable("idNeed") final long idNeed,
            final Model model) {
        final DettaglioNeed dettagli;
        try {
            dettagli = service.visualizzaDettagliNeed(idNeed)
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND, "Need non trovato."));
        } catch (DataAccessException | TransactionException exception) {
            LOGGER.error(
                    "Errore durante il recupero dei dettagli del Need {}.",
                    idNeed,
                    exception);
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    NEED_DETAILS_ERROR_MESSAGE,
                    exception);
        }
        model.addAttribute("need", dettagli);
        return NEED_DETAILS_VIEW;
    }

    @GetMapping(NEED_LIST_PATH)
    public String mostraNeedAperti(
            @RequestParam(name = "mostraFiltro", defaultValue = "false")
                    final boolean mostraFiltro,
            final Model model,
            final Authentication authentication) {
        inizializzaModello(model, "", "");
        if (!caricaListaCompleta(model, authentication.getName())) {
            return NEED_LIST_VIEW;
        }
        if (mostraFiltro) {
            try {
                model.addAttribute("categorie", service.categorieDisponibili());
                model.addAttribute("mostraFiltro", true);
            } catch (DataAccessException | TransactionException exception) {
                registraErroreTecnico("apertura del filtro", exception);
                model.addAttribute("errore", FILTER_OPEN_ERROR_MESSAGE);
                model.addAttribute("erroreTecnico", true);
            }
        }
        return NEED_LIST_VIEW;
    }

    @GetMapping(NEED_LIST_PATH + "/filtro")
    public String filtraNeedAperti(
            @RequestParam(name = "azione", required = false) final String azione,
            @RequestParam(name = "categoria", required = false) final String categoria,
            @RequestParam(name = "distanzaMassima", required = false)
                    final String distanzaMassima,
            final Model model,
            final Authentication authentication) {
        final String categoriaConservata = normalizza(categoria);
        final String distanzaConservata = normalizza(distanzaMassima);
        inizializzaModello(model, categoriaConservata, distanzaConservata);
        if ("Annulla".equalsIgnoreCase(azione)) {
            caricaListaCompleta(model, authentication.getName());
            return NEED_LIST_VIEW;
        }

        try {
            final List<NeedInLista> needs =
                    service.filtraNeedAperti(
                            authentication.getName(), categoria, distanzaMassima);
            if (needs.isEmpty()) {
                model.addAttribute("categorie", service.categorieDisponibili());
                model.addAttribute("needs", List.of());
                model.addAttribute("needsDisponibili", true);
                model.addAttribute("mostraFiltro", true);
                model.addAttribute("filtroSenzaRisultati", true);
            } else {
                model.addAttribute("needs", needs);
                model.addAttribute("needsDisponibili", true);
                model.addAttribute("filtroAttivo", true);
            }
        } catch (FiltroNeedException exception) {
            return mostraErroreValidazione(
                    model,
                    authentication.getName(),
                    exception);
        } catch (DataAccessException | TransactionException exception) {
            return mostraErroreTecnicoFiltro(
                    model,
                    authentication.getName(),
                    categoriaConservata,
                    distanzaConservata,
                    exception);
        }
        return NEED_LIST_VIEW;
    }

    private String mostraErroreValidazione(
            final Model model,
            final String emailVolontario,
            final FiltroNeedException exception) {
        model.addAttribute("campiErrore", exception.campiErrore());
        model.addAttribute("errore", exception.getMessage());
        try {
            model.addAttribute("needs", service.visualizzaNeedAperti(emailVolontario));
            model.addAttribute("needsDisponibili", true);
        } catch (DataAccessException | TransactionException technicalException) {
            registraErroreTecnico("recupero dei Need", technicalException);
            impostaErroreLista(model);
            return NEED_LIST_VIEW;
        }
        try {
            model.addAttribute("categorie", service.categorieDisponibili());
            model.addAttribute("mostraFiltro", true);
        } catch (DataAccessException | TransactionException technicalException) {
            registraErroreTecnico("recupero delle categorie", technicalException);
            model.addAttribute("mostraFiltro", false);
            model.addAttribute("campiErrore", Set.of());
            model.addAttribute("errore", FILTER_ERROR_MESSAGE);
            model.addAttribute("erroreTecnico", true);
        }
        return NEED_LIST_VIEW;
    }

    private String mostraErroreTecnicoFiltro(
            final Model model,
            final String emailVolontario,
            final String categoria,
            final String distanzaMassima,
            final RuntimeException exception) {
        registraErroreTecnico("filtraggio dei Need", exception);
        inizializzaModello(model, categoria, distanzaMassima);
        try {
            model.addAttribute("needs", service.visualizzaNeedAperti(emailVolontario));
            model.addAttribute("needsDisponibili", true);
            model.addAttribute("errore", FILTER_ERROR_MESSAGE);
            model.addAttribute("erroreTecnico", true);
        } catch (DataAccessException | TransactionException listException) {
            registraErroreTecnico("recupero dei Need", listException);
            impostaErroreLista(model);
        }
        return NEED_LIST_VIEW;
    }

    private boolean caricaListaCompleta(
            final Model model,
            final String emailVolontario) {
        try {
            model.addAttribute("needs", service.visualizzaNeedAperti(emailVolontario));
            model.addAttribute("needsDisponibili", true);
            return true;
        } catch (DataAccessException | TransactionException exception) {
            registraErroreTecnico("recupero dei Need", exception);
            impostaErroreLista(model);
            return false;
        }
    }

    private void inizializzaModello(
            final Model model,
            final String categoria,
            final String distanzaMassima) {
        model.addAttribute("needs", List.of());
        model.addAttribute("needsDisponibili", false);
        model.addAttribute("mostraFiltro", false);
        model.addAttribute("categorie", List.of());
        model.addAttribute("filtroAttivo", false);
        model.addAttribute("filtroSenzaRisultati", false);
        model.addAttribute("categoriaSelezionata", categoria);
        model.addAttribute("distanzaMassima", distanzaMassima);
        model.addAttribute("campiErrore", Set.of());
        model.addAttribute("erroreTecnico", false);
    }

    private void impostaErroreLista(final Model model) {
        model.addAttribute("needs", List.of());
        model.addAttribute("needsDisponibili", false);
        model.addAttribute("mostraFiltro", false);
        model.addAttribute("categorie", List.of());
        model.addAttribute("filtroAttivo", false);
        model.addAttribute("filtroSenzaRisultati", false);
        model.addAttribute("campiErrore", Set.of());
        model.addAttribute("errore", DATA_ERROR_MESSAGE);
        model.addAttribute("erroreTecnico", true);
    }

    private void registraErroreTecnico(
            final String fase,
            final RuntimeException exception) {
        LOGGER.error(
                "Errore durante {} ({}).",
                fase,
                exception.getClass().getSimpleName());
    }

    private static String normalizza(final String valore) {
        return valore == null ? "" : valore.trim();
    }
}
