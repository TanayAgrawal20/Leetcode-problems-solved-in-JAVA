class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans = new ArrayList<>();
        char[][] board = new char[n][n];

        for(int i = 0; i < n; i++){
            Arrays.fill(board[i], '.');
        }

        solve(0, n, board, ans);
        return ans;
    }

    private void solve(int col, int n, char [][] board, List<List<String>> ans){
        if(col == n){
            List<String> temp = new ArrayList<>();
            for(int i = 0; i < n; i++){
                temp.add(new String(board[i]));
            }
            ans.add(temp);
            return;
        }

        for(int row = 0; row < n; row++){
            if(isSafe(row, col, board, n)){
                board[row][col] = 'Q';
                solve(col + 1, n, board, ans);
                board[row][col] = '.';
            }
        }
    }

    private boolean isSafe(int row, int col, char[][] board, int n){
        //upper-left diagonal

        int r = row;
        int c = col;

        while(r >= 0 && c >= 0){
            if(board[r][c] == 'Q') return false;
            r--;
            c--;
        }

        //left-row

        r = row;
        c = col;
        while(c >= 0){
            if(board[r][c] == 'Q') return false;
            c--;
        }

        //lower-left diagonal

        r = row;
        c = col;
        
        while(r < n && c >= 0){
            if(board[r][c] == 'Q') return false;
            r++;
            c--;
        }

        return true;

    }


}