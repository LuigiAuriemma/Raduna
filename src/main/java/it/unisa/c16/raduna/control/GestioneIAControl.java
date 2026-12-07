package it.unisa.c16.raduna.control;

import jakarta.servlet.http.HttpSession;
import org.springframework.security.core.Authentication;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

public interface GestioneIAControl {

    String mostraChatbot(
            ChatbotForm form,
            Model model,
            HttpSession session,
            Authentication authentication);

    String inviaDomanda(
            ChatbotForm form,
            BindingResult bindingResult,
            Model model,
            HttpSession session,
            Authentication authentication);
}
