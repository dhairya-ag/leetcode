class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    int[][] board = new int[8][8];
    public List<List<Integer>> queensAttacktheKing(int[][] queens, int[] king) {
        for (int[] q : queens) {
            board[q[0]][q[1]] = 1;
        }
        int x = king[0];
        int y = king[1];
        helper(x - 1, y, -1, 0);
        helper(x + 1, y, 1, 0);
        helper(x, y - 1, 0, -1);
        helper(x, y + 1, 0, 1);
        helper(x - 1, y - 1, -1, -1);
        helper(x - 1, y + 1, -1, 1);
        helper(x + 1, y - 1, 1, -1);
        helper(x + 1, y + 1, 1, 1);
        return ans;
    }
    private void helper(int x, int y, int dx, int dy) {
        if (x < 0 || y < 0 || x >= 8 || y >= 8) return;
        if (board[x][y] == 1) {
            ans.add(Arrays.asList(x, y));
            return;
        }
        helper(x + dx, y + dy, dx, dy);
    }
}