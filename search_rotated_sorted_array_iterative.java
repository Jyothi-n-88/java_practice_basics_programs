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
