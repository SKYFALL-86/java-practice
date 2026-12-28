package Old_files.Old_Series.s13;

import java.awt.Point;

public class Ex1 {
    public static void main(String[] args) {
        Point p1 = new Point(1, 2);
        Point p2 = new Point(1, 2);
        Point p3 = p1;

        p3.x = 10;
        System.out.println(p1.x);       // ? = 10
        System.out.println(p2.x);       // ? = 1
        System.out.println(p1 == p2);   // ? = false
        System.out.println(p1 == p3);   // ? = true
    }
}
