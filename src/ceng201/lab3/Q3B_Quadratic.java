package ceng201.lab3;

public class Q3B_Quadratic {
    public static void main(String[] args) {
        int n = 10;
        int sum = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                sum += i + j;
            }
        }

        System.out.println("sum = " + sum);
        System.out.println("Time Complexity: O(n^2)");
    }
}
