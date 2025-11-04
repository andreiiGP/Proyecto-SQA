package co.sqa.automatizacion.interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import static co.sqa.automatizacion.ui.fechasPages.IFRAME_CALENDARIO;

public class CambiarAlIframe implements Interaction {
    @Override
    public <T extends Actor> void performAs(T actor) {
        WebDriver driver = BrowseTheWeb.as(actor).getDriver();
        WebElement iframe = IFRAME_CALENDARIO.resolveFor(actor);
        driver.switchTo().frame(iframe);
    }

    public static CambiarAlIframe enLaPagina() {
        return new CambiarAlIframe();
    }
}
