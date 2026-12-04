import java.util.Scanner;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class ProjectileMotionCalculator {
    //This is a simple program that calculates the flight of a projectile (disregarding air resistance.)

    public static void main(String [] args ){
        java.util.Scanner scanner = new Scanner(System.in);

        System.out.println("------------------PROJECTILE CALCULATOR--------------------");

        //declare gravity constant
        double gravity = 9.81; //meters per second(squared)

        //input initial velocity
        System.out.println("Input Initial Velocity in m/s: ");
        double velocity = scanner.nextDouble();

        //input launch angle
        System.out.println("Input Launch Angle in degrees: ");
        double angle = scanner.nextDouble();

        //convert angle to radians
        double radians = Math.toRadians(angle);
        
        //calculate range
        double range = (Math.pow(velocity, 2) * Math.sin(radians * 2)) / gravity;

        //calculate maximum height of trajectory
        double height = (Math.pow(velocity, 2) * Math.pow(Math.sin(radians), 2)) / gravity;

        //calculate time of flight
        double time = (2 * velocity * Math.sin(radians)) / gravity;

        //round results to 2 decimal places
        BigDecimal rangeRounded = new BigDecimal(range).setScale(2, RoundingMode.HALF_UP);
        BigDecimal heightRounded = new BigDecimal(height).setScale(2, RoundingMode.HALF_UP);
        BigDecimal timeRounded = new BigDecimal(time).setScale(2, RoundingMode  .HALF_UP);

        //print output
        System.out.println("-------------------------OUTPUT---------------------------");
        System.out.println("Range: " + rangeRounded + " meters");
        System.out.println("Max. Height: " + heightRounded + " meters");
        System.out.println("Time of flight: " + timeRounded + " seconds");
        scanner.close();
    }

}