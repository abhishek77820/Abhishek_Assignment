// problem 3 : find fix sizes of all orchard i a matrix

// orchard -  group of trees connected vertically, horizontally or diagonally
public class orChard_Problem3 {

    // All 8 direction up down, left, right, and 4 digonals
    static int[] rowDir = {-1, 1, 0, 0, -1, -1, 1, 1};
    static int[] colDir = {0, 0, -1, 1, -1, 1, -1, 1};

    // Dfs to count all connected trees staring from(roe,col)
    static int dfs(char[][] matrix, boolean[][] visited, int row, int col) {
        int rows = matrix.length;
        int cols = matrix[0].length;

        // if out of bounds , already visted or not a tree and thn stop
        if(row< 0 || row >= rows|| col < 0 || col >= cols) return 0; 
        if(visited[row][col]) return  0;
        if(matrix[row][col] !='T') return  0;
        // mark this cell as visted
        visited[row][col] = true;

        //count this tree + all connected tree in 8 directions
        int count = 1;
        for (int d = 0; d < 8; d++) {
            count += dfs(matrix, visited, row + rowDir[d], col + colDir[d]);
        }

        return count;

    }

    public static void main(String[] args) {
        // input matrix as given in assignment

        char[][] matrix = {
            {'O', 'T', 'O', 'O'},
            {'O', 'T', 'O', 'T'},
            {'T', 'T', 'O', 'T'},
            {'O', 'T', 'O', 'T'}
        };

        int rows = matrix.length;
        int cols = matrix[0].length;

        //track visted cells
        boolean[][] visited = new boolean[rows][cols];
        System.out.println("Orchard sizes: ");

        // go through every cell
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                //if it is an unvisited tree then find that orchards size
                if (matrix[i][j] == 'T' && !visited[i][j]) {
                    int size = dfs(matrix, visited, i, j);
                    System.out.print(size + " ");
                }

            }
        }

        System.out.println();
    }

}
