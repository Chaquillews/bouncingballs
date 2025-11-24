package com.bouncingballs;

/**
 * Physics simulation of two balls bouncing in a square frame.
 * The frame is 500x500 pixels, and balls have a diameter of 10 pixels.
 */
public class Simulation {
    private static final double FRAME_WIDTH = 500.0;
    private static final double FRAME_HEIGHT = 500.0;
    private static final double BALL_DIAMETER = 10.0;
    private static final double BALL_RADIUS = BALL_DIAMETER / 2.0;
    
    private Ball ball1;
    private Ball ball2;
    
    public Simulation(Ball ball1, Ball ball2) {
        this.ball1 = ball1;
        this.ball2 = ball2;
    }
    
    public Ball getBall1() {
        return ball1;
    }
    
    public Ball getBall2() {
        return ball2;
    }
    
    public static double getFrameWidth() {
        return FRAME_WIDTH;
    }
    
    public static double getFrameHeight() {
        return FRAME_HEIGHT;
    }
    
    /**
     * Updates the simulation by one time step.
     * Handles boundary collisions and ball-to-ball collisions.
     * @param deltaTime time step for the simulation
     */
    public void update(double deltaTime) {
        // Update positions
        ball1.updatePosition(deltaTime);
        ball2.updatePosition(deltaTime);
        
        // Handle boundary collisions
        handleBoundaryCollision(ball1);
        handleBoundaryCollision(ball2);
        
        // Handle ball-to-ball collision
        if (ball1.isCollidingWith(ball2)) {
            handleBallCollision(ball1, ball2);
        }
    }
    
    /**
     * Handles collision with the frame boundaries.
     * Bounces the ball back by reversing the velocity component.
     */
    private void handleBoundaryCollision(Ball ball) {
        double x = ball.getX();
        double y = ball.getY();
        double vx = ball.getVx();
        double vy = ball.getVy();
        double r = BALL_RADIUS;
        
        // Left boundary
        if (x - r < 0) {
            ball.setPosition(r, y);
            ball.setVelocity(-vx, vy);
        }

        // Right boundary
        else if (x + r > FRAME_WIDTH) {
            ball.setPosition(FRAME_WIDTH - r, y);
            ball.setVelocity(-vx, vy);
        }

        // Top boundary
        if (y - r < 0) {
            ball.setPosition(ball.getX(), r);
            ball.setVelocity(ball.getVx(), -vy);
        }

        // Bottom boundary
        else if (y + r > FRAME_HEIGHT) {
            ball.setPosition(ball.getX(), FRAME_HEIGHT - r);
            ball.setVelocity(ball.getVx(), -vy);
        }
    }
    
    /**
     * Handles collision between two balls using elastic collision physics.
     * Assumes equal mass for both balls.
     */
    private void handleBallCollision(Ball ball1, Ball ball2) {
        // Calculate the collision normal vector
        double dx = ball2.getX() - ball1.getX();
        double dy = ball2.getY() - ball1.getY();
        double distance = Math.sqrt(dx * dx + dy * dy);
        
        // Avoid division by zero
        if (distance == 0) {
            return;
        }
        
        // Normalize the collision normal
        double nx = dx / distance;
        double ny = dy / distance;
        
        // Separate balls to prevent overlap
        double overlap = (ball1.getRadius() + ball2.getRadius()) - distance;
        double separationX = nx * overlap / 2.0;
        double separationY = ny * overlap / 2.0;
        
        ball1.setPosition(ball1.getX() - separationX, ball1.getY() - separationY);
        ball2.setPosition(ball2.getX() + separationX, ball2.getY() + separationY);
        
        // Calculate relative velocity
        double dvx = ball2.getVx() - ball1.getVx();
        double dvy = ball2.getVy() - ball1.getVy();
        
        // Calculate relative velocity along collision normal
        double dotProduct = dvx * nx + dvy * ny;
        
        // Elastic collision: swap velocities along collision normal
        // For equal mass balls, this simplifies to:
        double impulse = 2 * dotProduct;
        
        // Update velocities
        ball1.setVelocity(
            ball1.getVx() + impulse * nx,
            ball1.getVy() + impulse * ny
        );
        ball2.setVelocity(
            ball2.getVx() - impulse * nx,
            ball2.getVy() - impulse * ny
        );
    }
}

