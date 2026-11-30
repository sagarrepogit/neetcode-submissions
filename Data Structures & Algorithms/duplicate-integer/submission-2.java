class Solution {
    public boolean hasDuplicate(int[] nums) {
       //sorting method to solve this problem 
       Arrays.sort(nums);
       int i=1;
       while (i<nums.length){
        if(nums[i]==nums[i-1]){
            return true;
        }
        i+=1;

       }return false;
    }
}