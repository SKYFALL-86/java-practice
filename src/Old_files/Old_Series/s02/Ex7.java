package Old_files.Old_Series.s02;

import java.util.Arrays;

public class Ex7 {
    static int[] letterHist(String text) {
        int[] counts = new int[26];
        for (char raw : text.toCharArray()) {
            char character = Character.toLowerCase(raw);
            if (character >= 'a' && character <= 'z') {
                counts[character - 'a']++;
            }
        }
        return counts;
    }

    public static void main(String[] args) {
        String text = "Hello, Java World!";
        int[] counts = letterHist(text);

        System.out.println("""
                
                ===============================================================================
                                        Histogram of repetition counts
                ===============================================================================
                
                """);
        System.out.println(Arrays.toString(counts));
        System.out.println("""
                
                ===============================================================================
                                                    Data set
                ===============================================================================
                """);
        for (int i = 0; i < counts.length; i++) {
            if (counts[i] > 0) {
                char letter = (char) ('a' + i);
                System.out.println("> index: '" + letter + "' ->  counts: " + counts[i] + ";");
            }
        }
        System.out.println("""
                
                ===============================================================================
                                                  Programme stop
                ===============================================================================
                """);
    }
}
