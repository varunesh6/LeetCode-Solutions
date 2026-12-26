class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        Set<Integer> st = new TreeSet<>();
        for(int i:bulbs){
            if(st.contains(i)){
                st.remove(i);
            }
            else{
                st.add(i);
            }
        }
        return new ArrayList<>(st);
    }
}