package GUIProjekt.Model;

public class Frage {
    private String frage;
    private String antwort;
    private String bildPfad;
    public Frage(String frage, String anwort, String bildPfad){
        this.frage=frage;
        this.antwort=anwort;
        this.bildPfad=bildPfad;
    }

    public String getFrage() {
        return frage;
    }

    public void setFrage(String frage) {
        this.frage = frage;
    }

    public String getBildPfad() {
        return bildPfad;
    }

    public void setBildPfad(String bildPfad) {
        this.bildPfad = bildPfad;
    }

    public String getAntwort() {
        return antwort;
    }

    public void setAntwort(String antwort) {
        this.antwort = antwort;
    }
}
