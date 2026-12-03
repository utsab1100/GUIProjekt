package GUIProjekt.Controller;

import GUIProjekt.Model.Quiz;
import GUIProjekt.Model.Verwaltung;
import GUIProjekt.View.CyberMysteryPanel;
import GUIProjekt.View.QuizPanel;

import javax.swing.text.View;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class HauptmenueControl implements ActionListener {
    private final CyberMysteryControl cyberMysteryControl;

    public HauptmenueControl(CyberMysteryControl cyberMysteryControl) {
        this.cyberMysteryControl = cyberMysteryControl;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String ac = e.getActionCommand();
        Quiz quiz = cyberMysteryControl.getQuiz();
        CyberMysteryPanel view = cyberMysteryControl.getView();
        QuizPanel quizView = cyberMysteryControl.getQuizView();
        Verwaltung verwaltung = cyberMysteryControl.getVerwaltung();
        if (ac.equals("Quiz")) {
            quiz.quizReset();
            cyberMysteryControl.setBildModus(false);
            view.quizAnzeigen();
            quizView = view.getQuizPanel();
            quizView.getContinuebtn().addActionListener(cyberMysteryControl.getQuizControl());
            quizView.getBacktomenu().addActionListener(cyberMysteryControl.getQuizControl());
            quizView.setAktuelleFrage(quiz.getAktuelleFrage());
            quizView.setPunkte(quiz.getPunkte());
            quizView.setFrageZaehler(1, quiz.getAnzahlFragen() + quiz.getAnzahlBildfragen());
        } else if(ac.equals("Beenden")){
            System.exit(0);
        } else if (ac.equals("Verwaltung")) {
            verwaltung.datenLaden();
            view.verwaltungAnzeigen(verwaltung.getFragen(), verwaltung.getRichtigeAntworten(), verwaltung.getBildfragen(), verwaltung.getRichtigeBildfragenAntworten(), cyberMysteryControl.getVerwaltungControl());
            quiz.setFragen(verwaltung.getFragen(), verwaltung.getRichtigeAntworten(), verwaltung.getBildfragen(), verwaltung.getRichtigeBildfragenAntworten());
        } else if (ac.equals("Mystery")) {
            System.out.println("Mystery Button wird gedrückt!");
            view.getMysteryPanel().fallErklaerung(cyberMysteryControl.getMysteryControl());
        }
        cyberMysteryControl.setQuizView(quizView);
    }
}
