class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        
        Stack<Integer> st = new Stack<>();

        Stack<Integer> temp = new Stack<>();
        int[] ans = new int[nums1.length];
        int m = 0;


        for(int i = 0; i < nums2.length; i ++) {
             st.push(nums2[i]);
        }

        for(int j = 0; j < nums1.length; j ++) {

             int val = nums1[j];

             int firstgreater = -1;
           

             while(st.peek() != val) {
                 
                    temp.push(st.pop());
             }

            
                 boolean found = false;
             while(!temp.isEmpty()) {

                 if(!found && temp.peek() > val) {
                     firstgreater = temp.peek();
                     found = true;
                 }
                 st.push(temp.pop());
             }

             ans[m ++] = firstgreater;
        }

        return ans;


              
             

        


    }
}