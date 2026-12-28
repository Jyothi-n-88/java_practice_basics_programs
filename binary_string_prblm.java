//Print all binary strings of length n without consecutive 1's
//Time complexity: O(2^n) as we are generating all possible binary strings of length n
//Space complexity: O(n) as we are using recursion and the maximum depth of the recursion tree will be n
class binary_string_prblm
{
    public static void printBinaryStringsHelper(int n ,  int lastDigit, String str)
    {
        if (n == 0)//base case if the length of the string is 0
        {
            System.out.println(str);
            return;
        }
        printBinaryStringsHelper(n - 1, 0, str + "0");
        if (lastDigit == 0)
        {
            printBinaryStringsHelper(n - 1, 1, str + "1");      
        }
    }
    public static void main(String[] args)
    {
        int n = 3;
        printBinaryStringsHelper(n, 0, "");
    }
}