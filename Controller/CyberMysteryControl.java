package GUIProjekt.Controller;
import GUIProjekt.View.*;
import GUIProjekt.Model.*;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.*;
public class CyberMysteryControl implements ActionListener {
    private Verwaltung verwaltung;
    private Quiz quiz;
    private Mystery mystery;
    private CyberMystery model;
    private CyberMysteryPanel view;
    private CyberMysteryFrame frame;
    private QuizPanel quizView;
    private boolean bildModus = false;
    public CyberMysteryControl() {
        model = new CyberMystery();
        verwaltung = model.getVerwaltung();
        quiz = model.getQuiz();
        mystery = model.getMystery();
        view = new CyberMysteryPanel();
        frame = new CyberMysteryFrame(view);
        view.getQuizbtn().addActionListener(this);
        view.getExitbtn().addActionListener(this);
        view.getVerwaltungsbtn().addActionListener(this);
        view.getMysterybtn().addActionListener(this);
        verwaltung.datenLaden();
        quiz.setFragen(verwaltung.getFragen(), verwaltung.getRichtigeAntworten(), verwaltung.getBildfragen(), verwaltung.getRichtigeBildfragenAntworten());
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        String ac = e.getActionCommand();
        System.out.println("ActionCommand: " + ac);
        if (ac.equals("Quiz")) {
            this.quiz.quizReset();
            bildModus = false;
            view.quizAnzeigen();
            quizView = view.getQuizPanel();
            quizView.getContinuebtn().addActionListener(this);
            quizView.getBacktomenu().addActionListener(this);
            quizView.setAktuelleFrage(quiz.getAktuelleFrage());
            quizView.setPunkte(quiz.getPunkte());
            quizView.setFrageZaehler(1, quiz.getAnzahlFragen() + quiz.getAnzahlBildfragen());
        } else if (ac.equals("Antwort prüfen")) {
            String eingabe = quizView.getEingabe().trim();
            if (eingabe.isEmpty()) {
                JOptionPane.showMessageDialog(quizView, "Bitte gib eine Antwort ein!", "Leere Eingabe", JOptionPane.WARNING_MESSAGE);
                return;
            }
            // Speichert richtig oder falsch den Antwort
            boolean richtig;
            //  Text oder Bildfragen
            if (!bildModus) {
                richtig = quiz.antwortPruefen(eingabe);
            } else {
                richtig = quiz.antwortPruefenBild(eingabe);
            }
            // Farbänderung + Punkte
            if (richtig) {
                quiz.richtigeAntwort();
            } else {
                quiz.falscheAntwort();
            }
            quizView.setPunkte(quiz.getPunkte());
            quizView.farbeAenderung(richtig);
            // Zuerst alle Textfragen durchgehen
            if (!bildModus) {
                // Überprufen ob weitere Textfragen
                if (quiz.getAktuelleFrageNummer() < quiz.getAnzahlFragen() - 1) {
                    // Zur nächsten Textfrage
                    quiz.naechsteFrage();
                    quizView.setAktuelleFrage(quiz.getAktuelleFrage());
                    // Aktuelle Frage + Gesamtzahl d Fragen anzeigen
                    quizView.setFrageZaehler(quiz.getAktuelleFrageNummer() + 1, quiz.getAnzahlFragen() + quiz.getAnzahlBildfragen());
                } else {
                    // Überprüfen ob Bildfragen gibt
                    if (quiz.getAnzahlBildfragen() > 0) {
                        // Bildmodus wechseln
                        bildModus = true;
                        quiz.quizBildStarten();
                        quizView.zeigeBildfrage(quiz.getAktuelleBildfrage(), quiz.getBildaktuelleFrage());
                        quizView.setFrageZaehler(quiz.getAnzahlFragen() + 1, quiz.getAnzahlFragen() + quiz.getAnzahlBildfragen());
                    } else {
                        // Quiz beendet wenn keine Bildfragen mehr
                        quizView.quizFertig();
                        quizView.statistikAnzeigen(quiz.getAnzahlRichtigeAntworten(), quiz.getFalscheAntworten(), quizView.getSekunden());
                    }
                }
            } else {
                // Bildfragen noch vorhanden oder nicht
                if (quiz.getBildaktuelleFrage() < quiz.getAnzahlBildfragen() - 1) {
                    quiz.naechstesBild();
                    quizView.zeigeBildfrage(quiz.getAktuelleBildfrage(), quiz.getBildaktuelleFrage());
                    quizView.setFrageZaehler(quiz.getAnzahlFragen() + quiz.getBildaktuelleFrage() + 1, quiz.getAnzahlFragen() + quiz.getAnzahlBildfragen());
                } else {
                    // Quiz fertig absolut
                    quizView.quizFertig();
                    quizView.statistikAnzeigen(quiz.getAnzahlRichtigeAntworten(), quiz.getFalscheAntworten(), quizView.getSekunden());
                    System.out.println("Quiz beendet –> Statistik wird geöffnet.");
                }
            }
        } else if (ac.equals("Zurück zum Menü")) {
            bildModus = false;
            this.view.menue();
        } else if(ac.equals("Beenden")){
            System.exit(0);
        } else if (ac.equals("Verwaltung")) {
            verwaltung.datenLaden();
            view.verwaltungAnzeigen(verwaltung.getFragen(), verwaltung.getRichtigeAntworten(), verwaltung.getBildfragen(), verwaltung.getRichtigeBildfragenAntworten(), this);
            quiz.setFragen(verwaltung.getFragen(), verwaltung.getRichtigeAntworten(), verwaltung.getBildfragen(), verwaltung.getRichtigeBildfragenAntworten());
        } else if (ac.equals("Neue Frage speichern") || ac.equals("Bildfrage speichern")) {
            String frage = view.getVerwaltungPanel().getFrageEingabe().getText().trim();
            String antwort = view.getVerwaltungPanel().getAntwortEingabe().getText().trim();
            if (frage.isEmpty() || antwort.isEmpty()) {
                JOptionPane.showMessageDialog(view, "Bitte gib eine Frage und eine Antwort ein!", "Fehlende Eingabe", JOptionPane.WARNING_MESSAGE);
            } else {
                int nummer = view.getVerwaltungPanel().getBearbeiteteFrage();
                boolean bildfrage = ac.equals("Bildfrage speichern") || view.getVerwaltungPanel().isBildfrageBearbeiten();
                if (bildfrage) {
                    String bildPfad = view.getVerwaltungPanel().getBildPfadEingabe().getText().trim();
                    if(bildPfad.isEmpty()){
                        JOptionPane.showMessageDialog(view, "Bitte gib einen Bildpfad ein!");
                        return;
                    }
                    if (nummer == -1) {
                        verwaltung.bildfragenHinzufuegen(frage, antwort,bildPfad);
                    } else {
                        verwaltung.bildfrageBearbeiten(nummer, frage, antwort,bildPfad);
                    }
                } else if (nummer == -1) {
                    verwaltung.frageHinzufuegen(frage, antwort);
                } else {
                    verwaltung.frageBearbeiten(nummer, frage, antwort);
                }
                view.getVerwaltungPanel().setBearbeiteteFrage(-1);
                verwaltung.datenSpeichern();
                verwaltung.datenLaden();
                view.verwaltungAnzeigen(verwaltung.getFragen(), verwaltung.getRichtigeAntworten(), verwaltung.getBildfragen(), verwaltung.getRichtigeBildfragenAntworten(), this);
                quiz.setFragen(verwaltung.getFragen(), verwaltung.getRichtigeAntworten(), verwaltung.getBildfragen(), verwaltung.getRichtigeBildfragenAntworten());
            }
        } else if (ac.startsWith("Frage löschen:")) {
            String nummerText = ac.substring(14);
            int nummer = Integer.parseInt(nummerText);
            int auswahl = JOptionPane.showConfirmDialog(view, "Frage wirklich löschen?", "Frage löschen", JOptionPane.YES_NO_OPTION);
            if (auswahl == JOptionPane.YES_OPTION) {
                verwaltung.frageLoeschen(nummer);
                verwaltung.datenSpeichern();
                verwaltung.datenLaden();
                view.verwaltungAnzeigen(verwaltung.getFragen(), verwaltung.getRichtigeAntworten(), verwaltung.getBildfragen(), verwaltung.getRichtigeBildfragenAntworten(), this);
                quiz.setFragen(verwaltung.getFragen(), verwaltung.getRichtigeAntworten(), verwaltung.getBildfragen(), verwaltung.getRichtigeBildfragenAntworten());
            }
        } else if (ac.startsWith("Bildfrage löschen:")) {
            String nummerText = ac.substring(19);
            int nummer = Integer.parseInt(nummerText);
            int auswahl = JOptionPane.showConfirmDialog(view, "Bildfrage wirklich löschen?", "Bildfrage löschen", JOptionPane.YES_NO_OPTION);
            if (auswahl == JOptionPane.YES_OPTION) {
                verwaltung.bildfrageloeschen(nummer);
                verwaltung.datenSpeichern();
                verwaltung.datenLaden();
                view.verwaltungAnzeigen(verwaltung.getFragen(), verwaltung.getRichtigeAntworten(), verwaltung.getBildfragen(), verwaltung.getRichtigeBildfragenAntworten(), this);
                quiz.setFragen(verwaltung.getFragen(), verwaltung.getRichtigeAntworten(), verwaltung.getBildfragen(), verwaltung.getRichtigeBildfragenAntworten());
            }
        } else if (ac.equals("Mystery")) {
            System.out.println("Mystery Button wird gedrückt!");
            view.getMysteryPanel().fallErklaerung(this);
        } else if (ac.equals("Ermittlung starten")) {
            System.out.println("Mystery Button wird gedrückt!");
            view.mysteryGame();
        }
    }
    public static void main(String[] args) {
        new CyberMysteryControl();
    }
}
