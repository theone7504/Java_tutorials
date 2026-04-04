import de.ovgu.cs.vc.einfinf.PredefinedColors;
import de.ovgu.cs.vc.einfinf.graphics.Draw;
 
import java.awt.*;
import java.util.Arrays;
 
public class T06 extends Draw {
 
    final static Color SCATTER_COLOR = PredefinedColors.FIN;
    final static Color HIGHLIGHT_COLOR = PredefinedColors.FHW;
 
    public void scatter(int[] values) {
        this.setStrokeColor(SCATTER_COLOR);
        int y_min = Arrays.stream(values).min().getAsInt();
        int y_max = Arrays.stream(values).max().getAsInt();
        int x_size = this.getWidth() / values.length;
        int y_size = this.getHeight() / (y_max - y_min + 1);
        for (int x = 0; x < values.length; x++) {
            int y = values[x] - y_min;
            this.drawFilledRectangle(x * x_size, y * y_size, x_size, y_size);
        }
    }
 
    public void swap(int[] values, int i, int j) { 
        // TODO: Show highlights for indices i, j
        int y_min = Arrays.stream(values).min().getAsInt();
        int y_max = Arrays.stream(values).max().getAsInt();
        int x_size = this.getWidth() / values.length;
        int y_size = this.getHeight() / (y_max - y_min + 1);
        this.waitForClick();
        for (int x = 0; x < values.length;x++){
            if(x == i || x==j)
                this.setStrokeColor(HIGHLIGHT_COLOR);
            else this.setStrokeColor(SCATTER_COLOR);
            int y = values[x] - y_min;
            this.drawFilledRectangle(x * x_size, y * y_size, x_size, y_size);   
        }


        this.waitForClick();
        this.clear();
        // TODO: Swap indices i, j
        int[] copy = new int[values.length];
        for(int k = 0 ; k<copy.length ;k++){
            if(k == i){
                copy[k] = values[j];
            }
            else if ( k == j){
                copy[k] = values[i];
            }   
            else{
            copy[k] = values[k];
            }
            
        }
        

        // TODO: Scatter new array with highlights on indices i, j
                for (int x = 0; x < copy.length; x++) {
           if(x == i || x==j)
                this.setStrokeColor(HIGHLIGHT_COLOR);
            else this.setStrokeColor(SCATTER_COLOR);
            int y = copy[x] - y_min;
            this.drawFilledRectangle(x * x_size, y * y_size, x_size, y_size);
        }
        
        this.waitForClick();
        this.clear();
                        for (int x = 0; x < copy.length; x++) {
            this.setStrokeColor(SCATTER_COLOR);
            int y = copy[x] - y_min;
            this.drawFilledRectangle(x * x_size, y * y_size, x_size, y_size);
        }
    }
    public static void main(String[] args) {
        T06 app = new T06();
        int[] values = {3,4,5,1,2,0};
        app.scatter(values);
        app.swap(values, 0, 2);
    }
}