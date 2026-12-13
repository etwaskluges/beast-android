# Beast – Android-App mit eigenem PHP-Backend

**Persönliches Entwicklungsprojekt (2015–2017)**

`Java` · `Android SDK` · `XML` · `PHP` · `MySQL` · `Client-Server-Architektur`

## Hintergrund

Beast ist eines meiner frühen Softwareprojekte. Ich habe es vor meinem Psychologiestudium und vor dem Aufkommen generativer KI eigenständig entwickelt.

Die Idee war, in einer Hypnosesitzung ein Signal der App als Anker mit einem gewünschten Zustand zu verknüpfen, etwa mit Konzentration. Später sollte dasselbe Signal helfen, den Zustand im Alltag durch Autosuggestion wieder aufzurufen.

Bei meinen damaligen Tests hatte ich den Eindruck, dass das App-Signal grundsätzlich als Anker funktionieren konnte. Für die meisten war der Effekt gemessen am Aufwand einer Hypnosesitzung und der anschließenden App-Nutzung eher gering. Vielversprechend fand ich den Ansatz bei den wenigen Personen, die besonders stark auf hypnotische Suggestionen reagierten. Bei ihnen fiel der beobachtete Effekt deutlich größer aus.

Die dafür notwendigen Technologien habe ich mir anhand des Projekts selbst erarbeitet. Besonders spannend war für mich, die Android-Anwendung mit dem Server kommunizieren zu lassen und bereits freigeschaltete Module auch offline verfügbar zu machen.

## Was die App zeigte

- Auswahl verschiedener Zustände wie Konzentration, Entspannung und Motivation
- Zeitgesteuerte Abläufe mit Countdown und anschließender Selbsteinschätzung
- Registrierung und serverseitige Nutzerverwaltung
- Stufenbasierte Freischaltung von Modulen, mit lokal gespeichertem Freischaltwert
- Versionsmeldungen an den Server und ein separater Update-Check

Beast war ein experimenteller Prototyp. Die Bewertung erfasste die persönliche Wahrnehmung im Ablauf.

<img src="docs/beast-zustand.png" width="300" alt="Emulatoraufnahme des Moduls Konzentriert mit Beschreibung und Zeiteinstellung">

*Modul „Konzentriert“ in der Offline-Demo, aufgenommen im Android-Emulator.*

## Technische Architektur

Die native App verwendet Java und Android-XML. `MainActivity` und der Navigation Drawer führen zu den Ansichten, die Level-Activities steuern den Ablauf über `CountDownTimer`. Der Client sendete Registrierungs- und Versionsdaten als Formularfelder und las die PHP-Antworten als JSON.

Das PHP/MySQL-Backend verwaltete Registrierung, Nutzerstufen und Versionsmeldungen. Eine Admin-Ansicht im Android-Client zeigte Nutzer und ihre Stufe und konnte die Stufe über eine PHP-Schnittstelle ändern.

Aus Spaß an der Technik wollte ich auch ausprobieren, wie sich eine App selbst mit Updates versorgen kann. Weil Beast für die Verteilung außerhalb des Google Play Stores gedacht war, habe ich den CWAC Updater eingebunden. Beim Start konnte die App nach einer neuen Version suchen, die APK herunterladen und die Installation anstoßen.

Für die Offline-Nutzung leitete die App aus einem Teil der Gerätekennung und einem stufenabhängigen Faktor einen lokalen Freischaltwert ab. Fiel die Serverabfrage aus, konnte die App anhand des gespeicherten Werts die zuvor freigeschaltete Stufe wiedererkennen. Das war eine einfache Kodierung für den Prototyp. Für eine belastbare Autorisierung müsste die Freigabe serverseitig abgesichert sein.

```mermaid
flowchart LR
    Client["Android-App: Registrierung, Module und Admin"] -->|HTTP und Formulardaten| Backend["PHP-Schnittstellen"]
    Backend -->|JSON und Nutzerstufe| Client
    Backend --> DB[("MySQL")]
    Client -->|Freischaltwert schreiben und lesen| Local["Lokale Datei"]
```

## Was ich dabei gelernt habe

Beast war meine praktische Einführung in native Android-Entwicklung, eigene Webschnittstellen, datenbankgestützte Nutzerverwaltung und Offline-Funktionalität. Das Projekt steht für eine Arbeitsweise, die mich bis heute begleitet. Ich gehe von einer konkreten Idee aus und erarbeite mir die dafür nötigen technischen Kenntnisse.

## Repository-Stand

| Pfad | Inhalt |
| --- | --- |
| [app/src/main](app/src/main) | Java-Code, Android-XML und Ressourcen |
| [backend](backend) | Bereinigter historischer PHP-Quellcode mit Konfigurationsbeispiel |
| [THIRD_PARTY.md](THIRD_PARTY.md) | Hinweise zu Bibliotheken und Lizenzen |

Die Archivfassung bietet den Einstieg **Offline-Demo öffnen → Module**. Die Module sind direkt zugänglich. Registrierung, Serverabfragen, Upload und Update-Dienst sind deaktiviert. Die archivierten PHP-Skripte weisen Web-Aufrufe ab. Das vollständige MySQL-Schema ist im vorliegenden Bestand nicht enthalten.

Bei der Aufbereitung für GitHub im Jahr 2026 kam KI-Unterstützung für die Dokumentation und die Bereinigung des Quellcodes zum Einsatz. Dabei wurden fest eingetragene Datenbank-Zugangsdaten durch Umgebungsvariablen ersetzt und eine Offline-Demo für das Portfolio vorbereitet.

### Historische Entwicklungsumgebung

| Komponente | Version |
| --- | --- |
| Gradle | 3.3 |
| Android Gradle Plugin | 2.3.0 |
| Android SDK | 25 |
| Android Build Tools | 25.0.0 |
| AppCompat | 21.0.3 |
| Java | JDK 8 |

Eine lokal paketierte Offline-Demo wurde im Android-Emulator gestartet. Für die Screenshot-APK war Android API 24 als Zielversion gesetzt. Der Quellstand verwendet die historische Zielversion API 21. Der vollständige Build über den Gradle-Wrapper konnte in der lokalen Archivumgebung nicht verifiziert werden.
