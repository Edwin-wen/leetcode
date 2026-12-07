// clang-format off
// ============================================================================
// 3196. 最大化子数组的总成本 - 方法一：记忆化搜索
//
// 【算法思路】
// 每个子数组的首元素系数为 +1，之后正负交替；等价于在原数组中给每个元素赋 +1 或 -1 系数，满足第一个元素必须为 +1 且不能出现连续两个 -1。
// 定义记忆化搜索 dfs(i, j) 表示从下标 i 开始的最大总成本，其中 j = 1 表示 nums[i] 可以取负，j = 0 表示 nums[i] 必须取正。
// 无论 j 为何值，nums[i] 都可以取正（下一位允许取负），得 nums[i] + dfs(i + 1, 1)；若 j == 1，还可取负（下一位必须取正），得 -nums[i] + dfs(i + 1, 0)，取两者最大值。
//
// 【图示推演】
// 以 nums = [1, -2, 3, 4] 为例：
//   dfs(0, 0): 必须取正 -> 1 + dfs(1, 1)
//   dfs(1, 1): 取正得 -2 + dfs(2, 1)；取负得 +2 + dfs(2, 0)
//   dfs(2, 0): 必须取正 -> 3 + dfs(3, 1)
//   dfs(3, 1): 取正得 4，取负得 -4 -> 取 4
//   最优路径: +1 - (-2) + 3 + 4 = 10
//
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(n)，其中 n 为数组 nums 的长度。
// ============================================================================
// clang-format on

class Solution {
    private Long[][] f;
    private int[] nums;
    private int n;

    public long maximumTotalCost(int[] nums) {
        n = nums.length;
        this.nums = nums;
        f = new Long[n][2];
        // 首元素必须取正，从 dfs(0, 0) 开始
        return dfs(0, 0);
    }

    private long dfs(int i, int j) {
        if (i >= n) {
            return 0;
        }
        if (f[i][j] != null) {
            return f[i][j];
        }
        // 当前元素取正，下一位置可取负
        f[i][j] = nums[i] + dfs(i + 1, 1);
        if (j == 1) {
            // 若 j == 1 允许取负，尝试取反并要求下一位置取正
            f[i][j] = Math.max(f[i][j], -nums[i] + dfs(i + 1, 0));
        }
        return f[i][j];
    }
}
