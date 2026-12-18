# CDI 4.0 – Cheat-Sheet (Jakarta EE 10)

Kompakte Kurzreferenz für die tägliche Projektarbeit und zum Nachschlagen nach dem Training.

---

## 1. Bean Discovery & `beans.xml` (CDI 4.0)

In CDI 4.0 ist **`annotated`** der Standardmodus – auch bei einer leeren `beans.xml`. Nur Klassen mit einer *Bean-Defining Annotation* (z. B. `@ApplicationScoped`, `@RequestScoped`, `@Dependent`, `@Interceptor`, `@Decorator`) werden automatisch als CDI-Beans erkannt.

```xml
<?xml version="1.0" encoding="UTF-8"?>
<beans xmlns="https://jakarta.ee/xml/ns/jakartaee"
       xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
       xsi:schemaLocation="https://jakarta.ee/xml/ns/jakartaee https://jakarta.ee/xml/ns/jakartaee/beans_4_0.xsd"
       bean-discovery-mode="annotated" version="4.0">
</beans>
```

* **`annotated`** (Default): Nur explizit annotierte Klassen werden Beans (empfohlen für neue Projekte).
* **`all`**: Jede Klasse mit Default-Konstruktor wird eine `@Dependent`-Bean.
* **`none`**: CDI-Discovery für dieses Archiv deaktiviert.

---

## 2. Scopes auf einen Blick

| Scope | Lebensdauer | Client-Proxy? | Lazy? | Typischer Einsatz |
| :--- | :--- | :---: | :---: | :--- |
| `@RequestScoped` | Ein HTTP-Request (oder aktiver RequestContext) | Ja | Ja | Controller, Request-spezifische Daten |
| `@SessionScoped` | Eine HTTP-Session (muss `Serializable` sein) | Ja | Ja | Benutzer-Session, Warenkorb |
| `@ApplicationScoped` | Gesamte Laufzeit der Anwendung (1× pro Container) | Ja | Ja | Zustandslose Services, Caches, Registrare |
| `@ConversationScoped` | Manuell gesteuert (`Conversation.begin()`/`end()`, JSF) | Ja | Ja | Mehrstufige Wizards |
| `@Dependent` | **Default-Scope.** Gebunden an die besitzende Bean | **Nein** | Nein | Leichtgewichtige Helfer, Producer-Rückgaben |

**Wichtige Regeln:**
* **Normal Scopes** (`@RequestScoped`, `@SessionScoped`, `@ApplicationScoped`, `@ConversationScoped`) werden über einen **Client-Proxy** injiziert und erst beim ersten Methodenaufruf instanziiert (lazy). Dadurch darf z. B. eine `@ApplicationScoped`-Bean eine `@RequestScoped`-Bean injizieren.
* **Thread-Safety & Concurrency:** Normal Scopes sind **nicht** automatisch thread-safe. In eigenen Worker-Threads (`CompletableFuture`, `ExecutorService`) sind nur `@ApplicationScoped` und `@Dependent` aktiv – der Zugriff auf `@RequestScoped` wirft eine `ContextNotActiveException` (Lösung: benötigte Daten vorab extrahieren oder `ManagedExecutor` / Context-Propagation nutzen).

---

## 3. Injection & Lifecycle

```java
@ApplicationScoped
public class OrderService {

    private final PaymentService paymentService;

    @Inject // Constructor Injection (empfohlen: testbar, immutable)
    public OrderService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostConstruct
    void init() {
        // Läuft NACH der Dependency Injection (nicht im Konstruktor!)
    }

    @PreDestroy
    void cleanup() {
        // Läuft vor Zerstörung des Kontexts
    }
}
```

> **Merksatz:** Im Konstruktor sind `@Inject`-Felder noch `null` – Initialisierungslogik mit injizierten Beans gehört in `@PostConstruct`.

---

## 4. Bean-Auswahl & Erweiterung (Entscheidungshilfe)

| Mechanismus | Wann verwenden? | Besonderheit |
| :--- | :--- | :--- |
| **`@Qualifier`** | Mehrere gleichberechtigte Implementierungen eines Interfaces | Typ-sichere Auswahl an der Injection-Stelle |
| **`@Produces` / `@Disposes`** | Fremdklassen ohne CDI-Annotationen, komplexe Erzeugung, dynamischer Default | `@Disposes` räumt Ressourcen beim Scope-Ende auf |
| **`@Alternative`** | Austausch einer Implementierung (z. B. Dev vs. Prod) | Aktivierung per `@Priority` oder `beans.xml`; Original bleibt direkt injizierbar |
| **`@Specializes`** | Vollständiges Überschreiben einer Bean/eines Producers via Vererbung | Original-Bean wird komplett deaktiviert (auch per Qualifier nicht mehr erreichbar) |
| **`Instance<T>`** | Programmatischer Lookup zur Laufzeit (z. B. alle Implementierungen iterieren oder filtern) | Bei `@Dependent`-Beans **`instance.destroy(bean)`** aufrufen, um Memory-Leaks zu vermeiden! |

---

## 5. Interceptors vs. Decorators

| Merkmal | `@Interceptor` | `@Decorator` |
| :--- | :--- | :--- |
| **Zweck** | Technischer Querschnittsaspekt (Logging, Security, Timing, Transaktionen) | Fachliche Erweiterung eines konkreten Interfaces |
| **Kenntnis der Fachlogik** | Keine – arbeitet generisch mit `InvocationContext` | Kennt das dekorierte Interface (`@Inject @Delegate`) |
| **Bindung** | Über eigene `@InterceptorBinding`-Annotation | Implementiert dasselbe Interface (meist `abstract class`) |
| **Aktivierung** | `@Priority(...)` auf der Klasse (empfohlen) oder `beans.xml` | `@Priority(...)` auf der Klasse (empfohlen) oder `beans.xml` |
| **Ausführungsreihenfolge** | **Vor** Decorators | **Nach** Interceptors (direkt vor der Ziel-Bean) |

---

## 6. Events (Synchron, Asynchron & Startup)

```java
// Event feuern
@Inject
Event<OrderCreated> orderEvent;

orderEvent.fire(new OrderCreated(id));       // Synchron: blockiert bis alle @Observes fertig sind
orderEvent.fireAsync(new OrderCreated(id));  // Asynchron: liefert CompletionStage<OrderCreated>
```

```java
// Event beobachten
void onOrder(@Observes OrderCreated event) { ... }
void onOrderAsync(@ObservesAsync OrderCreated event) { ... }

// CDI 4.0: Natives Startup-Event (kein @Observes @Initialized(ApplicationScoped.class) mehr nötig)
void onStartup(@Observes jakarta.enterprise.event.Startup event) { ... }
```

* **`Reception.IF_EXISTS`:** Stellt Events nur an bereits instanziierte Beans zu (Achtung bei Normal Scopes, die noch nicht aufgerufen wurden!).
* **Asynchrone Events** laufen in einem eigenen Thread – `@RequestScoped` ist dort **nicht** aktiv.

---

## 7. CDI 4.0: CDI Lite vs. CDI Full

CDI 4.0 teilt die Spezifikation in zwei Profile:

* **CDI Lite:** Schlankes Subset für **Build-Time-Verarbeitung** und Ahead-of-Time-Kompilierung / GraalVM Native Image (z. B. Quarkus, Micronaut). Nutzt **`BuildCompatibleExtension`** statt klassischer Reflection-basierter Extensions.
* **CDI Full:** Der vollständige Umfang inklusive klassischer **Portable `Extension`** (z. B. für Custom Scopes via `AfterBeanDiscovery`), Passivierung und voller Laufzeit-Metaprogrammierung (z. B. WildFly, Open Liberty, GlassFish).

---

## 8. Weiterführende offizielle Ressourcen

* **CDI 4.0 Spezifikations-Übersicht (HTML, PDF, Schemas):** [jakarta.ee/specifications/cdi/4.0](https://jakarta.ee/specifications/cdi/4.0/)
* **CDI 4.0 Spezifikation (HTML):** [jakarta-cdi-spec-4.0.html](https://jakarta.ee/specifications/cdi/4.0/jakarta-cdi-spec-4.0.html)
* **CDI 4.0 API Javadoc:** [jakarta.ee/specifications/cdi/4.0/apidocs](https://jakarta.ee/specifications/cdi/4.0/apidocs/)
* **Weld 5 Referenzdokumentation (RI für WildFly & Weld SE):** [weld.cdi-spec.org/documentation](https://weld.cdi-spec.org/documentation/)
* **Jakarta EE Tutorial (CDI Lite & CDI Full Kapitel):** [eclipse-ee4j.github.io/jakartaee-tutorial](https://eclipse-ee4j.github.io/jakartaee-tutorial/)
* **Jakarta EE Referenzbeispiele (GitHub):** [github.com/eclipse-ee4j/jakartaee-examples](https://github.com/eclipse-ee4j/jakartaee-examples)
