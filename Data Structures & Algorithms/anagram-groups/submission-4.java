class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, ArrayList<String>> group = new HashMap<>();
        for (String str: strs){
            char[] keyArr = str.toCharArray();
            Arrays.sort(keyArr);
            String key = new String(keyArr);
            group.computeIfAbsent(key,v-> new ArrayList()).add(str);
        }
        return  new ArrayList(group.values());
    }
}
