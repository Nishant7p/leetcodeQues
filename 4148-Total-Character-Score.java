class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int ans=0;

        int[] freq=new int[26];

        for(int i=0;i<word.length();i++){
            freq[word.charAt(i)-'a']++;

        }

        for(int i=0;i<limits.length;i++){
            char c=chars.charAt(i);
            int max_a=Math.min(limits[i],freq[c-'a']);
            ans+=max_a;

        }




        return ans;
        
    }
}