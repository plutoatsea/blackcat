# Black Cat

_Simple BlackJack Terminal Game_ : **Uses pure Java**

**Features:**
- 1-7 Players.
- Starting amount for each player is `50`.
- A player can decide to quit or continue the game after a round.
- A player without credits is kicked out automatically.
- ASCII Art for user experience.
- A player can `Hit` (Add a card), `Stand` (Keep remaining cards), or `Split` (If cards are dupes).

**Compile & Run**:
```ps
> javac .\BlackJack.java
> java .\BlackJack.java
```

![welcome_screen](./imgs/welcome_screen.gif)

## Demo

![The Pit](./imgs/black_cat_game.gif)

## Project Tree

```
.
├── BlackJack.java
├── Card.java
├── DynamicArray.java
├── Pit.java
├── README.md
├── Symbol.java
├── User.java
└── imgs
    ├── black_cat_game.gif
    └── welcome_screen.gif

2 directories, 9 files
```