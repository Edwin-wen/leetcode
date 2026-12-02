// clang-format off
// ============================================================================
// 1301. 最大得分的路径数目 - 方法一：动态规划
// 【算法思路】
// 定义 f[i][j] 为从右下角起点 (n-1, n-1) 走到 (i, j) 的最大得分，g[i][j] 为取得该最大得分的方案数；初始 f[n-1][n-1]=0, g[n-1][n-1]=1，其余 f 为 -1 表示不可达。
// 从右下向左上逆序遍历，每个格子 (i, j) 可由下方 (i+1, j)、右方 (i, j+1)、右下方 (i+1, j+1) 转移：若前驱得分更大则覆盖 f 与 g，若相等则累加 g 并对 10^9+7 取模，最后加上当前格数字。
// 【图示推演】
// 示例: board = [「E23」, 「2X2」, 「12S」]
// 起点 (2,2)='S': f=0, g=1
// 第 2 行: (2,1)='2'->f=2,g=1; (2,0)='1'->f=3,g=1
// 第 1 行: (1,2)='2'->f=2,g=1; (1,1)='X'->不可达; (1,0)='2'->由(2,0)得 f=5,g=1
// 第 0 行: (0,2)='3'->f=5,g=1; (0,1)='2'->f=7,g=1; (0,0)='E'->max(5,7)=7, g=1
// 最终返回 [7, 1]
// 【复杂度分析】
// 时间复杂度：O(n^2)，每个格子常数次转移。
// 空间复杂度：O(n^2)，用于存储 f 和 g 两个二维 DP 数组。
// ============================================================================
// clang-format on

class Solution {
    private List<String> board;
    private int n;
    private int[][] f;
    private int[][] g;
    private final int mod = (int) 1e9 + 7;

    public int[] pathsWithMaxScore(List<String> board) {
        n = board.size();
        this.board = board;
        f = new int[n][n];
        g = new int[n][n];
        for (var e : f) {
            Arrays.fill(e, -1);
        }
        f[n - 1][n - 1] = 0;
        g[n - 1][n - 1] = 1;
        for (int i = n - 1; i >= 0; --i) {
            for (int j = n - 1; j >= 0; --j) {
                // 从下、右、右下三个前驱位置尝试转移更新
                update(i, j, i + 1, j);
                update(i, j, i, j + 1);
                update(i, j, i + 1, j + 1);
                if (f[i][j] != -1) {
                    char c = board.get(i).charAt(j);
                    if (c >= '0' && c <= '9') {
                        // 当前格可达且为数字字符时累加分值
                        f[i][j] += (c - '0');
                    }
                }
            }
        }
        int[] ans = new int[2];
        if (f[0][0] != -1) {
            ans[0] = f[0][0];
            ans[1] = g[0][0];
        }
        return ans;
    }

    private void update(int i, int j, int x, int y) {
        if (x >= n || y >= n || f[x][y] == -1 || board.get(i).charAt(j) == 'X'
            || board.get(i).charAt(j) == 'S') {
            return;
        }
        // 前驱得分更优则覆盖，相等则累加方案数并取模
        if (f[x][y] > f[i][j]) {
            f[i][j] = f[x][y];
            g[i][j] = g[x][y];
        } else if (f[x][y] == f[i][j]) {
            g[i][j] = (g[i][j] + g[x][y]) % mod;
        }
    }
}