class Solution {
    private static final int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int numIslands(char[][] grid) {
        //We try to solve using the BFS algorith which is layer by layer. one at a 
        //time and we try to solve it using the queue, First in first out prcinciple
        //Where we check each element and eligible add to queue and mark it and pop
        //check and update accoridngly we use loops. DFS using just call an recursive
        //function and check the come out confition and visited and then the part
        //recursive with in it.

        int rows = grid.length; int columns = grid[0].length;
        int islands = 0;

        for(int r = 0; r < rows; r++){
            for(int c = 0; c < columns; c++){
                if(grid[r][c] == '1'){
                    bfs(grid, r, c);
                    islands++;
                }
            }
        }

        return islands;
    }

    private void bfs(char[][] grid, int r, int c){
        Queue<int[]> q = new LinkedList<>();
        grid[r][c] = '0';
        q.add(new int[]{r, c});

        while(!q.isEmpty()){
            int[] node = q.poll();
            int row = node[0], col = node[1];

for (int[] dir : directions) {
                int nr = row + dir[0], nc = col + dir[1];
                if (nr >= 0 && nc >= 0 && nr < grid.length &&
                    nc < grid[0].length && grid[nr][nc] == '1') {
                    q.add(new int[]{nr, nc});
                    grid[nr][nc] = '0';
                }
            }
        }
    }
}
