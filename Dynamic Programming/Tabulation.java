public class Tabulation {
    public static void main(String[] args) 
    {
        System.out.println(fibonacci(7));
        System.out.println(climbStairs(7));

        int[] nums = {3, 3, 3, 2, 2};
        // printDuplicates(nums);
        findDuplicates(nums);
    }

    public static int fibonacci(int n)
    {
        if (n < 0)
        {
            System.out.println("Invalid Input");
            return -100;
        }

        if (n <= 1)
            return n;

        int[] fib = new int[n + 1];
        fib[0] = 0;
        fib[1] = 1;

        for (int i = 2; i < fib.length; i++)
            fib[i] = fib[i - 1] + fib[i - 2];
        return fib[n];
    }

    public static int climbStairs(int n)
    {
        if (n < 0)
        {
            System.out.println("Invalid Input");
            return -100;
        }

        if (n <= 1)
            return n;

        int[] dp = new int[n];
        dp[0] = 1;
        dp[1] = 2;

        for (int i = 2; i < n; i++)
            dp[i] = dp[i - 1] + dp[i - 2];

        return dp[n - 1];
    }

    public static void printDuplicates(int[] nums)
    {
        int i = 0;
        while (i < nums.length)
        {
            if (i == nums[i] || nums[i] == -1)
                i++;
            else if (nums[i] != nums[nums[i]] && nums[nums[i]] != -1)
            {
                int temp = nums[nums[i]];
                nums[nums[i]] = nums[i];
                nums[i] = temp;
            }
            else
            {
                nums[nums[i]] = -1;                    
                i++;
            }
            
        }

        for (int j = 0; j < nums.length; j++)
        {
            if (nums[j] == -1)
                System.out.print(j + " ");
        }
    }

    public static void findDuplicates(int[] nums)
    {
        for (int i = 0; i < nums.length; i++)
        {
            int number = Math.abs(nums[i]);

            if (nums[number] < 0)
                System.out.print(nums[i] + " ");
            else
                nums[number] *= -1;    
        }
    }
}
