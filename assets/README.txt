Optional game images (PNG). If present, the game uses them for the ball and power-ups.

Power-up icons in this folder:
  ball_fire.png        - Fireball when \"Fire Ball\" power is active (next hit explodes)
  power_multiball.png  - MultiBall power-up (e.g. x3 icon)
  power_paddle.png     - Paddle Expand power-up
  power_fire.png       - Fire Ball power-up (e.g. red circle with flame)

Ball skins in subfolder:
  assets/balls/*.png   - Any PNG in this folder is a possible ball skin.
                         One skin is chosen randomly for the starting ball.
                         Each extra ball from MultiBall also gets a random
                         skin and keeps it for its whole lifetime.

The game also looks for filenames containing: fireball-falling/8956d648 (ball_fire),
Screenshot/084331 (multiball), 339105 (paddle), 9af35772 (power_fire).

Run the game from the project root (BrickBreaker-JavaCourseFinal) so \"assets/\" is found.
