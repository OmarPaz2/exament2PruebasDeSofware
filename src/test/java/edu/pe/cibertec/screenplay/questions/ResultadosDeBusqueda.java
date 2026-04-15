package edu.pe.cibertec.screenplay.questions;

import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

import java.util.List;
import java.util.stream.Collectors;

public class ResultadosDeBusqueda {

    public static final Target PRODUCT_RESULTS = Target.the("títulos de productos").locatedBy(".product-layout h4 a");


    public static Question<List<String>> isDisplayed(){
        return actor -> PRODUCT_RESULTS.resolveAllFor(actor)
                .stream()
                .map(WebElementFacade::getText)
                .collect(Collectors.toList());
    }

    public static final Target NO_RESULTS_MESSAGE = Target.the("message no product")
            .located(By.xpath("//*[@id=\"content\"]/p[2]"));

    public static Question<String> messageDisplayed(){
        return actor -> {
            NO_RESULTS_MESSAGE.resolveFor(actor).waitUntilVisible();
            return  NO_RESULTS_MESSAGE.resolveFor(actor).getText();
        };
    }
}
