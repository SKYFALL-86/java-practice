package Main_Series.s01;

public class Prog4 {
    static void BMO() {                                                // Basic Mathematical Operations
        int a = 17, b = 5, sum, difference, multiply, division, rod;   // reminder of division
        double decimal_division;
        sum = a + b;
        difference = a - b;
        multiply = a * b;
        division = a / b;                                               // material division
        decimal_division = (double) a / b;                              // decimal division
        rod = a % b;                                                    // reminder of division
        System.out.print("""
                ---------------------------------------
                     Basic Mathematical Operations
                ---------------------------------------""" +
                "\n> SUM = " + sum + ";" +
                "\n> DIFF = " + difference + ";" +
                "\n> MULTIPLY = " + multiply + ";" +
                "\n> DIVIDE = " + division + ";" +
                "\n> DECIMAL DIVIDE = " + decimal_division + ";" +
                "\n> ROD = " + rod + ";\n");
    }

    static void AMO() {                                    // Advanced Mathematical Operations
        double x = -3.7, y = 2.0;
        /*--------------------------------------------------------------------------------------------------------\
        | Math.abs(x);                                    // Вычисления модуля с числа x                          |
        | Math.sqrt(y);                                   // Вычисление квадратного корня с числа y               |
        | Math.pow(y, 3);                                 // Вычисление степени из 3 у числа y                    |
        | Math.floor(x);                                  // Округление числа x вниз до ближайшего                |
        |                                                    целого числа (то есть возвращает                     |
        |                                                    наибольшее целое, меньшее или равное x)              |
        | Math.ceil(x);                                   // Округление числа x вверх до ближайшего               |
        |                                                    целого числа (то есть возвращает                     |
        |                                                    наименьшее целое число, которое больше или равно x)  |
        \--------------------------------------------------------------------------------------------------------*/
        System.out.print("""
                ---------------------------------------
                    Advanced Mathematical Operations
                ---------------------------------------""" +
                "\n> ABS = " + Math.abs(x) + ";" +
                "\n> SQRT = " + Math.sqrt(y) + ";" +
                "\n> POW = " + Math.pow(y, 3) + ";" +
                "\n> FLOOR = " + Math.floor(x) + ";" +
                "\n> CEIL = " + Math.ceil(x) + ";\n");
    }

    static void CycleFor() {
        System.out.print("""
                ---------------------------------------
                          Cycle Operation For
                ---------------------------------------
                """);
        for (int i = 0; i <= 15; i++) {
            if (i % 3 == 0) {
                System.out.println("> " + i + ";");
            }

        }
    }

    static void CyclicWhile() {
        System.out.print("""
                ---------------------------------------
                         Cycle Operation While
                ---------------------------------------
                """);
        int i = 0;
        while (i <= 15)
            if (i % 3 == 0) {
                System.out.println("> " + i + ";");
                i++;
            } else {
                i++;
            }
    }

    public static void main(String[] args) {
        System.out.print("""
                
                ---------------------------------------
                 Basic Mathematical Calculator On Java
                ---------------------------------------
                > a = 17.
                > b = 5.
                You can change this values in the code.
                """);
        BMO();
        AMO();
        CycleFor();
        CyclicWhile();
        System.out.print("""
                ---------------------------------------
                           Program Shut Down
                ---------------------------------------""");
    }
}
