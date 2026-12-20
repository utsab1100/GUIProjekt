package GUIProjekt.View;
import java.awt.*;
import java.awt.event.ActionListener;
import javax.swing.*;
public class MysteryPanel extends JPanel {
    private JLabel mysteryFrage, mysteryWort, mysteryZeit, mysteryPunkte;
    private int fehler = 0;
    public MysteryPanel() {
        this.setLayout(new BorderLayout(10, 10));
    }
    public void mysteryGame() {
        this.removeAll();
        JPanel oben = new JPanel(new BorderLayout());
        oben.setBackground(new Color(236, 246, 249));
        mysteryZeit = new JLabel("00:00");
        mysteryPunkte = new JLabel("Punkte: 0");
        mysteryZeit.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 24));
        mysteryPunkte.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 24));
        oben.add(mysteryZeit, BorderLayout.LINE_START);
        oben.add(mysteryPunkte, BorderLayout.LINE_END);
        this.add(oben, BorderLayout.PAGE_START);
        mysteryFrage = new JLabel("Untersuche den ersten Hinweis!");
        this.add(mysteryFrage, BorderLayout.CENTER);
        this.revalidate();
        this.repaint();
    }
    public void fallErklaerung(ActionListener listener){
    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (fehler >= 1) {
            g.drawLine(50, 250, 50, 30);
        }
        if (fehler >= 2) {
            g.drawLine(50, 30, 180, 30);
        }
        if (fehler >= 3) {
            g.drawLine(180, 30, 180, 60);
        }
        if (fehler >= 4) {
            g.drawOval(160, 60, 40, 40);
        }
        if (fehler >= 5) {
            g.drawLine(180, 100, 180, 170);
        }
        if (fehler >= 6) {
            g.drawLine(180, 120, 140, 150);
        }
        if (fehler >= 7) {
            g.drawLine(180, 120, 220, 150);
        }
        if (fehler >= 8) {
            g.drawLine(180, 170, 140, 210);
            g.drawLine(180, 170, 220, 210);
        }
    }
    public void setFehler(int fehler) {
        this.fehler = fehler;
        repaint();
    }
}
