package it.unisa.c16.raduna.control;

import it.unisa.c16.raduna.model.DatiEmergenza;
import it.unisa.c16.raduna.model.MonitoraggioNeed;
import it.unisa.c16.raduna.model.RiepilogoEmergenza;
import it.unisa.c16.raduna.service.GestioneEmergenzaException;
import it.unisa.c16.raduna.service.GestioneEmergenzeService;
import it.unisa.c16.raduna.service.VisualizzazioneEmergenzeEnteService;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.transaction.TransactionException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class VisualizzazioneEmergenzeEnteControl {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(VisualizzazioneEmergenzeEnteControl.class);
    private static final String VIEW_NAME = "emergenze-ente";
    private static final String EMERGENZE_PATH = "/pubblico-amministratore/emergenze";
    private static final String MODIFICA_VIEW = "modifica-emergenza";
    private static final String MONITORAGGIO_VIEW = "monitoraggio-emergenza";
    private static final String VALUTAZIONE_VIEW = "valutazione-emergenza";

    private final VisualizzazioneEmergenzeEnteService service;
    private final GestioneEmergenzeService gestioneService;

    public VisualizzazioneEmergenzeEnteControl(
            final VisualizzazioneEmergenzeEnteService service,
            final GestioneEmergenzeService gestioneService) {
        this.service = service;
        this.gestioneService = gestioneService;
    }

    @GetMapping(EMERGENZE_PATH)
    public String mostraEmergenze(
            final Model model,
            final Authentication authentication) {
        try {
            model.addAttribute(
                    "emergenze",
                    service.visualizzaEmergenze(authentication.getName()));
            model.addAttribute("emergenzeDisponibili", true);
        } catch (DataAccessException exception) {
            LOGGER.error("Errore durante il recupero delle emergenze dell'ente.", exception);
            model.addAttribute("emergenze", List.of());
            model.addAttribute("emergenzeDisponibili", false);
            model.addAttribute(
                    "errore",
                    "Errore durante il recupero delle emergenze. Riprova più tardi.");
        }
        return VIEW_NAME;
    }

    @GetMapping(EMERGENZE_PATH + "/{idEmergenza}/modifica")
    public String mostraModuloModifica(
            @PathVariable("idEmergenza") final long idEmergenza,
            @ModelAttribute("form") final ModificaEmergenzaForm form,
            final Authentication authentication,
            final Model model,
            final RedirectAttributes redirectAttributes) {
        try {
            final DatiEmergenza emergenza = gestioneService.emergenzaPerModifica(
                    idEmergenza, authentication.getName());
            popolaModuloModifica(model, form, emergenza);
        } catch (GestioneEmergenzaException exception) {
            redirectAttributes.addFlashAttribute("errore", exception.getMessage());
            return "redirect:" + EMERGENZE_PATH;
        } catch (DataAccessException | TransactionException exception) {
            LOGGER.error("Errore nel recupero dell'emergenza {}.", idEmergenza, exception);
            model.addAttribute(
                    "errore",
                    "Impossibile caricare l'emergenza. Riprova più tardi.");
        }
        return MODIFICA_VIEW;
    }

    @PostMapping(EMERGENZE_PATH + "/{idEmergenza}/modifica")
    public String modificaEmergenza(
            @PathVariable("idEmergenza") final long idEmergenza,
            @ModelAttribute("form") final ModificaEmergenzaForm form,
            final Authentication authentication,
            final Model model,
            final RedirectAttributes redirectAttributes) {
        try {
            gestioneService.modificaEmergenza(
                    idEmergenza,
                    authentication.getName(),
                    form.getNome(),
                    form.getAreaGeografica(),
                    form.getDataInizio());
            redirectAttributes.addFlashAttribute(
                    "messaggio", "Emergenza modificata correttamente.");
            return "redirect:" + EMERGENZE_PATH;
        } catch (GestioneEmergenzaException exception) {
            model.addAttribute("errore", exception.getMessage());
            model.addAttribute("campoErrore", exception.getCampo());
            try {
                final DatiEmergenza emergenza = gestioneService.emergenzaPerModifica(
                        idEmergenza, authentication.getName());
                model.addAttribute("emergenza", emergenza);
            } catch (GestioneEmergenzaException ignored) {
                redirectAttributes.addFlashAttribute("errore", exception.getMessage());
                return "redirect:" + EMERGENZE_PATH;
            }
            return MODIFICA_VIEW;
        } catch (DataAccessException | TransactionException exception) {
            LOGGER.error("Errore durante la modifica dell'emergenza {}.",
                    idEmergenza, exception);
            redirectAttributes.addFlashAttribute(
                    "errore",
                    "L'emergenza non è stata modificata. Riprova più tardi.");
            return "redirect:" + EMERGENZE_PATH;
        }
    }

    @GetMapping(EMERGENZE_PATH + "/{idEmergenza}/monitoraggio")
    public String mostraMonitoraggio(
            @PathVariable("idEmergenza") final long idEmergenza,
            final Authentication authentication,
            final Model model,
            final RedirectAttributes redirectAttributes) {
        try {
            model.addAttribute(
                    "emergenza",
                    gestioneService.emergenzaAttiva(
                            idEmergenza, authentication.getName()));
            model.addAttribute(
                    "needs",
                    gestioneService.monitoraggio(
                            idEmergenza, authentication.getName()));
            model.addAttribute("monitoraggioDisponibile", true);
        } catch (GestioneEmergenzaException exception) {
            redirectAttributes.addFlashAttribute("errore", exception.getMessage());
            return "redirect:" + EMERGENZE_PATH;
        } catch (DataAccessException | TransactionException exception) {
            LOGGER.error("Errore nel recupero del monitoraggio dell'emergenza {}.",
                    idEmergenza, exception);
            model.addAttribute("needs", List.of());
            model.addAttribute("monitoraggioDisponibile", false);
            model.addAttribute(
                    "errore",
                    "Impossibile caricare il monitoraggio. Riprova più tardi.");
        }
        return MONITORAGGIO_VIEW;
    }

    @GetMapping(EMERGENZE_PATH + "/{idEmergenza}/monitoraggio/dati")
    @ResponseBody
    public ResponseEntity<List<MonitoraggioNeed>> aggiornaMonitoraggio(
            @PathVariable("idEmergenza") final long idEmergenza,
            final Authentication authentication) {
        try {
            return ResponseEntity.ok(
                    gestioneService.monitoraggio(
                            idEmergenza, authentication.getName()));
        } catch (DataAccessException | TransactionException exception) {
            LOGGER.error("Errore nell'aggiornamento del monitoraggio dell'emergenza {}.",
                    idEmergenza, exception);
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).build();
        }
    }

    @GetMapping(EMERGENZE_PATH + "/{idEmergenza}/valutazione-finale")
    public String mostraValutazioneFinale(
            @PathVariable("idEmergenza") final long idEmergenza,
            final Authentication authentication,
            final Model model) {
        try {
            final RiepilogoEmergenza riepilogo = gestioneService.valutazioneFinale(
                    idEmergenza, authentication.getName());
            model.addAttribute("riepilogo", riepilogo);
        } catch (GestioneEmergenzaException exception) {
            model.addAttribute("errore", exception.getMessage());
        } catch (DataAccessException | TransactionException exception) {
            LOGGER.error("Errore nel calcolo della valutazione dell'emergenza {}.",
                    idEmergenza, exception);
            model.addAttribute(
                    "errore",
                    "Impossibile caricare la valutazione finale. Riprova più tardi.");
        }
        return VALUTAZIONE_VIEW;
    }

    @PostMapping(EMERGENZE_PATH + "/{idEmergenza}/chiudi")
    public String chiudiEmergenza(
            @PathVariable("idEmergenza") final long idEmergenza,
            final Authentication authentication,
            final RedirectAttributes redirectAttributes) {
        try {
            gestioneService.chiudiEmergenza(
                    idEmergenza, authentication.getName());
            redirectAttributes.addFlashAttribute(
                    "messaggio", "Emergenza chiusa correttamente.");
        } catch (GestioneEmergenzaException exception) {
            redirectAttributes.addFlashAttribute("errore", exception.getMessage());
        } catch (DataAccessException | TransactionException exception) {
            LOGGER.error("Errore durante la chiusura dell'emergenza {}.",
                    idEmergenza, exception);
            redirectAttributes.addFlashAttribute(
                    "errore",
                    "L'emergenza non è stata chiusa. Riprova più tardi.");
        }
        return "redirect:" + EMERGENZE_PATH;
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<Void> accessoNegato() {
        return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
    }

    @ExceptionHandler(GestioneEmergenzaException.class)
    public ResponseEntity<Void> operazioneNonValida() {
        return ResponseEntity.status(HttpStatus.CONFLICT).build();
    }

    private void popolaModuloModifica(
            final Model model,
            final ModificaEmergenzaForm form,
            final DatiEmergenza emergenza) {
        form.setNome(emergenza.nome());
        form.setAreaGeografica(emergenza.areaGeografica());
        form.setDataInizio(emergenza.dataInizio().toString());
        model.addAttribute("emergenza", emergenza);
    }
}
