package Main_Series.s05;

public class Ex5 {

    public static void main(String[] args) {
        int a = 50;
        int b = 1000;
        if (args.length == 2) {
            a = Integer.parseInt(args[0]);
            b = Integer.parseInt(args[1]);
        }

        System.out.println("""
                =======================================================================
                                                    Ex5.
                =======================================================================
                """);
        // TODO
        int counter = 0;
        boolean flag = true;
        while (a <= b) {
            if (a % 30 == 0) {
                if (!flag) {
                    System.out.print(", ");
                }
                System.out.print(a);
                flag = false;
                counter++;
                if (counter == 10) {
                    System.out.println();
                    counter = 0;
                    flag = true;
                }
            }
            a++;
        }
    }
}

