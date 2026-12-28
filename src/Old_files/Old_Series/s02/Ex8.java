package Old_files.Old_Series.s02;

import java.util.Arrays;

public class Ex8 {
    public static boolean isAnagram(String first, String second) {
        if (first == null || second == null) {
            return false;
        }
        int[] firstHist = Ex7.letterHist(first);
        int[] secondHist = Ex7.letterHist(second);
        return Arrays.equals(firstHist, secondHist);
    }

    public static void main(String[] args) {
        System.out.println(isAnagram("stop", "pots")); // true
        System.out.println(isAnagram("allen downey", "well annoyed")); // true
        System.out.println(isAnagram("christopher mayfield", "hi prof the camel is dry")); // true
        System.out.println(isAnagram("Java", "Lava")); // false
    }
}
