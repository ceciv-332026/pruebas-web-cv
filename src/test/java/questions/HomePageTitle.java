package questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.WebElementQuestion;
import org.openqa.selenium.WebDriver;
import net.serenitybdd.core.Serenity;

public class HomePageTitle implements Question<String> {

    @Override
    public String answeredBy(Actor actor) {

        WebDriver driver = Serenity.getDriver();
        return driver.getTitle();
    }

    public static HomePageTitle value() {
        return new HomePageTitle();
    }
}
