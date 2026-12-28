package Old_files.Old_Series.s02;

public class Ex3 {
    static boolean isPrime(int number) {
        if (number <= 1) {
            return false;
        }
        for (int d = 2; (long) d <= Math.sqrt(number); d++) {
            if (number % d == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int[] arr = {5, 8, 4, 2, 9, 1, 0, 17, -3};
        int primeCount = 0;
        for (int number : arr) {
            if (number <= 1) {
                System.out.println("> " + number + "; не простое (<= 1);");
            } else if (isPrime(number)) {
                System.out.println("> " + number + "; простое;");
                primeCount++;
            } else {
                int divisor = 2;
                while (number % divisor != 0) {
                    divisor++;
                }
                System.out.println("> составное (наименьший делитель: " + divisor + ")");
            }
        }
        System.out.println("Всего простых чисел: " + primeCount);
    }
}

