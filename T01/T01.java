import de.ovgu.cs.vc.einfinf.PredefinedColors;
import de.ovgu.cs.vc.einfinf.graphics.Turtle;

    public class Tutorial1 {
    public static void main(String[] args) {
        Turtle turtle = new Turtle();
        turtle.setStrokeThickness(5);
        turtle.startAnimation();
        turtle.penDown();
        turtle.forward(100);
        turtle.turnLeft(90);
        turtle.forward(100);
        turtle.turnLeft(90);
        turtle.forward(100);
        turtle.turnLeft(90);
        turtle.forward(100);


        turtle.setStrokeThickness(7);
        turtle.setStrokeColor(PredefinedColors.RED);

        int n = 3;
        for (int i = 0; i<n; i ++){
            turtle.forward(100);
            turtle.turnLeft(360.0/n);
        }
    }
    }