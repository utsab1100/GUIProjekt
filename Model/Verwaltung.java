package GUIProjekt.Model;
import java.io.*;
import java.util.Scanner;

public class Verwaltung {
    private String[] fragen;
    private String[] richtigeAntworten;
    private String[] bildfragen;
    private String[] richtigeBildfragen;
    private int bildaktuelleFrage;
    public Verwaltung(){
        this.fragen = new String[]{
                "Wie nennt man den Angriff, durch gefälschte Emails das Passwort zu stehlen?", //1.Frage
                "Wofür steht die Abkürzung MFA", //2.Frage
                "Welche Sicherheitsmaßnahme blockiert unerlaubte Zugriffe auf ein Netzwerk?",//3.Frage
                "Wie nennt man Schadsoftware, die Dateien verschlüsselt und Lösegeld fordert?",//4.Frage
                "Wie nennt man die Manipulation von Menschen, um vertrauliche Informationen zu erhalten?",//5.Frage
                "Was bedeutet DDoS",//6.Frage
                "Wie nennt man eine Sicherheitskopie von wichtigen Daten?",//7. Frage
                "Wie nennt man das Programm, das heimlich Informationen sammelt?", // 8. Frage
        };
        this.richtigeAntworten = new String[]{
                "Phishing",//1. Antwort
                "Multi-Faktor-Authentifizierung",//2. Antwort
                "Firewall",//3. Antwort
                "Ransomware",//4. Antwort
                "Social-Engineering",//5. Antwort
                "Distributed-Denial-of-Service",//6. Antwort
                "Backup",//7. Antwort
                "Spyware"//8. Antwort
        };
        this.bildfragen = new String[]{
                "Was für eine Cyberattacke ist auf dem Bild zu sehen?",//9.Frage
                "Welche Cyberattacke ist auf dem Bild sichtbar?",//10.Frage
                "Was für eine Cyberattacke führt der Verdächtige auf?"//11.Frage
        };
        this.richtigeBildfragen = new String[]{
                "Man-in-the-middle",//9.Antwort
                "DDoS-Angriff",//10.Antwort
                "DNS poisoning"//11.Antwort
        };
    }
    public String getAktuelleBildfrage(){
        return bildfragen[bildaktuelleFrage];
    }
    public int getBildaktuelleFrage() {
        return bildaktuelleFrage;
    }
    public int getAnzahlFragen(){
        return fragen.length;
    }
    public int getAnzahlBildfragen(){
        return bildfragen.length;
    }
    public String[] getFragen() {
        return fragen;
    }
    public String[] getRichtigeAntworten() {
        return richtigeAntworten;
    }
    public String[] getBildfragen() {
        return bildfragen;
    }
    public String[] getRichtigeBildfragen(){return this.richtigeBildfragen;}
    public void datenSpeichern() {
        try {
            FileWriter write = new FileWriter("daten.txt");
            PrintWriter ausgabe = new PrintWriter(write);
            // Textfragen speichern
            ausgabe.println("[TEXTFRAGEN]");
            for (int i = 0; i < fragen.length; i++) {
                ausgabe.println("FRAGE: " + fragen[i]);
                ausgabe.println("ANTWORT: " + richtigeAntworten[i]);
                ausgabe.println();
            }
            // Bildfragen speichern
            ausgabe.println("[BILDFRAGEN]");
            for (int i = 0; i < bildfragen.length; i++) {
                ausgabe.println("FRAGE: " + bildfragen[i]);
                ausgabe.println("ANTWORT: " + richtigeBildfragen[i]);
                ausgabe.println();
            }
            ausgabe.close();
            System.out.println("Daten wurden gespeichert.");
        } catch (IOException e) {
            System.out.println("Fehler beim Speichern: " + e.getMessage());
        }
    }
    public void frageHinzufuegen(String frage, String antwort){
        String[] neueFragen = new String[this.fragen.length + 1];
        String[] neueAntworten = new String[this.richtigeAntworten.length + 1];
        for (int i = 0; i < this.fragen.length; i++) {
            neueFragen[i] = this.fragen[i];
            neueAntworten[i] = this.richtigeAntworten[i];
        }
        neueFragen[this.fragen.length] = frage;
        neueAntworten[this.richtigeAntworten.length] = antwort;
        fragen = neueFragen;
        richtigeAntworten = neueAntworten;
    }
    public void frageBearbeiten(int nummer, String frage, String antwort){
        this.fragen[nummer] = frage;
        this.richtigeAntworten[nummer] = antwort;
    }
    public void bildfrageBearbeiten(int nummer, String frage, String antwort){
        this.bildfragen[nummer] = frage;
        this.richtigeBildfragen[nummer] = antwort;
    }
    public void frageLoeschen(int nummer){
        if(nummer < 0 || nummer >= this.fragen.length){
            return;
        }
        String neueFragen[] = new String[this.fragen.length-1];
        String neueAntworten[] = new String[this.richtigeAntworten.length-1];
        for(int i = 0; i < nummer; i++){
            neueFragen[i] = this.fragen[i];
            neueAntworten[i] = this.richtigeAntworten[i];
        }
        for (int i = nummer; i < neueFragen.length; i++) {
            neueFragen[i] = this.fragen[i+1];
            neueAntworten[i] = this.richtigeAntworten[i+1];
        }
        this.fragen = neueFragen;
        this.richtigeAntworten = neueAntworten;
    }
    public void bildfrageloeschen(int nummer){
        if(nummer < 0 || nummer >= this.bildfragen.length){
            return;
        }
        String neueBildFragen[] = new String[this.bildfragen.length-1];
        String neueBildAntworten[] = new String[this.richtigeBildfragen.length -1];
        for(int i = 0; i < nummer; i++){
            neueBildFragen[i] = this.bildfragen[i];
            neueBildAntworten[i] = this.richtigeBildfragen[i];
        }
        for(int i = nummer; i < neueBildFragen.length; i++){
            neueBildFragen[i] = this.bildfragen[i+1];
            neueBildAntworten[i] = this.richtigeBildfragen[i+1];
        }
        this.bildfragen = neueBildFragen;
        this.richtigeBildfragen = neueBildAntworten;
    }
    public void datenLaden(){
        try{
            Scanner scanner = new Scanner(new File("daten.txt"));
            this.fragen = new String[0];
            this.richtigeAntworten = new String[0];
            this.bildfragen = new String[0];
            this.richtigeBildfragen = new String[0];
            boolean textFragen = false;
            boolean bildFragen = false;
            while(scanner.hasNextLine()){
                String zeile = scanner.nextLine();
                if(zeile.equals("[TEXTFRAGEN]")){
                    textFragen = true;
                    bildFragen = false;
                } else if(zeile.equals("[BILDFRAGEN]")){
                    textFragen = false;
                    bildFragen = true;
                } else if((textFragen||bildFragen) && zeile.startsWith("FRAGE: ")){
                    String frage = zeile.substring(7);
                    if(scanner.hasNextLine()) {
                        String antwortZeile = scanner.nextLine();
                        if (antwortZeile.startsWith("ANTWORT: ")) {
                            String antwort = antwortZeile.substring(9);
                            if(textFragen) {
                                System.out.println("Textfrage geladen: " + frage);
                                this.frageHinzufuegen(frage, antwort);
                            } else if (bildFragen) {
                                System.out.println("Bildfrage geladen: " + frage);
                                this.bildfragenHinzufuegen(frage, antwort);
                            }
                        }
                    }
                }
            }
            System.out.println("Geladene Textfragen: " + this.fragen.length);
            System.out.println("Geladene Bildfragen: " + this.bildfragen.length);
            System.out.println("Daten wurden geladen!");
            scanner.close();
        } catch(IOException e){
            System.out.println("Fehler beim Laden: " + e.getMessage());
        }
        if (fragen.length > 0) {
            System.out.println("Erste Frage: " + fragen[0]);
        } else {
            System.out.println("Es wurden keine Fragen geladen!");
        }
    }
    public void bildfragenHinzufuegen(String frage, String antwort){
        String[] neueFragen = new String[bildfragen.length+1];
        String[] neueAntworten = new String[richtigeBildfragen.length+1];
        for (int i = 0; i < bildfragen.length; i++) {
            neueFragen[i] = this.bildfragen[i];
            neueAntworten[i] = this.richtigeBildfragen[i];
        }
        neueFragen[this.bildfragen.length] = frage;
        neueAntworten[this.richtigeBildfragen.length] = antwort;
        this.bildfragen = neueFragen;
        this.richtigeBildfragen = neueAntworten;
    }
}
