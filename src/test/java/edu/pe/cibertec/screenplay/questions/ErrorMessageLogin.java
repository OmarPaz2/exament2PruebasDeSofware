package edu.pe.cibertec.screenplay.questions;

import edu.pe.cibertec.screenplay.ui.LoginPage;
import net.serenitybdd.screenplay.Question;

public class ErrorMessageLogin {

    public static Question<String> isDisplayed(){
        return actor -> {
            LoginPage.ERROR_MESSAGE.resolveFor(actor).waitUntilVisible();
            return LoginPage.ERROR_MESSAGE.resolveFor(actor).getText();
        };
    }
}
