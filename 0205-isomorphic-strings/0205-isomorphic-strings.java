class Solution {
    public boolean isIsomorphic(String s, String t) {
        Map<Character, Character> ans = new HashMap<>();
        for(int i = 0; i<t.length(); i++){
            if(ans.containsKey(t.charAt(i)) && ans.get(t.charAt(i))!=s.charAt(i)){
                return false;
            }
            if(!ans.containsKey(t.charAt(i)) && ans.containsValue(s.charAt(i))){
                return false;
            }
            ans.put(t.charAt(i), s.charAt(i));
        }
        return true;
    }
}