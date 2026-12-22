public class tiling_problem {
    public static void main(String[] args) {
        int n = 2; // Length of the 2 x n board
        System.out.println("Number of ways to tile a 2 x " + n + " board: " + countWays(n));
    }

    // Function to count the number of ways to tile a 2 x n board
    public static int countWays(int n) {
        if (n <= 1) {
            return 1;
        }
        int fm1=countWays(n - 1); // Ways to tile a 2 x (n-1) board
        int fm2=countWays(n - 2); // Ways to tile a 2 x (n-2) board
        return fm1 + fm2;
    }
}