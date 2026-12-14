[README.md](https://github.com/user-attachments/files/36316332/README.md)
# NumberQuest
Number Guessing Game using Data Structures and Algorithms in java 
# ✦ NUMBER QUEST | Arcade Edition

> A Java Swing number-guessing game that applies **Linked List**, **Stack** and **Queue** data structures in a real application.

![Java](https://img.shields.io/badge/Java-8%2B-orange) ![GUI](https://img.shields.io/badge/GUI-Swing%20%26%20AWT-blue) ![Course](https://img.shields.io/badge/Course-DSA-purple)

---

## 👤 Author / Signature

**Repository owner:** [SABA BASHIR]
**Roll No:** [INFT251103015]
**GitHub:** https://github.com/[saba84-gif]
**LinkedIn:** [YOUR LINKEDIN URL]

**Project team (BS-INIS-3A):**

| Name | Roll No |
|---|---|
| Saba Bashir | INFT251103015 |
| Manahil Fatima | INFT251103033 |
| Fatima Kamran | INFT251103051 |

**Course:** Data Structures and Algorithms
**Submitted to:** Mr. Huzaifa Maqbool

*Signature:* **— [SABA BASHIR]**

---

## 📖 Table of Contents
1. [Overview](#-overview)
2. [Features](#-features)
3. [Data Structures Used](#-data-structures-used)
4. [Installation and Setup](#-installation-and-setup)
5. [How to Play](#-how-to-play)
6. [Game Logic and Scoring](#-game-logic-and-scoring)
7. [Code Structure](#-code-structure)
8. [Complexity Summary](#-complexity-summary)
9. [Limitations and Future Improvements](#-limitations-and-future-improvements)
10. [Full Documentation](#-full-documentation)

---

## 🎯 Overview
**Number Quest** is a desktop game written in Java. The computer picks a secret random number and the player must find it within a limited number of attempts. After every guess the game says whether the guess is too low or too high and narrows the possible range.

The project shows how core data structures solve practical problems:
a **stack** powers the undo feature, a **queue** manages multiplayer turns, and a **linked list** stores player scores for the leaderboard.

The whole program is in one source file: `NumberGuessingGameGUI.java`. The interface uses Java Swing and AWT with a neon "arcade" theme, animated background, and custom glowing buttons.

---

## ✨ Features

| Feature | Description |
|---|---|
| Home screen | Play Now, Multiplayer, Leaderboard and Statistics options |
| Player registration | Asks for a non-empty player name |
| 3 difficulty levels | **Easy** 1–50 (10 attempts), **Medium** 1–100 (8 attempts), **Hard** 1–500 (12 attempts) |
| Smart hints | "Too low" / "Too high" after every guess |
| Dynamic range | The displayed range shrinks as you guess |
| Input validation | Rejects non-numbers and numbers outside the current range |
| Undo last guess | Removes the latest guess, gives the attempt back and recalculates the range |
| Guess history | Shows every guess made in the current game |
| Multiplayer | 2–10 players take turns in the order they were entered |
| Leaderboard | Top 5 scores, sorted high to low |
| Statistics | Total players, games, wins, losses and win rate |

---

## 🧱 Data Structures Used

### 1. Singly Linked List: player records and leaderboard
- Node class `Player` holds `name`, `score` and `next`.
- `head` points to the first node.
- `addPlayer()` appends a new node at the end of the list.
- `sortPlayers()` is a **Bubble Sort** on the list (swaps node data when `p.score < p.next.score`) giving descending order.
- The leaderboard and statistics screens **traverse** the list.

### 2. Stack: guess history and undo (LIFO)
- `Stack<Integer> history` stores guesses.
- `push()` on every valid guess, `pop()` on Undo.
- After a pop, the range is rebuilt from the guesses that remain.

### 3. Queue: multiplayer turns (FIFO)
- `Queue<String> queue` (backed by `LinkedList`) stores player names.
- `offer()` adds players, `poll()` gives the next turn, so the first player entered plays first.

---

## ⚙️ Installation and Setup

### Prerequisites
- **Java JDK 8 or higher** (check with `java -version` and `javac -version`)
- Any terminal, or an IDE such as IntelliJ IDEA, Eclipse, NetBeans or VS Code

If Java is missing, download the JDK from https://adoptium.net and install it.

### Step 1: Get the code
```bash
git clone https://github.com/[YOUR-USERNAME]/[REPO-NAME].git
cd [REPO-NAME]
```
Or click **Code → Download ZIP** on GitHub and extract it.

### Step 2: Compile
```bash
javac NumberGuessingGameGUI.java
```

### Step 3: Run
```bash
java NumberGuessingGameGUI
```
The game window opens (1100 × 740).

### Running in an IDE
1. Create a new Java project.
2. Copy `NumberGuessingGameGUI.java` into the `src` folder.
3. Right-click the file and choose **Run**.

### Troubleshooting
| Problem | Fix |
|---|---|
| `'javac' is not recognized` | Install the JDK and add its `bin` folder to PATH |
| `Could not find or load main class` | Run `java NumberGuessingGameGUI` from the folder that contains the `.class` file |
| Emoji or symbols look like boxes | Cosmetic only; the game still works |

---

## 🎮 How to Play
1. Click **PLAY NOW** and enter your name.
2. Choose **Easy**, **Medium** or **Hard**.
3. Type a number and press **Enter** or click **SUBMIT GUESS**.
4. Use the hints and the shrinking range to find the secret number.
5. Use **UNDO LAST GUESS** to take back a mistake, or **VIEW GUESS HISTORY** to see your guesses.
6. For friends, click **MULTIPLAYER**, enter 2–10 names, and press **NEXT PLAYER** after each round.
7. Check **LEADERBOARD** and **STATISTICS** from the home screen.

---

## 🧠 Game Logic and Scoring

1. Player enters a name and picks a level.
2. Maximum number and attempts are set for that level.
3. Secret number: `new Random().nextInt(max) + 1`.
4. Each guess is validated, pushed onto the stack, and one attempt is deducted.
5. Correct guess: the player wins and a score is saved to the linked list.
6. Wrong guess: if too low `low = guess + 1`, if too high `high = guess - 1`.
7. No attempts left: the game ends, the answer is shown, and a score of 0 is saved.

**Score formula (win):**

```
Score = (Remaining Attempts × 10) + 50
```
Example: winning with 5 attempts left gives (5 × 10) + 50 = **100**.

---

## 🗂 Code Structure

```
NumberGuessingGameGUI.java
├── Theme colours
├── Player (linked-list node) + addPlayer(), sortPlayers()
├── Stack history / Queue queue
├── NeonBackground   (animated background panel)
├── GlowButton       (custom styled button)
├── GlassCard        (rounded translucent panel)
├── createHome() / createGame()   (screens, CardLayout)
├── startGame(), makeGuess(), finish()
├── undo(), showHistory(), updateDisplay()
├── multiplayerStart(), nextPlayer()
├── showLeaderboard(), showStats()
└── main()
```

---

## ⏱ Complexity Summary

| Operation | Structure | Time |
|---|---|---|
| Add player | Linked list (traverse to tail) | O(n) |
| Sort leaderboard | Bubble sort on list | O(n²) |
| Show leaderboard / stats | List traversal | O(n) |
| Record a guess | Stack `push` | O(1) |
| Undo | Stack `pop` + range rebuild | O(k), k = guesses made |
| Add player to queue / next turn | Queue `offer` / `poll` | O(1) |

---

## 🚧 Limitations and Future Improvements
- Scores and statistics exist only while the program is running (not saved to a file).
- Possible upgrades: save scores to a file or database, use a tail pointer for O(1) insertion, replace bubble sort with merge sort, add sound effects, and add a hint power-up.

---

## 📄 Full Documentation
[Number_Quest_Project_Documentation.pdf](https://github.com/user-attachments/files/36317561/Number_Quest_Project_Documentation.pdf)


---

© 2026 Saba Bashir, Manahil Fatima, Fatima Kamran. Uploaded by [SABA BASHIR].
