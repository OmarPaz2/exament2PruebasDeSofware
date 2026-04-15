package edu.pe.cibertec.screenplay.tasks;

import edu.pe.cibertec.screenplay.ui.CarritoPage;
import edu.pe.cibertec.screenplay.ui.BusquedaPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.containsText;

public class AgregarAlCarrito implements Task {

    private final String productName;
   private final boolean enterCart;

    public AgregarAlCarrito(String productName, boolean enterCart) {
        this.productName = productName;
        this.enterCart = enterCart;
    }


    public static Performable productToAdd(String product){
        return Task.where("{0} locates product "+product,new AgregarAlCarrito(product,false));
    }

    public static Performable addedProduct(String product){
        return Task.where("{0} added the product "+product,new AgregarAlCarrito(product,true));
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
       actor.attemptsTo(
               Open.url(BusquedaPage.URL),
               Click.on(CarritoPage.ADD_TO_CART_BUTTON.of(productName)),
               WaitUntil.the(CarritoPage.CART_TOTAL_ITEMS, containsText("item")).forNoMoreThan(10).seconds()
       );

       if(enterCart){
           actor.attemptsTo(Click.on(CarritoPage.CART_NAV_LINK));
       }
    }
}
