# Gepardec Brand Guidelines

Grundlage: Offizielles Brand-Assets-Dokument (Mai 2024, CREATEAM NEO), Logo-Farbdefinition und Google-Docs-Vorlage.
Claim: **simplify your business** · Hashtag: **#WeckDenGepardenInDir**

## 1. Inhalt und Ton
- Sprich Leser:innen immer mit **du** an. Der Ton ist direkt, selbstbewusst und leicht spielerisch; die Mitarbeitenden sind „die Geparden“, das Team das „gepardec-Rudel“.
- Kurze, konkrete Sätze mit Bildern aus der Gepardenwelt (z. B. „Weck den Geparden in deiner IT.“).
- Headlines sind Aussagen oder Fragen in normaler Groß-/Kleinschreibung mit Punkt oder Fragezeichen. Nur **ein** Schlagwort pro Headline wird in `.gp-hl` / `.gold` hervorgehoben.
- Ein Satz in Versalien (z. B. „DANN PASST DU VIELLEICHT ZU UNS!“) ist die Pointe unter einem Double-Slash-Zitat (`.gp-slash-pointe`), nicht mehr.
- Fachbegriffe bleiben englisch (Cloud Native, Jakarta EE, Quarkus, OpenShift, Security & Compliance). **Keine Emojis.**
- Für ausgefeilte Texte in der Markenstimme ergänzend den Skill `gepardec-brand-voice` nutzen.

## 2. Logo-Regeln (`resources/assets/Logos/`)
- Bevorzuge immer die **SVG-Dateien** unter `assets/Logos/`:
  - `gepardec-claim-*`: Wortmarke + Claim („simplify your business“) — Standard für Folien.
  - `gepardec-wortmarke-*`: Reine Wortmarke für Platzmangel, Favicons oder Kopfzeilen.
- **Kontrast**:
  - Auf schwarzem/dunklem Grund: **negativ** (`gepardec-claim-negativ.svg`).
  - Auf weißem/hellem Grund: **positiv** (`gepardec-claim-positiv.svg`). Niemals die positive Variante auf dunklem Grund verwenden!
  - **1C** (einfarbig): nur bei monochromem Einsatz (`1c-weiss` auf dunkel, `1c-dunkelgrau` auf hell/gelb).
- Logo niemals strecken oder umfärben.

## 3. Gepard, Muster & Slide-Hintergründe
- **Gepardenbilder** (`assets/Gepard/`): Schwarzweiß, gelbe Augen, nur auf reinem Schwarz (`#000000`). Die `*-schwarz.png`-Dateien haben reines `#000000` ohne sichtbare Bildkante. Nicht einfärben.
- **Slide-Hintergründe** (`assets/Slide-Hintergruende/`):
  - `hintergrund-gepardenmuster-ecke-rechts.jpg` (1920×1080, 16:9) — Standard für `.slide-dark`.
  - `hintergrund-gepard-halbgesicht-links.jpg` (6000×3375, 16:9) — Halbgesicht links, rechts freie Fläche für Text (`.slide-dark.bg-halbgesicht`).
  - `hintergrund-gepardenmuster-dunkel.jpg` (2000×1250, 16:10) — Diagonales Musterband (`.slide-dark.bg-muster-dunkel`).
  - `hintergrund-gepard-frontal.jpg` / `hintergrund-gepard-nah.jpg` (2000×1250, 16:10).
- **Gepardenmuster** (`assets/Muster/`): `gepardenmuster.svg` sowie PNGs in `dunkelgrau` und `gelb`. Läuft am Rand aus und kollidiert nie mit Text.

## 4. Flächen & Layout
- **Flacher Look**: Keine Schatten (`box-shadow: none`), keine Verläufe.
- Karten liegen in `--surface` mit großzügigen Radien (`--radius-lg: 24px`).
- **Icons**: Feine Linienicons in `--border-strong` (`#8b8d8c`) mit einem gelben Akzentdetail (`.gp-accent`).
- Fließtext immer linksbündig, niemals Blocksatz.
