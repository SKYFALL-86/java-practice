package Old_files.Old_Series.s02;

import java.util.Arrays;

public class Ex6 {
    static int[] buildHistogram(int[] arr, int maxExclusive) {
        int[] counts = new int[maxExclusive];
        for (int value : arr) {
            if (value >= 0 && value < maxExclusive) {
                counts[value]++;
            }
        }
        return counts;
    }


    public static void main(String[] args) {
        int[] scores = {5, 2, 5, 0, 8, 2, 5, 9, 1, 0, 8};
        int[] histogram = buildHistogram(scores, 10);
        System.out.println("""
                
                ===============================================================
                                Histogram of repetition counts
                ===============================================================
                
                """
                + "> " + Arrays.toString(histogram));
        System.out.println("""
                
                ===============================================================
                                           Data set
                ===============================================================
                """);
        for (int i = 0; i < histogram.length; i++) {
            System.out.println("> " + "index: " + i + "; -> counts: " + histogram[i] + ";");
        }
        System.out.println("""
                
                ===============================================================
                                       Programme stop
                ===============================================================
                """);
    }
}
