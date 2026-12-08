class Solution {
    public int percentageLetter(String s, char letter) {
        int per = 0;

        for(char i:s.toCharArray()){
            if(i==letter){
                per++;
            }
        }

        return (per*100)/s.length();
    }
}