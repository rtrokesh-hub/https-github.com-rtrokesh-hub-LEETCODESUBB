class Solution {
    public int largestRectangleArea(int[] heights) {
        
        int n = heights.length;
        Stack<Integer> st = new Stack<>();
        int maxarea = 0;

        for(int i = 0; i <= n; i ++) {

            int height = (i == n) ? 0 : heights[i];

            while(!st.isEmpty() && height < heights[st.peek()]) {

                 int h = heights[st.pop()]; 

                 int width;

                 if(st.isEmpty()) {

                     width = i;
                 }

                 else {
                    width = i - st.peek() - 1;
                 }

                 int area = h * width;

                 maxarea = Math.max(maxarea, area);
            }

            st.push(i);
        }

        return maxarea;
    }
}