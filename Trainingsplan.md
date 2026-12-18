# CDI Training – Trainingsplan

Dieser Trainingsplan fasst den Ablauf, die Lernziele und die Übungen zusammen, wie sie in der Weboberfläche des CDI-Trainings (`src/main/webapp/WEB-INF/views`) aufgebaut sind.

## Ziel des Trainings

- Verstehen der zentralen **CDI-4.0-Konzepte**
- Verstehen der **Auswirkungen** (Scopes, Proxies, Lifecycle, Thread-Sicherheit)
- Kennenlernen von **Vor- und Nachteilen** sowie praxiserprobten Patterns für den produktiven Einsatz

## Einstieg & Ressourcen

- **Variante A – Web-UI (WildFly):** `http://localhost:8080/cditraining/api/welcome`
- **Variante B – Ohne Server (JUnit 5 + Weld SE):** Ideal für Umgebungen ohne lokalen WildFly:
  - Einzelne Testklassen direkt in der IDE ausführen **oder** per CLI:
    - `mvn test -DexcludedGroups= -Dtest=InjectTest` (einzelne Übung)
    - `mvn test -DexcludedGroups=` (alle Übungs- & Advanced-Tests)
    - `mvn test` (nur die laufenden Advanced-Demonstrationen; Basic-Übungen mit `@Tag("exercise")` werden für normale Builds übersprungen)
- **Setup & Build:** siehe [README.md](README.md)
- **Musterlösungen:** siehe [Solutions.md](Solutions.md)
- **Cheat-Sheet:** [CheatSheet.md](CheatSheet.md) | [A4-Handout / PDF-Druck (Gepardec-Design)](docs/cdi-cheatsheet.html)
- **Folien:** [CDI 4.0 Basics (Reveal.js)](docs/slides/cdi-basics.html), [CDI 4.0 Advanced (Reveal.js)](docs/slides/cdi-advanced.html) (Bedienung & PDF-Export: [docs/slides/README.md](docs/slides/README.md))
- **Offizielle Dokumentation:** [CDI 4.0 Spec](https://jakarta.ee/specifications/cdi/4.0/), [CDI 4.0 Javadoc](https://jakarta.ee/specifications/cdi/4.0/apidocs/), [Weld 5 Guide](https://weld.cdi-spec.org/documentation/), [Jakarta EE Tutorial](https://eclipse-ee4j.github.io/jakartaee-tutorial/)

---

## Teil 1: CDI Basics

Im Basic-Teil werden Fehler und fehlende Annotationen in den Beispiel-Paketen gezielt analysiert und behoben.

### 1. Injection
- **Paket:** `at.gepardec.training.cdi.basic.inject`
- **Pfade:** `/api/basic/inject/field`, `/api/basic/inject/constructor`
- **Lernziel:** Grundlagen der Dependency Injection in CDI verstehen – alles, was CDI-Beans nutzt, muss selbst vom CDI-Container verwaltet werden; Constructor Injection benötigt `@Inject` (und bei JAX-RS/RESTEasy ggf. einen leeren Konstruktor).
- **Aufgabe:** Fehler beim Klick auf die beiden Beispiele analysieren und sowohl Field Injection als auch Constructor Injection korrigieren.

### 2. Scopes
- **Paket:** `at.gepardec.training.cdi.basic.scopes`
- **Pfade:** `/api/basic/scopes/basic`, `/api/basic/scopes/mixed`, `/api/basic/scopes/dependent`
- **Lernziel:** Lebensdauer und Sichtbarkeit von CDI-Beans (`@RequestScoped`, `@SessionScoped`, `@ApplicationScoped`), Lazy Instantiation bei Normal Scopes, Auswirkungen beim Mischen unterschiedlicher Scopes sowie Verhalten des Pseudo-Scopes `@Dependent` (Standard-Scope, gebunden an die besitzende Bean).
- **Aufgabe:**
  1. **Basic Example:** Scopes der Beans im Paket korrigieren und Zählerverhalten beim Neuladen (auch in verschiedenen Browsern/Sessions) prüfen.
  2. **Mixed Example:** Scopes von verschachtelt injizierten Beans (`MixedApplicationBean`, `MixedRequestBean`, `MixedSessionBean`) korrigieren.
  3. **Dependent Example:** `@Dependent` gezielt einsetzen und den Unterschied zu Normal Scopes beobachten.

### 3. Initialization (`@PostConstruct` / `@PreDestroy`)
- **Paket:** `at.gepardec.training.cdi.basic.initialization`
- **Pfad:** `/api/basic/initialization`
- **Lernziel:** Bean-Lifecycle verstehen – injizierte Abhängigkeiten stehen im Konstruktor noch nicht zur Verfügung, sondern erst in `@PostConstruct`. Beans mit Normal Scope werden erst beim ersten Methodenaufruf (lazy) erzeugt.
- **Aufgabe:** Lifecycle-Callbacks in `BaseBean` implementieren, im Controller eine Methode der Bean aufrufen und die Server-Logs bei Page-Refreshes und unterschiedlichen Scopes beobachten.

### 4. Qualifiers
- **Paket:** `at.gepardec.training.cdi.basic.qualifiers`
- **Pfad:** `/api/basic/qualifiers`
- **Lernziel:** Typ-sichere Auswahl zwischen mehreren Implementierungen desselben Interfaces mittels eigener `@Qualifier`-Annotationen (statt fehleranfälliger String-Namen).
- **Aufgabe:** Eigene Qualifier-Annotation erstellen und `Circle`, `Rectangle` sowie `QualifiersController` entsprechend annotieren.

### 5. Producers
- **Paket:** `at.gepardec.training.cdi.basic.producers`
- **Pfad:** `/api/basic/producers`
- **Lernziel:** Die drei Arten von CDI-Beans (Annotated Classes, Producer Methods, Producer Fields) unterscheiden und komplexe Instanziierungen über `@Produces`-Methoden inkl. Scope und Qualifier abbilden.
- **Aufgabe:** In `Producer` die Methoden `createCircles()` (`@RequestScoped`) und `createRectangles()` (`@ApplicationScoped`) implementieren und in `ProducersController` injizieren.

### 6. Interceptors
- **Paket:** `at.gepardec.training.cdi.basic.interceptors`
- **Pfad:** `/api/basic/interceptors`
- **Lernziel:** Querschnittsfunktionen (Aspekte wie Logging, Transaktionen) generisch über `@Interceptor`, `@AroundInvoke` und `InvocationContext` abbilden; Reihenfolge über `@Priority` oder `beans.xml` steuern.
- **Aufgabe:**
  1. Interceptors über `@Priority` aktivieren und sortieren.
  2. Interceptors über `beans.xml` aktivieren.
  3. Eigene `@InterceptorBinding`-Annotation mit Attributen implementieren und auf `InterceptorsController` anwenden.

### 7. Decorators
- **Paket:** `at.gepardec.training.cdi.basic.decorators`
- **Pfad:** `/api/basic/decorators`
- **Lernziel:** Unterschied zwischen Interceptor (generischer technischer Aspekt) und `@Decorator` (kennt und erweitert das fachliche Interface entkoppelt, meist als abstrakte Klasse).
- **Aufgabe:** `ServiceDecorator` mit `@Decorator` und `@Priority` aktivieren und die Logs prüfen.

### 8. Events
- **Paket:** `at.gepardec.training.cdi.basic.events`
- **Pfad:** `/api/basic/events`
- **Lernziel:** Entkoppelte Kommunikation innerhalb der Anwendung über synchrone (`fire` / `@Observes`) und asynchrone (`fireAsync` / `@ObservesAsync`) CDI-Events sowie polymorphe Event-Typen.
- **Aufgabe:**
  1. **Synchronous Events:** Event in `EventsController` synchron feuern und in `EventObserver` beobachten.
  2. **Asynchronous Events:** Asynchrones Event feuern und `Reception.IF_EXISTS`-Verhalten in `EventObserver` analysieren.
  3. **Event Types:** Eigene Event-Typen (`EventDataOne`, `EventDataTwo`) implementieren und über das gemeinsame Interface `EventData` beobachten.

---

## Teil 2: CDI Advanced (Praxis-Patterns)

Der Advanced-Teil zeigt reale Projektsituationen jeweils im Format **Situation → Problem → Lösung**.

### 1. Concurrency
- **Paket:** `at.gepardec.training.cdi.advanced.concurrency`
- **Pfad:** `/api/advanced/concurrency`
- **Thema:** Parallele Ausführung in einem Request. Da in Worker-Threads nur `@ApplicationScoped` und `@Dependent` aktiv sind, führt der Zugriff auf `@RequestScoped`-Beans zu einer `ContextNotActiveException`. Lösung über entkoppelten Context/Producer.

### 2. Dynamic Default
- **Paket:** `at.gepardec.training.cdi.advanced.dynamicdefault`
- **Pfad:** `/api/advanced/dynamic-default`
- **Thema:** Die `@Default`-Implementierung eines Interfaces soll zur Laufzeit anhand eines Diskriminators wechseln können. Lösung durch eigene Qualifier je Implementierung kombiniert mit einer `@Produces`-Methode als dynamischem `@Default`-Switch.

### 3. Alternatives
- **Paket:** `at.gepardec.training.cdi.advanced.alternatives`
- **Pfad:** `/api/advanced/alternatives`
- **Thema:** Statischer Austausch von Implementierungen (z. B. `ServiceDev` vs. `ServiceProd`) über `@Alternative` und Aktivierung via `beans.xml` oder `@Priority`, wobei der ursprüngliche Typ weiterhin direkt injizierbar bleibt.

### 4. Specializes
- **Paket:** `at.gepardec.training.cdi.advanced.specializes`
- **Pfad:** `/api/advanced/specializes`
- **Thema:** Vollständiges Überschreiben einer Bean (z. B. eines Framework-Producers) mittels `@Specializes` und Vererbung, sodass die ursprüngliche Implementierung nicht mehr erreichbar ist (Abgrenzung zu `@Alternative`).

### 5. Registrar
- **Paket:** `at.gepardec.training.cdi.advanced.registrar`
- **Pfad:** `/api/advanced/registrar`
- **Thema:** Ergebnisse asynchroner, nicht-blockierender Ausführungen für andere Anwendungsteile (z. B. Monitoring) über eine zentrale Registrar-Bean im Application-/Session-Scope einsammeln und auswerten.

### 6. Startup Event
- **Paket:** `at.gepardec.training.cdi.advanced.startupevent`
- **Pfad:** `/api/advanced/startup-event`
- **Thema:** Initialisierungsaktionen beim Anwendungsstart entkoppelt über das native CDI-4.0-Event `jakarta.enterprise.event.Startup` (`@Observes Startup` in `StartupObserver`) anstoßen.

### 7. `Instance<T>`
- **Paket:** `at.gepardec.training.cdi.advanced.instance`
- **Pfad:** `/api/advanced/instance`
- **Thema:** Programmatischer Lookup von CDI-Beans zur Laufzeit über `jakarta.enterprise.inject.Instance<T>` und Typ-/Qualifier-Filterung innerhalb einer Klassenhierarchie.

### 8. Lookup Factory
- **Paket:** `at.gepardec.training.cdi.advanced.lookupfactory`
- **Pfad:** `/api/advanced/lookup-factory/A`
- **Thema:** Kapselung des programmatischen Lookups in einer Factory-Bean – inklusive Vermeidung von Memory-Leaks bei `@Dependent`-Beans durch explizites `instance.destroy(dependentBean)`.

### 9. Custom Scope
- **Paket:** `at.gepardec.training.cdi.advanced.customscope`
- **Pfad:** `/api/advanced/customscope`
- **Thema:** Implementierung eines eigenen CDI-Scopes (`@ExecutionScoped`), zugehörigem `Context`, Interceptor (`@WithExecutionScope`) und Registrierung über eine CDI Portable `Extension`.
