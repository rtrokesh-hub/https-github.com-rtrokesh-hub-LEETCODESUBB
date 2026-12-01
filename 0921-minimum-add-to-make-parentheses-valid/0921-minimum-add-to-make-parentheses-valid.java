class Solution {
    public int minAddToMakeValid(String s) {
        
        Stack<Character> st = new Stack<>();
        int count = 0;

        int n = s.length();

        for(int i = 0; i < n; i ++) {

             char ch = s.charAt(i);

             if(ch == '(' || ch == '[' || ch == '{') {
                 st.push(ch);
             }

             else {

              

                 if(ch == ')') {
                        
                    while(!st.isEmpty() && st.peek() != '(') {

                    if(st.peek() == '{' || st.peek() == '[') {
                        count ++;
                    }
                     st.pop();
                    }

                 }
                 else if(  ch == ']') {

                   
                    while(!st.isEmpty() && st.peek() != '[') {
                           
                           if(st.peek() == '(' || st.peek() == '{') {
                            count ++;
                           }

                           st.pop();
                    }
                 }
                 else {
                   
                    while(!st.isEmpty() && st.peek() != '{') {
                        if(st.peek() == '(' || st.peek() == '[') {
                            count ++;
                        }
                        st.pop();
                    }
                 }

                 if(!st.isEmpty()) {
                    st.pop();
                 }
                 else {
                    count ++;
                 }
             }
        }

        return st.size() + count;


    }
}