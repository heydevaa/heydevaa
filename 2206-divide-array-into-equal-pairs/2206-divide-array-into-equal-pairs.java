class Solution {
    public boolean divideArray(int[] nums) {
        Map<Integer,Integer> ans = new HashMap<>();
        for(int i=0; i<nums.length; i++){
            ans.put(nums[i],ans.getOrDefault(nums[i],0)+1);
        }
        for(int element : ans.keySet()){
            if(ans.get(element)%2!=0){
                return false;
            }
        }
        return true;
    }
}