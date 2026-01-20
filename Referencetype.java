import java.awt.*;
import java.util.Date;
public class Referencetype {
    public static void main(String[] arg){
        Point point1 = new Point(1,1);
        Point point2 = point1;
        System.out.println(point2);
        point1.x = 2;
        System.out.println(point2); // point x and y share same memory address therefore they are dependent on each other
        byte age = 30;
        Date now = new Date(); // " new " allocate memory at runtime
        System.out.println(now); // now is reference variable , store address of variable in memory.

    } 
}
