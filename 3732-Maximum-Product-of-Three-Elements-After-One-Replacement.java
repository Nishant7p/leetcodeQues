class Solution {
    public long maxProduct(int[] nums) {
        int n=nums.length;
        long c=100000;
        long ans=0;
        Arrays.sort(nums);
        long a=nums[0];
        long b=nums[n-1];
        long aa=nums[1];
        long bb=nums[n-2];



        

        long x=Math.abs(b*bb);
        long y=Math.abs(a*aa);
        long z=Math.abs(b*a);
        long q=Math.abs(b*aa);
        long u=Math.abs(a*bb);

        ans=c*(Math.max(Math.max(Math.max(x,y),Math.max(z,q)),u));



        







        return ans;
        
    }
}