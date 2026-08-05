# MedicalSystem – E-Health Consulting Platform

Java-Desktop-Anwendung zur Vermittlung von Arztterminen: Nutzer registrieren sich, hinterlegen ihre Gesundheitsdaten und finden per Umkreissuche passende Ärzte in ihrer Nähe – nach Fachrichtung filterbar. Entwickelt im Rahmen eines 5-köpfigen Teamprojekts an der Frankfurt University of Applied Sciences (Modul Java).

## Funktionen

- **Geodaten-basierte Arztsuche**: Adressen werden über die Geoapify Geocoding API in Koordinaten umgewandelt; Ärzte im gewählten Umkreis werden per Großkreisdistanz-Berechnung (orthodromische Distanz) ermittelt und nach Fachrichtung gefiltert
- **Nutzerverwaltung**: Registrierung, Login mit gesalzenem SHA-256-Passwort-Hashing, Verwaltung von Gesundheitsdaten (Vorerkrankungen, Allergien, Medikamente)
- **Terminverwaltung**: Buchen, Verschieben und Stornieren von Arztterminen inkl. E-Mail-Benachrichtigung und Erinnerungsfunktion
- **Admin-Bereich**: separates Interface zur Verwaltung von Ärzten (Anlegen/Bearbeiten/Löschen) und Nutzerkonten

## Tech-Stack

- **Sprache**: Java
- **GUI**: Java Swing
- **Datenbank**: MySQL (JDBC)
- **Externe APIs**: Geoapify (Geocoding), Gmail SMTP (Benachrichtigungen)
- **Build**: Maven

## Meine Rolle

Teamprojekt mit 5 Mitgliedern. Verantwortlich für:
- **Kompletter Admin-Bereich** (`Admin.java`, `AdminWindow.java`): Anlegen, Bearbeiten und Löschen von Ärzten sowie Verwaltung von Nutzerkonten
- **Datenbankanbindung** (`DBconnection.java`): Aufbau der JDBC-Verbindung, Login-Logik, zentrale Methoden zum Laden von Nutzer-, Arzt- und Terminadaten
- Anteilig in weiteren Modulen: Anbindung der GUI-Buttons an die Datenbank-Logik über PreparedStatements (Speichern/Abrufen von Daten je nach Nutzeraktion)

## Hinweis

Aus einem ursprünglich privaten Team-Repository für Portfolio-Zwecke übernommen. Zugangsdaten (Datenbank, API-Keys) wurden entfernt und werden zur Laufzeit über Umgebungsvariablen (`DB_URL`, `DB_USER`, `DB_PASSWORD`, `GEOAPIFY_API_KEY`, `MAIL_USERNAME`, `MAIL_PASSWORD`) bereitgestellt.
