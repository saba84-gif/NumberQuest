# 🎮 NumberQuest – Arcade Edition

> An interactive Java Swing Number Guessing Game built to demonstrate Data Structures and Algorithms through practical implementation.

## 📌 Project Overview

NumberQuest is a desktop-based number guessing game developed using Java. The computer generates a random secret number, and players attempt to guess it within a limited number of attempts.

The project demonstrates how fundamental data structures can be used to solve real-world programming problems through an interactive graphical user interface.

## ✨ Key Features

- Interactive graphical user interface using Java Swing.
- Three difficulty levels: Easy, Medium, and Hard.
- Random number generation.
- Smart hints and dynamic number ranges.
- Guess history tracking.
- Undo last guess functionality.
- Multiplayer turn management.
- Player leaderboard.
- Game statistics.
- Input validation.

## 🧠 Data Structures Implemented

### 1. Singly Linked List
Used to store player records and scores. It also supports leaderboard management and player statistics.

### 2. Stack (LIFO)
Used to maintain guess history. The push operation stores guesses, while pop allows players to undo their last guess.

### 3. Queue (FIFO)
Used to manage multiplayer turns. Players take turns in the order they were added.

## 🛠️ Technologies Used

- Java
- Java Swing
- Java AWT
- Data Structures and Algorithms
- Object-Oriented Programming

## ⚙️ Installation and Setup

### Prerequisites
- Java Development Kit (JDK 8 or higher).
- VS Code, IntelliJ IDEA, NetBeans, or another Java IDE.

### Clone the Repository

```bash
git clone https://github.com/saba84-gif/NumberQuest.git
cd NumberQuest
```

### Compile the Program

```bash
javac NumberGuessingGameGUI.java
```

### Run the Game

```bash
java NumberGuessingGameGUI
```

If the source file is inside the CODE folder, first navigate to that folder or open it in your Java IDE.

## 🎯 How to Play

1. Launch the game.
2. Enter your player name.
3. Select a difficulty level.
4. Enter your guess.
5. Follow the hints to find the secret number.
6. Use the Undo option to reverse your last guess.
7. View your game history, leaderboard, and statistics.
8. Explore multiplayer mode to play with friends.

## 📂 Project Structure

```text
NumberQuest/
│
├── CODE/
│   └── NumberGuessingGameGUI.java
│
├── README.md
│
├── Number_Quest_Project_Documentation.pdf
│
└── screenshots/
```

## 📸 Project Screenshots

Screenshots of the game interface and gameplay will be added here.

## 📊 Time Complexity

| Operation | Time Complexity |
|---|---|
| Add Player | O(n) |
| Sort Leaderboard | O(n²) |
| Display Leaderboard | O(n) |
| Stack Push | O(1) |
| Stack Pop | O(1) |
| Queue Enqueue | O(1) |
| Queue Dequeue | O(1) |

## 🚀 Future Improvements

- Save player scores permanently.
- Add sound effects.
- Improve leaderboard management.
- Add additional game modes.
- Enhance the graphical interface.

## 👩‍💻 Project Team

**Class:** BS-INIS-3A  
**Course:** Data Structures and Algorithms  
**Submitted To:** Mr. Huzaifa Maqbool

| Team Member | Registration Number |
|---|---|
| Saba Bashir | INFT251103015 |
| Manahil Fatima | INFT251103033 |
| Fatima Kamran | INFT251103051 |

## 📄 Project Documentation

[View Number Quest Project Documentation](Number_Quest_Project_Documentation.pdf)

## 👤 Repository Owner

**Saba Bashir**

GitHub: https://github.com/saba84-gif

LinkedIn: Add your actual LinkedIn profile URL here.

---

*Developed as a Data Structures and Algorithms semester project – 2026.*
