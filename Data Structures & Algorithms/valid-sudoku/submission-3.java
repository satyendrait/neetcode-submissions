class Solution {
    public boolean isValidSudoku(char[][] board) {
        int[] counts = new int[10];
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (board[i][j] == '.') {
                    continue;
                } else {
                    int num = Character.getNumericValue(board[i][j]);
                    counts[num] = counts[num] + 1;
                    if (counts[num] > 1)
                        return false;
                }
            }
            counts = new int[10];
        }

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (board[j][i] == '.') {
                    continue;
                } else {
                    int num = Character.getNumericValue(board[j][i]);
                    counts[num] = counts[num] + 1;
                    if (counts[num] > 1)
                        return false;
                }
            }
            counts = new int[10];
        }

        for (int i = 0; i < 8; i += 3) {
            for (int j = i; j < i + 3; j++) {
                for (int k = 0; k < 3; k++) {
                    System.out.println(j+", "+k);
                    if (board[j][k] != '.') {
                        
                        int num = Character.getNumericValue(board[j][k]);
                        counts[num] = counts[num] + 1;
                        if (counts[num] > 1)
                            return false;
                    }
                }
            }
            counts = new int[10];
        }
        return true;
    }
}
