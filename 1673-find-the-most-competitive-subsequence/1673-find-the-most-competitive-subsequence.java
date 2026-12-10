class Solution {
    public int[] mostCompetitive(int[] nums, int k) {
        
      
    Deque<Integer> q = new LinkedList<>();

    int remove = nums.length - k;


    for(int i = 0; i < nums.length; i ++) {

        while(!q.isEmpty() && remove > 0 && q.peekLast() > nums[i]) {

             q.removeLast();
             remove -- ;
        }

        q.addLast(nums[i]);


    }

    int[] ans = new int[k];

    for(int i = 0; i < k; i ++) {
        ans[i] = q.removeFirst();
    }

    return ans;
    
    
    }

}