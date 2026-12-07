class Solution {
    public boolean isPalindrome(int x) {
        int og=x;
        int reverse = 0;
        while(x>0){
            reverse= reverse*10 + x%10;
            x/=10;
        }
        return og == reverse;
    }
}