# SupermarketQueueSimulation

## Overview
**SupermarketQueueSimulation** is a Java program that simulates a supermarket with multiple checkout lines (queues) and customers. The program manages customer arrivals, queue selection, and departures, while calculating delays for each customer. This simulation demonstrates the use of **queues**, **priority queues**, and **object-oriented programming concepts** such as encapsulation, modular design, and custom data structures.

---

## Features
The simulation allows users to:

- Specify the number of checkout lines and customers
- Define minimum and maximum time between customer arrivals
- Define minimum and maximum customer processing times
- Automatically assign customers to the shortest available queue
- Track customer departures and total delays
- Display chronological events including arrivals and departures

---

## Classes
The main classes include:

1. **Driver** – Contains the `main` method and handles user interaction.
2. **Person** – Represents a customer, storing arrival time, departure time, and processing time.
3. **Event** – Represents arrival or departure events for customers.
4. **PersonQueue** – A queue that manages customers in a checkout line.
5. **EventPQueue** – A priority queue for events, ensuring chronological order.
6. **Store** – Manages all checkout lines and the event queue, calculates total delays.

---

## How to Run
1. Clone the repository:
```bash
git clone https://github.com/ShaheerAli01/SupermarketQueueSimulation.git
