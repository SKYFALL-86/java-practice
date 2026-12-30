package Main_Series.s05;

public class Ex3 {

    //--------------------------------------------------------------------------
    // Iterative computation of e (e = 1 + 1/1! + 1/2! + ... + 1/n! )
    // Stop when the increment is < 1e-12
    //--------------------------------------------------------------------------

    public static void main(String[] args) {

        // Initialize the sum with the first term of the series: 1/0! = 1.
        double e = 1.0;
        // 'iterations' counts the number of terms added (excluding the initial 1).
        // 1 → 1/1 → 1/2 → 1/6 → 1/24 → ...
        int nIterations = 0;

        // TODO
        double term = 1.0;
        int denominator = 1;

        while (true) {
            term /= denominator;

            if (term < 1e-12) {
                break;
            }

            e += term;
            nIterations++;
            denominator++;
        }
        System.out.println("""
                =======================================================================
                                                    Ex3.
                =======================================================================
                """);
        System.out.println("Approximation of e: " + e);  // This line is checked in the test program
        System.out.println("Number of iterations: " + nIterations);
    }
}
