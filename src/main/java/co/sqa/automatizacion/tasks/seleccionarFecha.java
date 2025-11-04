package co.sqa.automatizacion.tasks;

import co.sqa.automatizacion.ui.fechasPages;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.JavaScriptClick;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.Tasks;

public class seleccionarFecha implements Task {

    private final String dia;
    private final String mes;
    private final String ano;

    public seleccionarFecha(String dia, String mes, String ano) {
        this.dia = dia;
        this.mes = mes;
        this.ano = ano;
    }

    public static seleccionarFecha en(String dia, String mes, String ano) {
        return Tasks.instrumented(seleccionarFecha.class, dia, mes, ano);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        // Asumimos que el calendario ya está abierto
        // Navegar hasta mes/año deseado (solo avance con NEXT en este ejemplo)
        int attempts = 0;
        while (attempts < 24) { // límite para evitar bucles infinitos
            String mesMostrado = Text.of(fechasPages.MES).answeredBy(actor);
            String anoMostrado = Text.of(fechasPages.ANO).answeredBy(actor);
            if (mesMostrado.equalsIgnoreCase(this.mes) && anoMostrado.equals(this.ano)) {
                break;
            }
            actor.attemptsTo(Click.on(fechasPages.BOTON_NEXT));
            attempts++;
        }

        // Seleccionar día
        actor.attemptsTo(JavaScriptClick.on(fechasPages.DIA(this.dia)));
    }
}
