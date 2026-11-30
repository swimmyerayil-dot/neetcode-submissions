class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> group = new HashMap<>();
        for (String str: strs) {
            char[] grp = new char[128];
            for (int i=0; i<str.length();i++) {
                grp[str.charAt(i) - 'a']++;                
            }
            String key = new String(grp);
            group.computeIfAbsent(key, v->new ArrayList<>()).add(str);
        }
        return group.values().stream().toList();
    }
}
