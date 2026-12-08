class Solution {
    public boolean isArraySpecial(int[] nums) {
        if (nums.length == 1) {
            return true;
        }

        boolean flag = false;

        if (nums[0] % 2 == 0) {
            for (int i = 0; i < nums.length; i++) {
                if(i%2==nums[i]%2){
                    flag = true;
                }
                else{
                    return false;
                }
            }
        }
        else{
            for (int i = 0; i < nums.length; i++) {
                if(i%2!=nums[i]%2){
                    flag = true;
                }
                else{
                    return false;
                }
            }
        }

        return flag;

    }
}