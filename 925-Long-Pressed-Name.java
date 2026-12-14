class Solution {
    public boolean isLongPressedName(String name, String typed) {
        //int i=0;
        int j=0;
        int n=name.length();
        int m=typed.length();
        for(int i=0;i<n;i++){
            char c=name.charAt(i);
            if(j>=m||c!=typed.charAt(j)){
                return false;
            }
            else{
                j++;


                while(j<m&&typed.charAt(j)==c&&(i+1==n||name.charAt(i+1)!=c)){
                    j++;
                }

            }
        }


        return j==m;

        
    }
}