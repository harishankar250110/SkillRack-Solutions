import java.util.*;

public class OrderPrime {
    private static boolean isPrime(long num) {
        if (num < 2) {
            return false;
        }
        if (num == 2) {
            return true;
        }
        if (num % 2 == 0) {
            return false;
        }
        for (long i = 3; i * i <= num; i += 2) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Long> primes = new ArrayList<>();
        List<Long> odds = new ArrayList<>();
        List<Long> evens = new ArrayList<>();

        while (sc.hasNextLong()) {
            long val = sc.nextLong();
            if (isPrime(val)) {
                primes.add(val);
            } else if (val % 2 != 0) {
                odds.add(val);
            } else {
                evens.add(val);
            }
        }
        sc.close();

        Collections.sort(primes);
        Collections.sort(odds);
        Collections.sort(evens);

        List<Long> result = new ArrayList<>(primes.size() + odds.size() + evens.size());
        result.addAll(primes);
        result.addAll(odds);
        result.addAll(evens);

        for (int i = 0; i < result.size(); i++) {
            if (i > 0) {
                System.out.print(" ");
            }
            System.out.print(result.get(i));
        }
        System.out.println();
    }
}
