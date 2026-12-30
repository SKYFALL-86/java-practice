package Main_Series.s03;

public class Ex5 {
    public static void main(String[] args) {
        int i;
        float f = 4.8f;
        double z, d = 0.6;
        char c = '3';

        i = (int) f;             // i = 4
        i = c;                   // i = 51
        z = 1 / 4;               // z = 0.0
        c = (char) (110 * d);    // c = 'B'
        i = (byte) (f * 60);     // i = 288
        i = (byte) f * 60;       // i = 240
        System.out.println(i);
    }
}
