class Solution {
    public String resultingString(String s) {
        StringBuilder sb=new StringBuilder();
        
        Stack<Character> st=new Stack();

        for(int i=0;i<s.length();i++){
            if(st.isEmpty()){
                st.push(s.charAt(i));
                continue;

            }
            char c1=st.peek();
            char c2=s.charAt(i);
            if(Math.abs(c1-c2)==1||(c1=='a'&&c2=='z')||(c2=='a'&&c1=='z')){
                st.pop();
                continue;

            }
            st.add(c2);

        }
       

        
        while(!st.isEmpty()){
        sb.append(st.pop());
        
       
       }





        return sb.reverse().toString();
        
    }
}