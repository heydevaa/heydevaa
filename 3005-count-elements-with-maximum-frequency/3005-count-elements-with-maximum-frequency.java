class Solution {
    public int maxFrequencyElements(int[] nums) {
        Map<Integer,Integer> ans = new HashMap<>();
        int max = -1;
        int sum = 0;
        for(int i=0; i<nums.length; i++){
            ans.put(nums[i], ans.getOrDefault(nums[i],0)+1);
        }
        for(int count : ans.keySet()){
            if(ans.get(count)>max){
                max = ans.get(count);
                sum = max;
            } else if(ans.get(count)==max ){
                sum += max;
            }
        }
        return sum;
    }
}