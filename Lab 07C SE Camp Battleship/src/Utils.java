import java.awt.Point;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Utils {
    public static Ship generateRandomShip(int gridSize, int size) {
        Random rand = new Random();
        boolean horizontal = rand.nextBoolean();
        List<Point> cells = new ArrayList<>();

        int row = rand.nextInt(gridSize - (horizontal ? 0 : size));
        int col = rand.nextInt(gridSize - (horizontal ? size : 0));

        for (int i = 0; i < size; i++) {
            cells.add(new Point(
                    row + (horizontal ? 0 : i),
                    col + (horizontal ? i : 0)
            ));
        }

        return new Ship(cells);
    }

    public static boolean isOverlapping(List<Ship> ships, Ship newShip) {
        for (Ship ship : ships) {
            for (Point point : newShip.getCells()) {
                if (ship.contains(point.x, point.y)) {
                    return true;
                }
            }
        }
        return false;
    }
}
