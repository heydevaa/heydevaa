class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        boolean[] ans = new boolean [nums2.length];
        ArrayList<Integer> result = new ArrayList<>();
        for(int i=0; i<nums1.length; i++){
            for(int j=0; j<nums2.length; j++){
                if(nums1[i]==nums2[j] && ans[j]==false){
                    result.add(nums1[i]);
                    ans[j]=true;
                    break;
                }
            }
        }
        int[] res = result.stream().mapToInt(Integer :: intValue).toArray();
        return res;
    }
}