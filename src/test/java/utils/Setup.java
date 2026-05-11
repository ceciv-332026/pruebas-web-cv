package utils;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Setup {

    public static void configureDriver() {

        WebDriverManager.chromedriver().setup();
    }
}