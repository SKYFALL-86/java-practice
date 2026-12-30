package Main_Series.s03;

public class Ex7 {

    public class Ex7_withIf {
        // Expected output: one of those:
        //   Working day
        //   Week-end
        //   Invalid day number [1..7]
        static String dType(int day) {
            String dayType = "";
            switch (day) {
                case 1:
                    dayType = "> Monday; Working day.";
                    break;
                case 2:
                    dayType = "> Tuesday; Working day.";
                    break;
                case 3:
                    dayType = "> Wednesday; Working day.";
                    break;
                case 4:
                    dayType = "> Thursday; Working day.";
                    break;
                case 5:
                    dayType = "> Friday; Working day.";
                    break;
                case 6:
                    dayType = "> Saturday; Weekend.";
                    break;
                case 7:
                    dayType = "> Sunday; Weekend.";
                    break;
                default:
                    dayType = "> Invalid day." +
                            "  Please try again.";
            }
            return dayType;
        }
    }

    public static void main(String[] args) {
        // define the week day (1:Monday, 2:Tuesday, ...)
        int n = 5;               // <-------- You should try with other values
        if (args.length == 1)
            n = Integer.parseInt(args[0]);
        System.out.println("""
                =======================================================================
                                                    Ex7.
                =======================================================================
                """);
        System.out.println("> This program is searching a type of day.\n> Value of n: " + n);
        // =============== Put your code below this line! ===============

        // TODO
        System.out.println(Ex7_withIf.dType(n));
        System.out.println("\n=======================================================================");
    }
}
