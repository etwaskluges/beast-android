# Historisches Beast-Backend

Dieser Ordner dokumentiert den jüngsten erhaltenen PHP-Stand. Er zeigt, wie die App Registrierung, Level-Freigaben, Versionsmeldungen und Uploads angebunden hatte. Jeder PHP-Einstieg lädt `db_config.php`, die HTTP-Aufrufe abweist. Die PHP-Dateien enthalten alte MySQL-Aufrufe und setzen Tabellen voraus, deren vollständiges Schema im Archivbestand fehlt.

## Konfiguration

[.env.example](.env.example) listet die vier vom Prozess benötigten Variablen. Sie werden über `getenv()` gelesen. Wer die Verbindungskonfiguration lokal untersucht, setzt die Variablen in der Shell oder über das eigene Werkzeug zum Laden einer `.env`-Datei. Die Anwendung lädt diese Datei nicht selbst. Die Konfiguration meldet fehlende oder leere Variablen anhand ihrer Namen.

Die Zugangsdaten lagen im Original an mehreren Stellen, unter anderem in der Registrierung, der Versionsmeldung und der Admin-Abfrage. Diese Verbindungen nutzen jetzt dieselbe Konfiguration. Die historischen Gerätekennungen und der daran gekoppelte Beispiel-Eintrag für das Punktesystem sind entfernt.
