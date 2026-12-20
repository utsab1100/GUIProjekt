package GUIProjekt.Controller;
import GUIProjekt.View.*;
import GUIProjekt.Model.*;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.*;
public class CyberMysteryControl {
    private Verwaltung verwaltung;
    private Quiz quiz;
    private Mystery mystery;
    private CyberMystery model;
    private CyberMysteryPanel view;
    private CyberMysteryFrame frame;
    private QuizPanel quizView;
    private boolean bildModus = false;
    private MysteryControl mysteryControl;
    private QuizControl quizControl;
    private VerwaltungControl verwaltungControl;
    private HauptmenueControl hauptmenueControl;

    public Verwaltung getVerwaltung() {
        return verwaltung;
    }

    public void setVerwaltung(Verwaltung verwaltung) {
        this.verwaltung = verwaltung;
    }

    public Quiz getQuiz() {
        return quiz;
    }

    public void setQuiz(Quiz quiz) {
        this.quiz = quiz;
    }

    public Mystery getMystery() {
        return mystery;
    }

    public void setMystery(Mystery mystery) {
        this.mystery = mystery;
    }

    public CyberMystery getModel() {
        return model;
    }

    public void setModel(CyberMystery model) {
        this.model = model;
    }

    public CyberMysteryPanel getView() {
        return view;
    }

    public void setView(CyberMysteryPanel view) {
        this.view = view;
    }

    public CyberMysteryFrame getFrame() {
        return frame;
    }

    public void setFrame(CyberMysteryFrame frame) {
        this.frame = frame;
    }

    public QuizPanel getQuizView() {
        return quizView;
    }

    public void setQuizView(QuizPanel quizView) {
        this.quizView = quizView;
    }

    public boolean isBildModus() {
        return bildModus;
    }

    public void setBildModus(boolean bildModus) {
        this.bildModus = bildModus;
    }

    public CyberMysteryControl() {
        model = new CyberMystery();
        verwaltung = model.getVerwaltung();
        quiz = model.getQuiz();
        mystery = model.getMystery();
        view = new CyberMysteryPanel();
        frame = new CyberMysteryFrame(view);
        verwaltung.datenLaden();
        quiz.setFragen(verwaltung.getFragen(), verwaltung.getRichtigeAntworten(), verwaltung.getBildfragen(), verwaltung.getRichtigeBildfragenAntworten());

        hauptmenueControl = new HauptmenueControl(this);
        quizControl = new QuizControl(this);
        verwaltungControl = new VerwaltungControl(this);
        mysteryControl = new MysteryControl(this);

        view.getQuizbtn().addActionListener(hauptmenueControl);
        view.getExitbtn().addActionListener(hauptmenueControl);
        view.getVerwaltungsbtn().addActionListener(hauptmenueControl);
        view.getMysterybtn().addActionListener(hauptmenueControl);
    }

//    @Override
//    public void actionPerformed(ActionEvent e) {
//        String ac = e.getActionCommand();
//        System.out.println("ActionCommand: " + ac);
//        if (ac.equals("Quiz")) {
//            this.quiz.quizReset();
//            bildModus = false;
//            view.quizAnzeigen();
//            quizView = view.getQuizPanel();
//            quizView.getContinuebtn().addActionListener(this);
//            quizView.getBacktomenu().addActionListener(this);
//            quizView.setAktuelleFrage(quiz.getAktuelleFrage());
//            quizView.setPunkte(quiz.getPunkte());
//            quizView.setFrageZaehler(1, quiz.getAnzahlFragen() + quiz.getAnzahlBildfragen());
//        } else if (ac.equals("Antwort prüfen")) {
//            String eingabe = quizView.getEingabe().trim();
//            if (eingabe.isEmpty()) {
//                JOptionPane.showMessageDialog(quizView, "Bitte gib eine Antwort ein!", "Leere Eingabe", JOptionPane.WARNING_MESSAGE);
//                return;
//            }
//            // Speichert richtig oder falsch den Antwort
//            boolean richtig;
//            //  Text oder Bildfragen
//            if (!bildModus) {
//                richtig = quiz.antwortPruefen(eingabe);
//            } else {
//                richtig = quiz.antwortPruefenBild(eingabe);
//            }
//            // Farbänderung + Punkte
//            if (richtig) {
//                quiz.richtigeAntwort();
//            } else {
//                quiz.falscheAntwort();
//            }
//            quizView.setPunkte(quiz.getPunkte());
//            quizView.farbeAenderung(richtig);
//            // Zuerst alle Textfragen durchgehen
//            if (!bildModus) {
//                // Überprufen ob weitere Textfragen
//                if (quiz.getAktuelleFrageNummer() < quiz.getAnzahlFragen() - 1) {
//                    // Zur nächsten Textfrage
//                    quiz.naechsteFrage();
//                    quizView.setAktuelleFrage(quiz.getAktuelleFrage());
//                    // Aktuelle Frage + Gesamtzahl d Fragen anzeigen
//                    quizView.setFrageZaehler(quiz.getAktuelleFrageNummer() + 1, quiz.getAnzahlFragen() + quiz.getAnzahlBildfragen());
//                } else {
//                    // Überprüfen ob Bildfragen gibt
//                    if (quiz.getAnzahlBildfragen() > 0) {
//                        // Bildmodus wechseln
//                        bildModus = true;
//                        quiz.quizBildStarten();
//                        quizView.zeigeBildfrage(quiz.getAktuelleBildfrage(), quiz.getBildaktuelleFrage());
//                        quizView.setFrageZaehler(quiz.getAnzahlFragen() + 1, quiz.getAnzahlFragen() + quiz.getAnzahlBildfragen());
//                    } else {
//                        // Quiz beendet wenn keine Bildfragen mehr
//                        quizView.quizFertig();
//                        quizView.statistikAnzeigen(quiz.getAnzahlRichtigeAntworten(), quiz.getFalscheAntworten(), quizView.getSekunden());
//                    }
//                }
//            } else {
//                // Bildfragen noch vorhanden oder nicht
//                if (quiz.getBildaktuelleFrage() < quiz.getAnzahlBildfragen() - 1) {
//                    quiz.naechstesBild();
//                    quizView.zeigeBildfrage(quiz.getAktuelleBildfrage(), quiz.getBildaktuelleFrage());
//                    quizView.setFrageZaehler(quiz.getAnzahlFragen() + quiz.getBildaktuelleFrage() + 1, quiz.getAnzahlFragen() + quiz.getAnzahlBildfragen());
//                } else {
//                    // Quiz fertig absolut
//                    quizView.quizFertig();
//                    quizView.statistikAnzeigen(quiz.getAnzahlRichtigeAntworten(), quiz.getFalscheAntworten(), quizView.getSekunden());
//                    System.out.println("Quiz beendet –> Statistik wird geöffnet.");
//                }
//            }
//        } else if (ac.equals("Zurück zum Menü")) {
//            bildModus = false;
//            this.view.menue();
//        } else if(ac.equals("Beenden")){
//            System.exit(0);
//        } else if (ac.equals("Verwaltung")) {
//            verwaltung.datenLaden();
//            view.verwaltungAnzeigen(verwaltung.getFragen(), verwaltung.getRichtigeAntworten(), verwaltung.getBildfragen(), verwaltung.getRichtigeBildfragen(), this);
//            quiz.setFragen(verwaltung.getFragen(), verwaltung.getRichtigeAntworten(), verwaltung.getBildfragen(), verwaltung.getRichtigeBildfragen());
//        } else if (ac.equals("Neue Frage speichern") || ac.equals("Bildfrage speichern")) {
//            String frage = view.getVerwaltungPanel().getFrageEingabe().getText().trim();
//            String antwort = view.getVerwaltungPanel().getAntwortEingabe().getText().trim();
//            if (frage.isEmpty() || antwort.isEmpty()) {
//                JOptionPane.showMessageDialog(view, "Bitte gib eine Frage und eine Antwort ein!", "Fehlende Eingabe", JOptionPane.WARNING_MESSAGE);
//            } else {
//                int nummer = view.getVerwaltungPanel().getBearbeiteteFrage();
//                boolean bildfrage = ac.equals("Bildfrage speichern") || view.getVerwaltungPanel().isBildfrageBearbeiten();
//                if (bildfrage) {
//                    if (nummer == -1) {
//                        verwaltung.bildfragenHinzufuegen(frage, antwort);
//                    } else {
//                        verwaltung.bildfrageBearbeiten(nummer, frage, antwort);
//                    }
//                } else if (nummer == -1) {
//                    verwaltung.frageHinzufuegen(frage, antwort);
//                } else {
//                    verwaltung.frageBearbeiten(nummer, frage, antwort);
//                }
//                view.getVerwaltungPanel().setBearbeiteteFrage(-1);
//                verwaltung.datenSpeichern();
//                verwaltung.datenLaden();
//                view.verwaltungAnzeigen(verwaltung.getFragen(), verwaltung.getRichtigeAntworten(), verwaltung.getBildfragen(), verwaltung.getRichtigeBildfragen(), this);
//                quiz.setFragen(verwaltung.getFragen(), verwaltung.getRichtigeAntworten(), verwaltung.getBildfragen(), verwaltung.getRichtigeBildfragen());
//            }
//        } else if (ac.startsWith("Frage löschen:")) {
//            String nummerText = ac.substring(14);
//            int nummer = Integer.parseInt(nummerText);
//            int auswahl = JOptionPane.showConfirmDialog(view, "Frage wirklich löschen?", "Frage löschen", JOptionPane.YES_NO_OPTION);
//            if (auswahl == JOptionPane.YES_OPTION) {
//                verwaltung.frageLoeschen(nummer);
//                verwaltung.datenSpeichern();
//                verwaltung.datenLaden();
//                view.verwaltungAnzeigen(verwaltung.getFragen(), verwaltung.getRichtigeAntworten(), verwaltung.getBildfragen(), verwaltung.getRichtigeBildfragen(), this);
//                quiz.setFragen(verwaltung.getFragen(), verwaltung.getRichtigeAntworten(), verwaltung.getBildfragen(), verwaltung.getRichtigeBildfragen());
//            }
//        } else if (ac.startsWith("Bildfrage löschen:")) {
//            String nummerText = ac.substring(19);
//            int nummer = Integer.parseInt(nummerText);
//            int auswahl = JOptionPane.showConfirmDialog(view, "Bildfrage wirklich löschen?", "Bildfrage löschen", JOptionPane.YES_NO_OPTION);
//            if (auswahl == JOptionPane.YES_OPTION) {
//                verwaltung.datenSpeichern();
//                verwaltung.datenLaden();
//                view.verwaltungAnzeigen(verwaltung.getFragen(), verwaltung.getRichtigeAntworten(), verwaltung.getBildfragen(), verwaltung.getRichtigeBildfragen(), this);
//                quiz.setFragen(verwaltung.getFragen(), verwaltung.getRichtigeAntworten(), verwaltung.getBildfragen(), verwaltung.getRichtigeBildfragen());
//            }
//        } else if (ac.equals("Mystery")) {
//            System.out.println("Mystery Button wird gedrückt!");
//            view.getMysteryPanel().fallErklaerung(this);
//        } else if (ac.equals("Ermittlung starten")) {
//            System.out.println("Mystery Button wird gedrückt!");
//            view.mysteryGame();
//        }
//    }
    public static void main(String[] args) {
        new CyberMysteryControl();
    }

    public MysteryControl getMysteryControl() {
        return mysteryControl;
    }

    public QuizControl getQuizControl() {
        return quizControl;
    }

    public VerwaltungControl getVerwaltungControl() {
        return verwaltungControl;
    }

    public HauptmenueControl getHauptmenueControl() {
        return hauptmenueControl;
    }
}
