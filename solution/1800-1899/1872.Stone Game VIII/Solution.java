// clang-format off
// ============================================================================
// 1872. 石子游戏 VIII - 方法一：前缀和 + 记忆化搜索
//
// 【算法思路】
// 1. 每次合并最左边 x 个石子并放回其总和，数组的前缀和数组 s 保持不变；每次选择 x 个石子得分即为 s[x - 1]。
// 2. 定义 dfs(i) 表示当前玩家面临可选右边界 >= i 时能获得的最大分数差（先手至少选前 2 个，故入口为 dfs(1)）。
// 3. 当 i == n - 1 时只能取走全部石子，返回 s[n - 1]；否则玩家可选择「在位置 i 停下取走 s[i]（分差 s[i] - dfs(i + 1)）」或「继续向右看（分差 dfs(i + 1)）」，取两者最大值并记忆化。
//
// 【图示推演】
// 以 stones = [-1, 2, -3, 4, -5] 为例（前缀和 s = [-1, 1, -2, 2, -3]）：
//   dfs(4) = s[4] = -3
//   dfs(3) = max(-3, 2 - (-3)) = 5
//   dfs(2) = max(5, -2 - 5) = 5
//   dfs(1) = max(5, 1 - 5) = 5 -> 返回 5
//
// 【复杂度分析】
// - 时间复杂度：O(n)，前缀和与记忆化搜索均访问每个状态一次。
// - 空间复杂度：O(n)，记忆化数组与递归栈空间。
// ============================================================================
// clang-format on

class Solution {
    private Integer[] f;
    private int[] s;
    private int n;

    public int stoneGameVIII(int[] stones) {
        n = stones.length;
        f = new Integer[n];
        for (int i = 1; i < n; ++i) {
            // 原地计算前缀和数组
            stones[i] += stones[i - 1];
        }
        s = stones;
        return dfs(1);
    }

    private int dfs(int i) {
        if (i >= n - 1) {
            // 到达最后一个位置只能取走全部石子
            return s[i];
        }
        if (f[i] == null) {
            // 在「跳过 i」与「在 i 处截断取走」中取最大分差
            f[i] = Math.max(dfs(i + 1), s[i] - dfs(i + 1));
        }
        return f[i];
    }
}
