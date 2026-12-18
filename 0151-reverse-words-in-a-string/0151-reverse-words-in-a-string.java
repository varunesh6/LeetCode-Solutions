class Solution {
    public String reverseWords(String s) {
       String[] num = s.trim().split("\\s+");
       String ans ="";
       for(int i=num.length-1;i>=0;i--){
        ans += num[i];
        if(i != 0) ans += " ";
       } 
       return ans;
    }
}