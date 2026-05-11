package stepdefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.en.*;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;

import net.thucydides.core.webdriver.ThucydidesWebDriverSupport;

import questions.DocumentationPageTitle;
import questions.HomePageTitle;

import tasks.NavigateToDocumentation;
import tasks.OpenHomePage;

import utils.Setup;

import static org.assertj.core.api.Assertions.assertThat;

public class NavigationStepDefinitions {

    Actor usuario;

    @Before
    public void setup() {

        Setup.configureDriver();

        usuario = Actor.named("QA Automation");

        usuario.can(
                BrowseTheWeb.with(
                        ThucydidesWebDriverSupport.getDriver()
                )
        );
    }

    @Given("el usuario abre la pagina principal de Selenium")
    public void abrirPaginaPrincipal() {

        usuario.attemptsTo(
                OpenHomePage.browser()
        );
    }

    @When("la pagina termina de cargar")
    public void paginaCargaCorrectamente() {

    }

    @Then("debe visualizar el titulo esperado")
    public void validarTituloHome() {

        String titulo = HomePageTitle.value().answeredBy(usuario);

        assertThat(titulo)
                .contains("Selenium");
    }

    @Given("el usuario se encuentra en la pagina principal de Selenium")
    public void usuarioEnPaginaPrincipal() {

        usuario.attemptsTo(
                OpenHomePage.browser()
        );
    }

    @When("navega hacia la seccion Documentation")
    public void navegarDocumentation() {

        usuario.attemptsTo(
                NavigateToDocumentation.section()
        );
    }

    @Then("debe visualizar la pagina Documentation")
    public void validarPaginaDocumentation() {

        boolean ok = DocumentationPageTitle.isVisible().answeredBy(usuario);

        assertThat(ok).isTrue();

    }
}