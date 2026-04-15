package edu.pe.cibertec.screenplay.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class BusquedaPage {
public static final String URL = "https://naveenautomationlabs.com/opencart/index.php?route=common/home";

public static final Target SEARCH_INPUT= Target.the("search").located(By.cssSelector("#search input"));
public static final Target SEARCH_BUTTON = Target.the("search button").located(By.cssSelector("#search button"));
}
