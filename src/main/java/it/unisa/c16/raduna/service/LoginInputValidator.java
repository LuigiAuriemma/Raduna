package it.unisa.c16.raduna.service;

import java.util.regex.Pattern;
import org.springframework.stereotype.Service;

@Service
public class LoginInputValidator {

    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$");
    private static final Pattern PASSWORD_PATTERN = Pattern.compile("^\\S+$");
    private static final int MIN_EMAIL_LENGTH = 6;
    private static final int MAX_EMAIL_LENGTH = 254;
    private static final int MIN_PASSWORD_LENGTH = 8;
    private static final int MAX_PASSWORD_LENGTH = 64;

    public void validate(String email, String password) {
        if ((email == null || email.isBlank())
                && (password == null || password.isEmpty())) {
            return;
        }
        validateEmail(email);
        validatePassword(password);
    }

    private void validateEmail(String email) {
        if (email == null || email.isBlank()) {
            throw new LoginInputException("emailObbligatoria");
        }
        if (email.length() < MIN_EMAIL_LENGTH || email.length() > MAX_EMAIL_LENGTH) {
            throw new LoginInputException("emailLunghezza");
        }
        if (!EMAIL_PATTERN.matcher(email).matches()) {
            throw new LoginInputException("emailFormato");
        }
    }

    private void validatePassword(String password) {
        if (password == null || password.isEmpty()) {
            throw new LoginInputException("passwordObbligatoria");
        }
        if (password.length() < MIN_PASSWORD_LENGTH
                || password.length() > MAX_PASSWORD_LENGTH) {
            throw new LoginInputException("passwordLunghezza");
        }
        if (!PASSWORD_PATTERN.matcher(password).matches()) {
            throw new LoginInputException("passwordFormato");
        }
    }
}
