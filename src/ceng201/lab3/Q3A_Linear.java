package ceng201.lab3;

public class Q3A_Linear {
    public static void main(String[] args) {
        int n = 10;
        int sum = 0;

        for (int i = 0; i < n; i++) {
            sum += i;
        }

        System.out.println("sum = " + sum);
        System.out.println("Time Complexity: O(n)");
    }
}
