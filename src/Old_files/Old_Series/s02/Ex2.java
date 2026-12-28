package Old_files.Old_Series.s02;

public class Ex2 {
    static void CycleWhile() {
        int[] arr = {5, 8, 4, 2, 9};
        int n = arr.length;
        int i = 0;
        while (i < n) {
            int j = 2;
            while (arr[i] % j != 0) {
                j++;
            }
            System.out.print(arr[i] + " = (div = " + j + "); ");
            i++;
        }
    }

    public static void main(String[] args) {
        System.out.print("\n> ");
        CycleWhile();
    }
}
