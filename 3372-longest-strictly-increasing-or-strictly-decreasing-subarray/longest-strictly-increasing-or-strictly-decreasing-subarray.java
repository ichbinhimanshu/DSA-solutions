class Solution {
    public int longestMonotonicSubarray(int[] nums) {
        int inc = 1;
        int dec = 1;
        int max = 1;
        for(int i=0;i<nums.length-1;i++){
            if(nums[i]<nums[i+1]){
                inc++;
            }
            else{
                inc=1;
            }

            if(nums[i]>nums[i+1]){
                dec++;
            }
            else{
                dec=1;
            }

            if(inc>max){
                max=inc;
            }
            if(dec>max){
                max=dec;
            }
            
        }
        return max;
    }
}