class FrontMiddleBackQueue {

    int[] data;
    int front = 0;
    int end = 0;

    public FrontMiddleBackQueue() {
        data = new int[2000];
    }
    
    public void pushFront(int val) {
        
       if(end == 0) {
         pushBack(val);
         return;
       }
       else {

          for(int i =  end - 1; i >= 0; i -- ) {
            data[i + 1] = data[i];
          }
           
           end = end + 1;
       }

       data[0] = val;

    }
    
    public void pushMiddle(int val) {

        if(end == 0) {
            pushBack(val);
            return;

        }
        
         int mid = (front + (end)) / 2;
         
         for(int i = end - 1; i >= mid; i --) {
            data[i + 1] = data[i];
         }
         data[mid] = val;
         end ++;
    }
    
    public void pushBack(int val) {
        
        data[end ++] = val;
    }
    
    public int popFront() {

        if(end == 0) {
            return -1;
        }

        int ans = data[0];
        
        for(int i = 1; i < end; i ++) {
            data[i - 1] = data[i];
        }
        end -- ;
      return ans;
        
    }
    
    public int popMiddle() {
        
        if(end == 0) {
            return -1;
        }

        int mid = front + (end - 1) / 2;
        int ans = data[mid];

        for(int i  = mid + 1; i < end; i ++) {
            data[i - 1] = data[i];
        }

        end --;

        return ans;


    }
    
    public int popBack() {
        
        if(end == 0) {
            return -1;
        }
        
        return data[-- end];
    }
}

/**
 * Your FrontMiddleBackQueue object will be instantiated and called as such:
 * FrontMiddleBackQueue obj = new FrontMiddleBackQueue();
 * obj.pushFront(val);
 * obj.pushMiddle(val);
 * obj.pushBack(val);
 * int param_4 = obj.popFront();
 * int param_5 = obj.popMiddle();
 * int param_6 = obj.popBack();
 */