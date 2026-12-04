package it.unisa.c16.raduna.control;

import org.springframework.security.web.authentication.logout.SimpleUrlLogoutSuccessHandler;
import org.springframework.stereotype.Component;

@Component
public class LogoutControl extends SimpleUrlLogoutSuccessHandler {

    public LogoutControl() {
        setDefaultTargetUrl("/login?logout");
        setAlwaysUseDefaultTargetUrl(true);
    }
}
