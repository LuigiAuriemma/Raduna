package it.unisa.c16.raduna.control;

import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

public interface GestioneIAControl {

    String mostraChatbot(ChatbotForm form, Model model);

    String inviaDomanda(
            ChatbotForm form,
            BindingResult bindingResult,
            Model model);
}
