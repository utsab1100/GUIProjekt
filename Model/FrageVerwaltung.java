
package GUIProjekt.Model;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

/**
 * Verwaltet Fragen, Antworten und zugehörige Bild-URLs,
 * die in einer Textdatei gespeichert werden.
 *
 * Die Klasse stellt Funktionen zum Einlesen, Hinzufügen und
 * Entfernen von Frage-Antwort-Einträgen bereit.
 * Die Daten werden anhand definierter Markierungen aus
 * einer Datei gelesen und in separaten Arrays gespeichert.
 */
public class FrageVerwaltung {

    /**
     * Enthält die aktuell geladenen Fragen.
     */
    private static String[] frageListe;

    /**
     * Enthält die aktuell geladenen Antworten.
     */
    private static String[] antwortListe;

    /**
     * Enthält die aktuell geladenen Bild-URLs.
     * Ein Eintrag ist null, wenn keine Bild-URL vorhanden ist.
     */
    private static String[] bildListe;

    /**
     * Standardpfad zur verwendeten Fragendatei.
     */
    private static String standardURL = "assets/Fragen";

    /**
     * Kennzeichnung für Antwort-Einträge innerhalb der Datei.
     */
    private static String antwortMarkierung = "<antwort> ";

    /**
     * Kennzeichnung für Frage-Einträge innerhalb der Datei.
     */
    private static String frageMarkierung = "<frage> ";

    /**
     * Kennzeichnung für Bild-URLs innerhalb der Datei.
     */
    private static String bildMarkierung = "<bildURL> ";

    /**
     * Liest die Fragen, Antworten und Bild-URLs aus der angegebenen
     * Datei aus und aktualisiert die internen Arrays.
     *
     * Die einzelnen Einträge werden anhand der definierten
     * Markierungen voneinander getrennt.
     *
     * @param fileURL Pfad zur Quelldatei
     * @throws IOException Falls die Datei nicht gelesen werden kann
     */
    private static void refreshListen(String fileURL) throws IOException {
        String file = Files.readString(Path.of(fileURL));
        if (file.isBlank()) {
            frageListe = new String[0];
            antwortListe = new String[0];
            bildListe = new String[0];
            return;
        }
        String[] eintraege = file.replaceAll("\\R", "").split(frageMarkierung, -1);

        String[] bildAufteilung;
        frageListe = new String[eintraege.length - 1];
        antwortListe = new String[eintraege.length - 1];
        bildListe = new String[eintraege.length - 1];

        for (int i = 0; i < eintraege.length - 1; i++) {
            bildAufteilung = eintraege[i + 1].split(bildMarkierung, 2);

            //bildListe
            if (bildAufteilung.length > 1) {
                bildListe[i] = bildAufteilung[1].trim();
            } else {
                bildListe[i] = null;

            }

            //frageListe + antwortListe
            String[] antwortAufteilung = bildAufteilung[0].split(antwortMarkierung, 2);

            frageListe[i] = antwortAufteilung[0];

            if (antwortAufteilung.length > 1 && !antwortAufteilung[1].isBlank()) {
                antwortListe[i] = antwortAufteilung[1];
            } else {
                antwortListe[i] = null;
            }
        }
    }

    /**
     * Gibt eine Kopie der Fragen aus der angegebenen Datei zurück.
     *
     * Vor der Rückgabe werden die internen Arrays mit den aktuellen
     * Daten aus der Datei aktualisiert.
     *
     * @param fileURL Pfad zur Quelldatei
     * @return Kopie der aktuellen Fragenliste
     * @throws IOException Falls die Datei nicht gelesen werden kann
     */
    public static String[] getFrageListe(String fileURL) throws IOException {
        refreshListen(fileURL);
        return frageListe.clone();
    }

    /**
     * Gibt eine Kopie der Fragenliste aus der Standarddatei zurück.
     *
     * @return Kopie der aktuellen Fragenliste
     * @throws IOException Falls die Datei nicht gelesen werden kann
     */
    public static String[] getFrageListe() throws IOException {
        return getFrageListe(standardURL);
    }

    /**
     * Gibt eine Kopie der Antworten aus der angegebenen Datei zurück.
     *
     * Vor der Rückgabe werden die internen Arrays mit den aktuellen
     * Daten aus der Datei aktualisiert.
     *
     * @param fileURL Pfad zur Quelldatei
     * @return Kopie der aktuellen Antwortliste
     * @throws IOException Falls die Datei nicht gelesen werden kann
     */
    public static String[] getAntwortListe(String fileURL) throws IOException {
        refreshListen(fileURL);
        return antwortListe.clone();
    }

    /**
     * Gibt eine Kopie der Antwortliste aus der Standarddatei zurück.
     *
     * @return Kopie der aktuellen Antwortliste
     * @throws IOException Falls die Datei nicht gelesen werden kann
     */
    public static String[] getAntwortListe() throws IOException {
        return getAntwortListe(standardURL);
    }

    /**
     * Gibt eine Kopie der Bild-URLs aus der angegebenen Datei zurück.
     *
     * @param fileURL Pfad zur Quelldatei
     * @return Kopie der aktuellen Bild-URL-Liste
     * @throws IOException Falls die Datei nicht gelesen werden kann
     */
    public static String[] getBildListe(String fileURL) throws IOException {
        refreshListen(fileURL);
        return bildListe.clone();
    }

    /**
     * Gibt eine Kopie der Bild-URL-Liste aus der Standarddatei zurück.
     *
     * @return Kopie der aktuellen Bild-URL-Liste
     * @throws IOException Falls die Datei nicht gelesen werden kann
     */
    public static String[] getBildListe() throws IOException {
        return getBildListe(standardURL);
    }

    /**
     * Fügt einen neuen Frage-Antwort-Eintrag mit optionaler Bild-URL
     * am Ende der angegebenen Datei hinzu.
     *
     * Die Daten werden entsprechend der definierten Markierungen
     * formatiert und an die bestehende Datei angehängt.
     *
     * @param frage Die zu speichernde Frage
     * @param antwort Die zugehörige Antwort
     * @param bildURL Optionale URL des zugehörigen Bildes
     * @param fileURL Pfad zur Zieldatei
     * @throws IllegalArgumentException Falls die Frage oder Antwort null oder leer ist
     * @throws IOException Falls der Eintrag nicht gespeichert werden kann
     */
    public static void addFrage(String frage, String antwort, String bildURL, String fileURL) throws IOException {
        if (frage == null || frage.isBlank()) {
            throw new IllegalArgumentException("Die Frage darf nicht leer sein.");
        }

        if (antwort == null || antwort.isBlank()) {
            throw new IllegalArgumentException("Die Antwort darf nicht leer sein.");
        }

        String formatierung = System.lineSeparator() +
                System.lineSeparator() + frageMarkierung + frage +
                System.lineSeparator() + antwortMarkierung + antwort +
                ((bildURL == null || bildURL.isBlank())? "":(System.lineSeparator() + bildMarkierung + bildURL));
        Files.writeString(Path.of(fileURL), formatierung, StandardOpenOption.APPEND);
    }


    /**
     * Fügt einen neuen Frage-Antwort-Eintrag mit optionaler Bild-URL
     * am Ende der Standarddatei hinzu.
     *
     * @param frage Die zu speichernde Frage
     * @param antwort Die zugehörige Antwort
     * @param bildURL Optionale URL des zugehörigen Bildes
     * @throws IllegalArgumentException Falls die Frage oder Antwort null oder leer ist
     * @throws IOException Falls der Eintrag nicht gespeichert werden kann
     */
    public static void addFrage(String frage, String antwort, String bildURL) throws IOException {
        addFrage(frage, antwort, bildURL, standardURL);
    }

    /**
     * Fügt einen neuen Frage-Antwort-Eintrag ohne Bild-URL
     * am Ende der Standarddatei hinzu.
     *
     * @param frage Die zu speichernde Frage
     * @param antwort Die zugehörige Antwort
     * @throws IllegalArgumentException Falls die Frage oder Antwort null oder leer ist
     * @throws IOException Falls der Eintrag nicht gespeichert werden kann
     */
    public static void addFrage(String frage, String antwort) throws IOException {
        addFrage(frage, antwort, "");
    }

    /**
     * Entfernt den Frage-Antwort-Eintrag an der angegebenen Position
     * aus der Zieldatei.
     *
     * Dazu werden die vorhandenen Einträge zunächst eingelesen,
     * die Datei geleert und anschließend alle nicht zu löschenden
     * Einträge erneut gespeichert.
     *
     * @param index Index des zu entfernenden Eintrags (beginnend bei 0)
     * @param fileURL Pfad zur Zieldatei
     * @throws IOException Falls die Datei nicht gelesen oder beschrieben werden kann
     */
    public static void deleteFrage(int index, String fileURL) throws IOException {
        refreshListen(fileURL);
        Path path = Path.of(fileURL);
        Files.writeString(path, "", StandardOpenOption.TRUNCATE_EXISTING);
        for (int i = 0; i < frageListe.length; i++) {
            if (i != index) {
                addFrage(frageListe[i], antwortListe[i], bildListe[i], fileURL);
            }
        }
        refreshListen(fileURL);
    }

    /**
     * Entfernt den Frage-Antwort-Eintrag an der angegebenen Position
     * aus der Standarddatei.
     *
     * @param index Index des zu entfernenden Eintrags (beginnend bei 0)
     * @throws IOException Falls die Datei nicht gelesen oder beschrieben werden kann
     */
    public static void deleteFrage(int index) throws IOException {
        deleteFrage(index, standardURL);
    }

    /**
     * Führt einen einfachen Test der grundlegenden Verwaltungsfunktionen aus.
     *
     * Dabei werden beispielhaft Fragen aus der Standarddatei ausgelesen
     * und ein neuer Eintrag hinzugefügt.
     */
    public static void main() {
        try {
            System.out.println(getFrageListe("assets/Fragen")[0]);
            System.out.println(getFrageListe("assets/Fragen")[1]);
            addFrage("neue Frage", "eine Antwort ");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Gibt den aktuell festgelegten Standardpfad zur Fragendatei zurück.
     *
     * @return Aktueller Standardpfad
     */
    public static String getStandardURL() {
        return standardURL;
    }

    /**
     * Legt einen neuen Standardpfad für zukünftige Dateizugriffe fest.
     *
     * @param standardURL Neuer Standardpfad zur Fragendatei
     */
    public static void setStandardURL(String standardURL) {
        FrageVerwaltung.standardURL = standardURL;
    }

    /**
     * Gibt die aktuell verwendete Markierung für Antwort-Einträge zurück.
     *
     * @return Aktuelle Antwortmarkierung
     */
    public static String getAntwortMarkierung() {
        return antwortMarkierung;
    }

    /**
     * Legt eine neue Markierung für Antwort-Einträge fest.
     *
     * @param antwortMarkierung Neue Antwortmarkierung
     */
    public static void setAntwortMarkierung(String antwortMarkierung) {
        FrageVerwaltung.antwortMarkierung = antwortMarkierung;
    }

    /**
     * Gibt die aktuell verwendete Markierung für Frage-Einträge zurück.
     *
     * @return Aktuelle Fragemarkierung
     */
    public static String getFrageMarkierung() {
        return frageMarkierung;
    }

    /**
     * Legt eine neue Markierung für Frage-Einträge fest.
     *
     * @param frageMarkierung Neue Fragemarkierung
     */
    public static void setFrageMarkierung(String frageMarkierung) {
        FrageVerwaltung.frageMarkierung = frageMarkierung;
    }

    /**
     * Gibt die aktuell verwendete Markierung für Bild-URLs zurück.
     *
     * @return Aktuelle Bildmarkierung
     */
    public static String getBildMarkierung() {
        return bildMarkierung;
    }

    /**
     * Legt eine neue Markierung für Bild-URLs fest.
     *
     * @param bildMarkierung Neue Bildmarkierung
     */
    public static void setBildMarkierung(String bildMarkierung) {
        FrageVerwaltung.bildMarkierung = bildMarkierung;
    }
}
