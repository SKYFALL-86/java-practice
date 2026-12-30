package Main_Series.s05;

public class Ex4 {

    // Expected output:  "120 = 2 x 2 x 2 x 3 x 5"
    public static void main(String[] args) {
        System.out.println("""
                =======================================================================
                                                    Ex4.
                =======================================================================
                """);
        int number = 120;
        if (args.length == 1) {
            number = Integer.parseInt(args[0]);
        }
        if (number <= 1)
            throw new RuntimeException("we must have: number > 1");

        // TODO
        int remaining = number;
        int divisor = 2;
        boolean firstFactor = true;

        System.out.print(number + " = ");
        while (remaining > 1) {
            if (remaining % divisor == 0) {
                if (!firstFactor) {
                    System.out.print(" x ");
                }
                System.out.print(divisor);
                firstFactor = false;
                remaining = remaining / divisor;
            } else {
                divisor++;
            }
        }
        System.out.println(" ");
    }
}
