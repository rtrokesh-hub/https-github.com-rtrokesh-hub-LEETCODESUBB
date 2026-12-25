class Solution {
    public int[] plusOne(int[] digits) {
        

       Stack<Integer> st = new Stack<>();
       Stack<Integer> ans = new Stack<>();

       digits[digits.length - 1] += 1;

       for(int i = 0; i < digits.length;  i ++) {
           st.push(digits[i]);
       }

       int rem = 0;

        while(!st.isEmpty()) {
             
             int sum = st.pop() + rem;

             rem = sum / 10;
             int a = sum % 10;
             ans.push(a);
             
        }

        if(rem != 0) {
            ans.push(rem);
        }

        int[] dup = new int[ans.size()];

          int len = ans.size();
        for(int i = 0; i <len ; i ++) {
            dup[i] = ans.pop();
        }

        return dup;


        
    }
}