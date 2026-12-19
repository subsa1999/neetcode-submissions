class CountSquares {
    int[][] grid;

    public CountSquares() {
        grid = new int[1001][1001];
    }
    
    public void add(int[] point) {
        grid[point[0]][point[1]]++;
    }
    /*
    A   B   C
    
    D   _   E

    F   G   H
    */
    public int count(int[] point) {
        int x = point[0];
        int y = point[1];

        int count = 0;

        for (int len = 1; len <= 1000; ++len) {
            int ABD = count(x - len, y + len, x, y + len, x - len, y);
            int BCE = count(x, y + len, x + len, y + len, x + len, y);
            int EHG = count(x + len, y, x + len, y - len, x, y - len);
            int DFG = count(x - len, y, x - len, y - len, x, y - len);

            count += ABD + BCE + EHG + DFG;
        }

        return count;
    }

    private int count(int x1, int y1, int x2, int y2, int x3, int y3) {
        if (isValid(x1, y1) 
            && isValid(x2, y2) 
            && isValid(x3, y3)) {

            return grid[x1][y1] * grid[x2][y2] * grid[x3][y3];
        }

        return 0;
    }

    private boolean isValid(int x, int y) {
        return 0 <= x && x <= 1000 && 0 <= y && y <= 1000;
    }
}
