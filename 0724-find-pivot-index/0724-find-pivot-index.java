class Solution {
    public int pivotIndex(int[] nums) {
       int TS = 0;

       for(int i=0;i<nums.length;i++){
            TS+=nums[i];
       }
       int LS = 0;
       for(int i=0;i<nums.length;i++){
            int RS = TS - LS - nums[i];
            if(LS == RS){
                return i;
            }
            LS+=nums[i];
       }
       return -1; 
    }
}