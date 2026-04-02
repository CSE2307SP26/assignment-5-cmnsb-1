import java.awt.Color;
import java.awt.event.KeyEvent;

import edu.princeton.cs.introcs.StdDraw;

public class Game {
	private double minVelocity = 0.005;
	private double maxVelocity = 0.01;
	private int ballCounts = 3;
	private double radius = 0.025;
	private int score = 0;
	private int highestScore = 0;
	private long lastScoreUpdateTime = System.currentTimeMillis();
	private long lastDifficultyIncreaseTime = System.currentTimeMillis();

	private double PlayerSpeed = 0.01;
	private Player player;
	private Ball[] balls = new Ball[ballCounts];

	public Game() {
        this.player = new Player(0.5, 0.5, this.PlayerSpeed, this.radius);
        for (int i = 0; i < ballCounts; i++) {
			this.balls[i] = createRandomBall();
		}
        this.score = 0;
        this.highestScore = 0;
    }
	
	public void run() {
		while (true) {
			StdDraw.clear();

			for (int i = 0; i < balls.length; i++) {
                balls[i].move();
                balls[i].bounceWithWalls();

                for (int j = 0; j < balls.length; j++) {
                    if (i != j) {
                        balls[i].bounceWithOtherBall(balls[j]);
                    }
                }
            }

			player.handleInput();
			
			boolean collision = false;
            for (int i = 0; i < balls.length; i++) {
                if (balls[i].collidesWithPlayer(player)) {
                    collision = true;
                }
            }
			if (collision) {
				resetGame();
			}
			
			
			long now = System.currentTimeMillis();
			if(now > this.lastScoreUpdateTime + 1000) {
				this.score++;
				if(this.score > this.highestScore) {
					this.highestScore = this.score;
				}
				this.lastScoreUpdateTime = now;
			}
			
			if(now > this.lastDifficultyIncreaseTime + 10000) {
				addBall();
				this.lastDifficultyIncreaseTime = now;
			}

			for (int i = 0; i < balls.length; i++) {
                balls[i].draw();
            }
			player.draw();

			StdDraw.text(0.5, 0.1, "Score: " + score + " High Score: " + highestScore);
			
			StdDraw.show();
			StdDraw.pause(10);
			
		}
	}

	private void resetGame() {
        balls = new Ball[this.ballCounts];
        for (int i = 0; i < balls.length; i++) {
            balls[i] = createRandomBall();
        }
        player.resetPosition();
        score = 0;
        this.lastScoreUpdateTime = System.currentTimeMillis();
        this.lastDifficultyIncreaseTime = System.currentTimeMillis();
    }

	private void addBall() {
        Ball[] newBalls = new Ball[balls.length + 1];
        for (int i = 0; i < balls.length; i++) {
            newBalls[i] = balls[i];
        }
        newBalls[newBalls.length - 1] = createRandomBall();
        this.balls = newBalls;
    }

	private Ball createRandomBall() {
		return new Ball(Math.random(), Math.random(), Math.random() * (maxVelocity - minVelocity) + minVelocity, Math.random() * (maxVelocity - minVelocity) + minVelocity, this.radius);
	}

	public static void main(String[] args) {
		StdDraw.enableDoubleBuffering();
		Game game = new Game();
		game.run();
	}
}
