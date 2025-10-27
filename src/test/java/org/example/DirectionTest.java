package org.example;

import org.junit.Test;
import static org.junit.Assert.*;

public class DirectionTest {

    @Test
    public void testRightDirectionValues() {
        Direction right = Direction.RIGHT;
        assertEquals("RIGHT x coordinate should be 0", 0, right.getX());
        assertEquals("RIGHT y coordinate should be 1", 1, right.getY());
    }

    @Test
    public void testLeftDirectionValues() {
        Direction left = Direction.LEFT;
        assertEquals("LEFT x coordinate should be 0", 0, left.getX());
        assertEquals("LEFT y coordinate should be -1", -1, left.getY());
    }

    @Test
    public void testUpDirectionValues() {
        Direction up = Direction.UP;
        assertEquals("UP x coordinate should be 1", 1, up.getX());
        assertEquals("UP y coordinate should be 0", 0, up.getY());
    }

    @Test
    public void testDownDirectionValues() {
        Direction down = Direction.DOWN;
        assertEquals("DOWN x coordinate should be -1", -1, down.getX());
        assertEquals("DOWN y coordinate should be 0", 0, down.getY());
    }

    @Test
    public void testAllDirectionsExist() {
        Direction[] directions = Direction.values();
        assertEquals("Should have exactly 4 directions", 4, directions.length);
    }

    @Test
    public void testDirectionEnumValues() {
        Direction[] expected = {Direction.RIGHT, Direction.LEFT, Direction.DOWN, Direction.UP};
        Direction[] actual = Direction.values();
        assertArrayEquals("Direction enum should contain all expected values", expected, actual);
    }

    @Test
    public void testRightDirectionByName() {
        Direction direction = Direction.valueOf("RIGHT");
        assertNotNull("RIGHT direction should exist", direction);
        assertEquals("Should be RIGHT direction", Direction.RIGHT, direction);
    }

    @Test
    public void testLeftDirectionByName() {
        Direction direction = Direction.valueOf("LEFT");
        assertNotNull("LEFT direction should exist", direction);
        assertEquals("Should be LEFT direction", Direction.LEFT, direction);
    }

    @Test
    public void testUpDirectionByName() {
        Direction direction = Direction.valueOf("UP");
        assertNotNull("UP direction should exist", direction);
        assertEquals("Should be UP direction", Direction.UP, direction);
    }

    @Test
    public void testDownDirectionByName() {
        Direction direction = Direction.valueOf("DOWN");
        assertNotNull("DOWN direction should exist", direction);
        assertEquals("Should be DOWN direction", Direction.DOWN, direction);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testInvalidDirectionName() {
        Direction.valueOf("INVALID");
    }

    @Test(expected = NullPointerException.class)
    public void testNullDirectionName() {
        Direction.valueOf(null);
    }

    @Test
    public void testOppositeDirectionsHaveOppositeXValues() {
        assertEquals("UP and DOWN should have opposite x values", 
                     -Direction.UP.getX(), Direction.DOWN.getX());
    }

    @Test
    public void testOppositeDirectionsHaveOppositeYValues() {
        assertEquals("LEFT and RIGHT should have opposite y values", 
                     -Direction.RIGHT.getY(), Direction.LEFT.getY());
    }

    @Test
    public void testHorizontalDirectionsHaveZeroX() {
        assertEquals("RIGHT should have x = 0", 0, Direction.RIGHT.getX());
        assertEquals("LEFT should have x = 0", 0, Direction.LEFT.getX());
    }

    @Test
    public void testVerticalDirectionsHaveZeroY() {
        assertEquals("UP should have y = 0", 0, Direction.UP.getY());
        assertEquals("DOWN should have y = 0", 0, Direction.DOWN.getY());
    }

    @Test
    public void testHorizontalDirectionsHaveNonZeroY() {
        assertNotEquals("RIGHT should have non-zero y", 0, Direction.RIGHT.getY());
        assertNotEquals("LEFT should have non-zero y", 0, Direction.LEFT.getY());
    }

    @Test
    public void testVerticalDirectionsHaveNonZeroX() {
        assertNotEquals("UP should have non-zero x", 0, Direction.UP.getX());
        assertNotEquals("DOWN should have non-zero x", 0, Direction.DOWN.getX());
    }

    @Test
    public void testDirectionVectorMagnitude() {
        // Each direction should be a unit vector (magnitude = 1)
        for (Direction dir : Direction.values()) {
            int magnitude = Math.abs(dir.getX()) + Math.abs(dir.getY());
            assertEquals("Direction " + dir + " should have unit magnitude", 1, magnitude);
        }
    }

    @Test
    public void testGetXReturnsConsistentValue() {
        Direction right = Direction.RIGHT;
        int firstCall = right.getX();
        int secondCall = right.getX();
        assertEquals("getX should return consistent value", firstCall, secondCall);
    }

    @Test
    public void testGetYReturnsConsistentValue() {
        Direction up = Direction.UP;
        int firstCall = up.getY();
        int secondCall = up.getY();
        assertEquals("getY should return consistent value", firstCall, secondCall);
    }

    @Test
    public void testDirectionEquality() {
        Direction right1 = Direction.RIGHT;
        Direction right2 = Direction.valueOf("RIGHT");
        assertSame("Same direction constants should be identical", right1, right2);
    }

    @Test
    public void testDirectionInequality() {
        assertNotSame("Different directions should not be identical", Direction.UP, Direction.DOWN);
        assertNotSame("Different directions should not be identical", Direction.LEFT, Direction.RIGHT);
    }

    @Test
    public void testDirectionToString() {
        assertEquals("RIGHT toString should return 'RIGHT'", "RIGHT", Direction.RIGHT.toString());
        assertEquals("LEFT toString should return 'LEFT'", "LEFT", Direction.LEFT.toString());
        assertEquals("UP toString should return 'UP'", "UP", Direction.UP.toString());
        assertEquals("DOWN toString should return 'DOWN'", "DOWN", Direction.DOWN.toString());
    }

    @Test
    public void testDirectionCompareTo() {
        Direction[] directions = Direction.values();
        // Enum compareTo should work based on ordinal
        assertTrue("RIGHT should come before LEFT", Direction.RIGHT.compareTo(Direction.LEFT) < 0);
        assertTrue("LEFT should come after RIGHT", Direction.LEFT.compareTo(Direction.RIGHT) > 0);
        assertEquals("Direction should equal itself", 0, Direction.UP.compareTo(Direction.UP));
    }

    @Test
    public void testRightMovesPositivelyInYAxis() {
        assertTrue("RIGHT should move positively in y-axis", Direction.RIGHT.getY() > 0);
    }

    @Test
    public void testLeftMovesNegativelyInYAxis() {
        assertTrue("LEFT should move negatively in y-axis", Direction.LEFT.getY() < 0);
    }

    @Test
    public void testUpMovesPositivelyInXAxis() {
        assertTrue("UP should move positively in x-axis", Direction.UP.getX() > 0);
    }

    @Test
    public void testDownMovesNegativelyInXAxis() {
        assertTrue("DOWN should move negatively in x-axis", Direction.DOWN.getX() < 0);
    }

    @Test
    public void testDirectionVectorAddition() {
        // Test that directions can be used for coordinate calculation
        int startX = 5;
        int startY = 5;
        
        int newX = startX + Direction.RIGHT.getX();
        int newY = startY + Direction.RIGHT.getY();
        
        assertEquals("Moving RIGHT should not change x", 5, newX);
        assertEquals("Moving RIGHT should increase y", 6, newY);
    }

    @Test
    public void testMultipleDirectionApplications() {
        int x = 0;
        int y = 0;
        
        // Move right twice
        for (int i = 0; i < 2; i++) {
            x += Direction.RIGHT.getX();
            y += Direction.RIGHT.getY();
        }
        
        assertEquals("X should remain 0", 0, x);
        assertEquals("Y should be 2", 2, y);
    }

    @Test
    public void testDirectionReversal() {
        int x = 0;
        int y = 0;
        
        // Move right then left
        x += Direction.RIGHT.getX();
        y += Direction.RIGHT.getY();
        x += Direction.LEFT.getX();
        y += Direction.LEFT.getY();
        
        assertEquals("X should return to 0", 0, x);
        assertEquals("Y should return to 0", 0, y);
    }

    @Test
    public void testVerticalDirectionReversal() {
        int x = 0;
        int y = 0;
        
        // Move up then down
        x += Direction.UP.getX();
        y += Direction.UP.getY();
        x += Direction.DOWN.getX();
        y += Direction.DOWN.getY();
        
        assertEquals("X should return to 0", 0, x);
        assertEquals("Y should return to 0", 0, y);
    }

    @Test
    public void testEnumOrdinalValues() {
        // Test that ordinals are assigned as expected
        assertEquals("RIGHT should be ordinal 0", 0, Direction.RIGHT.ordinal());
        assertEquals("LEFT should be ordinal 1", 1, Direction.LEFT.ordinal());
        assertEquals("DOWN should be ordinal 2", 2, Direction.DOWN.ordinal());
        assertEquals("UP should be ordinal 3", 3, Direction.UP.ordinal());
    }

    @Test
    public void testDirectionName() {
        assertEquals("RIGHT name should be RIGHT", "RIGHT", Direction.RIGHT.name());
        assertEquals("LEFT name should be LEFT", "LEFT", Direction.LEFT.name());
        assertEquals("UP name should be UP", "UP", Direction.UP.name());
        assertEquals("DOWN name should be DOWN", "DOWN", Direction.DOWN.name());
    }

    @Test
    public void testAllDirectionsAreUnique() {
        Direction[] directions = Direction.values();
        for (int i = 0; i < directions.length; i++) {
            for (int j = i + 1; j < directions.length; j++) {
                assertNotSame("Each direction should be unique", directions[i], directions[j]);
            }
        }
    }
}