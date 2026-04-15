package edu.pe.cibertec.screenplay.questions;

import edu.pe.cibertec.screenplay.ui.RegistroPage;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;


public class RegistrationMessage {

    public static final Target SUCCESS_MESSAGE = Target.the("success message").located(By.xpath("//*[@id=\"content\"]/h1"));

    public static Question<String> displayed(){
        return actor -> {
            SUCCESS_MESSAGE.resolveFor(actor).waitUntilVisible();

            if(RegistroPage.ERROR_MESSAGE.resolveFor(actor).isVisible()){
                return RegistroPage.ERROR_MESSAGE.resolveFor(actor).getText();
            }

                return SUCCESS_MESSAGE.resolveFor(actor).getText();

        };
    }
}
