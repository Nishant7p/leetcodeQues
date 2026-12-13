class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder();

        for(int i=0;i<s.length()-1;i++){



            if(i%2==0){
                char c=s.charAt(i);
                int d=s.charAt(i+1)-'0';


                sb.append(c);
                sb.append((char)(c+(char)d));






            }
            










        }
        if(s.length()%2==1){
                sb.append(s.charAt(s.length()-1));
            }


















        return sb.toString();

    }
}