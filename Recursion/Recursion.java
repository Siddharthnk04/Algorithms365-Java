public class Recursion 
{
    //N to 1
    static void nToOne(int n)
    {
        if (n == 0)
            return;

        System.out.println(n);
        nToOne(n - 1);
    }

    // 1 to N
    static void oneToN(int n)
    {
        if (n == 0)
            return;

        oneToN(n - 1);
        System.out.println(n);
    }

    public static void main(String[] args) 
    {
        nToOne(5);
        oneToN(5);
    }
}
