class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> group = new HashMap<>();
        for (String str: strs) {
            char[] charArr= str.toCharArray();
            Arrays.sort(charArr);
            String key = new String(charArr);
            group.computeIfAbsent(key, v->new ArrayList()).add(str);
        }
        return group.values().stream().toList();
        
    }
}
