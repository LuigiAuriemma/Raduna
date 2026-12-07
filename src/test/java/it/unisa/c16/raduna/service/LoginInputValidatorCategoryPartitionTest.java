package it.unisa.c16.raduna.service;

import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LoginInputValidatorCategoryPartitionTest {

    @Test
    @DisplayName("TC_GPR_11 rifiuta una password che contiene spazi")
    void tcGpr11PasswordConSpazi() {
        LoginInputValidator validator = new LoginInputValidator();

        assertThrows(
                LoginInputException.class,
                () -> validator.validate("mario.rossi@gmail.com", "Password 123!"));
    }
}
