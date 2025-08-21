package co.com.certificacion.tasks;

import co.com.certificacion.userinterfaces.CartPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;

public class ProcedToCheckout implements Task {

    public static ProcedToCheckout now(){
        return Tasks.instrumented(ProcedToCheckout.class);
    }
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(CartPage.CHECKOUT_BUTTON)
        );

    }
}
