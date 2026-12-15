class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        int left = 0;
        int right = 0;
        int n = nums.length;
        long sum = 0;
        long maxSum = 0;
        HashSet<Integer> set = new HashSet<>();

        while(right < n){

            while(set.contains(nums[right])){
                sum-=nums[left];
                set.remove(nums[left]);
                left++;
            }
            set.add(nums[right]);
            sum += nums[right];

            if(right-left+1 > k){
                sum -= nums[left];
                set.remove(nums[left]);
                left++;
            }

            if (right - left + 1 == k) {
                maxSum = Math.max(maxSum, sum);
            }
            right++;
        }
        return maxSum;
        
    }
}