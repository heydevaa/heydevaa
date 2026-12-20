class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        Map<Integer,Integer> ans = new HashMap<>();
        for(int i=0;i<arr.length;i++){
            ans.put(arr[i],ans.getOrDefault(arr[i],0)+1);
        }
        HashSet<Integer> res = new HashSet<>();
        for(int element : ans.values()){
            if(res.contains(element)){
                return false;
            } else {
                res.add(element);
            }
        }
        return true;
    }
}