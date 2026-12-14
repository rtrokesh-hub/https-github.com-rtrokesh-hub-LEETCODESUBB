class Solution {
    public int leastInterval(char[] tasks, int n) {
        
        int[] freq = new int[26];

        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
    

    for(char ch : tasks) {
        freq[ch - 'A'] ++;
    }

    for(int m : freq) {
         if(m > 0) {
            pq.offer(m);
         }
    }

    int time = 0;

    while(!pq.isEmpty()) {

         ArrayList<Integer> temp = new ArrayList<>();
         int cycle = n + 1;

         while(!pq.isEmpty() && cycle > 0) {

               int count = pq.poll();
               count --;

               if(count > 0) {
                 temp.add(count);
               }
               time ++;
               cycle -- ;
         }

         for(int l : temp) {
            pq.offer(l);
         }

         if(pq.isEmpty()) {
             break;
         }

         time += cycle;
    }

    return time;
}
}