class CustomStack {

         int[] arr;
         int i = -1;
    public CustomStack(int maxSize) {
          arr = new int[maxSize];
    }
    
    public void push(int x) {
         
         if((i + 1) < arr.length) {
            
            
            arr[++ i] = x;
             
         }
    }
    
    public int pop() {
        
         if(i < 0) {
            return -1;
         }
         
              return arr[i --];
         
    }
    
    public void increment(int k, int val) {
         
          if(i < k) {
          
           int count = 0;
           while(count <= i) {
              arr[count ++] += val;
           } 
    }
    else {
         for(int l = 0; l < k; l ++) {
            arr[l] += val;
         }
    }
}
}

/**
 * Your CustomStack object will be instantiated and called as such:
 * CustomStack obj = new CustomStack(maxSize);
 * obj.push(x);
 * int param_2 = obj.pop();
 * obj.increment(k,val);
 */