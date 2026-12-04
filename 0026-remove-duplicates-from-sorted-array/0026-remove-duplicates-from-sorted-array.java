class Solution {
    public int removeDuplicates(int[] nums) {
        int n = nums.length;
        int i = 0;
        for(int temp = 1 ; temp < n ; temp++){
            if(nums[i] != nums[temp]){
                i++;
                nums[i] = nums[temp];
            }
        }
        return i+1;
    }
}