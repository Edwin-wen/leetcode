// clang-format off
// ============================================================================
// 2742. 给墙壁刷油漆 - 方法一：记忆化搜索
//
// 【算法思路】
// 定义 dfs(i, j) 表示从第 i 堵墙开始，当前已累计的免费油漆匠可用时间额度为 j（编码时对非 Python 语言加偏移量 n 防负数）时，刷完剩余所有墙的最小开销。
// 若剩余墙数 n - i <= 免费时间额度，则剩余墙可全部免费刷完返回 0；若 i >= n 则方案非法返回无穷大；否则第 i 堵墙可由付费匠刷（花费 cost[i]，额度加 time[i]）或免费匠刷（花费 0，额度减 1），两者取较小值。
//
// 【图示推演】
// 以 cost = [1, 2, 3, 2], time = [1, 2, 3, 2] (n = 4) 为例：
//   i=0 选付费(花1, 额度+1): -> dfs(1, 1)
//   i=1 选付费(花2, 额度+2): -> dfs(2, 3)
//   i=2 时剩余 4-2=2 堵墙 <= 免费额度 3 -> 返回 0
//   总最小开销 = 1 + 2 + 0 = 3
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，状态数 (i, j) 为 O(n^2)，每个状态 O(1) 转移。
// 空间复杂度：O(n^2)，记忆化数组及递归栈空间。
// ============================================================================
// clang-format on

class Solution {
    private int n;
    private int[] cost;
    private int[] time;
    private Integer[][] f;

    public int paintWalls(int[] cost, int[] time) {
        n = cost.length;
        this.cost = cost;
        this.time = time;
        f = new Integer[n][n << 1 | 1];
        return dfs(0, n);
    }

    private int dfs(int i, int j) {
        // 剩余墙数不超过当前免费额度 (j - n)，剩余全免费刷完
        if (n - i <= j - n) {
            return 0;
        }
        // 已越界但免费额度不足，返回无穷大表示非法方案
        if (i >= n) {
            return 1 << 30;
        }
        if (f[i][j] == null) {
            // 在付费刷与免费刷第 i 堵墙两种选择中取最小开销
            f[i][j] = Math.min(dfs(i + 1, j + time[i]) + cost[i], dfs(i + 1, j - 1));
        }
        return f[i][j];
    }
}