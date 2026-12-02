package it.unisa.c16.raduna.service;

import it.unisa.c16.raduna.domain.CredenzialiUtente;
import it.unisa.c16.raduna.storage.UtenteDao;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UtenteUserDetailsService implements UserDetailsService {

    private final UtenteDao utenteDao;

    public UtenteUserDetailsService(UtenteDao utenteDao) {
        this.utenteDao = utenteDao;
    }

    @Override
    public UserDetails loadUserByUsername(String email) {
        if (email == null || email.isBlank()) {
            throw new UsernameNotFoundException("Credenziali non valide.");
        }

        CredenzialiUtente credentials = utenteDao.findCredentialsByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Credenziali non valide."));
        String role = switch (credentials.tipoUtente()) {
            case "PUBBLICO_AMMINISTRATORE" -> "PUBBLICO_AMMINISTRATORE";
            case "VOLONTARIO" -> "VOLONTARIO";
            default -> throw new UsernameNotFoundException("Credenziali non valide.");
        };

        return User.withUsername(credentials.email())
                .password(credentials.passwordHash())
                .roles(role)
                .build();
    }
}
