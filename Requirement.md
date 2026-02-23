Proposal Scope: Single-player; core mechanics (movement, collision, scoring); power-up system; Swing/JavaFX GUI; OOP/design patterns.

Match: Implemented. The repo contains single-player mechanics, collision & scoring logic, and a power-up system.
Evidence: GamePanel and GameState handle loop/updates (GamePanel.java, GameState.java).
UI: Uses Swing (panels in view), matching the proposed tech stack: see MenuPanel.java and GamePanel.java.
Proposed UML (high-level items): Game contains Paddle, Ball, Bricks, and PowerUps; PowerUp is a base class extended by concrete power-ups.

Match: Implemented as proposed.
Ball: Ball.java
Paddle: Paddle.java
Brick hierarchy: Brick, NormalBrick, HardBrick, PowerUpBrick — Brick.java, NormalBrick.java, HardBrick.java, PowerUpBrick.java
PowerUp base + concrete classes: PowerUp, ExtraLifePowerUp, FireBallPowerUp, MultiBallPowerUp, PaddleExpandPowerUp — PowerUp.java and subclasses.
PowerUpFactory exists as proposed: PowerUpFactory.java
Specific feature comparisons

Multi-ball: Proposed and implemented — MultiBallPowerUp spawns additional Ball instances added to game state.
Power-up drop flow: Proposed (brick spawns a power-up) and implemented — PowerUpBrick/PowerUpFactory spawn falling PowerUp objects that GameState updates.
Map generation: Proposed MapGenerator and implemented — MapGenerator.java creates Brick layout per level rules.
Collision/angle behavior: Proposal suggests angle control on paddle hits; implementation includes collision reflection and velocity adjustments inside Ball/paddle collision logic (Ball + Paddle + GamePanel).
Asset management: Proposal expected resource manager; implementation includes Assets to centralize images/sounds (Assets.java).