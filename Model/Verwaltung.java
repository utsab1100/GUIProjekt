package GUIProjekt.Model;
import java.io.*;
import java.util.Scanner;

public class Verwaltung {
    private Frage[] fragen;
    private Frage[] bildfragen;
    public Verwaltung(){
        this.fragen = new Frage[]{
                new Frage("Wie nennt man den Angriff, durch gefälschte Emails das Passwort zu stehlen?","Phishing",null),
                new Frage("Wofür steht die Abkürzung MFA?","Multi-Faktor-Authentifizierung",null),
                new Frage("Welche Sicherheitsmaßnahme blockiert unerlaubte Zugriffe auf ein Netzwerk?","Firewall",null),
                new Frage("Wie nennt man Schadsoftware, die Dateien verschlüsselt und Lösegeld fordert?","Ransomware",null),
                new Frage("Wie nennt man die Manipulation von Menschen, um vertrauliche Informationen zu erhalten?", "Social-Engineering", null),
                new Frage("Was bedeutet DDoS?","Distributed-Denial-of-Service",null),
                new Frage("Wie nennt man eine Sicherheitskopie von wichtigen Daten?", "Backup",null),
                new Frage("Wie nennt man das Programm, das heimlich Informationen sammelt?", "Spyware", null)
        };
        this.bildfragen = new Frage[]{
                new Frage("Was für eine Cyberattacke ist auf dem Bild zu sehen?", "Man-in-the-middle", "bilder/mitm.png"),
                new Frage("Welche Cyberattacke ist auf dem Bild sichtbar?", "DDoS-Angriff", "bilder/ddos.png"),
                new Frage("Was für eine Cyberattacke führt der Verdächtige auf?", "DNS poisoning", "bilder/dns.png")
        };
    }
    public int getAnzahlFragen(){
        return this.fragen.length;
    }
    public int getAnzahlBildFragen(){
        return this.bildfragen.length;
    }
    public String[] getFragen() {
        String[] textfragen = new String[this.fragen.length];
        for(int i = 0; i < this.fragen.length; i++){
            textfragen[i] = this.fragen[i].getFrage();
        }
        return textfragen;
    }
    public String[] getRichtigeAntworten() {
        String[] antworten = new String[this.fragen.length];
        for(int i = 0; i < this.fragen.length; i++){
            antworten[i] = this.fragen[i].getAntwort();
        }
        return antworten;
    }
    public String[] getBildfragen() {
        String[] textfragen = new String[bildfragen.length];
        for(int i = 0; i < this.bildfragen.length;i++){
            textfragen[i] = this.bildfragen[i].getFrage();
        }
        return textfragen;
    }
    public String[] getRichtigeBildfragenAntworten(){
        String[] antworten = new String[bildfragen.length];
        for(int i = 0; i < this.bildfragen.length;i++){
            antworten[i] = this.bildfragen[i].getAntwort();
        }
        return antworten;
    }
    public String getBildPfad(int nummer){
        if(nummer >= 0 && nummer < bildfragen.length){
            return this.bildfragen[nummer].getBildPfad();
        }
        return null;
    }
    public void datenSpeichern() {
        try {
            FileWriter write = new FileWriter("daten.txt");
            PrintWriter ausgabe = new PrintWriter(write);
            // Textfragen speichern
            ausgabe.println("[TEXTFRAGEN]");
            for (int i = 0; i < fragen.length; i++) {
                ausgabe.println("FRAGE: " + fragen[i].getFrage());
                ausgabe.println("ANTWORT: " + fragen[i].getAntwort());
                ausgabe.println();
            }
            // Bildfragen speichern
            ausgabe.println("[BILDFRAGEN]");
            for (int i = 0; i < bildfragen.length; i++) {
                ausgabe.println("FRAGE: " + bildfragen[i].getFrage());
                ausgabe.println("ANTWORT: " + bildfragen[i].getAntwort());
                ausgabe.println("BILD:" + bildfragen[i].getBildPfad());
                ausgabe.println();
            }
            ausgabe.close();
            System.out.println("Daten wurden gespeichert.");
        } catch (IOException e) {
            System.out.println("Fehler beim Speichern: " + e.getMessage());
        }
    }
    public void frageHinzufuegen(String frage, String antwort){
        Frage[] neueFragen = new Frage[this.fragen.length+1];
        for (int i = 0; i < fragen.length; i++) {
            neueFragen[i] = this.fragen[i];
        }
        neueFragen[fragen.length] = new Frage(frage,antwort,null);
        this.fragen = neueFragen;
    }
    public void frageBearbeiten(int nummer, String frage, String antwort){
        if (nummer >= 0 && nummer < fragen.length) {
            fragen[nummer].setFrage(frage);
            fragen[nummer].setAntwort(antwort);
        }
    }
    public void bildfrageBearbeiten(int nummer, String frage, String antwort, String bildPfad){
        if (nummer >= 0 && nummer < bildfragen.length) {
            bildfragen[nummer].setFrage(frage);
            bildfragen[nummer].setAntwort(antwort);
            bildfragen[nummer].setBildPfad(bildPfad);
        }
    }
    public void frageLoeschen(int nummer){
        if(nummer < 0 || nummer >= this.fragen.length){
            return;
        }
        Frage neueFragen[] = new Frage[this.fragen.length-1];
        for(int i = 0; i < nummer; i++){
            neueFragen[i] = this.fragen[i];
        }
        for (int i = nummer; i < neueFragen.length; i++) {
            neueFragen[i] = this.fragen[i+1];
        }
        this.fragen = neueFragen;
    }
    public void bildfrageloeschen(int nummer){
        if(nummer < 0 || nummer >= this.bildfragen.length){
            return;
        }
        Frage neueBildFragen[] = new Frage[this.bildfragen.length-1];
        for(int i = 0; i < nummer; i++){
            neueBildFragen[i] = this.bildfragen[i];
        }
        for(int i = nummer; i < neueBildFragen.length; i++){
            neueBildFragen[i] = this.bildfragen[i+1];
        }
        this.bildfragen = neueBildFragen;
    }
    public void datenLaden(){
        try{
            Scanner scanner = new Scanner(new File("daten.txt"));
            this.fragen = new Frage[0];
            this.bildfragen = new Frage[0];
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
                                String bildPfad = null;
                                System.out.println("Bildfrage geladen: " + frage);
                                if(scanner.hasNextLine()){
                                    String bildZeile = scanner.nextLine();
                                    if(bildZeile.startsWith("BILD: ")){
                                        bildPfad = bildZeile.substring(6);
                                    }
                                }
                                this.bildfragenHinzufuegen(frage, antwort, bildPfad);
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
    public void bildfragenHinzufuegen(String frage, String antwort, String bildPfad){
        Frage[] neueBildfragen = new Frage[bildfragen.length+1];
        for (int i = 0; i < bildfragen.length; i++) {
            neueBildfragen[i] = this.bildfragen[i];
        }
       neueBildfragen[bildfragen.length]=new Frage(frage,antwort,bildPfad);
       this.bildfragen = neueBildfragen;
    }
}
