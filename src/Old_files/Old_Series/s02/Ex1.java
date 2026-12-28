package Old_files.Old_Series.s02;

public class Ex1 {
    static void LoopAndConditionPractice() {
        System.out.println("""
                ==============================================
                     Числа от 1 до 30, которые кратные 5
                ==============================================
                """);
        System.out.print("For:\n> ");
        for (int i = 1; i <= 30; i++) {
            if (i % 2 == 0 && i % 5 != 0) {
                System.out.print(i + "; ");
            }
        }
        int a = 48, b = 18;
        System.out.print("\n\nWhile:\n> ");
        while (b != 0) {
            int reminder = a % b;
            a = b;
            b = reminder;
        }
        System.out.print(a + ";");
    }

    static void main() {
        System.out.println("");
        LoopAndConditionPractice();
        System.out.print("\n\n==============================================");
    }
}
