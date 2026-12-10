# FirstSpringApp - Spring MVC and Thymeleaf

**Rana Betül Karahan · Student ID: 72546 · Vistula University**  
Java Programming · Dominik Bielecki · Exercise 16, Task 1

## Project functionality

This application demonstrates two ways of returning an HTTP response with Spring:
a plain text response from a controller method and an HTML page rendered using
Spring MVC and Thymeleaf. It runs with an embedded Tomcat server.

| Request | What the application does |
| --- | --- |
| `GET /` | Returns `Hello Vistula, in my first Spring controller.` directly in the response body. |
| `GET /greeting` | Renders `greeting.html` with the default message `Hello, World!`. |
| `GET /greeting?name=Vistula` | Reads the optional query parameter and renders `Hello, Vistula!`. |
| `GET /images/vistula.png` | Serves the Vistula image from the static resources folder. |

The greeting page also contains a name form, the Vistula image and the student's
name/number. Submitting the form issues a GET request with the name parameter.
The page adapts to narrow screens, and Thymeleaf escapes the supplied name instead
of interpreting it as HTML.

## Feature screenshots

These screenshots were captured directly from the running application.

### 1. Plain text HTTP response

The root route returns the controller's text directly through `@ResponseBody`.

![Plain text response from the root controller](docs/screenshots/01-root-response.png)

### 2. Default greeting, form and static image

Opening `/greeting` without a name renders **Hello, World!** and the Vistula image.

![Default Thymeleaf greeting with the name form and Vistula image](docs/screenshots/02-default-greeting.png)

### 3. Custom name through the form

Submitting the name form renders **Hello, Rana!** using the query parameter.

![Custom greeting after submitting the name form](docs/screenshots/03-custom-greeting.png)

### 4. Escaped user input

HTML supplied as the name is displayed as text instead of being executed.

![HTML input safely displayed as text in the greeting](docs/screenshots/04-escaped-input.png)

### 5. Responsive layout

The same page and form fit a narrow mobile viewport without horizontal scrolling.

![Mobile layout of the greeting page](docs/screenshots/05-mobile-layout.png)

## Technologies and requirements

- JDK 21 or a newer JDK that supports Java 21 compilation.
- Spring Boot 4.2.0, Spring Web MVC, Thymeleaf and Lombok.
- Maven Wrapper 3.10.2 is included. A separate Maven installation is not needed.
- Internet access is needed for the first build to download Maven and dependencies.

The project is packaged as a JAR. Dependency versions and starter names are updated
from the exercise's 2023 screenshots for the stable Spring Boot version used here.
There is no database in Task 1.

## Build, test and run

Clone this repository and open a terminal in its root folder, next to `pom.xml`.

Windows PowerShell:

```powershell
.\mvnw.cmd clean verify
.\mvnw.cmd spring-boot:run
```

Linux/macOS:

```sh
sh mvnw clean verify
sh mvnw spring-boot:run
```

Alternatively, after building:

```sh
java -jar target/first-spring-app-1.0.0.jar
```

Open http://localhost:8080/ and http://localhost:8080/greeting?name=Vistula.
Stop the server with Ctrl+C. Port 8080 must be free. To use another port:

```sh
java -jar target/first-spring-app-1.0.0.jar --server.port=8081
```

In IntelliJ IDEA, open `pom.xml` as a Maven project, select JDK 21, reload Maven,
and run `FirstSpringAppApplication`. Enable annotation processing if the IDE asks
for it for Lombok.

## How it works

`FirstSpringAppApplication` starts Spring Boot and scans the application package.
Spring discovers `HelloController` through its `@Controller` annotation.

The `hello()` method has `@ResponseBody`, so its return value is the actual text
of the HTTP response. The `greeting()` method does not have `@ResponseBody`:
its return value `greeting` is the view name. Thymeleaf resolves that name to
`src/main/resources/templates/greeting.html`.

`@RequestParam` reads `name` from the URL and defaults to `World`. The controller
adds it to `Model`. The template uses `th:text` to render the greeting and
`th:src` to reference the static image.

| MVC part | Implementation |
| --- | --- |
| Model | The `name` attribute added through Spring's `Model`. |
| View | `templates/greeting.html`, rendered by Thymeleaf. |
| Controller | `controller/HelloController.java`, which handles both GET routes. |

## Main project files

| Path | Purpose |
| --- | --- |
| `pom.xml` | Java version, Spring dependencies and Maven build configuration. |
| `src/main/java/pl/edu/vistula/firstspringapp/FirstSpringAppApplication.java` | Application entry point. |
| `src/main/java/pl/edu/vistula/firstspringapp/controller/HelloController.java` | Plain text and MVC request handling. |
| `src/main/resources/templates/greeting.html` | Dynamic greeting page and form. |
| `src/main/resources/static/images/vistula.png` | Image required by the exercise. |
| `src/main/resources/static/css/style.css` | Page layout and responsive styles. |
| `src/main/resources/application.properties` | Application name and default port. |
| `src/test/java/pl/edu/vistula/firstspringapp/HelloControllerTests.java` | Controller/view/resource tests. |

## Verification

Five automated tests passed in the completed exercise validation:

1. The root route returns the exact plain text response.
2. The default name renders the Thymeleaf view.
3. A custom name appears in the greeting.
4. HTML in a supplied name is escaped.
5. The static PNG is available with the correct content type.

The recorded result is in [docs/java-test-results.xml](docs/java-test-results.xml).
The packaged application was also checked in a browser: root text, default greeting,
form submission, image loading and mobile layout. To reproduce the automated
checks, run the `clean verify` command above.

## Exercise coverage and related project

This repository contains Task 1 from "First Two Spring Framework Apps", Exercise 16.
The second application is in the separate
[FirstRestAPI repository](https://github.com/RanaKarahan72546/72546-java-first-rest-api).
Both applications default to port 8080, so run them one at a time or change a port.

The Vistula image was extracted from the supplied course PDF for the exercise.
Project scaffolding was generated using Spring Initializr (https://start.spring.io/).
