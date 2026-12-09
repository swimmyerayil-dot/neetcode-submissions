class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> group = new HashMap<>();
        for (String str: strs) {
            int [] intarr= new int[26];
            for (Character c:str.toCharArray()) {
                intarr[c-'a']++;
            }
            String key = Arrays.toString(intarr);
            group.computeIfAbsent(key, v->new ArrayList()).add(str);
        }
        return group.values().stream().toList();
        
    }
}
