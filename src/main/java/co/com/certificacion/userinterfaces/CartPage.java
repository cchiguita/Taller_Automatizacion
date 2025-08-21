package co.com.certificacion.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.annotations.findby.By;

public class CartPage {

    public static final Target CHECKOUT_BUTTON = Target.the("button_checkout").located(By.id("checkout"));
}
