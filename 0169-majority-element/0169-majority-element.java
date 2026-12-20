class Solution {
    public int majorityElement(int[] nums) {
        Map<Integer , Integer> ans = new HashMap<>();
        for(int i =0; i<nums.length; i++){
            ans.put(nums[i], ans.getOrDefault(nums[i],0)+1);
        }
        for(int frq : ans.keySet()){
            if(ans.get(frq)>nums.length/2){
                return frq;
            }
        }
        return -1 ;
    }
}