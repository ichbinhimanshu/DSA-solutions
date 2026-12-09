class Solution {
    public String maximumOddBinaryNumber(String s) {
        int one = 0;
        int zero = 0;
        for(char i : s.toCharArray()){
            if(i=='1'){
                one++;
            }
            else{
                zero++;
            }
        }

        StringBuilder sb = new StringBuilder();
        while(one>1){
            sb.append('1');
            one--;
        }
        while(zero!=0){
            sb.append('0');
            zero--;
        }
        sb.append(1);

        return sb.toString();

    }
}