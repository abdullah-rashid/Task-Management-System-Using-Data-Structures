# 🧩 Task Management System — Data Structure Final Project

## 🧠 Overview
The **Task Management System** is a Java-based program that demonstrates the use of **core data structures** — including **Linked Lists, Queues, and Stacks** — to manage tasks effectively.  
It enables users to add, organize, and track tasks based on urgency, category, and completion status, all while applying object-oriented programming (OOP) principles such as **encapsulation** and **information hiding**.

This project was implemented as part of the **Data Structure Final** to demonstrate the integration of **Abstract Data Types (ADTs)** with **algorithms** for efficient task management.

---

## ⚙️ System Description

### 🗂️ Main Functionalities
- **Add a Task:** Insert tasks with title, date, urgency, and category into a Linked List.
- **Mark as Completed:** Move completed tasks from the Linked List to the Completed Queue.
- **Filter Tasks:** Display tasks by category, urgency, or due date.
- **Display All Tasks:** Show all existing and completed tasks with their details.

### 🧱 Data Structures Used
| Data Structure | Purpose | Implementation Type |
|----------------|----------|---------------------|
| **LinkedList** | Stores all tasks in order of insertion | Custom Node-based structure |
| **Queue (FIFO)** | Manages completed tasks | Custom implementation |
| **Stack (LIFO)** | Handles urgent tasks | Custom implementation |
| **Node** | Represents a single linked structure element | Generic class used by other ADTs |

---

## 🔍 Object-Oriented Principles

### 🔒 Encapsulation
Data and methods are wrapped inside classes like `Task`, `Queue`, and `LinkedList`, ensuring that internal details are hidden and only accessible through getters and setters.

### 🧩 Information Hiding
Each data structure exposes only essential operations (push, pop, enqueue, dequeue, etc.) while concealing internal logic.

### ⚙️ Modularity
Independent ADTs (Stack, Queue, LinkedList) are reusable and maintainable. They can be used in other applications with minimal changes.

---

## 🧩 Abstract Data Type (ADT) Collaboration

| ADT | Responsibility | Example |
|-----|----------------|----------|
| **LinkedList** | Manages task storage and traversal | Add, display, and remove tasks |
| **Queue** | Manages completed tasks (FIFO) | Add completed tasks in order |
| **Stack** | Handles urgent tasks (LIFO) | Add urgent tasks and display uncompleted ones |

---

## 🧠 Algorithms Implemented

### 🔁 Queue Operations (FIFO)
1. **Enqueue:** Add a completed task  
2. **Dequeue:** Remove the oldest completed task  
3. **isEmpty:** Check if the queue is empty  
4. **size:** Count tasks in the queue  

### 🧱 Stack Operations (LIFO)
1. **Push:** Add an urgent task  
2. **Pop:** Remove the latest urgent task  
3. **Peek:** Check the top element  
4. **isEmpty:** Verify if stack has tasks  

---

## 🚀 Running the Program

### 1. Compile the Java Files
Use the following commands in your terminal:

```bash
javac *.java
This compiles all .java files in the folder, including:

Main.java

Task.java

LinkedList.java

Queue.java

Stack.java

Node.java