package april28;
public class NonPrime {

    // Helper method to check if a number is prime
    public static boolean isPrime(int num) {
        if (num <= 1) return false; // 1 and below are not prime
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {

        // 1. Using FOR loop
        System.out.println("Non-prime numbers using FOR loop:");
        for (int i = 1; i <= 100; i++) {
            if (!isPrime(i)) {
                System.out.print(i + " ");
            }
        }

        // 2. Using WHILE loop
        System.out.println("\n\nNon-prime numbers using WHILE loop:");
        int j = 1;
        while (j <= 100) {
            if (!isPrime(j)) {
                System.out.print(j + " ");
            }
            j++;
        }

        // 3. Using DO-WHILE loop
        System.out.println("\n\nNon-prime numbers using DO-WHILE loop:");
        int k = 1;
        do {
            if (!isPrime(k)) {
                System.out.print(k + " ");
            }
            k++;
        } while (k <= 100);

        System.out.println();
    }
}
