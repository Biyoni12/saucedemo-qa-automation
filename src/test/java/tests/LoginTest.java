package tests;

import base.BaseTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import pages.LoginPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginTest extends BaseTest {

    @Test
    void validLoginOpensProductsPage() {
        new LoginPage(driver).login("standard_user", "secret_sauce");
        assertTrue(driver.getCurrentUrl().contains("inventory"));
    }

    @ParameterizedTest
    @CsvSource({
            "locked_out_user, secret_sauce, locked out",
            "standard_user, wrong_pass, do not match",
            "'', secret_sauce, Username is required",
            "standard_user, '', Password is required"
    })
    void invalidLoginShowsError(String user, String pass, String message) {
        LoginPage page = new LoginPage(driver);
        page.login(user, pass);
        assertTrue(page.getErrorText().contains(message));
    }
}