package edu.pe.cibertec.screenplay.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class CarritoPage {

    public static final Target ADD_TO_CART_BUTTON = Target.the("add to cart for {0}")
            .locatedBy("//h4/a[text()='{0}']/ancestor::div[contains(@class,'product-layout')]//button[contains(@onclick,'cart.add')]");


    public static final Target CART_TOTAL_ITEMS = Target.the("total items in the cart").located(By.id("cart-total"));


    public static final Target CART_NAV_LINK = Target.the("cart link in the top menu")
            .locatedBy("#top-links a[title='Shopping Cart']");


    public static final Target PRODUCTS_CART = Target.the("products in the cart table")
            .located(By.xpath("//div[@id='content']//table//tbody//tr//td[2]//a"));
}
