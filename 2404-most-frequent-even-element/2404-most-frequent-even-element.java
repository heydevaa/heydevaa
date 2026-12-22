class Solution {
    public int mostFrequentEven(int[] nums) {
        Map<Integer,Integer> ans = new HashMap<>();
        int min = -1;
        int maxFrq = 0;
        for(int i = 0; i<nums.length; i++){
            if(nums[i]%2==0){
                ans.put(nums[i],ans.getOrDefault(nums[i],0)+1);
            }
        }
        for(int frq : ans.keySet()){
            if(ans.get(frq)>maxFrq){
                maxFrq = ans.get(frq);
                min = frq;
            } else if(ans.get(frq)==maxFrq && frq<min){
                min = frq;
            }
        }
        return min;
    }
}