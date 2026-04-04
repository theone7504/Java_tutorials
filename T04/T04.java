import de.ovgu.cs.vc.einfinf.PredefinedColors;
import de.ovgu.cs.vc.einfinf.graphics.Draw;
import de.ovgu.cs.vc.einfinf.graphics.Turtle;

public class T04 {
    public static void main(String[] args) {
        Draw  draw = new Draw();
        draw.setStrokeThickness(5);
        //1st task
        draw.drawSquare(550, 550, 100);
        //task 2
        draw.setStrokeThickness(10);
        draw.setStrokeColor(PredefinedColors.RED);
        int[] arr_x = {200,400,550};
        int[] arr_y = {0,0,50};
        draw.drawPolygon(arr_x, arr_y);
        //task 3
        draw.setStrokeColor(PredefinedColors.BLUE);
        draw.setStrokeThickness(5);

        draw.drawSquare(225, 225, 150);
        int[] r1 = {150, 225, 300};
        int[] r2 = {150, 50, 150};
        draw.setStrokeColor(PredefinedColors.BLUE);
        draw.drawPolygon(r1, r2);
        int[] p1 = {300, 330, 330, 300};
        int[] p2 = {150, 130, 280, 300};
        draw.setStrokeColor(PredefinedColors.BLUE);
        draw.drawPolygon(p1, p2);
        int[] r3 = {300, 330, 225};
        int[] r4 = {150, 130, 50};
        draw.drawPolygon(r3, r4);

    }
}