class Solution {
    public boolean isValid(String s) {
        
        Stack<Character> st = new Stack();

        int n = s.length();

        for(int i = 0; i < n; i ++) {

            char ch = s.charAt(i);

            if(ch == '(' || ch == '[' || ch == '{') {

                st.push(ch);
            }

            else {

                 if(st.isEmpty()) {
                    return false;
                 }

                 if(ch == ')') {

                      while(!st.isEmpty() && st.peek() != '(') {

                         if(st.peek() == '[' || st.peek() == '{') {
                            return false;
                         }
                        st.pop();
                      }
                 }

                 else if(ch == ']') {

                    while(!st.isEmpty() && st.peek() != '[') {

                        if(st.peek() == '(' || st.peek() == '{'){
                            return false;
                        }
                        st.pop();
                    }
                 }
                 else {
                    while(!st.isEmpty() && st.peek() != '{') {

                        if(st.peek() == '(' || st.peek() == '[') {
                            return false;
                        }
                        st.pop();
                    }
                 }

                 if(st.isEmpty()) {
                    return false;
                 }

                 st.pop();
            }
        }

        if(st.isEmpty()) {
            return true;
        }
        else {
            return false;
        }
       
    }
}