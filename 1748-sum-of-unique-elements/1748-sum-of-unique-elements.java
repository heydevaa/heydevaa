class Solution {
    public int sumOfUnique(int[] nums) {
        Map<Integer,Integer> ans = new HashMap<>();
        int sum = 0;
        for(int i = 0; i<nums.length; i++){
            ans.put(nums[i],ans.getOrDefault(nums[i],0)+1);
        }
        for(int count : ans.keySet()){
            if(ans.get(count)==1){
                sum = sum + count;
            }
        }
        return sum;
    }
}