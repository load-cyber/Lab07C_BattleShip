public class GameLogic {
    private int missCounter = 0;
    private int strikeCounter = 0;
    private int totalMisses = 0;
    private int totalHits = 0;

    public void registerHit() {
        totalHits++;
        missCounter = 0;
    }

    public void registerMiss() {
        missCounter++;
        totalMisses++;

        if (missCounter == 5) {
            strikeCounter++;
            missCounter = 0;
        }
    }

    public boolean isGameOver() {
        return strikeCounter >= 3 || totalHits >= 17;
    }

    public String getGameStatus() {
        return "Misses: " + totalMisses + ", Hits: " + totalHits +
                ", Strikes: " + strikeCounter;
    }
}
