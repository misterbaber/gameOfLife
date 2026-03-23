public class Grid {
    private boolean[][] grid;

    public Grid(int width, int height){
        grid = new boolean[height][width];
    }

    public void populate(int num){
        for (int i = 0; i < num; i++){
            int r = (int) (Math.random()*grid.length);
            int c = (int) (Math.random()*grid[0].length);
            while (grid[r][c]){
                r = (int) (Math.random()*grid.length);
                c = (int) (Math.random()*grid[0].length);
            }
            grid[r][c] = true;
        }
        
    }

    public void printGrid(){
        colLabels();
        hBorder();
        int row = 0;
        for (boolean[] r : grid){
            System.out.print(row++);
            System.out.print("|");
            for (boolean c : r){
                if (c)
                    System.out.print("x");
                else
                    System.out.print(" ");
            }
            System.out.println("|");
        }
        hBorder();
    }

    private void colLabels(){
        System.out.print("  ");
        for (int i = 0; i < grid[0].length; i++)
            System.out.print(i);
        System.out.println();
    }

    private void hBorder(){
        System.out.print("  ");
        for (int i = 0; i < grid[0].length; i++){
            System.out.print("-");
        }
        System.out.println();
    }

    // Count the number of occurrences of true
    // in the range specified for a given row.
    private int rCount(int row, int start, int end){
        return 0;
    }

    // Count the number of occurrences of true
    // in the range specified for a given column.
    private int cCount(int col, int start, int end){
        return 0;
    }

    // Count the number of neighbors of a given cell.
    // Neighbors are true values in the 8 cells
    // surrounding the specified cell.
    private int neighbors(int r, int c){
        return 0;
    }
}
