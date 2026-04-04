import de.ovgu.cs.vc.einfinf.audio.*;
 
public class T09 extends Sound {
    public static void main(String... args) {
        double[][] melody = new double[][] {
                Sound.A4_QUARTER,  // a quarter note of the note A4
                Sound.STOP                   // very short pause so that the transition between 2 notes sounds more pleasant
        };
 
        for(double[] note: melody) {
            play(note);
        }
        flush();                         // empty the output buffer -> play the last note to the end.
    }
}
 