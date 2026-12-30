/*input: sorted array rotated at some pivot unknown to you beforehand. (i.e., [0,1,2,4,5,6,7] might become [4,5,6,7,0,1,2]). 
 You are given a target value to search. If found in the array return its index, otherwise return -1. 
You may assume no duplicate exists in the array. Your algorithm's runtime complexity must be in the order of O(log n).*/
//Solve it by using a modified binary search algorithm(Recursive).
//Time Complexity: O(log n), Space Complexity: O(log n)
class search_rotated_sorted_array_recursive
{
    public int binarySearch(int[] nums, int target, int si, int ei) {
        if (si > ei ) {
            return -1;
        }

        int mid = si + (ei - si) / 2;

        if (nums[mid] == target) {
            return mid;
        }

        // mid is in the left sorted portion
        if (nums[si] <= nums[mid]) {
            if (nums[si] <= target && target < nums[mid]) {// target is in the left sorted portion
                return binarySearch(nums, target, si, mid - 1);
            } else {// target is in the right sorted portion
                return binarySearch(nums, target, mid + 1, ei);
            }
        } 
        else {
            // mid is in the right sorted portion
            if (nums[mid] < target && target <= nums[ei]) {// target is in the right sorted portion
                return binarySearch(nums, target, mid + 1, ei);
            } else {// target is in the left sorted portion
                return binarySearch(nums, target, si, mid - 1);
            }
        }
    }
    public static void main(String[] args) {
        search_rotated_sorted_array_recursive search = new search_rotated_sorted_array_recursive();
        int[] nums = {4, 5, 6, 7, 0, 1, 2};
        int target = 1;
        int index = search.binarySearch(nums, target, 0, nums.length - 1);
        System.out.println("Index of target " + target + ": " + index);
    }
}