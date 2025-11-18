import de.ovgu.cs.vc.einfinf.graphics.Turtle;
    public class T02 {

        public static int getApothem(int n, int length) {
            // https://en.wikipedia.org/wiki/Apothem

            return (int)( (length)/(2*Math.tan((Math.PI)/n)) );
        }

        public static void draw(Turtle t, int n, int length) {
          /*   if((length <= 0))
            {
                System.out.println("length must be positive!");
                return;
            }
            if(n == 0){
                System.out.println("what is wrong w u !");
                return;
            }
            if(n >= 100)
            {
                System.out.println("that's almost a circle mate");
                return;
            }
*/
            t.forward(getApothem(n, length));
            t.turnRight(90);
            t.forward(length/2);
            t.penDown();
            for(int i = 0; i < n; i++) {
                t.turnRight((float)360/n);
                t.forward(length);
            }



        }

        public static void main(String[] args) {

            Turtle turtle = new Turtle();
            turtle.setStrokeThickness(5);
            draw(turtle, 100,5);
        }
    }