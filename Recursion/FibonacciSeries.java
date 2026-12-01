
import java.util.*;

public class FibonacciSeries 
{
    public static void main(String[] args) {
        int n = 7;
        System.out.println(fibonacci(n));

        HashMap<Integer, Long> map = new HashMap<>();

        System.out.println(fibonacciWithMemoizationHashMap(n, map));

        long[] memo = new long[n + 1];
        Arrays.fill(memo, -1);
        System.out.println(fibonacciWithMemoization(n, memo));

        int[] coins = {1, 3, 4};
        System.out.println(coinChange(coins, 6));
    }

    public static int fibonacci(int n)
    {
        if (n == 0 || n == 1)
            return n;

        int fib = fibonacci(n - 1) + fibonacci(n - 2);
        return fib;
    } 

    public static long fibonacciWithMemoizationHashMap(int n, HashMap<Integer, Long> memo)
    {
        if (n <= 1)
            return n;

        if (memo.containsKey(n))
            return memo.get(n);

        long previous = fibonacciWithMemoizationHashMap(n - 1, memo);
        long beforePrevious = fibonacciWithMemoizationHashMap(n - 2, memo);
        memo.put(n, previous + beforePrevious);
        return memo.get(n);
    }

    public static long  fibonacciWithMemoization(int n, long [] memo)
    {
        if (n <= 1)
            return n;

        if (memo[n] != -1)
            return memo[n];

        long previous = fibonacciWithMemoization(n - 1, memo);
        long beforePrevious = fibonacciWithMemoization(n - 2, memo);
        long result = previous + beforePrevious;
        memo[n] = result;
        return result;
    }

    public static int coinChange(int[] coins, int amt)
    {
        if (amt == 0)
            return 0;

        if (amt < 0)
            return -1;

        int fewestCoins = Integer.MAX_VALUE;
        for (int coin : coins)
        {
            int coinForRest = coinChange(coins, amt - coin);
            if (coinForRest != -1)
                fewestCoins = Math.min(fewestCoins, coinForRest + 1);
        }

        return fewestCoins;
    }
}
