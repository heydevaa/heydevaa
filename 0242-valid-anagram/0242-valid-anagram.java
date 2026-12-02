class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
        HashMap<Character,Integer> ans = new HashMap<>();
        for(int i=0; i<t.length();i++){
            ans.put(t.charAt(i),ans.getOrDefault(t.charAt(i),0)+1);
        }
        for(int j=0;j<s.length();j++){
            if(ans.containsKey(s.charAt(j)) && ans.get(s.charAt(j))>0){
                ans.put(s.charAt(j), ans.get(s.charAt(j))-1);
            } else if(!ans.containsKey(s.charAt(j)) || ans.get(s.charAt(j))<=0){
                return false;
            }
        }
        return true;
    }
}