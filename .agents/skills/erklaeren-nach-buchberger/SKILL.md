---
name: erklaeren-nach-buchberger
description: >-
  Use this skill when the user asks to explain a topic, structure a presentation,
  documentation, email, architecture decision, or prompt using Bruno Buchberger's
  "Kunst des Erklärens" (8 parameters, Elementarskript, script tree, Gegeben-Gesucht,
  logic-didactics matrix, presentation curve, and optional Positives Spannungsmanagement).
---

# Die Kunst des Erklärens (nach Bruno Buchberger)

Erklären heißt: **Unbekanntes auf Bekanntes** und **Kompliziertes auf Einfaches** zurückführen (*Reduktion*) – und dabei Zeit und Kreativität des Erklärenden investieren, um Zeit des Adressaten zu sparen.

## Wann welcher Modus?

* **Skript-Modus:** Wenn der Benutzer einen Bauplan, eine Gliederung oder einen KI-Prompt benötigt → liefere primär das ausgefüllte **Elementarskript** bzw. den **Skript-Baum**.
* **Ausarbeitungs-Modus:** Wenn der Benutzer eine fertige Erklärung (Text, Folienstruktur, Doku, E-Mail, Dialog) möchte → erstelle zuerst intern (oder kurz sichtbar) den Skript-Baum und formuliere daraus die Erklärung.

---

## Workflow in 4 Phasen

### Phase 1: Erklärungssituation klären (Strategie & Rahmen)

Kläre die ersten fünf der **8 Parameter** (ggf. durch gezielte Rückfragen, falls sie nicht aus dem Kontext hervorgehen):

1. **Wozu? (Operationales Ziel):** Was soll der Adressat nach der Erklärung konkret *tun* oder *tun können*?
   * *Achtung:* „Verstehen“ allein ist zu schwach. Falls „Verstehen“ genügt, definiere Prüfoperationen, woran das Verständnis messbar ist.
   * Stelle **„Wozu?“** vor **„Für wen?“** – oft ergibt sich der genaue Adressatenkreis daraus von selbst.
2. **Für wen? (Adressaten):** Rolle/Beziehung (Kunde, Team, Führung, Laie), Vorbildung, Alter/Kontext.
3. **Thema:** Präzise Abgrenzung (was gehört dazu, was nicht?).
4. **Womit? (Verfügbare Mittel):** Gespräch, Whiteboard, Folien, schriftlicher Leitfaden, Code, Diagramm, E-Mail.
5. **Restriktionen:** Verfügbare Zeit, Umfang (Seiten/Folien/Minuten), Budget, Vorbereitungszeit. *Keine Ausreden:* Jede Erklärung lässt sich unter beliebigen Restriktionen komponieren (indem Umfang und operationales Ziel angepasst werden).

**Pflichtfrage zu Konflikten / Spannungen:**
Frage den Benutzer aktiv:
> *„Gibt es in dieser Erklärungssituation gegensätzliche Pole, Interessen oder Zielkonflikte (z. B. zwischen Stakeholdern, Anforderungen oder Architekturoptionen), auf die wir mit **Positivem Spannungsmanagement** Rücksicht nehmen sollen?“*

* Falls **ja**: Lies [positives-spannungsmanagement.md](./references/positives-spannungsmanagement.md) und durchlaufe die 4 Schritte (Pol A begeistern → Pol B begeistern → Aporie wirken lassen → übergeordnete Lösung finden, die beide aufhebt und bewahrt), bevor oder während du den Skript-Baum baust.

---

### Phase 2: Skript-Baum aufbauen (Logik, Psychologie & Reduktion)

Entfalte das Haupt-Elementarskript in einen **Baum von Elementarskripts** (Vorlage: [elementarskript-template.md](./resources/elementarskript-template.md)):

1. **Psychologische Phase (Präsentationskurve):** Gliedere entlang der fraktalen Kurve:
   * **Motivation** (*andere, für den Adressaten interessante Themen auf das Thema reduzieren*)
   * **Präsentation** (*das Thema auf Bekanntes/Einfacheres reduzieren*)
   * **Assoziation** (*Neues mit Bekanntem vernetzen – hier nichts mehr Neues einführen!*)
   * Details & 20-Minuten-Regel: [psychologie-und-reduktion.md](./references/psychologie-und-reduktion.md).
2. **Logische Rolle & Reduktion:** Ordne jedem Blatt eine der 5 logischen Rollen zu (*Funktional definieren*, *Relational definieren*, *Problem beschreiben*, *Wissen/Fakten*, *Argumentation/Begründung*). Zerlege solange in Unterthemen, bis alle Begriffe beim Adressaten als bekannt vorausgesetzt werden können.
   * **Spar-Regel:** Lasse die didaktische Methode beim Aufbau des Skript-Baums zunächst weg; ergänze sie erst, wenn der Baum steht.
   * Regeln zu Definitionen (nicht zirkulär!) und **Gegeben–Gesucht** (6 Bestimmungsstücke): [logik-und-problem-spezifikation.md](./references/logik-und-problem-spezifikation.md).

---

### Phase 3: Didaktische Methoden wählen & ausformulieren

Wähle für jedes Elementarskript anhand der **Logik-Didaktik-Tabelle** ([didaktik-und-matrix.md](./references/didaktik-und-matrix.md)) passende Methoden:

* **Beispiele** (*Goldene Regel: so einfach wie möglich, so kompliziert wie notwendig*)
* **Zeichnungen / Diagramme / Tabellen** (*Unwesentliches weglassen, Wesentliches betonen, exakt dieselben Begriffe wie im Text verwenden*)
* **Analogien**
* **Allgemeine Aussagen** (*bei mündlichen – und meist auch schriftlichen – Erklärungen erst nach konkreten Beispielen/Zeichnungen/Analogien*)
* **Dialog** (*abwechselnd hin und her erklären mit Frage und Antwort*)

**`+ / -`-Prinzip:** Zeige wenn möglich immer sowohl den **positiven** als auch den **negativen** Fall („wie die Schneide eines Messers“).

Konkrete Workshop-Beispiele findest du in [beispiele-skriptbaum.md](./references/beispiele-skriptbaum.md).

---

### Phase 4: Validierung

Prüfe die fertige Erklärung bzw. den Skript-Baum anhand von [checkliste-erklaerung.md](./resources/checkliste-erklaerung.md):
* Ist das operationale Ziel überprüfbar erreicht?
* Sind alle Restriktionen eingehalten?
* Sind alle Definitionen zirkularitätsfrei und die Begriffe durchgängig konsistent (Text & Grafik)?
* Endet jeder Abschnitt mit Assoziation/Wiederholung (*nichts mehr Neues*)?
