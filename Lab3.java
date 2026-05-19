import java.util.Scanner;

public class Lab3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int k = scanner.nextInt();
        double[] a = new double[k];
        int positiveCount = 0;

        for (int i = 0; i < k; i++) {
            a[i] = scanner.nextDouble();
            if (a[i] > 0) {
                positiveCount++;
            }
        }

        System.out.println(positiveCount);
    }
}