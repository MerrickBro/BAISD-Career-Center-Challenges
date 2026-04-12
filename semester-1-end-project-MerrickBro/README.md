# Semester 1 End Project

## Requirements

### 1) Main Menu

Your program must display a menu that repeats until the user quits.

**Menu must include at least:**

1. **Play Game**
2. **How To Play / Instructions**
3. **Quit**

The menu should reappear after finishing a game round.

---

### 2) One Playable Game

Choose **ONE** of the following game options (or propose your own with teacher approval):

#### Option A: Number Guessing

- Computer picks a random number (ex: 1–100)
- User guesses until correct
- Program says **too high / too low**
- Track number of guesses

#### Option B: Rock Paper Scissors

- User plays vs computer
- Best of 3 or Best of 5
- Track wins/losses/ties

#### Option C: Higher / Lower

- Show a random number
- User guesses if next number is higher or lower
- Track streak until wrong

---

### 3) Input Validation (Required)

Your program must not crash on bad input.

Examples:

- User types letters when a number is expected
- User enters menu choice outside valid range
- User presses enter without typing anything

Show an error message and ask again.

---

### 4) End-of-Game Summary

When a round ends, print a summary.

Examples:

- “You won in 7 guesses!”
- “Final score: Player 3 – Computer 2”
- “Longest streak: 6”

---

## Stretch Goals (Extra Credit / For Fast Finishers)

Pick any **two**:

- Difficulty selection (Easy/Medium/Hard changes range or rules)
- Scoreboard across rounds (store totals while program is running)
- Replay option at the end of the game (without returning to main menu)
- Add a second mini-game to the menu
- Add a “secret” option / easter egg
- Cleaner design: break logic into functions/methods (`showMenu()`, `playGame()`, etc.)

---

## Grading (50 Points)

### Core Requirements (30 pts)

- Menu works + loops correctly (10)
- Game is playable and follows rules (10)
- Input validation prevents crashes (5)
- End-of-game summary included (5)

### Code Quality (20 pts)

- Code is readable (names, spacing, organization) (10)
- Uses functions/methods or clean structure (10)

---

## Example Menu Output (Sample)

(Your formatting can vary — this is just an example.)

```txt
=== Console Arcade ===
1) Play Game
2) Instructions
3) Quit
Choose an option:
