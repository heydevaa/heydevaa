class Solution {
    public boolean checkAlmostEquivalent(String word1, String word2) {
        Map<Character,Integer> ans = new HashMap<>();
        for(int i = 0; i<word1.length(); i++){
            ans.put(word1.charAt(i),ans.getOrDefault(word1.charAt(i),0)+1);
            ans.put(word2.charAt(i),ans.getOrDefault(word2.charAt(i),0)-1);
        }
        for(int diff : ans.values()){
            if(Math.abs(diff)>3){
                return false;
            }
        }
        return true;
    }
}