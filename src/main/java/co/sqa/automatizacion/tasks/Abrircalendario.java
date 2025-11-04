package co.sqa.automatizacion.tasks;

import co.sqa.automatizacion.interactions.CambiarAlIframe;
import co.sqa.automatizacion.ui.fechasPages;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.Tasks;
public class Abrircalendario implements Task {

    public static Abrircalendario enCampoFecha() {
        return Tasks.instrumented(Abrircalendario.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                CambiarAlIframe.enLaPagina(),
                Click.on(fechasPages.CAMPO_FECHA)
        );
    }

}
