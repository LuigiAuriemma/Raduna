package it.unisa.c16.raduna.control;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeControl {

    @GetMapping("/")
    public String mostraHome() {
        return "home";
    }
}
