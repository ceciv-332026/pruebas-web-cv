Feature: Navegación en Selenium Dev

  Scenario: Validar carga correcta de la página principal
    Given el usuario abre la pagina principal de Selenium
    When la pagina termina de cargar
    Then debe visualizar el titulo esperado

  Scenario: Validar navegación hacia Documentation
    Given el usuario se encuentra en la pagina principal de Selenium
    When navega hacia la seccion Documentation
    Then debe visualizar la pagina Documentation
