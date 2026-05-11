package userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class SeleniumHomePage {

    public static final Target DOCUMENTATION_MENU =
            Target.the("Menu Documentation")
                    .located(
                            By.xpath("//a[contains(@href,'documentation')]")
                    );
}