class Solution {
    public int numIslands(char[][] grid) {
         int count=0;
         int row=grid.length;
        int col=grid[0].length;
        for (int i=0;i<row;i++){
            for (int j=0;j<col;j++){
                if (grid[i][j] == '1'){
                    count++;
                    sink(grid,i,j);
                }

            }
        }

        return count;
        
    }

    private void sink(char[][] grid, int r, int c){
        int [] gr = {r,c};
        int col=grid[0].length;
        int row=grid.length;
        ArrayDeque<int[]> que = new ArrayDeque<>();
        int [][] DR = {{0,1},{1,0},{-1,0},{0,-1}};
        grid[r][c]='0';
        que.add(new int[]{r,c});
        while (!que.isEmpty()) {
           int[] cell=que.poll();
           for(int[] dr:DR){
            int nr = dr[0]+cell[0];
            int nc = dr[1]+cell[1];
            if (nr >=row || nc >=col || nr<0 || nc<0 || grid[nr][nc] =='0'){
                continue;
            }
            grid[nr][nc] = '0';
            que.offer(new int[]{nr,nc});
           }
        }
    }

}
