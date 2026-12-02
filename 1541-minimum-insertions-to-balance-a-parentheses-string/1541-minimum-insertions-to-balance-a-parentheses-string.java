class Solution {
    public int minInsertions(String s) {
        
        Stack<Character> st = new Stack<>();
        int n = s.length();
        int count = 0;
        int i = 0;
        while(i < n) {

            char ch = s.charAt(i);

            if(ch == '(') {
                st.push(ch);
                i ++;
            }

            else {

                 if((i + 1) < n && s.charAt(i + 1) == ch) {
                     
                     if(st.isEmpty()) {
                        count ++;
                     }
                     else {
                        st.pop();
                     }
                     i += 2;
                 }

                 else {
                     if(i == n -1) {
                          if(st.isEmpty()) {
                               count += 2;
                          }
                          else {
                             st.pop();
                             count ++;
                          }
                         
                     }
                     else{
                         
                         if(st.isEmpty()) {
                            count += 2;
                         }
                         else {
                            st.pop();
                            count ++;
                         }
                     }
                         i ++;
                 }
            }
        }

        while(!st.isEmpty()) {
             count += 2;
             st.pop();
        }

        return count;
    }
}