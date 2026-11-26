package GUIProjekt.Model;

import java.io.IOException;
public class Mystery {
    private int punkte;
    private int fehler;
    private String[] hinweise;
    private String[] verdaechtige;
    private String taeter;
    private String loesungswort;
    private String aktuelleFrage;
    private int aktuelleFrageIndex;
    private String fileURL = "asstes/MysteryFragen";
    private int anzahlVersuche;

    public Mystery(){
        this.punkte = 0;
        this.fehler = 0;
        this.fehler = 0;
        this.aktuellerHinweis = 0;
        this.hinweise = new String[]{
                "",
                "",
                ""
        };
        this.verdaechtige = new String[]{
                "Verdaechtiger 1",
                "Verdaechtiger 2",
                "Verdaechtiger 3",
                "Verdaechtiger 4",
                "Verdaechtiger 5"
        };
        this.taeter = "Verdaechtiger 2";
    }
    private int aktuellerHinweis;
    public int getPunkte() {
        return punkte;
    }
    public int getFehler() {
        return fehler;
    }
    public int getAktuellerHinweis(){return aktuellerHinweis;}
    public String[] getVerdaechtige(){return verdaechtige;}
    public String getLoesungswort(){return loesungswort;}
    public void anzahlFehler(){
        if(this.fehler > 0){
            this.fehler++;
        }
    }
    public boolean[] antwortPruefen(String benutzereingabe, String loesungswort) throws IOException {
        String loesungString = loesungswort.toLowerCase();
        loesungString = loesungString.replace("ä","ae");
        loesungString = loesungString.replace("ö", "oe");
        loesungString = loesungString.replace("ü", "ue");
        char[] loesung = loesungString.toCharArray();
        char[] antwortChar = benutzereingabe.toLowerCase().toCharArray();

        boolean[] richtigeEingabe = new boolean[antwortChar.length];
        for (int i = 0; i < antwortChar.length; i++) {
            if (antwortChar[i] == loesung[i]) {
                richtigeEingabe[i] = true;
            } else {
                richtigeEingabe[i] = false;
            }
        }

        return richtigeEingabe;
    }
    public boolean[] antwortPruefen(String benutzereingabe) throws IOException {
        return antwortPruefen(benutzereingabe, loesungswort);
    }
    public boolean alleBuchstabenRichtig(boolean[] pruefErgebnis) throws IOException {
        boolean bool = true;
        for (int i = 0; i < pruefErgebnis.length && bool; i++) {
            bool = pruefErgebnis[i];
        }
        return bool;
    }
    public void naechsteFrage() throws IOException {
        String[] frageListe = FrageVerwaltung.getFrageListe(fileURL);
        String[] antwortListe = FrageVerwaltung.getAntwortListe(fileURL);
        aktuelleFrage = frageListe[aktuelleFrageIndex % frageListe.length];
        loesungswort = antwortListe[aktuelleFrageIndex % antwortListe.length];
    }
    public void mysteryReset() {
        this.punkte = 0;
        this.fehler = 3;
        this.aktuelleFrageIndex = 0;
        this.aktuellerHinweis = 0;
        this.anzahlVersuche = 0;
    }
    public void punkteBerechnen(String benutzereingabe) {
        int punkteProFrage = 40;
        punkte += punkteProFrage * (0.5 + (2.0/anzahlVersuche));
    }
}
