package GUIProjekt.Controller;

import GUIProjekt.Model.Quiz;
import GUIProjekt.Model.Verwaltung;
import GUIProjekt.View.CyberMysteryPanel;
import GUIProjekt.View.QuizPanel;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VerwaltungControl implements ActionListener {
    private CyberMysteryControl cyberMysteryControl;
    private final CyberMysteryControl cyberMysteryControl;

    public VerwaltungControl(CyberMysteryControl cyberMysteryControl) {
        this.cyberMysteryControl = cyberMysteryControl;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String ac = e.getActionCommand();
        CyberMysteryPanel view = cyberMysteryControl.getView();
        Verwaltung verwaltung = cyberMysteryControl.getVerwaltung();
        Quiz quiz = cyberMysteryControl.getQuiz();
        if (ac.equals("Neue Frage speichern") || ac.equals("Bildfrage speichern")) {
            String frage = view.getVerwaltungPanel().getFrageEingabe().getText().trim();
            String antwort = view.getVerwaltungPanel().getAntwortEingabe().getText().trim();
            if (frage.isEmpty() || antwort.isEmpty()) {
                JOptionPane.showMessageDialog(view, "Bitte gib eine Frage und eine Antwort ein!", "Fehlende Eingabe", JOptionPane.WARNING_MESSAGE);
            } else {
                int nummer = view.getVerwaltungPanel().getBearbeiteteFrage();
                boolean bildfrage = ac.equals("Bildfrage speichern") || view.getVerwaltungPanel().isBildfrageBearbeiten();
                if (bildfrage) {
                    String bildPfad = view.getVerwaltungPanel().getBildPfadEingabe().getText().trim();
                    if (bildPfad.isEmpty()) {
                        JOptionPane.showMessageDialog(view, "Bitte gib einen Bildpfad ein!", "Fehlender Bildpfad", JOptionPane.WARNING_MESSAGE);
                        return;
                    }
                    if (nummer == -1) {
                        verwaltung.bildfragenHinzufuegen(frage, antwort, bildPfad);
                        verwaltung.bildfragenHinzufuegen(frage, antwort, null);
                    } else {
                        verwaltung.bildfrageBearbeiten(nummer, frage, antwort, bildPfad);
                        verwaltung.bildfrageBearbeiten(nummer, frage, antwort, null);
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
        }
    }
}
