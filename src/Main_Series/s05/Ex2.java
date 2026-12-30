package Main_Series.s05;

public class Ex2 {
    public static void main(String[] args) {

        int n_teeth = 3;
        int max_height = 4;
        if (args.length == 2) {
            n_teeth = Integer.parseInt(args[0]);
            max_height = Integer.parseInt(args[1]);
        }
        //-----------------------------------------------------
        // Write your solution below...
        System.out.println("""
                =======================================================================
                                                    Ex2.
                =======================================================================
                """); // TODO
        for (int tooth = 0; tooth < n_teeth; tooth++) {
            for (int row = 1; row <= max_height; row++) {
                for (int star = 0; star < row; star++) {
                    System.out.print("*");
                }
                System.out.println();
            }
        }
    }
}

