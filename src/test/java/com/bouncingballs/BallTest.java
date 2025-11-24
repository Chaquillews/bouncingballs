package com.bouncingballs;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Ball class.
 */
public class BallTest {
    private Ball ball;
    
    @BeforeEach
    void setUp() {
        ball = new Ball(100.0, 200.0, 5.0, -3.0);
    }
    
    @Test
    void testBallCreation() {
        assertEquals(100.0, ball.getX(), 0.001);
        assertEquals(200.0, ball.getY(), 0.001);
        assertEquals(5.0, ball.getVx(), 0.001);
        assertEquals(-3.0, ball.getVy(), 0.001);
    }
    
    @Test
    void testBallDiameter() {
        assertEquals(10.0, Ball.getDiameter(), 0.001);
    }
    
    @Test
    void testBallRadius() {
        assertEquals(5.0, ball.getRadius(), 0.001);
    }
    
    @Test
    void testUpdatePosition() {
        ball.updatePosition(1.0);
        assertEquals(105.0, ball.getX(), 0.001);
        assertEquals(197.0, ball.getY(), 0.001);
    }
    
    @Test
    void testUpdatePositionWithDeltaTime() {
        ball.updatePosition(0.5);
        assertEquals(102.5, ball.getX(), 0.001);
        assertEquals(198.5, ball.getY(), 0.001);
    }
    
    @Test
    void testSetPosition() {
        ball.setPosition(50.0, 75.0);
        assertEquals(50.0, ball.getX(), 0.001);
        assertEquals(75.0, ball.getY(), 0.001);
    }
    
    @Test
    void testSetVelocity() {
        ball.setVelocity(10.0, -10.0);
        assertEquals(10.0, ball.getVx(), 0.001);
        assertEquals(-10.0, ball.getVy(), 0.001);
    }
    
    @Test
    void testDistanceTo() {
        Ball other = new Ball(100.0, 210.0, 0.0, 0.0);
        assertEquals(10.0, ball.distanceTo(other), 0.001);
    }
    
    @Test
    void testDistanceToDiagonal() {
        Ball other = new Ball(103.0, 204.0, 0.0, 0.0);
        double expected = Math.sqrt(3 * 3 + 4 * 4); // 5.0
        assertEquals(expected, ball.distanceTo(other), 0.001);
    }
    
    @Test
    void testIsCollidingWith() {
        Ball other = new Ball(100.0, 209.0, 0.0, 0.0);
        // Distance is 9, radius is 5 each, so total is 10, which is less than 9
        assertTrue(ball.isCollidingWith(other));
    }
    
    @Test
    void testIsNotCollidingWith() {
        Ball other = new Ball(100.0, 211.0, 0.0, 0.0);
        // Distance is 11, radius is 5 each, so total is 10, which is less than 11
        assertFalse(ball.isCollidingWith(other));
    }
}

