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

        CredenzialiUtente credenziali = utenteDao.findCredentialsByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Utente non trovato"));
        String authority = switch (credenziali.tipoUtente()) {
            case "VOLONTARIO" -> "ROLE_VOLONTARIO";
            case "PUBBLICO_AMMINISTRATORE" -> "ROLE_PUBBLICO_AMMINISTRATORE";
            default -> throw new IllegalStateException("Tipo utente non supportato");
        };
        return User.withUsername(credenziali.email())
                .password(credenziali.passwordHash())
                .authorities(authority)
                .build();
    }
}
