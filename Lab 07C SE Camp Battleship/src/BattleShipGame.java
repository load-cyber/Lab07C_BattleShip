import javax.swing.*;

public class BattleShipGame {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Battleship - Single Player");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(900, 700);
            frame.setLocationRelativeTo(null);

            GameBoard gameBoard = new GameBoard();
            frame.add(gameBoard);

            frame.setVisible(true);
        });
    }
}
