class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        

        Stack<Integer> st = new Stack<>();

        for(int i = 0; i < asteroids.length; i ++) {
             
             int ans = asteroids[i];
             boolean survive = true;

             while(survive && !st.isEmpty() && ans < 0 && st.peek() > 0) {

                  if(Math.abs(st.peek()) < Math.abs(ans)) {
                    st.pop();
                  }

                  else if(Math.abs(st.peek()) == Math.abs(ans)) {
                    survive = false;
                    st.pop();
                  }
                  else {
                     survive = false;
                  }
             }

             if(survive) {
                st.push(ans);

             }
             
        }

        return st.stream().mapToInt(Integer::intValue).toArray();
    }
}