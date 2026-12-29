package Main_Series.s03;

public class Ex2 {
    static int tPerimeter(int a, int b, int c) {
        System.out.print("> Triangle values: [" + a + "] [" + b + "] [" + c + "]\n> ");
        if (a > 0 && b > 0 && c > 0) {
            if (a + b > c && a + c > b && b + c > a) {
                int perimeter = a + b + c;
                System.out.print("Triangle perimeter: ");
                return perimeter;
            }
        }
        System.out.print("ERROR\n> error code: ");
        return 0;               // error code [0] means that we have a "0" in our triangle value.
    }

    public static void main(String[] args) {

        System.out.println("""
                =======================================================================
                                                    Ex2.
                =======================================================================
                """);
        System.out.println(tPerimeter(3, 4, 5) + "\n" +
                "=======================================================================");
        System.out.println(tPerimeter(1, 2, 5) + "\n" +
                "=======================================================================");
        System.out.println(tPerimeter(5, 5, 5) + "\n" +
                "=======================================================================");
        System.out.println(tPerimeter(0, 2, 4) + "\n" +
                "=======================================================================");
    }
}
