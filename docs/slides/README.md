# Präsentation – Bedienung & Cheat-Sheet

Diese Präsentation basiert auf **Reveal.js** im Gepardec Corporate Design.

## Starten

Für eine zuverlässige Darstellung aller lokalen Schriften und SVG-Assets einen lokalen Webserver im Präsentationsordner starten:

```bash
python3 -m http.server 8000
```

Anschließend im Browser öffnen:
- Basics: `http://localhost:8000/cdi-basics.html`
- Advanced: `http://localhost:8000/cdi-advanced.html`

---

## Tastenkürzel (Cheat-Sheet)

| Taste | Aktion |
| :--- | :--- |
| `→` / `Leertaste` / `N` / `Bild ↓` | Nächste Folie |
| `←` / `P` / `Bild ↑` | Vorherige Folie |
| `Esc` oder `O` | Folienübersicht (Overview) ein-/ausschalten |
| `F` | Vollbildmodus aktivieren (`Esc` zum Beenden) |
| `B` oder `.` | Bildschirm abdunkeln / Pause (Blackout) |
| `S` | Referentenansicht (Speaker Notes) öffnen |
| `?` | Integrierte Reveal.js-Tastaturhilfe anzeigen |

---

## PDF-Export

1. Die URL im Browser um `?print-pdf` erweitern:
   `http://localhost:8000/cdi-basics.html?print-pdf` (bzw. `cdi-advanced.html?print-pdf`)
2. Im Browser den Druckdialog öffnen (`Strg + P` / `Cmd + P`).
3. Als Ziel **„Als PDF speichern“** wählen, Layout **Querformat**, Ränder **Keine** und **Hintergrundgrafiken** aktivieren.
