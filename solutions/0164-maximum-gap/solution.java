class Solution {
    public int maximumGap(int[] nums) {
        if(nums == null || nums.length < 2){
            return 0;
        }

        // [3,6,9,1]
        Arrays.sort(nums);
        // [1,3,6,9]
        //        i
        // maxG = 3
        int maxG = nums[1] - nums[0];

        for(int i = 2;i<nums.length;i++){
            maxG = Math.max(maxG,nums[i] - nums[i - 1]);
        }

        return maxG;
    }
}