class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        HashMap<Character, Integer> ans = new HashMap<>();
        for(int i=0; i<magazine.length(); i++){
            ans.put(magazine.charAt(i), ans.getOrDefault(magazine.charAt(i),0)+1);
        }
        for(int j=0; j<ransomNote.length(); j++){
            if(ans.containsKey(ransomNote.charAt(j)) && ans.get(ransomNote.charAt(j))>0){
                ans.put(ransomNote.charAt(j),ans.get(ransomNote.charAt(j))-1);
            } else if((!ans.containsKey(ransomNote.charAt(j)) || ans.get(ransomNote.charAt(j))<=0)){
                return false;
            }
        }
        return true;
    }
}