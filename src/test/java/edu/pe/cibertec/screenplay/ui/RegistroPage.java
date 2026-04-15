package edu.pe.cibertec.screenplay.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class RegistroPage {
    public static final String URL = "https://naveenautomationlabs.com/opencart/index.php?route=account/register";

    public static final Target FIRSTNAME_FIELD = Target.the("firstname").located(By.id("input-firstname"));
    public static final Target LASTNAME_FIELD = Target.the("lastname").located(By.id("input-lastname"));
    public static final Target EMAIL_FIELD = Target.the("email").located(By.id("input-email"));
    public static final Target TELEPHONE_FIELD = Target.the("telephone").located(By.id("input-telephone"));
    public static final Target PASSWORD_FIELD = Target.the("password").located(By.id("input-password"));
    public static final Target VERIFY_PASSWORD_FIELD = Target.the("verify password").located(By.id("input-confirm"));
    public static final Target PRIVACY_POLICY_CHECKBOX = Target.the("privacy policy").located(By.name("agree"));
    public static final Target REGISTER_BUTTOM = Target.the("register").located(By.xpath("//input[@value='Continue']"));

    public static final Target ERROR_MESSAGE = Target.the("error message").located(By.cssSelector(".alert.alert-danger"));


}
