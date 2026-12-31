/*Qus:You are given a number (eg - 2019), convert it into a String of english like
“two zero one nine”. Use a recursive function to solve this problem.
NOTE - The digits of the number will only be in the range 0-9 and the last digit of a number
can’t be 0.*/
//The time complexity is O(d) and the space complexity is O(d), where d is the number of digits in number.
class recursion_prac_qus2
{
    static String digits[]={"zero","one","two","three","four","five","six","seven","eight","nine"};
    public static void printDigits(int number)
    {
        if(number == 0)
        {
            return;
        }
        printDigits(number / 10);
        System.out.println(digits[number % 10]);
    }        
    public static void main(String[] args)
    {
        printDigits(1795);
    }                             
}