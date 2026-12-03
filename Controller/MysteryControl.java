package GUIProjekt.Controller;

import GUIProjekt.Model.Quiz;
import GUIProjekt.View.CyberMysteryPanel;
import GUIProjekt.View.QuizPanel;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MysteryControl implements ActionListener {
    private final CyberMysteryControl cyberMysteryControl;

    public MysteryControl(CyberMysteryControl cyberMysteryControl) {
        this.cyberMysteryControl = cyberMysteryControl;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String ac = e.getActionCommand();
        CyberMysteryPanel view = cyberMysteryControl.getView();
        if (ac.equals("Ermittlung starten")) {
            System.out.println("Mystery Button wird gedrückt!");
            view.mysteryGame();
        }
    }
}
