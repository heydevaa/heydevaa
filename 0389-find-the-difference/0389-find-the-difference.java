class Solution {
    public char findTheDifference(String s, String t) {
        Map<Character,Integer> ans = new HashMap<>();
        for(int i = 0; i<t.length(); i++){
            ans.put(t.charAt(i), ans.getOrDefault(t.charAt(i),0)+1);
        }
        for(int j = 0; j<s.length(); j++){
            ans.put(s.charAt(j),ans.get(s.charAt(j))-1);
        }
        for(char ch : ans.keySet()){
            if(ans.get(ch)==1){
                return ch;
            }
        }
        return ' ';
    }
}