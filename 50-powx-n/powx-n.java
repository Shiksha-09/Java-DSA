class Solution {

    public double myPow(double x, int n) {

        if (n < 0) {
            return 1 / pow(x, -(long)n);
        }

        return pow(x, n);
    }

    public double pow(double x, long n) {

        if (n == 0) {
            return 1;
        }

        double half = pow(x, n / 2);

        if (n % 2 == 0) {
            return half * half;
        }

        return half * half * x;
    }
}