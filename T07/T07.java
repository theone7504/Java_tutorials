package T07;
import de.ovgu.cs.vc.einfinf.graphics.Draw;
import de.ovgu.cs.vc.einfinf.PredefinedColors;
 
public class T07 extends Draw {
 
    final int PADDING = 20;
    final int TICK_LENGTH = 10;
 
    public void coordinateSystem(int maxX, int maxY) {
            this.setStrokeColor(PredefinedColors.BLACK);
            this.setStrokeThickness(2);
            this.drawLineSegment(PADDING, PADDING, PADDING, this.getHeight() - PADDING);
            this.drawLineSegment(PADDING, this.getHeight() - PADDING, this.getWidth() - PADDING, this.getHeight() - PADDING);
        }
 
    public void verticalBars(int[] values) {
        final int maxX = 0;
        final int maxY = 0;
        this.coordinateSystem(maxX, maxY);
        this.setStrokeColor(PredefinedColors.FIN);
        int w = (this.getWidth()-PADDING)/values.length;
        for(int value : values){
            int h = this.getHeight()-value*w-2*PADDING;
            drawFilledRectangle(h,w*value,w,h);
        }

    }

 
    public void horizontalBars(int[] values) {
        final int maxX = 0;
        final int maxY = 0;
        this.coordinateSystem(maxX, maxY);
        this.setStrokeColor(PredefinedColors.FHW);
        // TODO
    }
 
    public static void main(String[] args) {
        T07 app = new T07();
        while (true) {
            app.clear();
            app.coordinateSystem(10, 10);
            app.waitForClick();
            int[] values = {10, 2, 5, 15, 20, 1, 11, 30, 23, 13, 9};
            app.clear();
            app.verticalBars(values);
            app.waitForClick();
            app.clear();
            app.horizontalBars(values);
            app.waitForClick();
        }
    }
}
