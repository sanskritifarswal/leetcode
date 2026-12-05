class Solution {
    public int orangesRotting(int[][] grid) {

        int rows = grid.length;
        int cols = grid[0].length;
        Queue<int[]> queue = new LinkedList<>();
        int freshCount = 0;

        // 1. Find all initially rotten oranges and count fresh ones
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 2) {
                    queue.offer(new int[]{r, c});
                } else if (grid[r][c] == 1) {
                    freshCount++;
                }
            }
        }

        // If there are no fresh oranges to begin with
        if (freshCount == 0){
            return 0;
        }

        int minutes = 0;
        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}}; //index 0 is row index 1 is col

        // 2. Multi-source BFS level by level
        while (!queue.isEmpty() && freshCount > 0) {
            //get current level
            int size = queue.size();
            minutes++;
            
            for (int i = 0; i < size; i++) {

                //look at each element in current level
                int[] curr = queue.poll();
                
                for (int[] dir : directions) {
                    int nr = curr[0] + dir[0]; //new Row
                    int nc = curr[1] + dir[1]; //new Column
                    
                    // If neighbor is in bounds and is a fresh orange
                    if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && grid[nr][nc] == 1) {
                        grid[nr][nc] = 2; // Mark as rotten
                        freshCount--;
                        queue.offer(new int[]{nr, nc}); //add new rotten element to queue (child)
                    }
                }
            }

        }

        return freshCount == 0 ? minutes : -1;
    }
    
}