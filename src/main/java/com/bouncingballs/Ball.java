package com.bouncingballs;

/**
 * Represents a ball in the physics simulation.
 * Each ball has a position (x, y), velocity (vx, vy), and a diameter.
 */
public class Ball {
    private static final double DIAMETER = 10.0;
    
    private double x;
    private double y;
    private double vx;
    private double vy;
    
    public Ball(double x, double y, double vx, double vy) {
        this.x = x;
        this.y = y;
        this.vx = vx;
        this.vy = vy;
    }
    
    public double getX() {
        return x;
    }
    
    public double getY() {
        return y;
    }
    
    public double getVx() {
        return vx;
    }
    
    public double getVy() {
        return vy;
    }
    
    public static double getDiameter() {
        return DIAMETER;
    }
    
    public double getRadius() {
        return DIAMETER / 2.0;
    }
    
    public void setPosition(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    public void setVelocity(double vx, double vy) {
        this.vx = vx;
        this.vy = vy;
    }
    
    /**
     * Updates the ball's position based on its velocity.
     * @param deltaTime time step for the simulation
     */
    public void updatePosition(double deltaTime) {
        x += vx * deltaTime;
        y += vy * deltaTime;
    }
    
    /**
     * Calculates the distance between this ball and another ball.
     */
    public double distanceTo(Ball other) {
        double dx = this.x - other.x;
        double dy = this.y - other.y;
        return Math.sqrt(dx * dx + dy * dy);
    }
    
    /**
     * Checks if this ball is colliding with another ball.
     */
    public boolean isCollidingWith(Ball other) {
        return distanceTo(other) < (this.getRadius() + other.getRadius());
    }
}

