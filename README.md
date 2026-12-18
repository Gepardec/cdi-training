# CDI Training

This repository holds the sample application which covers the main concepts of the CDI 4.0 specification.
After working through the tasks one should be able to understand the main concepts of the CDI 4.0 specification and to use the CDI 4.0 concepts in real time applications.

The application is based on the [Jakarta EE 10](https://jakarta.ee/release/10/) ([CDI 4.0](https://jakarta.ee/specifications/cdi/4.0/)) specification and the [WildFly 38.0.1.Final](https://www.wildfly.org/) application server.

## Covered CDI Basics

The following CDI concepts are covered by this example:

1. Injection
2. Scopes
3. Initialization (`@PostConstruct`, `@PreDestroy`)
4. Qualifiers
5. Producer Methods/Fields
6. Interceptors
7. Decorators
8. Events

## CDI Advanced

Additionally, to the CDI basics, this sample application provides implementations with explanations for situations we faced in our projects.

1. **Scopes and Concurrency**  
   How to provide request scoped state when using concurrency where we only can use `@Dependent`, `@ApplicationScoped` beans?
2. **Dynamic Default**  
   How to change the `@Default` of a CDI bean during runtime?
3. **Alternatives**  
   How and when to use `@Alternative` beans?
4. **Specialized**  
   How and when to use `@Specializes` beans, and what differs them from `@Alternative` beans?
5. **Registrar**  
   How to use a registrar to capture asynchronous execution results, which are needed by other parts of the application?
6. **Startup-Event**  
   How to notify the application that the application has started?
7. **Instance&lt;T&gt;**  
   How to perform programmatic CDI bean lookups at runtime using `Instance<T>` and filter by type or qualifier?
8. **Lookup-Factory**  
   How to implement a factory to encapsulate the CDI programmatic bean lookup and how to manage `@Dependent` scoped beans properly?
9. **Custom Scope**  
   How to implement and register a custom CDI scope (`@ExecutionScoped`) with a `Context`, interceptor, and portable `Extension`?

## Resources

This repository provides interactive Reveal.js slide decks under `docs/slides/` (see [docs/slides/README.md](docs/slides/README.md) for usage and PDF export) and a compact cheat sheet:

- [CDI 4.0 Cheat Sheet (Markdown)](CheatSheet.md) | [A4 Print / PDF (Gepardec Design)](docs/cdi-cheatsheet.html)  
  Quick reference for scopes, bean selection, interceptors/decorators, events, and CDI Lite vs. Full.
- [CDI 4.0 Basics Slides](docs/slides/cdi-basics.html)  
  Introduction, core concepts, and exercises for Part 1.
- [CDI 4.0 Advanced Slides](docs/slides/cdi-advanced.html)  
  Real-world patterns, decision matrix, and exercises for Part 2.

The following official resources are useful when implementing CDI-backed applications:

- [CDI 4.0 Specification](https://jakarta.ee/specifications/cdi/4.0/)  
  The official CDI 4.0 specification of Jakarta EE (HTML, PDF, and XML schemas).
- [CDI 4.0 API Javadoc](https://jakarta.ee/specifications/cdi/4.0/apidocs/)  
  Official API documentation for `jakarta.enterprise.*` and `jakarta.inject.*`.
- [Weld 5 Reference Documentation](https://weld.cdi-spec.org/documentation/)  
  Reference guide for Weld 5 (the CDI 4.0 reference implementation used in WildFly and Weld SE).
- [Jakarta EE Tutorial](https://eclipse-ee4j.github.io/jakartaee-tutorial/) & [Jakarta EE Examples](https://github.com/eclipse-ee4j/jakartaee-examples)  
  Official tutorial chapters on CDI Lite & CDI Full with runnable examples.

## Used Tools

To get the application running you need the following software installed:

1. [OpenJDK 21](https://jdk.java.net/archive/) (or any Java 21 JDK)
2. [WildFly 38.0.1.Final](https://www.wildfly.org/downloads/) (or run via `mvn wildfly:run`)
3. [Maven 3.9+](https://maven.apache.org/download.cgi)

## Accessing the application

### Option A: With WildFly (Web UI / JSF)

The application can be accessed via `http://localhost:8080/cditraining/api/welcome`.

Follow the instructions to work through the exercises.

> **IMPORTANT:** When running in an IDE the actual port will depend on your configuration.

### Option B: Without Application Server (Unit Tests via Weld SE)

If you cannot run a WildFly server locally (e.g. due to policy restrictions), you can work through the entire training using JUnit 5 + Weld SE unit tests under `src/test/java`:

- Run the passing Advanced pattern demonstrations:
  ```bash
  mvn test
  ```
- Run all exercise unit tests (or run individual test classes directly in your IDE):
  ```bash
  mvn test -DexcludedGroups=
  ```

See [Trainingsplan.md](Trainingsplan.md) for the mapping between modules and unit test classes.

## Running in an IDE

Refer to the documentation of the IDE of your choice, which must provide integration for WildFly/JBoss servers, for how to set up the project.

## WIKI

See the [WIKI](https://gepardec.github.io/cdi-training/) for the development guidelines and the documentation about the components the application is based on.
