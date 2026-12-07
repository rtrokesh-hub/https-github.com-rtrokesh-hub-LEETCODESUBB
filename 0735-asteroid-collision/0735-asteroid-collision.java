class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        

        Stack<Integer> st = new Stack<>();

        for(int i = 0; i < asteroids.length; i ++) {
             
             int ans = asteroids[i];

             if(st.isEmpty()) {
                st.push(ans);
             }

             else if(st.peek() > 0  && ans > 0 || st.peek() < 0 && ans < 0) {

                
                 st.push(ans);
                
             }

             else if(st.peek() > 0 && ans < 0 && st.peek() == Math.abs(ans)) {
                st.pop();
             }

            

           

            else if(st.peek() > 0 && ans < 0) {

                 int val  = Math.abs(ans);

                 while(!st.isEmpty() && st.peek() < val && st.peek() > 0 && ans < 0) {
                          
                         
                   
                    st.pop();
                    

                 }

                 if(!st.isEmpty() && st.peek() == val) {
                    st.pop();
                 }

                 else if(st.isEmpty() || st.peek() == ans || st.peek() > 0  && ans > 0 || st.peek() < 0 && ans < 0) {
                    st.push(ans);
                 }
            }
            else {
                st.push(ans);
            }
        }

        return st.stream().mapToInt(Integer::intValue).toArray();
    }
}