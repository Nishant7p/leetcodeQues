class Solution {
    public int minDeletion(String s, int k) {
        int n=s.length();
        int[] freq=new int[26];


        for(int i=0;i<n;i++){
            freq[s.charAt(i)-'a']++;

        }
        Arrays.sort(freq);
        int ans=0;

        for(int j=0;j<26-k;j++){
            ans+=freq[j];

        }
        return ans;
        
    }
}