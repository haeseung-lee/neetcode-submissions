class Solution {
    public boolean isValidSudoku(char[][] board) {
        boolean[][] row = new boolean[9][10];
        boolean[][] col = new boolean[9][10];
        boolean[][] subBox = new boolean[9][10];

        for(int i = 0; i < board.length; i++) {
            for(int j = 0; j < board[i].length; j++) {
                if (board[i][j] == '.') {
                    continue;
                }

                int num = Character.getNumericValue(board[i][j]);
                int subBoxIdx = (i/3) * 3 + (j/3);

                if(row[i][num] || col[j][num] || subBox[subBoxIdx][num]) {
                    return false;
                }
                
                row[i][num] = true;
                col[j][num] = true;
                subBox[subBoxIdx][num] = true;
            }
        }

        return true;
    }
}
