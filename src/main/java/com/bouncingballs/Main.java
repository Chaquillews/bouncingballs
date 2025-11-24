package com.bouncingballs;

/**
 * Main class to run the bouncing balls simulation.
 * Prints the coordinates of each ball at each time step.
 */
public class Main {
    private static final double TIME_STEP = 0.1; // Time step in seconds
    private static final int NUM_STEPS = 100; // Number of simulation steps to run
    
    public static void main(String[] args) {
        // Create two balls with initial positions and velocities
        // Ball 1: starts at (100, 100) moving right and down
        Ball ball1 = new Ball(100.0, 100.0, 5.0, 3.0);
        
        // Ball 2: starts at (400, 400) moving left and up
        Ball ball2 = new Ball(400.0, 400.0, -5.0, -3.0);
        
        // Create simulation
        Simulation simulation = new Simulation(ball1, ball2);
        
        System.out.println("Bouncing Balls Physics Simulation");
        System.out.println("Frame size: " + Simulation.getFrameWidth() + "x" + Simulation.getFrameHeight() + " pixels");
        System.out.println("Ball diameter: " + Ball.getDiameter() + " pixels");
        System.out.println("Time step: " + TIME_STEP + " seconds");
        System.out.println("Number of steps: " + NUM_STEPS);
        System.out.println();
        System.out.println("Initial positions:");
        System.out.println("Ball 1: (" + String.format("%.2f", ball1.getX()) + ", " + String.format("%.2f", ball1.getY()) + ")");
        System.out.println("Ball 2: (" + String.format("%.2f", ball2.getX()) + ", " + String.format("%.2f", ball2.getY()) + ")");
        System.out.println();
        System.out.println("Simulation running...");
        System.out.println();
        System.out.println("Step | Time  | Ball 1 Position    | Ball 2 Position    | Ball 1 Velocity    | Ball 2 Velocity");
        System.out.println("-----|-------|--------------------|--------------------|--------------------|--------------------");
        
        // Run simulation
        for (int step = 0; step < NUM_STEPS; step++) {
            double currentTime = step * TIME_STEP;
            
            // Print current state
            System.out.printf("%4d | %5.2f | (%6.2f, %6.2f) | (%6.2f, %6.2f) | (%6.2f, %6.2f) | (%6.2f, %6.2f)%n",
                step,
                currentTime,
                ball1.getX(), ball1.getY(),
                ball2.getX(), ball2.getY(),
                ball1.getVx(), ball1.getVy(),
                ball2.getVx(), ball2.getVy()
            );
            
            // Update simulation
            simulation.update(TIME_STEP);
        }
        
        System.out.println();
        System.out.println("Simulation complete!");
    }
}

