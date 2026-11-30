class Solution {
    public static int[] twoSum(int[] nums, int target) {
        HashMap<Integer , Integer> ans = new HashMap<>();
        for(int i=0; i<nums.length; i++){
            int remaining = target - nums[i];
            if(ans.containsKey(remaining)){
                return new int[]{ans.get(remaining) , i};
            }
            ans.put(nums[i],i);
        }
        return new int[]{};
    }
    
}