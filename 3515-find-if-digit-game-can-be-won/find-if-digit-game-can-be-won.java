class Solution {
    public boolean canAliceWin(int[] nums) {
        int sm = 0;
        int gr = 0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]<10){
                sm=sm+nums[i];
            }
            else{
                gr+=nums[i];
            }
        }

        return gr!=sm;

    }
}