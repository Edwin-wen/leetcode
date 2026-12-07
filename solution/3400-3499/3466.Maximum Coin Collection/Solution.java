// clang-format off
// ============================================================================
// 3466. 最大硬币收集量 - 方法一：记忆化搜索
// 【算法思路】
// 1. 定义 dfs(i, j, k) 表示从第 i 英里、车道 j 出发且还剩 k 次换道机会时能获得的最大硬币数，外层枚举所有起点 i 计算 dfs(i, 0, 2) 的最大值。
// 2. 在状态 (i, j, k) 下可选择走完当前英里后离开或继续同道前行；若 k > 0，还可选择走完当前英里后换道，或在当前英里出发前原地换道。
// 【图示推演】
// 以 lane1 = [1,-2,-10,3], lane2 = [-5,10,0,1] 为例：
//   从 (0, 0, 2) 出发：收 lane1[0]=1，走完换道 -> (1, 1, 1)
//   在 (1, 1, 1)：收 lane2[1]=10，同道前行 -> (2, 1, 1)
//   在 (2, 1, 1)：收 lane2[2]=0，走完换道 -> (3, 0, 0)
//   在 (3, 0, 0)：收 lane1[3]=3 后离开，总计 1+10+0+3 = 14
// 【复杂度分析】
// 时间复杂度：O(n)，状态总数为 6n；空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
    private int n;
    private int[] lane1;
    private int[] lane2;
    private Long[][][] f;

    public long maxCoins(int[] lane1, int[] lane2) {
        n = lane1.length;
        this.lane1 = lane1;
        this.lane2 = lane2;
        f = new Long[n][2][3];
        long ans = Long.MIN_VALUE;
        for (int i = 0; i < n; ++i) {
            // 枚举从 1 号车道任意位置进入高速公路的最大收益
            ans = Math.max(ans, dfs(i, 0, 2));
        }
        return ans;
    }

    private long dfs(int i, int j, int k) {
        if (i >= n) {
            return 0;
        }
        if (f[i][j][k] != null) {
            return f[i][j][k];
        }
        int x = j == 0 ? lane1[i] : lane2[i];
        // 不换道：当前英里后直接退出，或继续沿当前车道行驶
        long ans = Math.max(x, dfs(i + 1, j, k) + x);
        if (k > 0) {
            // 换道方案一：行驶完当前英里后切换到另一车道
            ans = Math.max(ans, dfs(i + 1, j ^ 1, k - 1) + x);
            // 换道方案二：不走当前英里，原地切换到另一车道
            ans = Math.max(ans, dfs(i, j ^ 1, k - 1));
        }
        return f[i][j][k] = ans;
    }
}
