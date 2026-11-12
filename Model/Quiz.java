package GUIProjekt.Model;

public class Quiz {
    private int punkte;
    private String[] fragen;
    private String[] richtigeAntworten;
    private int aktuelleFrage;
    private int anzahlRichtigeAntworten;
    private int falscheAntworten;
    private String[] bildfragen;
    private String[] richtigeBildfragen;
    private int bildaktuelleFrage;
    public Quiz(){
        this.punkte = 0;
        this.aktuelleFrage = 0;
        this.bildaktuelleFrage = 0;
        this.anzahlRichtigeAntworten = 0;
        this.falscheAntworten = 0;
    }
    public int getAnzahlRichtigeAntworten() {
        return anzahlRichtigeAntworten;
    }
    public int getFalscheAntworten() {
        return falscheAntworten;
    }
    public String getAktuelleFrage() {
        return fragen[aktuelleFrage];
    }
    public boolean antwortPruefen(String antwort){
        if(this.richtigeAntworten.length == 0){
            System.out.println("Keine Antworten vorhanden!");
            return false;
        }
        return this.richtigeAntworten[this.aktuelleFrage].equalsIgnoreCase(antwort.trim());
    }
    public boolean antwortPruefenBild(String antwort){
        return this.richtigeBildfragen[bildaktuelleFrage].equalsIgnoreCase(antwort.trim());
    }
    public void richtigeAntwort(){
        this.punkte += 10;
        this.anzahlRichtigeAntworten++;
    }
    public void falscheAntwort(){
        if(this.punkte > 0){
            this.punkte -= 10;
        } else {
            this.punkte = 0;
        }
        this.falscheAntworten++;
    }
    public void naechsteFrage(){
        if(this.aktuelleFrage < this.fragen.length-1){
            this.aktuelleFrage++;
        }
    }
    public void naechstesBild(){
        if(this.bildaktuelleFrage < this.bildfragen.length-1){
            this.bildaktuelleFrage++;
        }
    }
    public void quizReset(){
        this.aktuelleFrage = 0;
        this.bildaktuelleFrage = 0;
        this.punkte = 0;
        this.anzahlRichtigeAntworten = 0;
        this.falscheAntworten = 0;
    }
    public void quizBildStarten(){
        this.bildaktuelleFrage = 0;
    }
    public String getAktuelleBildfrage(){
        return bildfragen[bildaktuelleFrage];
    }
    public int getBildaktuelleFrage() {
        return bildaktuelleFrage;
    }
    public int getAktuelleFrageNummer(){
        return aktuelleFrage;
    }
    public int getAnzahlFragen(){
        return fragen.length;
    }
    public int getAnzahlBildfragen(){
        return bildfragen.length;
    }
    public int getPunkte(){return punkte;}
    public void setFragen(String[] fragen, String[] antworten, String[] bildfragen, String[] bildAntworten){
        this.fragen = fragen;
        this.richtigeAntworten = antworten;
        this.bildfragen = bildfragen;
        this.richtigeBildfragen = bildAntworten;
        this.aktuelleFrage = 0;
        this.bildaktuelleFrage = 0;
    }
}
