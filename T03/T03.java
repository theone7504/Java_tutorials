import de.ovgu.cs.vc.einfinf.graphics.Turtle;
import java.awt.*;

public class T03 {

    public static final int ANGLE = 30;
    public static final double SHRINK_FACTOR = 0.8;

    public static void drawFractalTree(int size, int level, Turtle t) {
        if (level == 0) return;

        t.forward(size);

        t.turnRight(ANGLE);
        drawFractalTree((int)(size * SHRINK_FACTOR), level - 1, t);
        t.turnLeft(ANGLE);

        t.turnLeft(ANGLE);
        drawFractalTree((int)(size * SHRINK_FACTOR), level - 1, t);
        t.turnRight(ANGLE);

        t.forward(-size);
    }

    public static void main(String[] args) {
        Turtle t = new Turtle();
        t.stopAnimation();
        t.turnLeft(90);
        t.forward(-200);
        t.penDown();

        // Draw the fractal tree
        drawFractalTree(100, 10, t);
    }
}
