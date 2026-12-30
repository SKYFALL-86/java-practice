package Main_Series.s03;

public class Ex6 {
    public static void main(String[] args) {

        int a = 5, b = 3, c = 8;                // попробуй также другие значения
        if (args.length == 3) {
            a = Integer.parseInt(args[0]);
            b = Integer.parseInt(args[1]);
            c = Integer.parseInt(args[2]);
        }
        System.out.println("""
                =======================================================================
                                                    Ex3.
                =======================================================================
                """);
        System.out.println("> Program searching a maximum number." +
                "\n  Values: [" + a + ", " + b + ", " + c + "]");

        int r = 0;
        // TODO
        if (a > b && a > c) {
            r = a;
        } else if (b > a && b > c) {
            r = b;
        } else if (c > a && c > b) {
            r = c;
        } else {
            System.out.println("> Error");
            System.out.println("\n=======================================================================");
        }
        System.out.println("> Maximum is: " + r);
        System.out.println("\n=======================================================================");
    }
}
