# Automatización de Pruebas Web con Serenity BDD + Screenplay + Cucumber

## Descripción del Proyecto

Este proyecto tiene como objetivo automatizar casos de prueba funcionales de interfaz de usuario (UI) sobre la aplicación web pública:

- https://selenium.dev

La automatización se desarrollará utilizando:

- **Lenguaje:** Java
- **Framework de Automatización:** Serenity BDD
- **Patrón de Diseño:** Screenplay Pattern
- **BDD:** Cucumber
- **Gestión de Dependencias:** Maven

---

# Casos de Prueba Automatizados

## Caso de Prueba 1
### Objetivo
Validar que la página principal de Selenium carga correctamente y muestra el título esperado.

### Flujo
- Abrir el navegador.
- Navegar a `https://selenium.dev`
- Verificar que el título de la página sea el esperado.

## Caso de Prueba 2

### Objetivo
Verificar que la navegación al apartado de "Documentation" funciona correctamente y carga la página esperada.

### Flujo del Caso de Prueba
- Abrir el navegador web.
- Navegar a `https://selenium.dev`
- Seleccionar la opción `Documentation`.
- Validar que la página de documentación se cargue correctamente.

## Arquitectura del Proyecto

La solución será implementada utilizando el patrón **Screenplay**, el cual permite:

- Alta mantenibilidad
- Reutilización de componentes
- Escalabilidad
- Separación clara de responsabilidades

---

# Estructura del Proyecto

```text
serenity-selenium-ui/
¦
+-- pom.xml
+-- serenity.conf
¦
+-- src
¦   +-- test
¦   ¦   +-- java
¦   ¦   ¦       +-- runners
¦   ¦   ¦       ¦   +-- NavigationTest.java
¦   ¦   ¦       ¦
¦   ¦   ¦       +-- stepdefinitions
¦   ¦   ¦       ¦   +-- NavigationStepDefinitions.java
¦   ¦   ¦       ¦
¦   ¦   ¦       +-- tasks
¦   ¦   ¦       ¦   +-- OpenHomePage.java
¦   ¦   ¦       ¦   +-- NavigateToDocumentation.java
¦   ¦   ¦       ¦
¦   ¦   ¦       +-- questions
¦   ¦   ¦       ¦   +-- HomePageTitle.java
¦   ¦   ¦       ¦   +-- DocumentationPageTitle.java
¦   ¦   ¦       ¦
¦   ¦   ¦       +-- userinterfaces
¦   ¦   ¦       ¦   +-- SeleniumHomePage.java
¦   ¦   ¦       ¦
¦   ¦   ¦       +-- utils
¦   ¦   ¦           +-- Setup.java
¦   ¦   ¦
¦   ¦   +-- resources
¦   ¦       +-- features
¦   ¦       ¦   +-- navigation.feature
¦   ¦       ¦
¦   ¦       +-- webdriver
¦   ¦
+-- target




```


--
# Tecnologías Utilizadas

| Tecnología | Descripción |
|------------|-------------|
| Java | Lenguaje principal |
| Serenity BDD | Framework de automatización |
| Cucumber | Framework BDD |
| Screenplay Pattern | Patrón de diseño |
| Selenium WebDriver | Automatización de navegador |
| Maven | Gestión de dependencias |

---

## Requisitos Previos

Antes de ejecutar el proyecto, instalar:

- Java JDK 11 o superior
- Maven
- Google Chrome
- ChromeDriver compatible

---
# Ejecución de las Pruebas

#### Maven
```json
$ mvn clean verify
```
#### Gradle
```json
$ gradlew clean test
```
---

# Reportes

Serenity BDD generará reportes automáticos al finalizar la ejecución.

Ubicación del reporte:

```text
file:///.../target/site/serenity/index.html
```

El reporte incluirá:

- Resultados de ejecución
- Evidencias
- Capturas de pantalla
- Estado de escenarios
- Métricas de pruebas

---

# Buenas Prácticas Implementadas

- Uso del patrón Screenplay
- Escenarios definidos en Gherkin
- Separación de responsabilidades
- Código reutilizable
- Automatización escalable y mantenible

---

# Autor

Proyecto de automatización desarrollado para validación funcional web utilizando Serenity BDD, Cucumber y Screenplay Pattern.

