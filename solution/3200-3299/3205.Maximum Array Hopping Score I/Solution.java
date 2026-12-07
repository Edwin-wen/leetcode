// clang-format off
// ============================================================================
// 3205. 最大数组跳跃得分 I - 方法一：记忆化搜索
//
// 【算法思路】
// 到达下标 i 后，后续能获得的最大得分只与当前位置 i 有关，满足最优子结构。
// 定义记忆化搜索 dfs(i) 表示从下标 i 跳到末尾 n - 1 能获得的最大分数，枚举下一步落点 j ∈ (i, n)，转移为 max((j - i) * nums[j] + dfs(j))。
// 使用数组 f 缓存已计算的 dfs(i) 结果，最终返回 dfs(0)。
//
// 【图示推演】
// 以 nums = [1, 5, 8] 为例：
//   dfs(2) = 0
//   dfs(1) = (2 - 1) * 8 + dfs(2) = 8
//   dfs(0) = max((1-0)*5 + dfs(1)=13, (2-0)*8 + dfs(2)=16) = 16
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，空间复杂度：O(n)，其中 n 为数组长度。
// ============================================================================
// clang-format on

class Solution {
    private Integer[] f;
    private int[] nums;
    private int n;

    public int maxScore(int[] nums) {
        n = nums.length;
        f = new Integer[n];
        this.nums = nums;
        // 从起点 0 开始记忆化搜索
        return dfs(0);
    }

    private int dfs(int i) {
        // 若 f[i] 已计算则直接返回
        if (f[i] != null) {
            return f[i];
        }
        f[i] = 0;
        for (int j = i + 1; j < n; ++j) {
            // 枚举下一个跳跃目标 j，取最大总得分
            f[i] = Math.max(f[i], (j - i) * nums[j] + dfs(j));
        }
        return f[i];
    }
}