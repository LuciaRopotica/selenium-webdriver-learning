import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import static org.junit.jupiter.api.Assertions.*;

public class LoginLogoutTest {

    private static final String PASSWORD = "Password123!";

    private WebDriver driver;
    private LoginPage login;

    @BeforeEach
    void setUp() {

        ChromeOptions options = new ChromeOptions();

        if (System.getenv("CI") != null) {
            options.addArguments("--headless=new");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
        }

        driver = new ChromeDriver(options);

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
        login = new LoginPage(driver);
        login.open();
    }

    @AfterEach
    void tearDown() {
        if (driver != null)
            driver.quit();
    }

    @Test
    void validLoginRedirectsToShop() {
        login.loginAs("standard_user", PASSWORD);

        login.waitForUrlContaining("shop.html");
        login.waitForUserMenu();
        assertTrue(login.isLoggedIn());

    }

    @ParameterizedTest(name = "[{index}] user=''{0}'' password=''{1}''->{2}")
    @CsvSource({
            "standard_user, wrong-password, 'Username and password do not match any user in this service'",
            "nobody ,       Password123!,  'Username and password do not match any user in this service'",
            "locked_user,    Password123!, 'Sorry, this user has been locked out.'",
            "'',             Password123!, 'Username is required'",
            "standard_user,  '',           'Password is required'"
    })
    void invalidLoginShowsError(String username, String password, String expectedError) {
        login.loginAs(username, password);
        assertEquals(expectedError, login.getErrorMessage());
        assertTrue(login.getCurrentUrl().contains("login.html"));
        assertFalse(login.isLoggedIn());
    }

    @Test
    void logoutReturnsToLoginWithMessage() {
        login.loginAs("standard_user", PASSWORD);
        login.waitForUrlContaining("shop.html");

        login.logout();

        login.waitForUrlContaining("login.html");
        assertEquals("You have been logged out.", login.getInfoMessage() );
        assertTrue(login.isLoggedOutHeaderShown());
        assertFalse(login.isLoggedIn());
    }

}

