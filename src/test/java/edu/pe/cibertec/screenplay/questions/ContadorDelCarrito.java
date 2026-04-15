package edu.pe.cibertec.screenplay.questions;

import edu.pe.cibertec.screenplay.ui.CarritoPage;
import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Question;

import java.util.List;
import java.util.stream.Collectors;

public class ContadorDelCarrito {

    public static Question<String> cartQuantityValue(){
        return actor -> {
            CarritoPage.CART_TOTAL_ITEMS.resolveFor(actor).waitUntilVisible();
            return CarritoPage.CART_TOTAL_ITEMS.resolveFor(actor).getText();
        };
    }

    public static Question<List<String>> productsCart(){
        return actor ->
                CarritoPage.PRODUCTS_CART.resolveAllFor(actor)
                        .stream()
                        .map(WebElementFacade::getText)
                        .collect(Collectors.toList());
    }
}
