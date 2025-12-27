package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;

public class LoginPage {

    WebDriver driver;

    @FindBy(id = "email")
    WebElement txt_email;

    @FindBy(id = "pass")
    WebElement txt_password;

    @FindBy(name = "login")
    WebElement btn_login;

    @FindBy(css = "div._9ay7")
    WebElement invalidMsg;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void login(String email, String password) {
        txt_email.clear();
        txt_email.sendKeys(email);
        txt_password.clear();
        txt_password.sendKeys(password);
        btn_login.click();
    }

    public String getErrorMessage() {
        return invalidMsg.getText();
    }
}
