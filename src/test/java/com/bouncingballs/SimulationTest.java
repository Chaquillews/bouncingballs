package com.bouncingballs;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import javax.crypto.AEADBadTagException;

/**
 * Unit tests for the Simulation class.
 */
public class SimulationTest {
    private Simulation simulation;
    private Ball ball1;
    private Ball ball2;
    
    @BeforeEach
    void setUp() {
        ball1 = new Ball(100.0, 100.0, 5.0, 0.0);
        ball2 = new Ball(200.0, 100.0, -5.0, 0.0);
        simulation = new Simulation(ball1, ball2);
    }
    
    @Test
    void testSimulationCreation() {
        assertNotNull(simulation.getBall1());
        assertNotNull(simulation.getBall2());
    }
    
    @Test
    void testFrameDimensions() {
        assertEquals(500.0, Simulation.getFrameWidth(), 0.001);
        assertEquals(500.0, Simulation.getFrameHeight(), 0.001);
    }
    
    @Test
    void testBallCollision() {
        // Position balls so they will collide
        Ball b1 = new Ball(100.0, 100.0, 10.0, 0.0);
        Ball b2 = new Ball(110.0, 100.0, -10.0, 0.0);
        Simulation sim = new Simulation(b1, b2);
        
        double initialVx1 = b1.getVx();
        double initialVx2 = b2.getVx();
        
        sim.update(0.1);
        
        // After collision, velocities should be swapped (for head-on collision)
        // Ball 1 should now be moving left (negative), ball 2 should be moving right (positive)
        assertTrue(b1.getVx() < 0 || b2.getVx() > 0);
        // Velocities should have changed
        assertNotEquals(initialVx1, b1.getVx());
        assertNotEquals(initialVx2, b2.getVx());
    }
    
    @Test
    void testBallsStayWithinBounds() {
        // Run simulation for many steps
        for (int i = 0; i < 1000; i++) {
            simulation.update(0.01);
            
            Ball b1 = simulation.getBall1();
            Ball b2 = simulation.getBall2();
            
            // Check that balls stay within frame boundaries
            assertTrue(b1.getX() >= b1.getRadius());
            assertTrue(b1.getX() <= Simulation.getFrameWidth() - b1.getRadius());
            assertTrue(b1.getY() >= b1.getRadius());
            assertTrue(b1.getY() <= Simulation.getFrameHeight() - b1.getRadius());
            
            assertTrue(b2.getX() >= b2.getRadius());
            assertTrue(b2.getX() <= Simulation.getFrameWidth() - b2.getRadius());
            assertTrue(b2.getY() >= b2.getRadius());
            assertTrue(b2.getY() <= Simulation.getFrameHeight() - b2.getRadius());
        }
    }
    
    @Test
    void testMultipleUpdates() {
        double initialX1 = ball1.getX();
        double initialY1 = ball1.getY();
        
        simulation.update(1.0);
        
        // Position should have changed (at least one coordinate)
        assertTrue(initialX1 != ball1.getX() || initialY1 != ball1.getY());
    }

    @Test
    void testBallCrossesRightBoundary() {
        Ball b1 = new Ball(498, 240, 20, 0);
        Ball b2 = new Ball(0, 0, 0, 0);
        Simulation simulation = new Simulation(b1, b2);

        simulation.update(0.1);

        //The ball should not cross the boundary
        assertTrue(
            b1.getX() <= Simulation.getFrameWidth() - b1.getRadius(),
            "Ball crossed the right boundary"
        );
    }
}

