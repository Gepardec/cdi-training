# Logische Rollen & Problemspezifikation

## Die 5 logischen Rollen eines Textes / einer Erklärung

1. **Funktionalen Begriff definieren:** Funktion, Methode, Algorithmus, Prozess, Verfahren (*Wie funktioniert X?*).
2. **Relationalen Begriff definieren:** Relation, Beziehung, Prädikat, Verhältnis, Eigenschaft (*Was ist X?*).
3. **Problem beschreiben:** Relativ zu vorhandenem Wissen über vorhandene Begriffe (*Was ist das Problem?*).
4. **Interaktion zwischen Begriffen beschreiben („Wissen“):** Angenommene, beobachtete oder bewiesene Fakten, Gesetze, Theoreme.
5. **Argumentation beschreiben:** Beweis oder Begründung, warum eine Aussage unter Verwendung vorhandenen Wissens gilt.

> *Hinweis:* Definitionen (1 & 2) + Fakten (4) bilden zusammen **„Wissen“**.

---

## Regeln für Definitionen

* **Keine Zirkularität:** Das zu definierende Wort (*Definiendum*) darf in der Erklärung (*Definiens*) nicht vorkommen.
* **Rekursive Rückführung:** Kommen im Definiens Begriffe vor, die der Adressat nicht kennt, müssen diese weiter durch Definitionen zurückgeführt werden, bis man bei Begriffen ankommt, die der Adressat kennt.
* **Begriffsklarheit in Diskussionen:** Vor/während einer Diskussion über alle zentralen Begriffe Übereinstimmung herstellen und sie konsistent verwenden. Bei unterschiedlichen Bedeutungen verschiedene Wörter für die Varianten einführen.

---

## Problemspezifikation: Die „Gegeben–Gesucht“-Regel

Analysiere und formuliere jedes Problem/Ziel anhand dieser **6 Bestimmungsstücke** (in genau dieser Reihenfolge):

1. **Was ist gesucht?** (*Ausgabe*)
2. **Wünsche an das Gesuchte?** (*Ausgabespezifikation*)
3. **Was muss gegeben sein?** (*Eingabe*)
4. **Welche Voraussetzungen muss das Gegebene erfüllen?** (*Eingabespezifikation*)
5. **Welche Hilfsmittel („Funktionen“) sind verfügbar?** (*bekannte Lösungen für bekannte Probleme*)
6. **Welches Wissen ist über die Hilfsmittel vorhanden?**

### Was heißt es, ein Problem zu „lösen“?

1. Aus den **verfügbaren Hilfsmitteln** eine neue Methode/Vorgangsweise zusammenbauen, die für **alle Eingaben**, die die Voraussetzungen erfüllen, **Ausgaben** liefert, die die Wünsche erfüllen.
2. Auf Basis des **Wissens über die Hilfsmittel** argumentieren (beweisen/begründen), dass die gelieferten Ausgaben die Wünsche immer erfüllen.
