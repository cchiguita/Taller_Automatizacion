package co.com.certificacion.tasks;

import co.com.certificacion.userinterfaces.SelectProductsPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;

public class AddProducts implements Task {

    public static AddProducts toCart(){
        return Tasks.instrumented(AddProducts.class);
    }
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(SelectProductsPage.BIKELIGHT),
                Click.on(SelectProductsPage.ALLTHINGS),
                Click.on(SelectProductsPage.FLEECEJACKET)
        );

    }
}
