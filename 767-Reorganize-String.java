class Solution {
    public String reorganizeString(String s) {
        int n=s.length();
        int[] freq = new int[26];

    for(char c : s.toCharArray()){
        freq[c-'a']++;
    }

    int mx = 0;

    for(int i=0;i<26;i++){
        if(freq[i]>freq[mx]){
            mx=i;
        }
    }

    if(freq[mx]>(n+1)/2){
        
        return "";
    }

    char[] ans = new char[n];
    int idx = 0;

    while(freq[mx]>0){
        ans[idx]=(char)('a'+mx);
        idx+=2;
        freq[mx]--;
    }

    for(int i=0;i<26;i++){
        while(freq[i]>0){

            if(idx>=n){
                idx=1;
            }

            ans[idx]=(char)('a'+i);
            idx+=2;
            freq[i]--;
        }
    }

    return new String(ans);
        
    }
}