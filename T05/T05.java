package T05;

import de.ovgu.cs.vc.einfinf.PredefinedColors;
import de.ovgu.cs.vc.einfinf.graphics.Draw;

public class T05 extends Draw {

    public int max(int[] a) {
        int max = a[0];
        for (int i = 0; i < a.length; i++) {
            if (a[i] > max) {
                max = a[i];
            }
        }
        return max;
    }

    public int min(int[] a) {
        int min = a[0];
        for (int i = 0; i < a.length; i++) {
            if (a[i] < min) {
                min = a[i];
            }
        }
        return min;
    }

    public int[] mod(int[] a) {
        int minVal = min(a);
        for (int i = 0; i < a.length; i++) {
            a[i] = a[i] - minVal;
        }
        return a;
    }

    public void scatter(int[] values) {
        mod(values);

        final int num_x_chunks = values.length;
        final int num_y_chunks = max(values) + 1;

        final int x_box_size = this.getWidth() / num_x_chunks;
        
        int y_div = (num_y_chunks == 0) ? 1 : num_y_chunks;
        final int y_box_size = Math.max(1, this.getHeight() / y_div);

        for (int i = 0; i < values.length; i++) {
            drawFilledRectangle(
                i * x_box_size,
                values[i] * y_box_size,
                x_box_size,
                y_box_size
            );
        }
    }

    public static void main(String[] args) {
        T05 app = new T05();
        int[] values = {-5, 4, 3, 2, 1, 0};
        app.scatter(values);
    }
}