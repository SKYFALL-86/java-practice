package Old_files.Old_Series.s02;

public class Ex4 {
    static int findMin(int[] Min) {
        int minNum = Min[0];
        for (int i = 1; i < Min.length; i++) {
            if (minNum > Min[i]) {
                minNum = Min[i];
            }
        }
        return minNum;
    }

    static int findMax(int[] Max) {
        int maxNum = Max[0];
        for (int i = 1; i < Max.length; i++) {
            if (maxNum < Max[i]) {
                maxNum = Max[i];
            }
        }
        return maxNum;
    }

    static double average(int[] Avg) {
        int sum = 0;
        for (int AvgNum : Avg) {
            sum += AvgNum;
        }
        return (double) sum / Avg.length;
    }

    public static void main(String[] args) {
        int[] arr = {5, 8, 4, 2, 9, -3, 17, 0};
        System.out.print("\n============================");
        System.out.println("\n>     Min Number: " +
                findMin(arr) + "; \n      Max Number: " +
                findMax(arr) + "; \n      Average: " +
                average(arr) + ";");
        System.out.print("============================");
    }
}
