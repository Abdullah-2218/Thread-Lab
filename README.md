# Car Animation – Java Thread Lab

## Project Overview

This project demonstrates multithreading, queue management, and graphical animation in Java. Multiple cars move independently in random directions within a graphical window using Java Swing.

The project was developed as part of the CMSC204 Data Structures and Algorithms course at Montgomery College.

## Features

- Multithreaded car animation.
- Random direction generation.
- Thread-safe queue implementation.
- Independent movement of three cars.
- Boundary detection and direction reversal.
- Graphical user interface using Java Swing.
- Different animation speeds for each car.

## Technologies Used

- Java
- Java Swing
- Java AWT
- Runnable Interface
- LinkedBlockingQueue
- Eclipse IDE

## Project Structure

| File | Description |
|---|---|
| `Car.java` | Defines the graphical representation of a car. |
| `CarFrame.java` | Creates the application window and initializes the animation threads. |
| `CarPanel.java` | Controls car movement, animation, and boundary detection. |
| `CarQueue.java` | Generates and manages random directions using a thread-safe queue. |

## How It Works

1. The queue is initialized with six random direction values.
2. A producer thread continuously generates random directions and adds them to the shared queue.
3. Three independent animation threads retrieve directions from the queue.
4. Each car moves according to its retrieved direction.
5. When a movement would cross a boundary, the car moves in the opposite direction.

### Direction Mapping

| Value | Direction |
|---|---|
| 0 | Up |
| 1 | Down |
| 2 | Right |
| 3 | Left |

### Animation Speeds

- Car 1: 1-second delay.
- Car 2: 2-second delay.
- Car 3: 3-second delay.

## How to Run

1. Clone or download this repository.
2. Import the Java files into Eclipse or another Java IDE.
3. Make sure all four Java files are in the same package.
4. Run `CarFrame.java` as a Java application.
5. Observe the cars moving independently within the application window.

## Concepts Demonstrated

- Multithreading and concurrency
- Producer-consumer pattern
- FIFO queue operations
- Thread safety
- Object-oriented programming
- Exception handling
- Graphical user interface development
- Boundary detection

## Learning Outcomes

Through this project, I gained practical experience in managing multiple threads, implementing thread-safe data structures, coordinating shared resources, and developing graphical animations in Java.

## Author

Abdullah

Computer Science Student | Montgomery College

## Academic Purpose

This project was completed for educational purposes as part of CMSC204.
