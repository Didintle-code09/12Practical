//Didintle Moratamotho
//4543686


import java.util.Random;

public class Practical12 {

    static long countOn3 = 0;
    static long countOn2A = 0;
    static long countOn2B = 0;
    static long countOn = 0;


    public static int mcsOn3(int[] X) {
        int n = X.length;
        int maxSoFar = 0;
        countOn3 = 0;

        for (int low = 0; low < n; low++) {
            for (int high = low; high < n; high++) {
                int sum = 0;
                for (int r = low; r <= high; r++) {
                    countOn3++;
                    sum += X[r];
                }
                if (sum > maxSoFar) {
                    maxSoFar = sum;
                }
            }
        }
        return maxSoFar;
    }


    public static int mcsOn2A(int[] X) {
        int n = X.length;
        int maxSoFar = 0;
        countOn2A = 0;

        for (int low = 0; low < n; low++) {
            int sum = 0;
            for (int r = low; r < n; r++) {
                countOn2A++;
                sum += X[r];
                if (sum > maxSoFar) {
                    maxSoFar = sum;
                }
            }
        }
        return maxSoFar;
    }


    public static int mcsOn2B(int[] X) {
        int n = X.length;
        int[] sumTo = new int[n + 1];
        countOn2B = 0;

        sumTo[0] = 0;
        for (int i = 0; i < n; i++) {
            sumTo[i + 1] = sumTo[i] + X[i];
        }

        int maxSoFar = 0;

        for (int low = 0; low < n; low++) {
            for (int high = low; high < n; high++) {
                countOn2B++;
                int sum = sumTo[high + 1] - sumTo[low];
                if (sum > maxSoFar) {
                    maxSoFar = sum;
                }
            }
        }
        return maxSoFar;
    }


    public static int mcsOn(int[] X) {
        int n = X.length;
        int maxSoFar = 0;
        int maxToHere = 0;
        countOn = 0;

        for (int i = 0; i < n; i++) {
            countOn++;
            maxToHere = Math.max(maxToHere + X[i], 0);
            maxSoFar = Math.max(maxSoFar, maxToHere);
        }
        return maxSoFar;
    }


    public static int[] generateArray(int n) {
        Random rand = new Random();
        int[] X = new int[n];

        for (int i = 0; i < n; i++) {
            int value = rand.nextInt(n) + 1;
            if (rand.nextInt(3) == 0) {   // roughly 1/3 negative
                value = -value;
            }
            X[i] = value;
        }
        return X;
    }

    public static void main(String[] args) {

        int[] sizes = {100, 1000, 10000, 100000};

        System.out.printf("%-10s %-15s %-15s %-15s %-15s%n",
                "n", "O(n^3)", "O(n^2)A", "O(n^2)B", "O(n)");

        for (int n : sizes) {

            int[] X = generateArray(n);


            if (n <= 2000) {
                mcsOn3(X);
            } else {
                countOn3 = -1;
            }

            mcsOn2A(X);
            mcsOn2B(X);
            mcsOn(X);

            System.out.printf("%-10d %-15d %-15d %-15d %-15d%n",
                    n,
                    countOn3,
                    countOn2A,
                    countOn2B,
                    countOn);
        }
    }
}
