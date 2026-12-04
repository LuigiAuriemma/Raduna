package it.unisa.c16.raduna.control;

import it.unisa.c16.raduna.service.RegistrazioneException;
import it.unisa.c16.raduna.service.RegistrazionePubblicoAmministratoreService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AccessoPubblicoAmministratoreControl {

    private static final String REGISTRATION_VIEW =
            "registrazione-pubblico-amministratore";

    private final RegistrazionePubblicoAmministratoreService service;

    public AccessoPubblicoAmministratoreControl(
            RegistrazionePubblicoAmministratoreService service) {
        this.service = service;
    }

    @GetMapping("/login")
    public String mostraLogin(
            @RequestParam(name = "errore", required = false) String errore,
            Model model) {
        if ("credenziali".equals(errore)) {
            model.addAttribute("errore", "Credenziali errate");
        } else if ("tecnico".equals(errore)) {
            model.addAttribute(
                    "errore",
                    "Si è verificato un errore durante l'accesso. Riprova più tardi.");
        } else if ("emailObbligatoria".equals(errore)) {
            model.addAttribute("errore", "L'indirizzo e-mail è obbligatorio.");
            model.addAttribute("campoErrore", "email");
        } else if ("emailLunghezza".equals(errore)) {
            model.addAttribute(
                    "errore", "L'indirizzo e-mail deve contenere da 6 a 254 caratteri.");
            model.addAttribute("campoErrore", "email");
        } else if ("emailFormato".equals(errore)) {
            model.addAttribute("errore", "Inserisci un indirizzo e-mail valido.");
            model.addAttribute("campoErrore", "email");
        } else if ("passwordObbligatoria".equals(errore)) {
            model.addAttribute("errore", "La password è obbligatoria.");
            model.addAttribute("campoErrore", "password");
        } else if ("passwordLunghezza".equals(errore)) {
            model.addAttribute(
                    "errore", "La password deve contenere da 8 a 64 caratteri.");
            model.addAttribute("campoErrore", "password");
        } else if ("passwordFormato".equals(errore)) {
            model.addAttribute("errore", "La password non può contenere spazi.");
            model.addAttribute("campoErrore", "password");
        }
        return "login";
    }

    @GetMapping("/pubblico-amministratore/dashboard")
    public String mostraDashboardPubblicoAmministratore() {
        return "dashboard-pubblico-amministratore";
    }

    @GetMapping("/pubblico-amministratore/registrazione")
    public String mostraRegistrazione(
            @ModelAttribute("form") RegistrazionePubblicoAmministratoreForm form) {
        return REGISTRATION_VIEW;
    }

    @PostMapping("/pubblico-amministratore/registrazione")
    public String registra(
            @ModelAttribute("form") RegistrazionePubblicoAmministratoreForm form,
            Model model,
            RedirectAttributes redirectAttributes) {
        try {
            service.registra(
                    form.getEmail(),
                    form.getNome(),
                    form.getCognome(),
                    form.getPassword(),
                    form.getCodiceLicenza());
            redirectAttributes.addFlashAttribute("messaggio", "Registrazione completata");
            return "redirect:/login";
        } catch (RegistrazioneException exception) {
            form.setPassword("");
            model.addAttribute("errore", exception.getMessage());
            model.addAttribute("campoErrore", exception.getCampo());
            return REGISTRATION_VIEW;
        }
    }
}
