package co.sqa.automatizacion.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class fechasPages {

    public static final Target IFRAME_CALENDARIO = Target.the("iframe del calendario")
            .located(By.cssSelector(".demo-frame"));

    public static final Target CAMPO_FECHA = Target.the("campo de fecha")
            .located(By.id("datepicker"));

    public static final Target CALENDARIO = Target.the("calendario emergente")
            .located(By.id("ui-datepicker-div"));

    public static final Target BOTON_NEXT = Target.the("botón siguiente")
            .located(By.cssSelector(".ui-datepicker-next"));

    public static final Target BOTON_PREV = Target.the("botón anterior")
            .located(By.cssSelector(".ui-datepicker-prev"));

    public static final Target MES = Target.the("mes mostrado")
            .located(By.cssSelector(".ui-datepicker-month"));

    public static final Target ANO = Target.the("año mostrado")
            .located(By.cssSelector(".ui-datepicker-year"));

    public static Target DIA(String dia) {
        return Target.the("día " + dia)
                .located(By.xpath("//a[text()='" + dia + "']"));
    }

}
