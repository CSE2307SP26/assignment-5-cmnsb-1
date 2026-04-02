import edu.princeton.cs.introcs.StdDraw;
import java.awt.Color;

public class Ball {
    private double x;
    private double y;
    private double xVelocity;
    private double yVelocity;
    private final double radius;

    public Ball(double x, double y, double xVelocity, double yVelocity, double radius) {
        this.x = x;
        this.y = y;
        this.xVelocity = xVelocity;
        this.yVelocity = yVelocity;
        this.radius = radius;
    }

    public void move() {
        x += xVelocity;
        y += yVelocity;
    }

    public void bounceWithWalls() {
        if (x + radius > 1 || x - radius < 0) {
            xVelocity = -xVelocity;
        }
        if (y + radius > 1 || y - radius < 0) {
            yVelocity = -yVelocity;
        }
    }

    public void bounceWithOtherBall(Ball other) {
        double distance = Math.sqrt(Math.pow(x - other.x, 2) + Math.pow(y - other.y, 2));
        if (distance < 2 * radius) {
            xVelocity = -xVelocity;
            yVelocity = -yVelocity;
        }
    }

    public boolean collidesWithPlayer(Player player) {
        double distance = distanceTo(player.getX(), player.getY());
        return distance < 2 * radius;
    }

    public void draw() {
        StdDraw.setPenColor(Color.RED);
        StdDraw.filledCircle(x, y, radius);
    }

    private double distanceTo(double otherX, double otherY) {
        double dx = x - otherX;
        double dy = y - otherY;
        return Math.sqrt(dx * dx + dy * dy);
    }
}
