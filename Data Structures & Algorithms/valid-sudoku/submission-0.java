class Solution {
    public boolean isValidSudoku(char[][] board) {
    System.out.println(board);
        int[] counts = new int[10];
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; i++) {
                if (board[i][j] == 0) {
                    continue;
                } else {
                    int num = board[i][j];
                    System.out.println(i+ " , "+ j+", "+num);
                    counts[num] = counts[num] + 1;
                    if (counts[num] > 1)
                        return false;
                }
            }
            counts = new int[10];
        }

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; i++) {
                if (board[j][i] == 0) {
                    continue;
                } else {
                    int num =board[j][i];
                    counts[num] = counts[num] + 1;
                    if (counts[num] > 1)
                        return false;
                }
            }
            counts = new int[10];
        }

        for (int i = 0; i < 9; i += 3) {
            for (int j = i; j < i + 3; j++) {
                for (int k = 0; k < 3; k++) {
                    int num = board[j][k];
                    if (board[j][k] != 0) {
                        counts[num] = counts[num] + 1;
                        if (counts[num] > 1)
                            return false;
                    }
                }
            }
        }
        return true;
    }
}
