class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int maxArea = 0;
        for(int i = 0; i < grid.length; i++){
            for(int j = 0; j < grid[0].length; j++){
                if(grid[i][j] == 1){
                    int currentArea = traverseGrid(grid, i, j);
                    maxArea = Math.max(maxArea, currentArea);
                }
                
            }
        }
        return maxArea;
    }

    private int  traverseGrid(int[][] grid, int i, int j){
        if(grid[i][j] == 0){
            return 0;
        }

        grid[i][j] = 0;
        int area = 1;

        if(i > 0){
            area+= traverseGrid(grid, i-1, j);
        }

        if(i < grid.length - 1){
            area+=  traverseGrid(grid, i+1, j);
        }

        if(j < grid[0].length - 1){
            area+= traverseGrid(grid, i, j+1);
        }

        if(j > 0){
            area+= traverseGrid(grid, i, j-1);
        }

        return area;
    }
    
}