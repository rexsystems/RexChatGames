package me.rexsystems.rexChatGames.game;

/**
 * Tracks what a guess-number round has ruled out, so every wrong guess can tell
 * the server which way to go and what range is still possible.
 */
public final class NumberRange {

    public enum Direction {
        HIGHER,
        LOWER,
        CORRECT,
        OUT_OF_RANGE
    }

    public record Hint(Direction direction, boolean close, int low, int high) {
    }

    private final int min;
    private final int max;
    private final int target;
    private int low;
    private int high;

    public NumberRange(int min, int max, int target) {
        this.min = Math.min(min, max);
        this.max = Math.max(min, max);
        this.target = target;
        this.low = this.min;
        this.high = this.max;
    }

    public synchronized Hint guess(int value, int closeRange) {
        if (value < min || value > max) {
            return new Hint(Direction.OUT_OF_RANGE, false, low, high);
        }
        if (value == target) {
            return new Hint(Direction.CORRECT, true, value, value);
        }
        boolean close = closeRange > 0 && Math.abs((long) value - target) <= closeRange;
        if (value < target) {
            low = Math.max(low, value + 1);
            return new Hint(Direction.HIGHER, close, low, high);
        }
        high = Math.min(high, value - 1);
        return new Hint(Direction.LOWER, close, low, high);
    }

    public synchronized int low() {
        return low;
    }

    public synchronized int high() {
        return high;
    }

    public int min() {
        return min;
    }

    public int max() {
        return max;
    }
}
