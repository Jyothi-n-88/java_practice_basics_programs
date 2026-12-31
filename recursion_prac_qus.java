/*Qus:For a given integer array of size N. You have to find all the occurrences
(indices) of a given element (Key) and print them. Use a recursive function to solve this
problem.*/

//Time Complexity: O(N) where N is the size of the array
//Space Complexity: O(N) where N is the size of the array
//{Even though no new arrays or data structures are created, each recursive call adds a new stack frame to Java's call stack.}
//If you use an iterative method instead of recursion, the space complexity drops to O(1) (constant auxiliary space), while the time complexity remains O(n).
class recursion_prac_qus
{
    public static void print_indx(int[] arr, int indx, int key)
    {
        if(indx == arr.length)
        {
            return;
        }
        if(key == arr[indx])
        {
            System.out.println(indx);
        }
        print_indx(arr, indx + 1, key);

        
    }
    public static void main(String[] args)
    {
        int [] arr = {1, 2, 3, 4, 2, 6, 7, 2, 9};
        print_indx(arr, 0, 2);
    }
}