package it.unisa.c16.raduna.control;

import it.unisa.c16.raduna.service.RegistrazioneException;
import it.unisa.c16.raduna.service.RegistrazioneVolontarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AccessoVolontarioControl {

    private static final String REGISTRATION_PATH = "/volontario/registrazione";
    private static final String REGISTRATION_VIEW = "registrazione-volontario";
    private static final String DASHBOARD_PATH = "/volontario/dashboard";
    private static final String DASHBOARD_VIEW = "dashboard-volontario";

    private final RegistrazioneVolontarioService service;

    public AccessoVolontarioControl(RegistrazioneVolontarioService service) {
        this.service = service;
    }

    @GetMapping(REGISTRATION_PATH)
    public String mostraRegistrazione(
            @ModelAttribute("form") RegistrazioneVolontarioForm form) {
        return REGISTRATION_VIEW;
    }

    @GetMapping(DASHBOARD_PATH)
    public String mostraDashboard() {
        return DASHBOARD_VIEW;
    }

    @PostMapping(REGISTRATION_PATH)
    public String registra(
            @ModelAttribute("form") RegistrazioneVolontarioForm form,
            Model model,
            RedirectAttributes redirectAttributes) {
        try {
            service.registra(
                    form.getEmail(),
                    form.getNome(),
                    form.getCognome(),
                    form.getPassword(),
                    form.getContattoEmergenza(),
                    form.getRecapitoTelefonico(),
                    form.getRaggioDisponibilita(),
                    form.getPosizioneRiferimento(),
                    form.getCompetenze(),
                    form.getMezziPosseduti());
            redirectAttributes.addFlashAttribute(
                    "messaggio", "Registrazione completata. Ora puoi effettuare l'accesso.");
            return "redirect:/login";
        } catch (RegistrazioneException exception) {
            form.setPassword("");
            model.addAttribute("errore", exception.getMessage());
            model.addAttribute("campoErrore", exception.getCampo());
            return REGISTRATION_VIEW;
        }
    }
}
