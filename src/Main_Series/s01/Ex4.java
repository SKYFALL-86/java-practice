package Main_Series.s01;

public class Ex4 {
    public static void main(String[] args) {
        int a = 7;
        int b = 2;

        int c = a / b;                  //  c = 7 / 2
        int d = a % b;                  //  d = 7 % 2

        double e = a / b;               //  e = 7.0 / 2.0

        System.out.println("""
                =======================================================================
                                                    Ex4.
                =======================================================================
                """);
        System.out.println("> " + c);   // c = 3
        System.out.println("> " + d);   // d = 2
        System.out.println("> " + e);   // e = 3.5
    }
}
