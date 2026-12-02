// clang-format off
// ============================================================================
// 1406. 石子游戏 III - 方法一：记忆化搜索
// 【算法思路】
// 定义 dfs(i) 表示从下标 i 开始剩余石子区间 [i, n) 中，当前先手玩家能获得的最大「己方得分 - 对手得分」差值。
// 在位置 i，当前玩家枚举拿走 1、2 或 3 堆石子（即 [i..j]），本轮收益为 sum(stoneValue[i..j]) - dfs(j + 1)，取三者最大值并记忆化缓存；最终根据 dfs(0) 与 0 的大小关系判定 Alice、Bob 或 Tie。
// 【图示推演】
// 以 stoneValue = [1, 2, 3, 7]（n=4）为例：
// dfs(4) = 0
// dfs(3) = 7 - dfs(4) = 7
// dfs(2) = max(3-7, 10-0) = 10
// dfs(1) = max(2-10, 5-7, 12-0) = 12
// dfs(0) = max(1-12, 3-10, 6-7) = -1 < 0 -> 返回 「Bob」
// 【复杂度分析】
// 时间复杂度：O(n)，每个状态计算一次，每次最多转移 3 步；空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
    private int[] stoneValue;
    private Integer[] f;
    private int n;

    public String stoneGameIII(int[] stoneValue) {
        this.stoneValue = stoneValue;
        this.n = stoneValue.length;
        this.f = new Integer[n];

        int res = dfs(0);

        if (res == 0) {
            return "Tie";
        }
        return res > 0 ? "Alice" : "Bob";
    }

    private int dfs(int i) {
        if (i >= n) {
            return 0;
        }

        // 命中记忆化缓存直接返回
        if (f[i] != null) {
            return f[i];
        }

        int ans = Integer.MIN_VALUE;
        int s = 0;

        // 枚举当前回合拿走 1、2 或 3 堆石子
        for (int j = i; j < i + 3 && j < n; j++) {
            s += stoneValue[j];
            // 当前净胜分 = 本轮得分和 - 对手在剩余局面的最优净胜分
            ans = Math.max(ans, s - dfs(j + 1));
        }

        return f[i] = ans;
    }
}
