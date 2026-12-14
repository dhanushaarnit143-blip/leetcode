class Solution {
    public boolean isPalindrome(String s) {
        StringBuilder res = new StringBuilder();
        for(char ch:s.toCharArray()){
             if((ch>='A' && ch<='Z') || (ch>='a' && ch<='z') || (ch>='0' && ch<='9')){
                res.append(Character.toLowerCase(ch));
             }
        }
        String str=res.toString();
        String rev=new StringBuilder(str).reverse().toString();
       if(str.equals(rev)){
        return true;
       }
       else{
        return false;
       }
    }
}