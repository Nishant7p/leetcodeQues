class Solution {
    public int possibleStringCount(String word) {
        int ans=1;
        int i=0;

        while(i<word.length()){
            int j=i;

            while(j<word.length()&&word.charAt(i)==word.charAt(j)){
                j++;
            }
            if(j-i>=2){
                ans+=j-i-1;
            }
            i=j;
        }





        return ans;

        
    }
}