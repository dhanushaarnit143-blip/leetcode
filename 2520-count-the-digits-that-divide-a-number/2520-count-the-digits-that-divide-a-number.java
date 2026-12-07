class Solution {
    public int countDigits(int num) {
        int original = num;
        int op =0;
        while(num>0){
            int digits=num%10;
             if(original%digits==0){
                op++;
             }
             num/=10; 
        }
        return op;
    }
}