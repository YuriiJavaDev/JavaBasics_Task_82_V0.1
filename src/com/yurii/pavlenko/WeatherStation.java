package com.yurii.pavlenko;

/**
 * WeatherStation: Manages atmospheric sensor readings.
 * Demonstrates default value initialization for double arrays,
 * targeted index updates, and single-line output of all elements.
 */
public class WeatherStation {
    public static void main(String[] args) {
        // Initialize the array for 4 sensor readings
        // By default, all elements are set to 0.0
        double[] sensorReadings = new double[4];

        // Manually update the third sensor (index 2) with the pressure value
        sensorReadings[2] = 3.14;

        // Output all readings in a single line separated by spaces
        // Accessing each index manually as per the task requirements
        System.out.print(sensorReadings[0] + " " + sensorReadings[1] + " " +
                         sensorReadings[2] + " " + sensorReadings[3]);

        // Final line break for console cleanliness
        System.out.println();
    }
}