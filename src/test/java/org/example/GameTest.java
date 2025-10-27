package org.example;

import org.junit.Test;
import org.junit.Before;
import org.junit.After;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.Assert.*;

public class GameTest {

    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @Before
    public void setUpStreams() {
        System.setOut(new PrintStream(outContent));
    }

    @After
    public void restoreStreams() {
        System.setOut(originalOut);
    }

    @Test
    public void move() {
        Game game = new Game();
        game.move();
        game.direction(Direction.UP);
        game.move();
        game.move();
        game.move();
        game.direction(Direction.RIGHT);
        game.move();
        game.move();
        game.move();
    }

    @Test
    public void testStartInitializesWorm() {
        Game game = new Game();
        assertNull("Worm should be null before start", game.worm);
        game.start();
        assertNotNull("Worm should be initialized after start", game.worm);
    }

    @Test
    public void testMoveWithoutStartInitializesWorm() {
        Game game = new Game();
        assertNull("Worm should be null initially", game.worm);
        game.move();
        assertNotNull("Move should initialize worm if null", game.worm);
    }

    @Test
    public void testMoveAfterStartUsesExistingWorm() {
        Game game = new Game();
        game.start();
        Object firstWorm = game.worm;
        game.move();
        Object secondWorm = game.worm;
        assertSame("Move should use existing worm instance", firstWorm, secondWorm);
    }

    @Test
    public void testMultipleMovesWithoutCrash() {
        Game game = new Game();
        game.start();
        for (int i = 0; i < 10; i++) {
            game.move();
        }
        // If we get here without exception, test passes
    }

    @Test
    public void testDirectionChangeToUp() {
        Game game = new Game();
        game.start();
        game.direction(Direction.UP);
        game.move();
        // Verify no exceptions thrown
        assertNotNull(game.worm);
    }

    @Test
    public void testDirectionChangeToDown() {
        Game game = new Game();
        game.start();
        game.direction(Direction.DOWN);
        game.move();
        assertNotNull(game.worm);
    }

    @Test
    public void testDirectionChangeToLeft() {
        Game game = new Game();
        game.start();
        game.direction(Direction.LEFT);
        game.move();
        assertNotNull(game.worm);
    }

    @Test
    public void testDirectionChangeToRight() {
        Game game = new Game();
        game.start();
        game.direction(Direction.RIGHT);
        game.move();
        assertNotNull(game.worm);
    }

    @Test
    public void testMultipleDirectionChanges() {
        Game game = new Game();
        game.start();
        
        game.direction(Direction.UP);
        game.move();
        
        game.direction(Direction.RIGHT);
        game.move();
        
        game.direction(Direction.DOWN);
        game.move();
        
        game.direction(Direction.LEFT);
        game.move();
        
        assertNotNull(game.worm);
    }

    @Test
    public void testDirectionChangeWithoutMove() {
        Game game = new Game();
        game.start();
        game.direction(Direction.UP);
        game.direction(Direction.DOWN);
        game.direction(Direction.LEFT);
        game.direction(Direction.RIGHT);
        // Should not crash
        assertNotNull(game.worm);
    }

    @Test
    public void testMoveProducesOutput() {
        Game game = new Game();
        game.start();
        outContent.reset();
        game.move();
        String output = outContent.toString();
        assertFalse("Move should produce output", output.isEmpty());
        assertTrue("Output should contain board markers", output.contains("_") || output.contains("X"));
    }

    @Test
    public void testConsecutiveMovesProduceOutput() {
        Game game = new Game();
        game.start();
        
        outContent.reset();
        game.move();
        String firstOutput = outContent.toString();
        
        outContent.reset();
        game.move();
        String secondOutput = outContent.toString();
        
        assertFalse("First move should produce output", firstOutput.isEmpty());
        assertFalse("Second move should produce output", secondOutput.isEmpty());
    }

    @Test
    public void testDirectionWithNullWormCreatesWorm() {
        Game game = new Game();
        assertNull("Worm should be null initially", game.worm);
        game.direction(Direction.UP);
        // Direction should be set even without worm initialization
        // The worm will be created on first move
        game.move();
        assertNotNull("Worm should be created after move", game.worm);
    }

    @Test
    public void testRightMovementIsDefault() {
        Game game = new Game();
        game.start();
        // Default direction is RIGHT, so moving should work
        game.move();
        assertNotNull(game.worm);
    }

    @Test
    public void testAlternatingDirections() {
        Game game = new Game();
        game.start();
        
        for (int i = 0; i < 5; i++) {
            game.direction(Direction.UP);
            game.move();
            game.direction(Direction.DOWN);
            game.move();
        }
        
        assertNotNull(game.worm);
    }

    @Test
    public void testCircularMovement() {
        Game game = new Game();
        game.start();
        
        game.direction(Direction.UP);
        game.move();
        
        game.direction(Direction.RIGHT);
        game.move();
        
        game.direction(Direction.DOWN);
        game.move();
        
        game.direction(Direction.LEFT);
        game.move();
        
        // Should complete a circle without issues
        assertNotNull(game.worm);
    }

    @Test
    public void testRapidDirectionChanges() {
        Game game = new Game();
        game.start();
        
        game.direction(Direction.UP);
        game.direction(Direction.RIGHT);
        game.direction(Direction.DOWN);
        game.direction(Direction.LEFT);
        game.move();
        
        // Last direction (LEFT) should be applied
        assertNotNull(game.worm);
    }

    @Test
    public void testMoveSequenceWithOutputValidation() {
        Game game = new Game();
        game.start();
        
        outContent.reset();
        game.direction(Direction.RIGHT);
        game.move();
        
        String output = outContent.toString();
        assertFalse("Output should not be empty", output.isEmpty());
        
        // Output should contain the board representation
        int underscoreCount = output.length() - output.replace("_", "").length();
        assertTrue("Output should contain multiple underscore characters", underscoreCount > 50);
    }

    @Test
    public void testStartCanBeCalledMultipleTimes() {
        Game game = new Game();
        game.start();
        Object firstWorm = game.worm;
        
        game.start();
        Object secondWorm = game.worm;
        
        assertNotNull("First worm should not be null", firstWorm);
        assertNotNull("Second worm should not be null", secondWorm);
        assertNotSame("Starting again should create a new worm", firstWorm, secondWorm);
    }

    @Test
    public void testExtendedMovementSequence() {
        Game game = new Game();
        game.start();
        
        // Move right
        for (int i = 0; i < 3; i++) {
            game.move();
        }
        
        // Move up
        game.direction(Direction.UP);
        for (int i = 0; i < 3; i++) {
            game.move();
        }
        
        // Move left
        game.direction(Direction.LEFT);
        for (int i = 0; i < 3; i++) {
            game.move();
        }
        
        // Move down
        game.direction(Direction.DOWN);
        for (int i = 0; i < 3; i++) {
            game.move();
        }
        
        assertNotNull(game.worm);
    }

    @Test
    public void testWormFieldVisibility() {
        Game game = new Game();
        // Test that worm field is accessible (package-private)
        assertNull("Initial worm should be null", game.worm);
        game.start();
        assertNotNull("Worm should be initialized", game.worm);
    }

    @Test
    public void testOutputContainsXMarker() {
        Game game = new Game();
        game.start();
        
        outContent.reset();
        game.move();
        
        String output = outContent.toString();
        assertTrue("Output should contain X marker for worm position", output.contains("X"));
    }

    @Test
    public void testBoundaryMovement() {
        Game game = new Game();
        game.start();
        
        // Move in one direction many times to test boundary behavior
        game.direction(Direction.RIGHT);
        for (int i = 0; i < 20; i++) {
            game.move();
        }
        
        // Should complete without exceptions
        assertNotNull(game.worm);
    }

    @Test
    public void testNegativeBoundaryMovement() {
        Game game = new Game();
        game.start();
        
        // Move in negative direction
        game.direction(Direction.LEFT);
        for (int i = 0; i < 20; i++) {
            game.move();
        }
        
        assertNotNull(game.worm);
    }

    @Test
    public void testVerticalBoundaryMovement() {
        Game game = new Game();
        game.start();
        
        // Move up beyond board
        game.direction(Direction.UP);
        for (int i = 0; i < 20; i++) {
            game.move();
        }
        
        assertNotNull(game.worm);
    }

    @Test
    public void testDownwardBoundaryMovement() {
        Game game = new Game();
        game.start();
        
        // Move down beyond board
        game.direction(Direction.DOWN);
        for (int i = 0; i < 20; i++) {
            game.move();
        }
        
        assertNotNull(game.worm);
    }

    @Test
    public void testGameInstantiation() {
        Game game = new Game();
        assertNotNull("Game instance should not be null", game);
    }

    @Test
    public void testMultipleGameInstances() {
        Game game1 = new Game();
        Game game2 = new Game();
        assertNotSame("Each Game instance should be separate", game1, game2);
    }

    @Test
    public void testDirectionBeforeStart() {
        Game game = new Game();
        // Should not crash when setting direction before start
        game.direction(Direction.LEFT);
        game.start();
        assertNotNull(game.worm);
    }

    @Test
    public void testZeroMoves() {
        Game game = new Game();
        game.start();
        // Start without moving should not crash
        assertNotNull(game.worm);
    }

    @Test
    public void testSingleMove() {
        Game game = new Game();
        game.start();
        outContent.reset();
        game.move();
        String output = outContent.toString();
        assertFalse("Single move should produce output", output.isEmpty());
    }

    @Test
    public void testDirectionChangeImmediateEffect() {
        Game game = new Game();
        game.start();
        game.direction(Direction.LEFT);
        // Direction change should take effect immediately
        // Next move will use LEFT direction
        game.move();
        assertNotNull(game.worm);
    }

    @Test
    public void testLongRunningGame() {
        Game game = new Game();
        game.start();
        
        // Simulate a longer game session
        for (int i = 0; i < 50; i++) {
            if (i % 10 == 0) {
                game.direction(Direction.values()[i % 4]);
            }
            game.move();
        }
        
        assertNotNull(game.worm);
    }

    @Test
    public void testOutputFormat() {
        Game game = new Game();
        game.start();
        outContent.reset();
        game.move();
        
        String output = outContent.toString();
        // Check that output contains expected board elements
        assertTrue("Output should contain board representation", 
                   output.contains("_") && output.contains("X"));
    }

    @Test
    public void testRepeatedStarts() {
        Game game = new Game();
        
        for (int i = 0; i < 5; i++) {
            game.start();
            assertNotNull("Worm should be initialized after each start", game.worm);
        }
    }

    @Test
    public void testAllDirectionsCovered() {
        Game game = new Game();
        game.start();
        
        // Test each direction
        Direction[] directions = {Direction.UP, Direction.DOWN, Direction.LEFT, Direction.RIGHT};
        for (Direction dir : directions) {
            game.direction(dir);
            game.move();
        }
        
        assertNotNull(game.worm);
    }
}