package edu.pe.cibertec.screenplay.tasks;

import edu.pe.cibertec.screenplay.ui.BusquedaPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Open;

public class BuscarProducto implements Task {
    public final String productName;


    public BuscarProducto(String productName) {
        this.productName = productName;
    }

    public static Performable withProductName(String product){
        return Task.where("{0} search with product name: " + product, new BuscarProducto(product));
    }
    @Override
    public <T extends Actor> void performAs(T actor) {
      actor.attemptsTo(
              Open.url(BusquedaPage.URL),
              Enter.theValue(productName).into(BusquedaPage.SEARCH_INPUT),
              Click.on(BusquedaPage.SEARCH_BUTTON)

      );
    }
}
