public class board {
    int[][] myNumbers;

    public board() {
        myNumbers = new int[9][9];
    }

    public board(int[][] numbers) {
        myNumbers = new int[9][9];

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                myNumbers[i][j] = numbers[i][j];
            }
        }
    }

    public void insert(int col, int row, int value) throws InterruptedException {
        for (int i = 0; i < myNumbers.length; i++) {
            if (i == col) {
                for (int j = 0; j < myNumbers.length; j++) {
                    if (j == row) {
                        myNumbers[i][j] = value;
                        draw();
                        Thread.sleep(500);

                    }

                }
            }
        }
    }

    public boolean isFull() {
        for (int i = 0; i < myNumbers.length; i++) {
            for (int j = 0; j < myNumbers.length; j++) {
                if (myNumbers[i][j] == 0) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean isValid(int row, int col, int value) {
        //row
        for (int i = 0; i < myNumbers.length; i++) {
            if (myNumbers[row][i] == value) {
                return false;
            }
        }

        //col
        for (int i = 0; i < myNumbers.length; i++) {
            if (myNumbers[i][col] == value) {
                return false;
            }
        }

        int startRow = (row / 3) * 3;
        int startCol = (col / 3) * 3;

        for (int i = startRow; i < startRow + 3; i++) {
            for (int j = startCol; j < startCol + 3; j++) {
                if (myNumbers[i][j] == value) {
                    return false;
                }
            }

        }

        return true;
    }

    // Solve using backtracking
    public boolean solve() throws InterruptedException {
        for (int i = 0; i < myNumbers.length; i++) {
            for (int j = 0; j < myNumbers.length; j++) {
                if (myNumbers[i][j] == 0){
                    for (int k = 1; k <= 9; k++) {
                        if (isValid(i, j, k)) {
                            insert(i, j, k);

                            if (solve()) {
                                return true;
                            }

                            myNumbers[i][j] = 0;
                        }

                    }
                    return false;
                }


            }

        }

        return true;

    }


    public void draw() {
        System.out.println();
        for (int i = 0; i < myNumbers.length; i++) {
            if (i % 3 == 0 && i != 0) {
                System.out.println("------+-------+------");
            }
            for (int j = 0; j < myNumbers.length; j++) {
                if (j % 3 == 0 && j != 0) {
                    System.out.print("| ");
                }
                System.out.print(myNumbers[i][j] + " ");

            }
            System.out.println();
        }
    }
}
