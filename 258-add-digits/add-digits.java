//traditional recursion 
// class Solution {
//     public int addDigits(int num) {
//         while(num>=10){
//             int sum = 0;
//             while(num>0){
//                 int d = num%10;
//                 sum += d;
//                 num /=10;
//             }

//             num = sum;

//         }

//         return num;
//     }
// }


//digital root concept :- A digital root is the single-digit number obtained by repeatedly adding the digits of a number until only one digit remains.
class Solution {
    public int addDigits(int n) {
        if(n==0){
            return 0;
        }
        if(n%9==0){
            return 9;
        }
        return n%9;
    }
}