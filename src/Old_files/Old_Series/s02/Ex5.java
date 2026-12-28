package Old_files.Old_Series.s02;

import java.util.Arrays;

public class Ex5 {
    static int[] reversedCopy(int[] arr) {
        int[] newArr = new int[arr.length];
//        int j = 0;
//        for (int i = arr.length - 1; i >= 0; i--) {
//            int temp = arr[i];
//            newArr[j] = temp;
//            j++;
//    }
        for (int i = arr.length - 1; i >= 0; i--) {
            newArr[arr.length - 1 - i] = arr[i];
        }
        return newArr;
    }

    static int[] countGreaterThanArr(int[] arr, int threshold) {
        int[] newArr = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            int temp = arr[i];
            if (temp > threshold) {
                newArr[i] = temp;
            } else {
                newArr[i] = 0;
            }
        }
        return newArr;
    }

    static int countGreaterThan(int[] arr, int threshold) {
        int count = 0;
        for (int value : arr) {
            if (value > threshold) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println("""
                
                ===============================================================
                                             Debug
                ===============================================================
                """);
        int[] arr = {5, 8, 4, 2, 9, -3, 17, 0};
        int[] rev = reversedCopy(arr);
        System.out.println("Arr revers;\n> " + Arrays.toString(rev));
        System.out.println("\nCount;\n> 5: " + countGreaterThan(arr, 5));
        System.out.println("\nArr threshold;\n> " + Arrays.toString(countGreaterThanArr(arr, 5)));
        System.out.println("\n===============================================================");
    }
}
