# Gepardec Slide-Komponenten (Design System)

Alle Komponenten passen sich über semantische CSS-Tokens automatisch an `.slide-light` und `.slide-dark` an.

## 1. FeatureCard (`.feature-grid` + `.gp-card`)
Icon-Text-Kombination auf gerundeter Karte (`--surface`, `--radius-lg`).
```html
<div class="feature-grid">
  <div class="gp-card">
    <svg class="gp-card-icon" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.5">
      <path d="M12 2L2 7l10 5 10-5-10-5z"/>
      <path class="gp-accent" d="M2 17l10 5 10-5"/>
    </svg>
    <div>
      <h3 class="gp-card-title">Cloud Native</h3>
      <p class="gp-card-text">Skalierbare Plattformen mit OpenShift und Quarkus.</p>
    </div>
  </div>
</div>
```
Für 2 Spalten: `<div class="feature-grid cols-2">`.

## 2. Double-Slash Aussage (`.gp-slash`)
Wichtige Aussagen mit gelbem `//` und hängendem Einzug:
```html
<p class="gp-slash">
  <span>
    Weck den <span class="gp-hl">Geparden</span> in deiner IT.
    <span class="gp-slash-pointe">Dann passt du vielleicht zu uns!</span>
  </span>
</p>
```
Kleinere Variante: `<p class="gp-slash gp-slash--small">`.

## 3. Leitsatz-Block (`.gp-lead`)
Kernaussage eines Kapitels in 1–3 Sätzen auf gelblich getönter Fläche:
```html
<div class="gp-lead">
  Modernisierung bedeutet nicht alles neu zu schreiben, sondern gewachsene Systeme gezielt zu entkoppeln.
</div>
```

## 4. Moderne Karten-Tabelle (`.gp-table`)
Jede Zeile ist eine eigene gerundete Karte:
```html
<table class="gp-table">
  <thead>
    <tr><th>Phase</th><th>Fokus</th><th class="gp-num">Dauer</th></tr>
  </thead>
  <tbody>
    <tr><td>Discovery</td><td>Architektur &amp; Domäne</td><td class="gp-num">2 Wochen</td></tr>
    <tr class="gp-row--accent"><td>Rollout</td><td>Produktivbetrieb</td><td class="gp-num">Laufend</td></tr>
  </tbody>
</table>
```

## 5. Button / Call-to-Action (`.gp-button`)
```html
<a href="#kontakt" class="gp-button">Erstgespräch vereinbaren</a>
<a href="#details" class="gp-button gp-button--secondary">Mehr erfahren</a>
```

## 6. Entwurfs-Wasserzeichen (`.gp-draft`)
Auf einer Entwurfsfolie `<section class="slide-light gp-draft-host">` als erstes Kind einfügen:
```html
<section class="slide-light gp-draft-host">
  <div class="gp-draft" aria-hidden="true"></div>
  <h1>ENTWURF</h1>
  ...
</section>
```
