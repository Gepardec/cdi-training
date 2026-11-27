# Gepardec Design Tokens (Brand-Assets & Reveal.js)

Quelle: Offizielles Brand-Assets-Dokument (Mai 2024, CREATEAM NEO) sowie `Vorlage Google Slides.pptx`.

## 1. Canvas & Reveal.js Konfiguration
- **Format**: 16:9 Widescreen (`1920 x 1080` px)
- **Reveal.js Setup**:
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

## 2. Farben (Palette & Semantische Tokens)
Die Hexwerte stammen direkt aus dem Farbblatt (`tokens.css` / `tokens.json`).

### Basis-Palette
| Token | Hex | Beschreibung & Kontrastregeln |
| :--- | :--- | :--- |
| `--gelb` | `#ffc800` | Markenakzent (Pantone 123 C / 108 U, CMYK 0/22/100/0). **Als Textfarbe nur auf Schwarz/Dunkelgrau (≥9:1), niemals auf Weiß (1,55:1)!** |
| `--tiefschwarz` | `#000000` | Reines Schwarz für Dark-Backgrounds und Slide-Hintergrundbilder (nahtloser Übergang). |
| `--schwarz` | `#17181a` | Basisfarbe für Text und Icons auf Gelb (`--on-accent`, 11,4:1). |
| `--dunkelgrau` | `#2b2b2b` | Kartenhintergrund auf Schwarz (`--surface`), Text auf hellen Flächen. |
| `--weiss` | `#ffffff` | Heller Hintergrund (`--bg` im Light-Theme), Text auf Schwarz/Dunkelgrau. |
| `--grau-mittel` | `#8b8d8c` | Rahmen (`--border-strong`), Icons, Trennlinien. |
| `--grau-hell` | `#e2dfdc` | Heller Kartenhintergrund (`--surface` im Light-Theme). |
| `--grau-text-hell` | `#a3a5a4` | Gedämpfter Text auf dunklen Flächen (`--text-muted`, 7,2:1 auf Schwarz). |
| `--grau-text-dunkel` | `#595b5a` | Gedämpfter Text auf hellen Flächen (`--text-muted`, 6,8:1 auf Weiß). |
| `--leitsatz` | `#332800` / `#fff4cc` | Fläche für Leitsatz-Blöcke (Dark / Light). |
| `--wasserzeichen` | `#241c00` / `#fff8dc` | Farbe für `DRAFT`-Wasserzeichen (Dark / Light). |

### Semantische Tokens (automatisch pro Folie gebunden)
- `.slide-dark` (Leitthema): `--bg: #000000`, `--surface: #2b2b2b`, `--text: #ffffff`, `--accent-text: #ffc800`
- `.slide-light`: `--bg: #ffffff`, `--surface: #e2dfdc`, `--text: #2b2b2b`, `--accent-text: #2b2b2b`

## 3. Typografie (Offline-fähig via `resources/fonts/*.woff`)
- **Primäre Display-Schrift**: `Barlow Semi Condensed` (Weights 300, 400, 500, normal & italic) — für Headlines, Sublines, Zitate und Double-Slash-Aussagen.
- **Sekundäre Fließtext-Schrift**: `Barlow` (Weights 400, 500) — für Mengentext in Karten, Tabellen und Buttons (nicht kursiv, immer linksbündig).
- **Monospace / Code**: `Courier New` (`.gepardec-code`, nicht kursiv).
- **Größen-Hierarchie (auf 1920×1080)**:
  - Titelfolie Haupttitel: `180px`
  - Zwischenfolie: `168px`
  - Titelfolie Untertitel: `96px`
  - Folien-Überschrift (`h1`): `108px`
  - Folien-Unterüberschrift (`h2`) / Zitat: `62px`
  - Standard-Aufzählung (`.gepardec-list li`): `48px`
  - Fließtext / Spalten: `38–42px`
  - Code-Block: `26px`

## 4. Abstände & Radien
- **Spacing**: `--space-1` (4px) bis `--space-8` (64px)
- **Radien** (flacher Look ohne Schatten/Verläufe):
  - `--radius-sm`: `8px` (Code-Boxen, Tags)
  - `--radius-md`: `14px` (Buttons, Tabellen-Karten)
  - `--radius-lg`: `24px` (FeatureCards, Leitsatz)
  - `--radius-xl`: `32px` (Große Panels)

## 5. Folien-Archetypen (CSS-Klassen auf `<section>`)
| Klasse | Modus | Hintergrund / Asset | Zweck |
| :--- | :--- | :--- | :--- |
| `title-slide` | Dark | `cheetah-bg.png` + `gepardec-claim-negativ.svg` | Titelfolie (`h1`, `.subtitle`, `.meta`) |
| `section-divider` | Dark | `cheetah-bg.png` + `gepardec-claim-negativ.svg` | Zwischenfolie mit Gepard |
| `section-divider-ascii` | Dark | `ascii-cheetah-bg.png` + `gepardec-claim-negativ.svg` | Zwischenfolie mit ASCII-Gepard |
| `slide-light` | Light | `#FFFFFF` + `gepardec-claim-positiv.svg` | Standardfolie hell |
| `slide-dark` | Dark | `hintergrund-gepardenmuster-ecke-rechts.jpg` + `gepardec-claim-negativ.svg` | Standardfolie dunkel |
| `slide-dark bg-muster-dunkel` | Dark | `hintergrund-gepardenmuster-dunkel.jpg` | Dunkle Folie mit diagonalem Muster |
| `slide-dark bg-halbgesicht` | Dark | `hintergrund-gepard-halbgesicht-links.jpg` | Gepard links, Text rechts |
| `slide-dark bg-plain` | Dark | Reines `#000000` ohne Muster | Ruhige dunkle Folie |
| `contact-slide` | Dark | `cheetah-bg.png` + `gepardec-claim-negativ.svg` | Kontaktfolie |
| `closing-slide` | Split | Links `cheetah-bg.png`, rechts `gepardec-claim-positiv.svg` | Schlussfolie 50/50 |
