class Solution {
    public int lengthOfLongestSubstring(String s){
        Set<Character> st = new HashSet<>();

        int left =0, max=0;
        char[] arr = s.toCharArray();
        for(int i =0;i<arr.length;i++){
            while(st.contains(arr[i])){
                st.remove(arr[left]);
                left++;
            }
            st.add(arr[i]);
            max = Math.max(max,i-left+1);
        }
        return max;

    }
}