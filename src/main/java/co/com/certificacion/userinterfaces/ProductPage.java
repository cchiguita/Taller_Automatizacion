package co.com.certificacion.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.annotations.findby.By;

public class ProductPage {

    public static final Target ADD_TO_CART_BUTTON = Target.the("botton_agregar").locatedBy("//button[contains(@id,'add-to-cart')]");
    public static final Target CART_ICON = Target.the("icono_carrito").located(By.cssSelector("[data-test='shopping-cart-link']"));
}
