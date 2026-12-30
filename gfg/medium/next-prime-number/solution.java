class Solution {
    public static int nextPrime(int n) {
        int x = n + 1;
        while (!isPrime(x)) {
            x++;
        }
        return x;
    }

    private static boolean isPrime(int x) {
        if (x < 2) 
        return false;
        if (x < 4)
        return true;         
        if (x % 2 == 0)
        return false;
        for (int i = 3; (long) i * i <= x; i += 2) {
            if (x % i == 0) 
            return false;
        }
        return true;
    }
}