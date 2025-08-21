package co.com.certificacion.stepdefinitions;

import co.com.certificacion.questions.TheConfirmationMessage;
import co.com.certificacion.tasks.*;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.thucydides.core.annotations.Managed;
import org.openqa.selenium.WebDriver;
import static net.serenitybdd.screenplay.GivenWhenThen.*;
import static org.hamcrest.CoreMatchers.equalTo;

public class SaucedemoStepDefinitions {

    @Managed(driver = "chrome")
    WebDriver driver;

    @Before
    public void setStage(){
        OnStage.setTheStage(new OnlineCast());
        OnStage.theActorCalled("cristian").can(BrowseTheWeb.with(driver));
    }

    @Given("the user accesses the website")
    public void the_user_accesses_the_website() {
        OnStage.theActorInTheSpotlight().wasAbleTo(
                Open.url("https://www.saucedemo.com")
        );

    }
    @When("The user logs in using the data from Excel.")
    public void the_user_logs_in_using_the_data_from_excel() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Login.fromExcel(1)

        );

    }
    @When("add {string} to cart")
    public void add_to_cart(String string) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                AddProducts.toCart()
        );

    }
    @When("go to shopping cart")
    public void go_to_shopping_cart() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                GoToCart.now()
        );

    }
    @When("proceed to checkout")
    public void proceed_to_checkout() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                ProcedToCheckout.now()
        );

    }
    @When("complete the purchase form")
    public void complete_the_purchase_form() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                CompletePurchaseForm.fromExcel("src/test/resources/data/datosCompra.xlsx","Hoja1")

        );

    }
    @When("confirm the order")
    public void confirm_the_order() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                ConfirmOrder.now()
        );

    }
    @Then("validates the message {string}")
    public void validates_the_message(String mensajeEsperado) {
        OnStage.theActorInTheSpotlight().should(
                seeThat(TheConfirmationMessage.text(), equalTo(mensajeEsperado))
        );

    }

}
