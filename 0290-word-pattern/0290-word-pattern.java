class Solution {
    public boolean wordPattern(String pattern, String s) {
        HashMap<Character,String> ans = new HashMap<>();
        String[] word = s.split(" ");
        if(pattern.length()!=word.length){
            return false;
        }
        for(int i =0; i<pattern.length(); i++){
            if(ans.containsKey(pattern.charAt(i)) && !ans.get(pattern.charAt(i)).equals(word[i])){
                return false;
            }
            if(!ans.containsKey(pattern.charAt(i)) && ans.containsValue(word[i])){
                return false;
            }
            ans.put(pattern.charAt(i), word[i]);
        }
        return true;
    }
}