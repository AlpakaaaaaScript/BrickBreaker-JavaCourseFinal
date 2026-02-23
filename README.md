# Brick Breaker – Java OOP Final Project

Classic Brick Breaker game with special abilities (power-ups), built with Java Swing.

## Features

- **Core gameplay:** Faster ball, paddle, brick grid, score, lives, multiple levels
- **Special abilities (power-ups):** Randomly drop from bricks across the map; collect with paddle
  - **Multi-ball** (cyan): Spawns 2 extra balls
  - **Paddle expand** (yellow): Wider paddle for 15 seconds (timer shown at top when active)
  - **Fire ball** (orange): Ball destroys any brick in one hit for 15 seconds (timer shown at top)
- **Brick types:** Normal (1 hit, light blue), Hard (2 hits; orange, then dark orange when hit once)
- **Levels:** Progressively more bricks and **indestructible walls** (level 1+); next level on clear
- **Visuals:** Dark gradient background, timers for power-ups, improved HUD and borders

## How to play

- **Left / Right arrow:** Move paddle
- **Enter:** Start game, or (after game over / level complete) restart or next level
- Break all bricks to complete the level. Don’t let the ball fall below the paddle.

## Build and run

### Option A: Gradle

```bash
gradle run
```

Or build then run:

```bash
gradle build
java -cp build/classes/java/main brickbreaker.Main
```

### Option B: javac

From project root:

```bash
javac -d out -sourcepath src src/brickbreaker/Main.java src/brickbreaker/model/*.java src/brickbreaker/view/GamePanel.java
java -cp out brickbreaker.Main
```

## Project structure (OOP)

- **brickbreaker** – `Main.java` (entry)
- **brickbreaker.model** – Ball, Paddle, Brick (NormalBrick, HardBrick), PowerUp (MultiBall, PaddleExpand, ExtraLife), GameState, MapGenerator, PowerUpFactory, Drawable
- **brickbreaker.view** – GamePanel (game loop, rendering, input)

Encapsulation (private fields + getters/setters), inheritance (Brick subclasses, PowerUp subclasses), polymorphism (Drawable, PowerUp.apply), and abstraction (abstract Brick, abstract PowerUp) are used throughout.

## SIMPLE Window Run Game
javac -d out -sourcepath src src/brickbreaker/Main.java src/brickbreaker/model/*.java src/brickbreaker/view/*.java
java -cp out brickbreaker.Main