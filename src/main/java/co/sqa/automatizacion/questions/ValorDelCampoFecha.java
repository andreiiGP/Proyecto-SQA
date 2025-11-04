package co.sqa.automatizacion.questions;

import co.sqa.automatizacion.ui.fechasPages;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class ValorDelCampoFecha implements Question<String> {

    @Override
    public String answeredBy(Actor actor) {
        return fechasPages.CAMPO_FECHA.resolveFor(actor).getValue();
    }

    public static ValorDelCampoFecha mostrado() {
        return new ValorDelCampoFecha();
    }
}
