class Solution {
    public boolean isPrime(int a){
        for(int i=2;i<a;i++){
            if(a%i==0){
                return false;
            }
        }
        return true;
    }
    public int longestGoodSubsequence(int[] nums) {
        int n=nums.length;
        return (n+1)/2;
        



        




        
    }
}