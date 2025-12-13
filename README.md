# ♟️ Othello (Console) – Java Game (CSC207)

A fully playable console-based Othello (Reversi) game implemented in Java for CSC207 at the University of Toronto Mississauga with Prof. Arnold Rosenbloom.
This project demonstrates clean object-oriented design, proper game logic, and automated testing.

---

## ✨ Features

- ✔ 8×8 Othello board  
- ✔ Turn-based gameplay (Black vs White)  
- ✔ Valid move detection & automatic piece flipping  
- ✔ Multiple player types:
  - Human vs Human  
  - Human vs Random  
  - Human vs Greedy AI  
  - Player vs Player simulation  
- ✔ Game-over detection & score calculation  
- ✔ Random-vs-Random simulation with report output  

---

## 🧱 Architecture & Project Structure

### **Main Classes**

- `Othello` → main entry point, runs the game loop  
- `OthelloBoard` → tracks board state and applies moves  
- `Move` → represents a player’s move  
- `Player`, `PlayerHuman`, `PlayerRandom`, `PlayerGreedy` → player types  
- `OthelloController*` → different controllers for human/AI matchups  
- `RandomVsRandomSimulator` → simulates automated games and generates `randomVsRandomReport.txt`

### **Project Folders**

```
src/
 ├── main/
 │    └── java/ca/utoronto/utm/assignment1/othello/
 │         ├── Move.java
 │         ├── Othello.java
 │         ├── OthelloBoard.java
 │         ├── Player*.java
 │         ├── OthelloController*.java
 │         └── RandomVsRandomSimulator.java
 └── test/
      └── java/ca/utoronto/utm/assignment1/othello/
           ├── MoveTest.java
           ├── OthelloBoardTest.java
           └── OthelloTest.java
```

---

## ▶️ How to Run

1. Open the project in **IntelliJ IDEA**  
2. Run the `Othello` class  
3. Follow the **console prompts** to make moves or run simulations  

---

## 🧪 Testing

The project includes unit tests for:

- Move validation (`MoveTest.java`)  
- Board logic (`OthelloBoardTest.java`)  
- Game rules & turn handling (`OthelloTest.java`)  

Run tests via IntelliJ’s test runner.


## 🚀 Possible Extensions

- Implement a GUI with JavaFX or Swing  
- Add a more intelligent AI (Minimax)  
- Highlight valid moves in console  
- Save/load game states  

---

## 👤 Author

**Abdul Mohammed**  
University of Toronto Mississauga  
CSC207 Software Design

---
