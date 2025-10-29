# 🚕 QnQ Taxi Route Simulation using Graph Algorithms

## 📖 Project Overview
This project implements a **simulation of an intelligent taxi dispatch system** for a fictional supermarket chain, **QnQ**, which operates a low-cost taxi service across a city.  
The simulation models the city as a **directed, weighted graph**, where:
- **Nodes** represent city locations (e.g., intersections, client pickup points, or shops).  
- **Edges** represent one-way roads with associated travel costs.  

The system’s goal is to efficiently match clients with the **nearest available taxi** and determine the **shortest possible route** from the taxi to the client and then to the nearest shop.  

Two main implementations are included:
1. **SimulatorOne.java** — the foundational simulation using **Dijkstra’s Algorithm** to compute shortest paths.  
2. **SimulatorTwo.java** — an extended, more dynamic version that incorporates **advanced real-world features** like multi-client taxis, variable traffic conditions, and multiple taxi companies.

---

## ⚙️ Core Features

### 🧩 Part 1: Base Simulation
- Uses **Dijkstra’s Algorithm** for shortest path calculations.
- Reads structured input files defining:
  - City map (nodes, directed edges, and weights)
  - QnQ shop locations
  - Client call sequences
- Determines the **optimal taxi-client-shop** route with minimal travel cost.
- Handles scenarios with:
  - Multiple taxis having equal cost routes
  - Multiple shortest paths between client and shop
  - Cases where no route exists (e.g., disconnected nodes)

### 🚦 Part 2: Extended Simulation
Introduces additional features to model real-world complexity, such as:
- Taxis **not always stationed** at shops.  
- Taxis able to **carry multiple clients** simultaneously.  
- A **finite number of taxis** operating within the system.  
- Distinct **taxi and shop ownership** (e.g., QnQ vs. Shopfite), where taxis only serve their own network.  
- **Dynamic traffic updates**, where changing road conditions modify graph edge weights in real time.

---

## 🧠 Skills and Concepts Gained

### 💻 Programming & Design
- Strong practice in **Object-Oriented Programming (OOP)** principles.  
- Implementation of **graph-based algorithms** and **route optimization logic**.  
- Handling **input parsing, structured data, and file-driven simulation control**.  

### 🌐 Algorithmic Thinking
- Deep understanding of **Dijkstra’s Algorithm** for shortest paths.  
- Working with **weighted directed graphs** and graph traversal logic.  
- Balancing **algorithmic efficiency** with real-world simulation dynamics.

### 🔧 Software Engineering Practices
- Use of **modular, maintainable Java code**.  
- Integration of **automated testing and structured outputs**.  
- Clear documentation via `readme.txt` and `javadoc`.  

---

## 🗂️ Project Structure

