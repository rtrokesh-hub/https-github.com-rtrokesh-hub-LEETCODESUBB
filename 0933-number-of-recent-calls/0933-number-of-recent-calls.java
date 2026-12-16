class RecentCounter {
 
      Queue<Integer> rc;
      
      int request = 1;
    public RecentCounter() {
        
        rc = new LinkedList<>();
       
    }
    
    public int ping(int t) {
        
         int range = t - 3000;

        if(rc.isEmpty()) {
            rc.add(t);
          
        }
        else if(range <= rc.peek()) {

             request = rc.size() + 1;
             rc.add(t);
             
        }
        else {

             while(!rc.isEmpty() && range > rc.peek()) {
                rc.remove();
             }

             request = rc.size() + 1;
             rc.add(t);
            
        }

        return request;



    }


}

/**
 * Your RecentCounter object will be instantiated and called as such:
 * RecentCounter obj = new RecentCounter();
 * int param_1 = obj.ping(t);
 */