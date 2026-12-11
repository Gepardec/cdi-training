**Betreff:** Vorbereitung für dein CDI-4.0-Training – Setup & Repository

Hallo zusammen,

schön, dass du beim kommenden **CDI-4.0-Training** dabei bist! Im Workshop wechseln wir immer wieder direkt zwischen kurzen Theorie-Blöcken und praktischen Übungen. Damit wir im Training sofort loslegen können, richte bitte vorab folgende Umgebung auf deinem Laptop ein:

### 1. Repository klonen
* **GitHub-Repository:** https://github.com/Gepardec/cdi-training

### 2. Benötigte Tools
* **Java:** OpenJDK **21** (oder ein anderes Java-21-JDK)
* **Build-Tool:** **Maven 3.9+**
* **IDE:** **IntelliJ IDEA** (Repository bitte vorab als Maven-Projekt öffnen/importieren)

### 3. Dein Arbeitsweg im Training
Du kannst im Training selbst entscheiden, wie du die Übungen bearbeiten möchtest:

#### Variante A – Ohne Application Server (JUnit 5 + Weld SE)
Du startest die Übungen direkt über die Unit-Tests in IntelliJ. Dafür ist **kein** lokaler Server nötig.

#### Variante B – Mit Application Server & Web-UI (WildFly / JBoss)
Wenn du die Beispiele zusätzlich im Browser sehen und durchklicken möchtest:

1. **WildFly besorgen:**
   * **Empfohlen via Maven:** Der Befehl `mvn wildfly:run` lädt WildFly 38.0.1.Final automatisch nach `target/server` herunter und startet ihn direkt.  
     **Wichtiger Hinweis:** Wenn du den Server dauerhaft für deine IDE nutzen möchtest, verschiebe den Ordner `target/server` nach dem ersten Aufruf in ein eigenes Verzeichnis außerhalb von `target/` (z. B. `~/tools/wildfly-38.0.1.Final`), da `target/` bei einem `mvn clean` wieder gelöscht wird.
   * **Alternative (manueller Download):** [WildFly 38.0.1.Final](https://www.wildfly.org/downloads/) herunterladen und in einen lokalen Ordner entpacken.
2. **In IntelliJ IDEA Ultimate einrichten:**
   * *Run → Edit Configurations → `+` → JBoss / WildFly Server → Local* auswählen, unter *Application Server* das (verschobene bzw. entpackte) WildFly-Verzeichnis hinterlegen und im Tab *Deployment* das Artefakt `cdi-training:war exploded` (bzw. `cdi-training.war`) hinzufügen.
   * *(Alternativ kannst du den Server auch einfach direkt über eine Maven-Run-Configuration mit dem Goal `wildfly:run` starten.)*
3. **URL im Browser aufrufen:**
   * Nach dem Start erreichst du die Anwendung unter:  
     `http://localhost:8080/cditraining/api/welcome`  
     *(Hinweis: Je nach lokaler IDE-/Server-Konfiguration kann der Port abweichen.)*

### 4. Kurzer Vorab-Check (empfohlen)
Führe einmal im geklonten Repository folgenden Befehl aus, damit alle Maven-Dependencies bereits vor dem Training lokal geladen sind:

```bash
mvn test
```

*(Die Basic-Übungen sind für den normalen Build ausgeklammert – wenn die Advanced-Tests grün durchlaufen, ist dein Setup startklar.)*

Bei Fragen oder Setup-Problemen vorab melde dich jederzeit gerne. Ich freue mich auf das Training mit euch!

Viele Grüße  
[Dein Name]
