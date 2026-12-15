class Solution {
    public int lengthOfLongestSubstring(String s){

        Set<Character> st = new HashSet<>();

        int max =0,left =0;

        for(int i =0 ;i<s.length();i++){
            while(st.contains(s.charAt(i))){
                st.remove(s.charAt(left));
                left++;
            }
            st.add(s.charAt(i));
            max = Math.max(i-left+1,max);
        }
        return max;
    }
}