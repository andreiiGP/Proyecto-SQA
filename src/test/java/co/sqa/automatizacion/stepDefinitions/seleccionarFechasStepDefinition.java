package co.sqa.automatizacion.stepDefinitions;

import co.sqa.automatizacion.questions.ValorDelCampoFecha;
import co.sqa.automatizacion.tasks.Abrircalendario;
import co.sqa.automatizacion.ui.fechasPages;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.is;
import co.sqa.automatizacion.tasks.seleccionarFecha;
import static org.hamcrest.Matchers.matchesPattern;


public class seleccionarFechasStepDefinition {

    @Before
    public void setUp() {
        OnStage.setTheStage(new OnlineCast());
        OnStage.theActorCalled("Usuario");
    }


    @Given("que el usuario abre la página del datepicker")
    public void queElUsuarioAbreLaPáginaDelDatepicker() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                net.serenitybdd.screenplay.actions.Open.url("https://jqueryui.com/datepicker/")
        );

    }

    @When("hace clic en el campo de fecha")
    public void haceClicEnElCampoDeFecha() {
        OnStage.theActorInTheSpotlight().attemptsTo(Abrircalendario.enCampoFecha());


    }

    @Then("el calendario emergente debe mostrarse")
    public void elCalendarioEmergenteDebeMostrarse() {
        OnStage.theActorInTheSpotlight().should(
                seeThat("El calendario está visible",
                        actor -> fechasPages.CALENDARIO.resolveFor(actor).isVisible(),
                        is(true))
        );

    }

    @When("selecciona la fecha {string} del mes {string} del año {string}")
    public void seleccionaLaFechaDelMesDelAño(String dia, String mes, String ano) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Abrircalendario.enCampoFecha(),
                seleccionarFecha.en(dia, mes, ano)
        );
    }

    @Then("la fecha seleccionada debe mostrarse en el campo de entrada en el formato {string}")
    public void laFechaSeleccionadaDebeMostrarseEnElCampoDeEntradaEnElFormato(String fechaEsperada) {
        OnStage.theActorInTheSpotlight().should(
                seeThat("el valor del campo de fecha",
                        ValorDelCampoFecha.mostrado(),
                        matchesPattern("\\d{2}/\\d{2}/\\d{4}") // mm/dd/yyyy
                )
        );
    }
}