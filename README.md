# Weather Station Update (JavaBasics_Task_82_V0.1)

## 📖 Description
This project simulates a weather station data management system. It focuses on the default initialization of floating-point arrays and the precise manipulation of data at a specific index. The task reinforces the concept of zero-based indexing and manual array traversal.

## 📋 Requirements Compliance
Task 82:
**Update a specific sensor reading and display the entire state of the array.**

**Requirements:**
- Declare a `double[] sensorReadings` for 4 elements.
- Assign `3.14` to the element at index `2`.
- Print all four elements on a single line, separated by spaces.
- Verify that unassigned elements default to `0.0`.

## 🚀 Architectural Stack
- **Primitive Type Initialization**: Understanding that Java's `double` arrays default to `0.0`.
- **Targeted Data Access**: Directly modifying a specific memory location within an array structure.

## 🏗️ Implementation Details
- **Default Values**: Unlike some languages, Java guarantees that numerical arrays are filled with zeros upon allocation.
- **Index Precision**: Updating index `2` affects the third physical slot, which is crucial for mapping software logic to hardware sensors.



## 📋 Expected result
```text
0.0 0.0 3.14 0.0
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── WeatherStation.java # Main Entry Point & Logic

Code
```java
package com.yurii.pavlenko;

public class WeatherStation {
    public static void main(String[] args) {
        double[] sensorReadings = new double[4];
        sensorReadings[2] = 3.14;

        System.out.println(sensorReadings[0] + " " + sensorReadings[1] + " " +
                           sensorReadings[2] + " " + sensorReadings[3]);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
