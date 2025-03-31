import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GameBoard extends JPanel {
    private static final int BOARD_SIZE = 10; // 10x10 grid
    private JButton[][] grid;
    private List<Ship> ships;
    private int totalHits = 0;
    private int totalMisses = 0;
    private int missCounter = 0;
    private int strikeCounter = 0;

    private JLabel missCounterLabel;
    private JLabel strikeCounterLabel;
    private JLabel totalHitsLabel;
    private JLabel totalMissesLabel;

    public GameBoard() {
        setLayout(new BorderLayout());
        JPanel gridPanel = new JPanel(new GridLayout(BOARD_SIZE, BOARD_SIZE));
        grid = new JButton[BOARD_SIZE][BOARD_SIZE];
        ships = new ArrayList<>();

        // Initialize grid with buttons
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                grid[i][j] = new JButton("~"); // Blank wave symbol
                grid[i][j].setFont(new Font("Arial", Font.PLAIN, 20));
                grid[i][j].setBackground(Color.CYAN);
                grid[i][j].addActionListener(new ButtonClickListener(i, j));
                gridPanel.add(grid[i][j]);
            }
        }

        // Set up the status labels
        JPanel statusPanel = new JPanel(new GridLayout(4, 2));
        statusPanel.add(new JLabel("MISS Counter:"));
        missCounterLabel = new JLabel("0");
        statusPanel.add(missCounterLabel);
        statusPanel.add(new JLabel("STRIKE Counter:"));
        strikeCounterLabel = new JLabel("0");
        statusPanel.add(strikeCounterLabel);
        statusPanel.add(new JLabel("TOTAL MISS Counter:"));
        totalMissesLabel = new JLabel("0");
        statusPanel.add(totalMissesLabel);
        statusPanel.add(new JLabel("TOTAL HIT Counter:"));
        totalHitsLabel = new JLabel("0");
        statusPanel.add(totalHitsLabel);

        // Add everything to the main panel
        add(gridPanel, BorderLayout.CENTER);
        add(statusPanel, BorderLayout.EAST);

        // Initialize ships
        placeShips();
    }

    private void placeShips() {
        // Example ships: 2x ship of size 5, 1x of size 4, and 2x of size 3
        List<Integer> shipSizes = new ArrayList<>();
        shipSizes.add(5);
        shipSizes.add(4);
        shipSizes.add(3);
        shipSizes.add(3);
        shipSizes.add(2);

        Random rand = new Random();

        for (int size : shipSizes) {
            boolean placed = false;
            while (!placed) {
                int row = rand.nextInt(BOARD_SIZE);
                int col = rand.nextInt(BOARD_SIZE);
                boolean horizontal = rand.nextBoolean();

                // Try placing horizontally or vertically
                if (canPlaceShip(row, col, size, horizontal)) {
                    List<Point> shipCells = new ArrayList<>();
                    for (int i = 0; i < size; i++) {
                        if (horizontal) {
                            shipCells.add(new Point(row, col + i));
                        } else {
                            shipCells.add(new Point(row + i, col));
                        }
                    }
                    ships.add(new Ship(shipCells));
                    placed = true;
                }
            }
        }
    }

    private boolean canPlaceShip(int row, int col, int size, boolean horizontal) {
        // Check if the ship can fit within bounds and doesn't overlap other ships
        if (horizontal && col + size > BOARD_SIZE) return false;
        if (!horizontal && row + size > BOARD_SIZE) return false;

        for (int i = 0; i < size; i++) {
            int r = horizontal ? row : row + i;
            int c = horizontal ? col + i : col;
            for (Ship ship : ships) {
                if (ship.getCells().contains(new Point(r, c))) {
                    return false; // Cell is already occupied by another ship
                }
            }
        }
        return true;
    }

    private class ButtonClickListener implements ActionListener {
        private int row;
        private int col;

        public ButtonClickListener(int row, int col) {
            this.row = row;
            this.col = col;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            JButton button = (JButton) e.getSource();

            // If cell already clicked, do nothing
            if (button.getText().equals("X") || button.getText().equals("M")) {
                return;
            }

            if (isHit(row, col)) {
                button.setText("X"); // Mark as hit
                button.setBackground(Color.RED);
                totalHits++;
                totalHitsLabel.setText(String.valueOf(totalHits));

                // Check if all ships are sunk
                if (allShipsSunk()) {
                    JOptionPane.showMessageDialog(GameBoard.this, "You win!");
                    resetGame();
                }
            } else {
                button.setText("M"); // Mark as miss
                button.setBackground(Color.YELLOW);
                missCounter++;
                totalMisses++;
                missCounterLabel.setText(String.valueOf(missCounter));
                totalMissesLabel.setText(String.valueOf(totalMisses));

                // Check if 5 misses in a row
                if (missCounter >= 5) {
                    strikeCounter++;
                    strikeCounterLabel.setText(String.valueOf(strikeCounter));
                    missCounter = 0;
                }

                // Check if 3 strikes
                if (strikeCounter >= 3) {
                    JOptionPane.showMessageDialog(GameBoard.this, "You lose!");
                    resetGame();
                }
            }
        }
    }

    private boolean isHit(int row, int col) {
        for (Ship ship : ships) {
            if (ship.contains(row, col)) {
                ship.hit(new Point(row, col)); // Mark the hit on the ship
                return true;
            }
        }
        return false; // No hit
    }

    private boolean allShipsSunk() {
        for (Ship ship : ships) {
            if (!ship.isSunk()) {
                return false;
            }
        }
        return true; // All ships are sunk
    }

    private void resetGame() {
        // Reset game state
        totalHits = 0;
        totalMisses = 0;
        missCounter = 0;
        strikeCounter = 0;
        totalHitsLabel.setText("0");
        totalMissesLabel.setText("0");
        missCounterLabel.setText("0");
        strikeCounterLabel.setText("0");

        // Clear the board
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                grid[i][j].setText("~");
                grid[i][j].setBackground(Color.CYAN);
                grid[i][j].setEnabled(true);
            }
        }

        // Reinitialize ships
        ships.clear();
        placeShips();
    }
}
