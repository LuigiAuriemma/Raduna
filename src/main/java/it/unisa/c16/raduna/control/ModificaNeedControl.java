package it.unisa.c16.raduna.control;

import it.unisa.c16.raduna.model.NeedDaModificare;
import it.unisa.c16.raduna.service.ModificaNeedException;
import it.unisa.c16.raduna.service.ModificaNeedService;
import it.unisa.c16.raduna.service.ModificaNeedService.NeedModificaFormData;
import jakarta.servlet.http.HttpSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.TransactionException;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class ModificaNeedControl {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(ModificaNeedControl.class);
    private static final String BASE_PATH =
            "/pubblico-amministratore/needs/{idNeed}/modifica";
    private static final String NEED_LIST_PATH = "/pubblico-amministratore/needs";
    private static final String FORM_VIEW = "modifica-need";
    private static final String SUMMARY_VIEW = "riepilogo-modifica-need";
    private static final String FORM_SESSION_KEY = "modificaNeedForm";
    private static final String SUMMARY_SESSION_KEY = "modificaNeedSummary";
    private static final String NEED_ID_SESSION_KEY = "modificaNeedId";
    private static final String EMERGENCY_NAME_SESSION_KEY = "modificaNeedEmergencyName";

    private final ModificaNeedService service;

    public ModificaNeedControl(final ModificaNeedService service) {
        this.service = service;
    }

    @GetMapping(BASE_PATH)
    public String mostraModulo(
            @PathVariable("idNeed") final long idNeed,
            final Authentication authentication,
            final HttpSession session,
            final Model model,
            final RedirectAttributes redirectAttributes) {
        pulisciSessione(session);
        try {
            NeedDaModificare need = service.caricaModulo(idNeed, authentication.getName());
            ModificaNeedForm form = toForm(need);
            session.setAttribute(FORM_SESSION_KEY, form);
            session.setAttribute(NEED_ID_SESSION_KEY, idNeed);
            session.setAttribute(EMERGENCY_NAME_SESSION_KEY, need.nomeEmergenza());
            model.addAttribute("form", form);
            model.addAttribute("idNeed", idNeed);
            model.addAttribute("nomeEmergenza", need.nomeEmergenza());
            popolaOpzioni(model);
            return FORM_VIEW;
        } catch (ModificaNeedException exception) {
            redirectAttributes.addFlashAttribute("errore", exception.getMessage());
            return "redirect:" + NEED_LIST_PATH;
        }
    }

    @PostMapping(BASE_PATH + "/anteprima")
    public String mostraRiepilogo(
            @PathVariable("idNeed") final long idNeed,
            @ModelAttribute("form") final ModificaNeedForm form,
            final Authentication authentication,
            final HttpSession session,
            final Model model) {
        session.setAttribute(FORM_SESSION_KEY, form);
        session.removeAttribute(SUMMARY_SESSION_KEY);
        if (!sessionValida(session, idNeed)) {
            model.addAttribute(
                    "errore", "La sessione di modifica è scaduta. Riapri il modulo.");
            model.addAttribute("campoErrore", "idNeed");
            model.addAttribute("form", form);
            model.addAttribute("idNeed", idNeed);
            model.addAttribute("nomeEmergenza", "");
            popolaOpzioni(model);
            return FORM_VIEW;
        }

        try {
            NeedDaModificare riepilogo = service.prepara(
                    idNeed,
                    authentication.getName(),
                    toFormData(form));
            session.setAttribute(SUMMARY_SESSION_KEY, riepilogo);
            model.addAttribute("idNeed", idNeed);
            model.addAttribute("riepilogo", riepilogo);
            return SUMMARY_VIEW;
        } catch (ModificaNeedException exception) {
            model.addAttribute("errore", exception.getMessage());
            model.addAttribute("campoErrore", exception.getCampo());
            model.addAttribute("form", form);
            model.addAttribute(
                    "nomeEmergenza",
                    session.getAttribute(EMERGENCY_NAME_SESSION_KEY));
            model.addAttribute("idNeed", idNeed);
            popolaOpzioni(model);
            return FORM_VIEW;
        }
    }

    @PostMapping(BASE_PATH + "/indietro")
    public String tornaAlModulo(
            @PathVariable("idNeed") final long idNeed,
            final HttpSession session,
            final Model model,
            final RedirectAttributes redirectAttributes) {
        Object form = session.getAttribute(FORM_SESSION_KEY);
        NeedDaModificare riepilogo = riepilogoInSessione(session, idNeed);
        if (!(form instanceof ModificaNeedForm) || riepilogo == null) {
            redirectAttributes.addFlashAttribute(
                    "errore", "La sessione di modifica è scaduta. Riapri il modulo.");
            return "redirect:" + pathFor(idNeed);
        }
        model.addAttribute("form", form);
        model.addAttribute("idNeed", idNeed);
        model.addAttribute("nomeEmergenza", riepilogo.nomeEmergenza());
        popolaOpzioni(model);
        return FORM_VIEW;
    }

    @PostMapping(BASE_PATH + "/annulla")
    public String annulla(final HttpSession session) {
        pulisciSessione(session);
        return "redirect:" + NEED_LIST_PATH;
    }

    @PostMapping(BASE_PATH + "/conferma")
    public String conferma(
            @PathVariable("idNeed") final long idNeed,
            final Authentication authentication,
            final HttpSession session,
            final Model model,
            final RedirectAttributes redirectAttributes) {
        Object formObject = session.getAttribute(FORM_SESSION_KEY);
        NeedDaModificare riepilogo = riepilogoInSessione(session, idNeed);
        if (!(formObject instanceof ModificaNeedForm form) || riepilogo == null) {
            redirectAttributes.addFlashAttribute(
                    "errore", "La sessione di modifica è scaduta. Riapri il modulo.");
            return "redirect:" + pathFor(idNeed);
        }

        try {
            service.conferma(idNeed, authentication.getName(), toFormData(form));
            pulisciSessione(session);
            redirectAttributes.addFlashAttribute(
                    "messaggio", "Need modificato correttamente.");
            return "redirect:" + NEED_LIST_PATH;
        } catch (ModificaNeedException exception) {
            model.addAttribute("form", form);
            model.addAttribute("idNeed", idNeed);
            model.addAttribute("errore", exception.getMessage());
            model.addAttribute("campoErrore", exception.getCampo());
            model.addAttribute("nomeEmergenza", riepilogo.nomeEmergenza());
            popolaOpzioni(model);
            return FORM_VIEW;
        } catch (DataAccessException | TransactionException exception) {
            LOGGER.error("Errore durante la modifica del Need {}.", idNeed, exception);
            pulisciSessione(session);
            redirectAttributes.addFlashAttribute(
                    "errore",
                    "Il Need non è stato modificato a causa di un errore di salvataggio "
                            + "e mantiene le informazioni precedenti.");
            return "redirect:" + NEED_LIST_PATH;
        }
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<Void> accessoNegato() {
        return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
    }

    private void popolaOpzioni(final Model model) {
        model.addAttribute("gravitaDisponibili", service.gravitaAmmesse());
        model.addAttribute("competenzeDisponibili", service.competenzeAmmesse());
        model.addAttribute("mezziDisponibili", service.mezziAmmessi());
    }

    private boolean sessionValida(final HttpSession session, final long idNeed) {
        Object idSessione = session.getAttribute(NEED_ID_SESSION_KEY);
        return idSessione instanceof Long id && id == idNeed;
    }

    private NeedDaModificare riepilogoInSessione(
            final HttpSession session,
            final long idNeed) {
        Object riepilogo = session.getAttribute(SUMMARY_SESSION_KEY);
        if (!sessionValida(session, idNeed)
                || !(riepilogo instanceof NeedDaModificare need)
                || need.idNeed() != idNeed) {
            return null;
        }
        return need;
    }

    private void pulisciSessione(final HttpSession session) {
        session.removeAttribute(FORM_SESSION_KEY);
        session.removeAttribute(SUMMARY_SESSION_KEY);
        session.removeAttribute(NEED_ID_SESSION_KEY);
        session.removeAttribute(EMERGENCY_NAME_SESSION_KEY);
    }

    private String pathFor(final long idNeed) {
        return BASE_PATH.replace("{idNeed}", Long.toString(idNeed));
    }

    private ModificaNeedForm toForm(final NeedDaModificare need) {
        ModificaNeedForm form = new ModificaNeedForm();
        form.setNome(need.nome());
        form.setIndirizzoIntervento(need.indirizzoIntervento());
        form.setDescrizione(need.descrizione());
        form.setGravita(need.gravita());
        form.setCompetenzeRichieste(need.competenzeRichieste());
        form.setMezziRichiesti(need.mezziRichiesti());
        form.setNumeroVolontariRichiesti(
                Integer.toString(need.numeroVolontariRichiesti()));
        return form;
    }

    private NeedModificaFormData toFormData(final ModificaNeedForm form) {
        return new NeedModificaFormData(
                form.getNome(),
                form.getIndirizzoIntervento(),
                form.getDescrizione(),
                form.getGravita(),
                form.getCompetenzeRichieste(),
                form.getMezziRichiesti(),
                form.getNumeroVolontariRichiesti());
    }
}
