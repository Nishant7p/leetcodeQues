class Solution {
    public int countSubarrays(int[] nums) {
        int ans=0;

        Set<Integer> set=new HashSet();

        for(int i=0;i<nums.length;i++){
            if(set.contains(nums[i])){
                ans++;


            }
            set.add(nums[i]);
        }


        return ans;
        
    }
}