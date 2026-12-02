// clang-format off
// ============================================================================
// 2056. 棋盘上有效移动组合的数目 - 方法一：DFS 回溯 + 时空冲突检测
// 【算法思路】
// 棋子数 n <= 4 且棋盘为 8x8，按棋子编号 0..n-1 依次 DFS 枚举每个棋子的「停留原地」或「选定方向与步数」方案。
// 用 dist[i][x][y] 记录第 i 个棋子经过 (x, y) 的时刻，end[i] 记录其终点及到达时刻：每步向前移动前用 checkPass 校验无同时同格且未撞上已停住的棋子；尝试停步前用 checkStop 校验此前所有棋子均不会在 >= t 时刻经过或停留于该格。
// 【图示推演】
// DFS(i) 安排第 i 个棋子：
//   1) 尝试原地不动 (x, y, t=0)：若 checkStop 通过 -> 递归 DFS(i+1)
//   2) 枚举该棋子合法方向 (dx, dy)，步数 nt = 1, 2, ...：
//      - 若越界或 checkPass 失败 -> 终止该方向
//      - 记录 dist[i][nx][ny]=nt, end[i]=(nx,ny,nt)，若 checkStop 通过 -> 递归 DFS(i+1)
// 【复杂度分析】
// 时间复杂度：O((8 * 7)^n) 级别（实际受冲突剪枝远小于上界），其中 n <= 4。
// 空间复杂度：O(n * 8^2)，用于存储各棋子的时空轨迹数组 dist 与终点 end。
// ============================================================================
// clang-format on

class Solution {
    int n, m = 9, ans;
    int[][][] dist;
    int[][] end;
    String[] pieces;
    int[][] positions;
    int[][] rookDirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    int[][] bishopDirs = {{1, 1}, {1, -1}, {-1, 1}, {-1, -1}};
    int[][] queenDirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}, {1, 1}, {1, -1}, {-1, 1}, {-1, -1}};

    public int countCombinations(String[] pieces, int[][] positions) {
        n = pieces.length;
        dist = new int[n][m][m];
        end = new int[n][3];
        ans = 0;
        this.pieces = pieces;
        this.positions = positions;

        dfs(0);
        return ans;
    }

    private void dfs(int i) {
        if (i >= n) {
            ans++;
            return;
        }

        int x = positions[i][0], y = positions[i][1];
        resetDist(i);
        dist[i][x][y] = 0;
        end[i] = new int[] {x, y, 0};

        if (checkStop(i, x, y, 0)) {
            dfs(i + 1);
        }

        int[][] dirs = getDirs(pieces[i]);
        for (int[] dir : dirs) {
            resetDist(i);
            dist[i][x][y] = 0;
            int nx = x + dir[0], ny = y + dir[1], nt = 1;

            // 沿方向逐步移动，校验合法性与途经冲突，并在满足停步条件时递归下一个棋子
            while (isValid(nx, ny) && checkPass(i, nx, ny, nt)) {
                dist[i][nx][ny] = nt;
                end[i] = new int[] {nx, ny, nt};
                if (checkStop(i, nx, ny, nt)) {
                    dfs(i + 1);
                }
                nx += dir[0];
                ny += dir[1];
                nt++;
            }
        }
    }

    private void resetDist(int i) {
        for (int j = 0; j < m; j++) {
            for (int k = 0; k < m; k++) {
                dist[i][j][k] = -1;
            }
        }
    }

    private boolean checkStop(int i, int x, int y, int t) {
        for (int j = 0; j < i; j++) {
            // 停步检测：此前所有棋子经过 (x, y) 的时刻必须严格小于 t
            if (dist[j][x][y] >= t) {
                return false;
            }
        }
        return true;
    }

    private boolean checkPass(int i, int x, int y, int t) {
        for (int j = 0; j < i; j++) {
            // 途经检测：不能同时同格，也不能穿过已提前停在 (x, y) 的棋子
            if (dist[j][x][y] == t) {
                return false;
            }
            if (end[j][0] == x && end[j][1] == y && end[j][2] <= t) {
                return false;
            }
        }
        return true;
    }

    private boolean isValid(int x, int y) {
        return x >= 1 && x < m && y >= 1 && y < m;
    }

    private int[][] getDirs(String piece) {
        char c = piece.charAt(0);
        return switch (c) {
            case 'r' -> rookDirs;
            case 'b' -> bishopDirs;
            default -> queenDirs;
        };
    }
}
