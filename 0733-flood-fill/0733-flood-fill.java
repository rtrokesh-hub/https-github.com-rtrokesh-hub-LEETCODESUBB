class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        
        if(image[sr][sc] == color) {
            return image;
        }
        dfs(image, sr, sc, color, image[sr][sc]);
        return image;
    }

    public void dfs(int[][] images, int row, int col, int color, int ori) {

         int m = images.length;
         int n = images[0].length;

         if( row < 0 || col < 0 || row >= m || col >= n) {

            return ;
         }

         if(images[row][col] != ori) {
            return;
         }
         
         images[row][col] = color;

         dfs(images, row -1 , col, color, ori);
         dfs(images, row  , col - 1, color, ori);
         dfs(images,   row + 1 , col , color, ori);
         dfs(images, row , col + 1, color, ori);
    }
}