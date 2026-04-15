package edu.pe.cibertec.screenplay.tasks;

import edu.pe.cibertec.screenplay.ui.RegistroPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Open;

public class RegistrarseComo implements Task {

    private final String firstName;
    private final String lastName;
    private final String email;
    private final String phone;
    private final String password;


    public RegistrarseComo(String firstName, String lastName, String email, String phone, String password) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.password = password;
    }

    public static Performable withRegistrationData(String firstName, String lastName, String email, String phone, String password){
        return Task.where("{0} registers with email: " + email, new RegistrarseComo(firstName, lastName, email, phone, password));
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
       actor.attemptsTo(
               Open.url(RegistroPage.URL),
               Enter.theValue(firstName).into(RegistroPage.FIRSTNAME_FIELD),
               Enter.theValue(lastName).into(RegistroPage.LASTNAME_FIELD),
               Enter.theValue(email).into(RegistroPage.EMAIL_FIELD),
               Enter.theValue(phone).into(RegistroPage.TELEPHONE_FIELD),
               Enter.theValue(password).into(RegistroPage.PASSWORD_FIELD),
               Enter.theValue(password).into(RegistroPage.VERIFY_PASSWORD_FIELD)


       );

    }


}
