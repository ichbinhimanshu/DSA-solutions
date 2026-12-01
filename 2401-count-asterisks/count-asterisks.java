class Solution {
    public int countAsterisks(String s) {
        int count = 0;
        boolean flag = false;
        for(char i:s.toCharArray()){
            if(i=='|'){
                flag=!flag;
            }
            if(i=='*' && flag==false){
                count++;
            }
        }
        return count;
    }
}