# ProjectileMotionCalculator
A Java console-based application that calculates the range, maximum height, and time of flight of a projectile using its initial velocity and launch angle.

Features

--------------------INPUT--------------------

- Accepts initial velocity in meters per second (m/s).
- Accepts launch angle in degrees.


--------------------OUTPUT--------------------

- Calculates horizontal range in meters.
- Calculates maximum height in meters.
- Calculates time of flight in seconds.


Rounds calculated results to two decimal places.

Technologies Used

- Java
- Java Math Library
- Java Scanner
- BigDecimal

Physics Assumptions

The calculator uses the following assumptions:

- Air resistance is disregarded.
- Gravitational acceleration is constant at 9.81 m/s².
- The projectile lands at the same height from which it was launched.

How to Run

Requirements: Java Development Kit (JDK).

- Clone or download this repository.

- Open a terminal in the folder containing ProjectileMotionCalculator.java.

- Compile the program:

  javac ProjectileMotionCalculator.java

- Run the program:

  java ProjectileMotionCalculator

- Enter the initial velocity and launch angle when prompted.

Example

Input:

Initial Velocity: 20 m/s

Launch Angle: 45 degrees

Expected Output:

Range: 40.77 meters

Maximum Height: 10.19 meters

Time of Flight: 2.88 seconds

Author

Armand Boy Crispo
GitHub: bit-wizard-411
