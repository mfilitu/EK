public class main {
    public static void main(String[] args) throws InterruptedException {
        int[][] sudokuNumbers = {
                {0,0,7,0,0,0,0,0,8},
                {5,0,0,0,0,6,0,0,7},
                {0,3,4,8,0,0,0,6,0},
                {0,0,0,0,3,7,1,0,9},
                {0,7,1,0,0,0,0,5,0},
                {0,0,0,0,5,0,0,0,0},
                {0,0,0,0,1,0,7,0,0},
                {0,0,0,0,0,2,0,1,0},
                {0,9,0,0,0,0,0,8,6}
        };

        board sudoku = new board(sudokuNumbers);

        sudoku.solve();
        sudoku.draw();
    }
}
