package edu.pe.cibertec.screenplay.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class LoginPage {
    public static final String URL="https://naveenautomationlabs.com/opencart/index.php?route=account/login";

    public static final Target EMAIL_FIELD = Target.the("email").located(By.id("input-email"));
    public static final Target PASSWORD_FIELD = Target.the("password").located(By.id("input-password"));

    public static final Target LOGIN_BUTTOM = Target.the("login buttom").located(By.cssSelector("input[value='Login']"));

    public static final Target ERROR_MESSAGE = Target.the("error message").located(By.xpath("//div[contains(@class, 'alert-danger')]"));
}
