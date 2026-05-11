package questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.thucydides.core.webdriver.ThucydidesWebDriverSupport;

public class DocumentationPageTitle implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {

        String currentUrl = ThucydidesWebDriverSupport.getDriver().getCurrentUrl();

        return currentUrl.contains("documentation");
    }

    public static DocumentationPageTitle isVisible() {
        return new DocumentationPageTitle();
    }
}