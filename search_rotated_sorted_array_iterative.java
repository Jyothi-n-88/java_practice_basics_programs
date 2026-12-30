/*input: sorted array rotated at some pivot unknown to you beforehand. (i.e., [0,1,2,4,5,6,7] might become [4,5,6,7,0,1,2]). 
 You are given a target value to search. If found in the array return its index, otherwise return -1. 
You may assume no duplicate exists in the array. Your algorithm's runtime complexity must be in the order of O(log n).*/
//Solve it by using a modified binary search algorithm(Iterative).
//Time Complexity: O(log n), Space Complexity: O(1)
class search_rotated_sorted_array_iterative {
    public int search(int[] nums, int target) {
        int si = 0;
        int ei = nums.length - 1;

        while (si <= ei) {
            int mid = si + (ei - si) / 2;

            if (nums[mid] == target) {
                return mid;
            }

            // Left half is sorted
            if (nums[si] <= nums[mid]) {
                if (nums[si] <= target && target < nums[mid]) {
                    ei = mid - 1; // Search left
                } else {
                    si = mid + 1; // Search right
                }
            } 
            // Right half is sorted
            else {
                if (nums[mid] < target && target <= nums[ei]) {
                    si = mid + 1; // Search right
                } else {
                    ei = mid - 1; // Search left
                }
            }
        }

        return -1; // Target not found
    }
    public static void main(String[] args) {
        search_rotated_sorted_array_iterative search = new search_rotated_sorted_array_iterative();
        int[] nums = {4, 5, 6, 7, 0, 1, 2};
        int target = 1;
        int index = search.search(nums, target);
        System.out.println("Index of target " + target + ": " + index);
    }
}
