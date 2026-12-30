class Solution {
    public int[] getSneakyNumbers(int[] nums) {
        int[] result = new int[2];
        int j = 0;
        Map<Integer,Integer> ans= new HashMap<>();
        for(int i = 0; i<nums.length; i++){
            ans.put(nums[i],ans.getOrDefault(nums[i],0)+1);
        }
        for(int element : ans.keySet()){
            if(ans.get(element)==2){
                result[j] = element;
                j++;
            }
        }
        return result;
    }
}