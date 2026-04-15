package edu.pe.cibertec.screenplay.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class AccountVisible {
    public static final Target EDITACCOUNT_NAVLINK =Target.the("edit account").located(By.xpath("//a[normalize-space()='Edit Account']"));

    public static Question<String> isDisplayed(){
        return actor -> {
            EDITACCOUNT_NAVLINK.resolveFor(actor).waitUntilVisible();
            return  EDITACCOUNT_NAVLINK.resolveFor(actor).getText();
        };
    }

}
