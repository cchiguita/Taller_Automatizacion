package co.com.certificacion.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.annotations.findby.By;

public class SelectProductsPage {

    public static final Target BIKELIGHT =Target.the("bikelight").located(By.id("add-to-cart-sauce-labs-bike-light"));
    public static final Target FLEECEJACKET =Target.the("fleecejacket").located(By.id("add-to-cart-sauce-labs-fleece-jacket"));
    public static final Target ALLTHINGS =Target.the("allthings").located(By.id("add-to-cart-test.allthethings()-t-shirt-(red)"));
}
