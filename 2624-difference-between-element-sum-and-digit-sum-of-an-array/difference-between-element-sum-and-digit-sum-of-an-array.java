class Solution {
    public int differenceOfSum(int[] nums) {
        int count1 = 0;
        int count2 = 0;
        for(int i=0;i<nums.length;i++){
            count1 = count1 + nums[i];
        }

        for(int i=0;i<nums.length;i++){
            if(nums[i]<=9){
                count2=count2+nums[i];
            }
            else{
                while(nums[i]>0){
                    int d = nums[i]%10;
                    count2=count2+d;
                    nums[i]=nums[i]/10;
                }
            }
        }

        return count1-count2;
    }
}