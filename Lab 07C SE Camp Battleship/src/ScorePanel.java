import javax.swing.*;
import java.awt.*;

public class ScorePanel extends JPanel {
    private JLabel missLabel, hitLabel, strikeLabel;

    public ScorePanel() {
        setLayout(new GridLayout(1, 3));

        missLabel = new JLabel("Misses: 0");
        hitLabel = new JLabel("Hits: 0");
        strikeLabel = new JLabel("Strikes: 0");

        add(missLabel);
        add(hitLabel);
        add(strikeLabel);
    }

    public void updateMiss(int miss) {
        missLabel.setText("Misses: " + miss);
    }

    public void updateHit(int hit) {
        hitLabel.setText("Hits: " + hit);
    }

    public void updateStrike(int strike) {
        strikeLabel.setText("Strikes: " + strike);
    }
}
