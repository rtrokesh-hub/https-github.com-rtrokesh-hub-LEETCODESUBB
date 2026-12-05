class Solution {
    public String decodeString(String s) {
        

        Stack<Integer> stnum = new Stack<>();
        Stack<String> st = new Stack<>(); // algorithm try to predit how you actually solve the problem;
                                         

        int num = 0;
        String curr = "";

        for(int i = 0; i < s.length(); i ++) {

             char ch = s.charAt(i);

             if(Character.isDigit(ch)) {
                 num = num * 10 + (ch - '0');
             }

             else if(ch == '[') {
                 
                 stnum.push(num);
                 st.push(curr);

                 num = 0;
                 curr = "";
             }

             else if(ch == ']') {

                int count = stnum.pop();

                StringBuilder str = new StringBuilder();

                for(int l = 0; l < count; l ++)  {
                    str.append(curr);
                }

                curr = st.pop() + str.toString();
             }

             else {
                   curr += ch;
             }
        }

        return curr;
    }
}