import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    private static final String URL = "https://auto-test-site.vercel.app/login.html";

    private final By username = By.id("username");
    private final By password = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By errorBox = By.id("login-error");
    private final By errorMessage = By.id("login-error-message");
    private final By infoBox = By.id("login-info");
    private final By userMenuButton = By.id("user-menu-button");
    private final By logoutLink = By.id("logout-link");
    private final By headerLogin = By.id("login-title");

    private final WebDriver driver;
    private final WebDriverWait wait;


    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open() {driver.get(URL); }

    public void loginAs(String user, String pass) {
        driver.findElement(username).clear();
        driver.findElement(username).sendKeys(user);
        driver.findElement(password).sendKeys(pass);
        driver.findElement(loginButton).click();
    }

    public void logout() {
        wait.until(ExpectedConditions.elementToBeClickable(userMenuButton)).click();
        wait.until(ExpectedConditions.elementToBeClickable(logoutLink)).click();
    }

    public String getErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage)).getText();

    }

    public boolean isErrorVisible() {return driver.findElement(errorBox).isDisplayed();

    }

    public String getInfoMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(infoBox)).getText();

    }

    public void waitForUrlContaining(String fragment) { wait.until(ExpectedConditions.urlContains(fragment));}

    public boolean isLoggedIn() { return !driver.findElements(userMenuButton).isEmpty(); }

    public boolean isLoggedOutHeaderShown() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(headerLogin)).isDisplayed();
    }

    public void waitForUserMenu() { wait.until(ExpectedConditions.visibilityOfElementLocated(userMenuButton));}

   public String getCurrentUrl() {return driver.getCurrentUrl();}


}


