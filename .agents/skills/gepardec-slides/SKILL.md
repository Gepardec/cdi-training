---
name: gepardec-slides
description: >-
  Erzeugt Reveal.js-Präsentationen exakt im Gepardec Corporate Design
  (basierend auf "Vorlage Google Slides.pptx" und dem offiziellen Gepardec
  Brand-Design-System Mai 2024). Verwende diesen Skill immer dann, wenn der
  Benutzer eine Präsentation, ein Slide-Deck oder Reveal.js-Folien im
  Gepardec Look & Feel erstellen möchte.
---

# Gepardec Reveal.js Slides

Dieser Skill erzeugt HTML-Präsentationen mit **Reveal.js (v5)** exakt im Look & Feel der Gepardec-Vorlage (`Vorlage Google Slides.pptx`) kombiniert mit dem offiziellen Gepardec Brand-Design-System (Mai 2024).

## Enthaltene Ressourcen

- [gepardec.css](./resources/gepardec.css): Vollständiges Reveal.js-Theme (1920×1080, automatische SVG-Logos, helle & dunkle Folien, alle Archetypen & Komponenten).
- [tokens.css](./resources/tokens.css): Offizielle Design-Tokens (Pantone/CMYK-basierte Farben, Abstände, Radien, `@font-face` für lokale WOFF-Schriften).
- [fonts/](./resources/fonts/): Lokale WOFF-Dateien (`Barlow Semi Condensed` & `Barlow`, OFL-Lizenz) — **funktioniert komplett offline**.
- [assets/](./resources/assets/):
  - `Logos/`: Offizielle SVG-Logos (`gepardec-claim-negativ.svg`, `gepardec-claim-positiv.svg`, `gepardec-wortmarke-*.svg`, 1C-Varianten).
  - `Slide-Hintergruende/`: Hochauflösende Hintergründe (`hintergrund-gepardenmuster-ecke-rechts.jpg`, `hintergrund-gepard-halbgesicht-links.jpg`, `hintergrund-gepardenmuster-dunkel.jpg`, etc.).
  - `Gepard/` & `Muster/`: Freigestellte Gepardenfotos (`*-schwarz.png` auf `#000000`) und Gepardenmuster (`gepardenmuster.svg` & PNGs).
  - `cheetah-bg.png`, `ascii-cheetah-bg.png`, `spots-bg.png`, `logo-light.png`, `logo-dark.png`: Klassische Reveal.js-Assets.
- [starter-deck.html](./examples/starter-deck.html): Referenz-Präsentation mit allen Folien-Archetypen und Komponenten.
- [README.md](./examples/README.md): Vorlage für das Bedienungs-Cheat-Sheet, das jeder Präsentation beiliegt.
- [design-tokens.md](./references/design-tokens.md), [brand-guidelines.md](./references/brand-guidelines.md), [components.md](./references/components.md): Detail-Referenzen.

> **Hinweis zu Texten**: Für die sprachliche Ausarbeitung in der Gepardec-Markenstimme ergänzend den Skill `gepardec-brand-voice` verwenden.

## Workflow zum Erstellen einer Präsentation

1. **Zielordner vorbereiten**:
   Kopiere `resources/gepardec.css`, `resources/tokens.css`, `resources/fonts/` und `resources/assets/` in den Zielordner der neuen Präsentation (z. B. `<ziel>/gepardec.css`, `<ziel>/tokens.css`, `<ziel>/fonts/`, `<ziel>/assets/`), damit die Präsentation eigenständig, portabel und offline-fähig bleibt.
2. **HTML-Grundgerüst aufbauen**:
   Nutze [starter-deck.html](./examples/starter-deck.html) als Vorlage und binde Reveal.js (`reveal.css` + `reveal.js`) sowie `gepardec.css` ein.
   Initialisiere Reveal.js **immer** mit der exakten 16:9-Leinwand:
   ```js
   Reveal.initialize({
     width: 1920,
     height: 1080,
     margin: 0,
     center: false,
     hash: true,
     slideNumber: false
   });
   ```
3. **Folien-Archetypen gezielt wählen**:
   - **Titelfolie**: `<section class="title-slide">` mit `<h1>`, `<p class="subtitle">` und `<p class="meta">`.
   - **Zwischenfolien**: `<section class="section-divider">` (Gepard) oder `<section class="section-divider-ascii">` (ASCII-Gepard) mit `<h1>`.
   - **Inhaltsfolien**: `<section class="slide-light">` (weiß) oder `<section class="slide-dark">` (schwarz mit Gepardenflecken). Optional: `.bg-halbgesicht`, `.bg-muster-dunkel` oder `.bg-plain` auf `.slide-dark`. Mixe Light & Dark bewusst zur visuellen Gliederung (Dark ist das Leitthema).
   - **Aufzählungen**: `<ul class="gepardec-list">` (gelbe `//`-Präfixe mit hängendem Einzug).
   - **Agenda**: `<table class="agenda-table">` (optional `borderless`) und `<td class="num">// 1</td>`.
   - **Design-System-Komponenten**: Nutze `.feature-grid` + `.gp-card`, `.gp-slash` (+ `.gp-slash-pointe`), `.gp-lead`, `.gp-table`, `.gp-button` und `.gp-draft` (Details in [components.md](./references/components.md)).
   - **Klassische Layouts**: `.cols-2`, `.cols-3`, `.media-split`, `.quote-box`, `<pre class="gepardec-code">` und `.timeline`.
   - **Abschluss**: `<section class="contact-slide">` und/oder `<section class="closing-slide">`.
4. **Bedienungs-Cheat-Sheet (`README.md`) mitliefern**:
   Kopiere [examples/README.md](./examples/README.md) als `README.md` in den Zielordner der Präsentation und passe ggf. Titel und Startbefehl an, damit Empfänger direkt ein Cheat-Sheet für Navigation, Tastenkürzel und PDF-Export haben.

## Verbindliche Design-Regeln

- **Typografie**: Headlines, Sublines, Zitate und `//`-Listen in `Barlow Semi Condensed` **kursiv** (`italic`); Mengentext in Karten, Tabellen und Buttons in `Barlow` Regular (nicht kursiv, linksbündig); Code in `Courier New`.
- **Akzentfarbe & Kontrast**: Ausschließlich `#FFC800` (`--gelb`) für Akzente, `//`-Präfixe und Dark-Mode-Überschriften. **Niemals** gelben Text auf weißem Grund verwenden (Kontrast nur 1,55:1) — im Light-Mode nutzt `.gp-hl` automatisch Dunkelgrau (`#2b2b2b`).
- **Logos**: Immer negativ auf dunkel, positiv auf hell. `.closing-slide` benötigt explizit `<img src="./assets/Logos/gepardec-claim-positiv.svg" ...>` im `.right-logo`-Container.
- **Freiraum unten rechts & Überlauf-Schutz (`1920×1080`, `overflow: hidden`)**: Durch das Logo (`right: 48px; bottom: 36px;`) und die Gepardenflecken im Dark Mode niemals Text bis in die rechte untere Ecke laufen lassen. Jede Folie hat exakt `840px` nutzbare Inhaltshöhe (`1080px - 100px top - 140px bottom`):
  - **Titelfolie (`.title-slide`)**: Haupttitel kurz halten (1–2 Zeilen). Bei längeren Titeln oder Untertiteln `padding-top`, `h1`- und `.subtitle`-Größe gezielt reduzieren, damit `.meta` nicht unten abgeschnitten wird.
  - **Überschriften (`h1`)**: Auf Inhaltsfolien immer **einzeilig** formulieren (ein Umbruch kostet ca. `120px` Höhe). Bei technischen/dichten Folien `h1` lokal auf `80–84px` (`margin-bottom: 24–28px`) und `.section-divider h1` auf `112–120px` reduzieren, damit Titel sicher nicht umbrechen.
  - **Dichte Trainings-/Code-Folien**: Bei Kombinationen aus Code, Diagrammen und Listen `ul.gepardec-list li` (`34–38px`, in `.cols-2` `31px`), `pre.gepardec-code` (`22–23px`, Padding `16–18px 22–24px`) und `.gp-lead` (`30–34px`) kompakt halten.
  - **Inline-`<code>` & Diagramme**: Für Inline-`<code>` im Dark/Light-Mode die eingebauten Kontrast-Styles nutzen; für Architektur-/Ablaufgrafiken bevorzugt kontrastreiche **Inline-SVGs** in Gepardec-Farben (`#000000`, `#2B2B2B`, `#FFC800`, `#FFFFFF`) statt grauer PNGs verwenden.
  - **Tabellen (`.gp-table`)**: Maximal 3–4 Zeilen pro Folie; bei mehrzeiligen Zellen Schriftgröße (`26–28px`) und Zell-Padding (`18px 26px`) kompakt halten.
  - **2×2-Karten (`.feature-grid.cols-2`)**: Bei 4 Karten `min-height` reduzieren (ca. `230px`), da zwei Reihen à `320px` sonst die Folienhöhe sprengen.
  - Maximal 5–7 Bulletpoints pro Folie.
- **Flacher Look & keine Emojis**: Keine Schatten, keine Verläufe, keine Emojis.

## Verifikation

Prüfe nach dem Erstellen der Präsentation:
1. Alle relativen Pfade zu `gepardec.css`, `tokens.css`, `fonts/*.woff` und `assets/...` existieren tatsächlich.
2. Starte bei Bedarf einen lokalen HTTP-Server (`python3 -m http.server`) im Präsentationsordner und prüfe, dass keine `404`-Fehler bei CSS, Fonts oder Bildern auftreten.
