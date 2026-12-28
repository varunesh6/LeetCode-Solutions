class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List> mp = new HashMap<>();
        for(String i:strs){
            char[] arr = i.toCharArray();
            Arrays.sort(arr);
            String key = String.valueOf(arr);
            if(!mp.containsKey(key)){
                mp.put(key,new ArrayList<>());
            }
            mp.get(key).add(i);
        }
        return new ArrayList(mp.values());
    }
}