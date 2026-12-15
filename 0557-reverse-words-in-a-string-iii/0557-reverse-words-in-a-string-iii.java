class Solution {
    public String reverseWords(String s) {
        String [] words=s.trim().split(" ");
        StringBuilder res=new StringBuilder();
        for(String word:words){
            StringBuilder t=new StringBuilder(word);
            res.append(t.reverse());
            res.append(' ');
        }
        return res.toString().trim();
    }
}