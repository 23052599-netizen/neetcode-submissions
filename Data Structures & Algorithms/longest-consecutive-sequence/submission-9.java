

class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }

        Arrays.sort(nums);
        int maxc = 1;
        int mn = 1;

        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i] == nums[i + 1]) {
                continue;
            }

            if ((long) nums[i + 1] - nums[i] == 1) {
                maxc++;
                mn = Math.max(mn, maxc);
            } else {
                maxc = 1;
            }
        }

        return mn;
    }
}