class Solution {
    public boolean hasDuplicate(int[] nums) {
       //Brute force approch
       for(int i=0; i<nums.length;i=i+1){
        int j=i+1;
        while(j<nums.length){
            if(nums[i]==nums[j]){
            return true;}
            j+=1;
        }
       }
       return false;
    }
}