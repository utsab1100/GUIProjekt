package GUIProjekt.Controller;

import GUIProjekt.Model.Quiz;
import GUIProjekt.View.CyberMysteryPanel;
import GUIProjekt.View.QuizPanel;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class QuizControl implements ActionListener {
    private final CyberMysteryControl cyberMysteryControl;

    public QuizControl(CyberMysteryControl cyberMysteryControl) {
        this.cyberMysteryControl = cyberMysteryControl;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String ac = e.getActionCommand();
        QuizPanel quizView = cyberMysteryControl.getQuizView();
        Quiz quiz = cyberMysteryControl.getQuiz();
        CyberMysteryPanel view = cyberMysteryControl.getView();
        if (ac.equals("Antwort prüfen")) {
            String eingabe = quizView.getEingabe().trim();
            if (eingabe.isEmpty()) {
                JOptionPane.showMessageDialog(quizView, "Bitte gib eine Antwort ein!", "Leere Eingabe", JOptionPane.WARNING_MESSAGE);
                return;
            }
            // Speichert richtig oder falsch die Antwort
            boolean richtig;
            //  Text oder Bildfragen
            if (!cyberMysteryControl.isBildModus()) {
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
            if (!cyberMysteryControl.isBildModus()) {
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
                        cyberMysteryControl.setBildModus(true);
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
            cyberMysteryControl.setBildModus(false);
            view.menue();
        }
    }
}
