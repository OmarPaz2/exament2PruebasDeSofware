package edu.pe.cibertec.stepdefinitions;

import edu.pe.cibertec.screenplay.questions.ContadorDelCarrito;
import edu.pe.cibertec.screenplay.tasks.AgregarAlCarrito;
import edu.pe.cibertec.screenplay.ui.CarritoPage;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Managed;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import org.openqa.selenium.WebDriver;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.CoreMatchers.containsString;
import static org.hamcrest.CoreMatchers.hasItem;

public class CarritoStepDefinitions {

    @Managed
    private WebDriver webDriver;

    private Actor user;

    @Before
    public void setUp(){
        OnStage.setTheStage(new OnlineCast());
        user = Actor.named("User").whoCan(BrowseTheWeb.with(webDriver));
        webDriver.manage().deleteAllCookies();

    }

    @When("the user adds the product {string} to the cart")
    public void user_adds_the_product_to_the_cart(String product){
        user.attemptsTo(AgregarAlCarrito.productToAdd(product));
    }

    @And("navigates to the cart")
    public void navigates_to_the_cart(){
        user.attemptsTo(Click.on(CarritoPage.CART_NAV_LINK));
    }

    @Then("the cart should show {string}")
    public void cart_should_show(String quantity){
        user.should(seeThat(
               "displayed quantity in cart",
                ContadorDelCarrito.cartQuantityValue(),
               containsString(quantity)
       ));
    }

    @Then("the user should see the product {string} in the cart list")
    public void user_should_see_the_product_in_the_cart_list(String product){
        user.should(seeThat(
                "List products in the cart",
                ContadorDelCarrito.productsCart(),
                hasItem(product)
        ));
    }
}
