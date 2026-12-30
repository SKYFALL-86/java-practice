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
                                                    Ex6.
                =======================================================================
                """);
        System.out.println("> Program searching a maximum number." +
                "\n  Values: [" + a + ", " + b + ", " + c + "]");

        int r = a;
        // TODO
        if (b > r) {
            r = b;
        }
        if (c > r) {
            r = c;
        }
        System.out.println("> Maximum is: " + r);
        System.out.println("\n=======================================================================");
    }
}
