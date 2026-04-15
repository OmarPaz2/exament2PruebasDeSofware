package edu.pe.cibertec.stepdefinitions;

import edu.pe.cibertec.screenplay.questions.AccountVisible;
import edu.pe.cibertec.screenplay.questions.ErrorMessageLogin;
import edu.pe.cibertec.screenplay.tasks.IniciarSesionComo;
import edu.pe.cibertec.screenplay.ui.LoginPage;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Managed;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Open;
import org.openqa.selenium.WebDriver;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.*;

public class LoginStepDefinitions {

    @Managed
    WebDriver webDriver;

    private Actor user;

    @Before
    public void setUp(){
        user = Actor.named("User").whoCan(BrowseTheWeb.with(webDriver));
        webDriver.manage().deleteAllCookies();
    }

    @Given("the user navigates to the login page")
    public void user_navigates_to_the_login_page(){
        user.attemptsTo(Open.url(LoginPage.URL));
    }
    @When("the user enters email {string} and password {string}")
    public void user_enters_email_and_password(String email, String password){
        user.attemptsTo(IniciarSesionComo.withLoginData(email,password));
    }

    @And("clicks on the login button")
    public void clicks_on_the_login_buttom(){
        user.attemptsTo(Click.on(LoginPage.LOGIN_BUTTOM));
    }

    @Then("the user should see the option {string} in the menu on the right")
    public void user_should_see_the_option_in_the_menu_on_the_right(String optionName){
        user.should(seeThat(
                AccountVisible.isDisplayed(),
                equalTo(optionName)
        ));
    }

    @Then("the user should see the message in the login {string}")
    public void user_should_see_the_message_in_the_login(String message){
      user.should(seeThat(
              ErrorMessageLogin.isDisplayed(),
              containsString(message)

      ));
    }
}
