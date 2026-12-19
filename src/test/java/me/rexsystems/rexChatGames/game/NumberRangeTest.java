package me.rexsystems.rexChatGames.game;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class NumberRangeTest {

    @Test
    void tooHighSaysLowerAndNarrowsTop() {
        NumberRange range = new NumberRange(1, 100, 42);
        NumberRange.Hint hint = range.guess(90, 3);
        assertEquals(NumberRange.Direction.LOWER, hint.direction());
        assertFalse(hint.close());
        assertEquals(1, hint.low());
        assertEquals(89, hint.high());
    }

    @Test
    void tooLowSaysHigherAndNarrowsBottom() {
        NumberRange range = new NumberRange(1, 100, 42);
        NumberRange.Hint hint = range.guess(10, 3);
        assertEquals(NumberRange.Direction.HIGHER, hint.direction());
        assertEquals(11, hint.low());
        assertEquals(100, hint.high());
    }

    @Test
    void rangeKeepsTheTightestBounds() {
        NumberRange range = new NumberRange(1, 100, 42);
        range.guess(60, 0);
        range.guess(30, 0);
        NumberRange.Hint wide = range.guess(80, 0);
        assertEquals(31, wide.low());
        assertEquals(59, wide.high());
    }

    @Test
    void closeGuessIsFlagged() {
        NumberRange range = new NumberRange(1, 100, 42);
        assertTrue(range.guess(45, 3).close());
        assertTrue(range.guess(39, 3).close());
        assertFalse(range.guess(46, 3).close());
        assertFalse(range.guess(41, 0).close());
    }

    @Test
    void outsideTheRoundRangeDoesNotMoveBounds() {
        NumberRange range = new NumberRange(1, 100, 42);
        NumberRange.Hint hint = range.guess(500, 3);
        assertEquals(NumberRange.Direction.OUT_OF_RANGE, hint.direction());
        assertEquals(1, range.low());
        assertEquals(100, range.high());
        assertEquals(NumberRange.Direction.OUT_OF_RANGE, range.guess(0, 3).direction());
    }

    @Test
    void swappedBoundsStillWork() {
        NumberRange range = new NumberRange(100, 1, 50);
        assertEquals(1, range.min());
        assertEquals(100, range.max());
        assertEquals(NumberRange.Direction.CORRECT, range.guess(50, 3).direction());
    }
}
