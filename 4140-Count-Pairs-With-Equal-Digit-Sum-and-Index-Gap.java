class Solution {
    public long countPairs(int[] nums, int d) {
        int n=nums.length;
        long ans=0;
        int[] arr=new int[n];
        int j=0;


        for(int i:nums){
            int t=i;
            int sum=0;

            while(t>0){
                int di=t%10;
                sum+=di;
                t=t/10;
            }
            arr[j]=sum;
            j++;

        }
        int[] vis=new int[90+1];
        for(int i=d;i<n;i++){
            int k=i-d;
            vis[arr[k]]++;
            ans+=vis[arr[i]];
        }






        return ans;
        
    }
}