import java.awt.Point;
import java.util.ArrayList;
import java.util.List;

public class Ship {
    private List<Point> cells = new ArrayList<>();

    // Constructor to initialize the ship with its cells
    public Ship(List<Point> cells) {
        this.cells = cells;
    }

    // Getter for cells (to access cells from other classes)
    public List<Point> getCells() {
        return cells;
    }

    // Check if this ship contains the given position
    public boolean contains(int row, int col) {
        return cells.contains(new Point(row, col));
    }

    // Check if the ship is sunk (all its cells have been hit)
    public boolean isSunk() {
        return cells.isEmpty();  // Ship is sunk if all cells are hit
    }

    // Mark a hit on the ship by removing the corresponding cell
    public void hit(Point point) {
        cells.remove(point); // Remove the point from the ship's cells
    }
}
