// clang-format off
// ============================================================================
// 2915. 和为目标值的最长子序列的长度 - 方法一：二维 0-1 背包动态规划
//
// 【算法思路】
// 每个元素至多选取一次，求元素和恰好等于 target 的最长子序列长度，是典型的 0-1 背包问题。
// 定义 f[i][j] 表示从前 i 个数中选出和恰好为 j 的最长子序列长度，初始化 f[0][0] = 0、其余为负无穷；状态转移为 f[i][j] = max(f[i-1][j], f[i-1][j-x] + 1)（当 j >= x）。
//
// 【图示推演】
// 以 nums = [1, 2, 3], target = 3 为例（- 表示 -inf）：
//   初始 i=0: f[0] = [0, -, -, -]
//   i=1 (x=1): f[1] = [0, 1, -, -]
//   i=2 (x=2): f[2] = [0, 1, 1, 2]  (j=3 由 1+2 凑成，长度 2)
//   i=3 (x=3): f[3] = [0, 1, 1, max(2, 0+1)=2]
//   最终返回 f[3][3] = 2
//
// 【复杂度分析】
// 时间复杂度：O(n * target)，其中 n 为数组长度。
// 空间复杂度：O(n * target)，用于存储二维 DP 数组 f。
// ============================================================================
// clang-format on

class Solution {
    public int lengthOfLongestSubsequence(List<Integer> nums, int target) {
        int n = nums.size();
        int[][] f = new int[n + 1][target + 1];
        final int inf = 1 << 30;
        for (int[] g : f) {
            Arrays.fill(g, -inf);
        }
        // 初始化空子序列和为 0 的长度为 0，其余不可达状态为负无穷
        f[0][0] = 0;
        for (int i = 1; i <= n; ++i) {
            int x = nums.get(i - 1);
            for (int j = 0; j <= target; ++j) {
                // 不选当前元素 x，继承上一行状态
                f[i][j] = f[i - 1][j];
                if (j >= x) {
                    // 若容量足够，尝试选当前元素 x 并更新最长子序列长度
                    f[i][j] = Math.max(f[i][j], f[i - 1][j - x] + 1);
                }
            }
        }
        return f[n][target] <= 0 ? -1 : f[n][target];
    }
}