// clang-format off
// ============================================================================
// 2510. 检查是否有路径经过相同数量的 0 和 1 - 方法一：记忆化搜索
// 【算法思路】
// 从 (0, 0) 只能向右或向下走到 (m - 1, n - 1)，路径总步数固定为 s = m + n - 1。若 s 为奇数，则路径上 0 和 1 的个数不可能相等，直接返回 false。
// 当 s 为偶数时，目标为路径上 0 和 1 各出现 s / 2 个。定义 dfs(i, j, k) 表示到达 (i, j) 之前路径上已有 k 个 1，加上当前格 grid[i][j] 后，若 1 的个数 k 或 0 的个数 (i + j + 1 - k) 超过 s / 2 则剪枝返回 false；到达终点时判断 k == s / 2。配合三维记忆化数组避免重复计算。
// 【图示推演】
// 以 grid = [[0,1],[1,0]] (m=2, n=2) 为例，路径长 s=3 为奇数 -> 直接返回 false。
// 若 m=3, n=4，路径长 s=6，目标 1 的个数为 3：
//   (0,0,k=0) --右--> (0,1,k=1) --下--> (1,1,k=2) --下--> (2,1,k=2)
//   --右--> (2,2,k=3) --右--> (2,3,k=3) 到达终点且 k == 3 -> 返回 true。
// 【复杂度分析】
// 时间复杂度：O(m * n * (m + n))，状态总数为 m * n * (m + n)；空间复杂度：O(m * n * (m + n))。
// ============================================================================
// clang-format on

class Solution {
    private int s;
    private int m;
    private int n;
    private int[][] grid;
    private Boolean[][][] f;

    public boolean isThereAPath(int[][] grid) {
        m = grid.length;
        n = grid[0].length;
        this.grid = grid;
        s = m + n - 1;
        f = new Boolean[m][n][s];
        // 路径总长度为奇数时，0 和 1 的数量不可能相等
        if (s % 2 == 1) {
            return false;
        }
        s >>= 1;
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int k) {
        if (i >= m || j >= n) {
            return false;
        }
        k += grid[i][j];
        // 若当前状态已计算过，直接返回缓存结果
        if (f[i][j][k] != null) {
            return f[i][j][k];
        }
        // 剪枝：当前路径上 1 或 0 的数量已超过目标值 s
        if (k > s || i + j + 1 - k > s) {
            return false;
        }
        if (i == m - 1 && j == n - 1) {
            return k == s;
        }
        // 向下或向右递归搜索，并缓存结果
        f[i][j][k] = dfs(i + 1, j, k) || dfs(i, j + 1, k);
        return f[i][j][k];
    }
}