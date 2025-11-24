# Bouncing Balls Physics Simulation

A Maven-based Java project that simulates two balls bouncing in a 500x500 pixel frame.

## Project Structure

```
BouncingBalls/
├── pom.xml
├── README.md
└── src/
    ├── main/
    │   └── java/
    │       └── com/
    │           └── bouncingballs/
    │               ├── Ball.java
    │               ├── Simulation.java
    │               └── Main.java
    └── test/
        └── java/
            └── com/
                └── bouncingballs/
                    ├── BallTest.java
                    └── SimulationTest.java
```

## Features

- **Ball Physics**: Each ball has position (x, y) and velocity (vx, vy)
- **Boundary Collisions**: Balls bounce off the frame walls
- **Ball-to-Ball Collisions**: Elastic collisions between the two balls
- **Frame Size**: 500x500 pixels
- **Ball Size**: 10 pixels in diameter

## Building the Project

```bash
mvn clean compile
```

## Building the Executable JAR

```bash
mvn clean package
```

This will create an executable JAR file at `target/bouncing-balls-1.0-SNAPSHOT.jar`.

## Running the Simulation

After building the JAR, you can run the simulation:

```bash
java -jar target/bouncing-balls-1.0-SNAPSHOT.jar
```

The simulation will run for 100 time steps (10 seconds total) and print the coordinates and velocities of each ball at each step to the terminal.

## Running Tests

```bash
mvn test
```

## Classes

### Ball
Represents a single ball with position, velocity, and collision detection capabilities.

### Simulation
Manages the physics simulation, handling boundary collisions and ball-to-ball collisions.

### Main
Entry point for running the simulation. Creates two balls with initial positions and velocities, runs the simulation, and prints the coordinates of each ball at each time step.

## Physics

- **Elastic Collisions**: Ball-to-ball collisions are elastic (energy is conserved)
- **Equal Mass**: Both balls are assumed to have equal mass
- **Boundary Reflection**: Balls reflect off walls with velocity reversal

