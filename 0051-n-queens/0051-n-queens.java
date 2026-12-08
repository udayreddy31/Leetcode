class Solution {
    public List<List<String>> solveNQueens(int n) {
        char[][] board = new char[n][n];
        for(int i = 0; i < n; i++)
        {
            Arrays.fill(board[i],'.');
        }
        List<List<String>> res = new ArrayList<>();
        helper(board,0,res,n);
        return res; 
    }
    void helper(char[][] board,int row,List<List<String>> res,int n)
    {
        if(row == n)
        {
            List<String> curr = new ArrayList<>();
            for(int i = 0; i < n; i++)
            {
                curr.add(new String(board[i]));
            }
            res.add(curr);
            return;
        }
        for(int col = 0; col < board[row].length; col++)
        {
            if(checkIsSafe(board,row,col,n))
            {
                board[row][col] = 'Q';
                helper(board,row+1,res,n);
                board[row][col] = '.';
            }
        }
    }
    boolean checkIsSafe(char[][] board,int row,int col,int n)
    {
        for(int i = row-1; i >= 0; i--)
        {
            if(board[i][col] == 'Q')
            {
                return false;
            }
        }
        for(int i = row-1, j = col-1; i >= 0 && j >= 0; i--, j--)
        {
            if(board[i][j] == 'Q')
            {
                return false;
            }
        }
        for(int i = row-1, j = col+1; i >= 0 && j < n; i--, j++)
        {
            if(board[i][j] == 'Q')
            {
                return false;
            }
        }
        return true;
    }
}
