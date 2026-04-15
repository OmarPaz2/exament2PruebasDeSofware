package edu.pe.cibertec.stepdefinitions;

import edu.pe.cibertec.screenplay.questions.ResultadosDeBusqueda;
import edu.pe.cibertec.screenplay.tasks.BuscarProducto;
import edu.pe.cibertec.screenplay.ui.BusquedaPage;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Managed;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Open;
import org.openqa.selenium.WebDriver;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.CoreMatchers.*;

public class BusquedaStepDefinitions {
    @Managed
    WebDriver webDriver;

    private Actor user;

    @Before
    public void setUp(){
        user = Actor.named("User").whoCan(BrowseTheWeb.with(webDriver));
    }

    @Given("the user is on the OpenCart home page")
    public void user_is_on_the_OpenCart_home_page(){
        user.attemptsTo(Open.url(BusquedaPage.URL));
    }

    @When("the user searches for the product {string}")
    public void user_searches_for_the_product(String product){
       user.attemptsTo(BuscarProducto.withProductName(product));
    }
    @Then("the user should see at least one result with the name {string}")
    public void user_should_see_at_least_one_result_with_the_name(String product){
        user.should(seeThat(
                "Product list based on search",
                ResultadosDeBusqueda.isDisplayed(),
                hasItem(containsString(product))
        ));
    }

    @Then("the user should see the Message {string}")
    public void user_should_see_the_message(String message){
      user.should(seeThat(
              "Product not found message",
              ResultadosDeBusqueda.messageDisplayed(),
              equalTo(message)
      ));
    }
}
