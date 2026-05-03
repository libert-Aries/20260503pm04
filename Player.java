import java.io.Serializable;

public class Player implements Serializable, Comparable<Player> {
    private static final long serialVersionUID = 1L;
    
    private String name;
    private int guessCount;
    private long timeSpent;
    private int numberRange;
    
    public Player(String name) {
        this.name = name;
        this.guessCount = 0;
        this.timeSpent = 0;
        this.numberRange = 100;
    }
    
    public Player(String name, int guessCount, long timeSpent, int numberRange) {
        this.name = name;
        this.guessCount = guessCount;
        this.timeSpent = timeSpent;
        this.numberRange = numberRange;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public int getGuessCount() {
        return guessCount;
    }
    
    public void setGuessCount(int guessCount) {
        this.guessCount = guessCount;
    }
    
    public void incrementGuessCount() {
        this.guessCount++;
    }
    
    public long getTimeSpent() {
        return timeSpent;
    }
    
    public void setTimeSpent(long timeSpent) {
        this.timeSpent = timeSpent;
    }
    
    public int getNumberRange() {
        return numberRange;
    }
    
    public void setNumberRange(int numberRange) {
        this.numberRange = numberRange;
    }
    
    @Override
    public int compareTo(Player other) {
        if (this.timeSpent != other.timeSpent) {
            return Long.compare(this.timeSpent, other.timeSpent);
        }
        return Integer.compare(this.guessCount, other.guessCount);
    }
    
    @Override
    public String toString() {
        return String.format("玩家: %s | 猜测次数: %d | 用时: %d秒 | 范围: 1-%d",
                name, guessCount, timeSpent, numberRange);
    }
}
