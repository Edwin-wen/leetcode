// clang-format off
// ============================================================================
// 813. 最大平均值和的分组 - 方法一：前缀和 + 记忆化搜索
// 【算法思路】
// 预处理前缀和数组 s，使得任意子数组 [i, j) 的平均值可在 O(1) 时间内表示为 (s[j] - s[i]) / (j - i)。
// 定义 dfs(i, k) 表示从下标 i 开始将剩余元素至多分成 k 组的最大平均值和；当 k == 1 时只能整体作为最后一组，直接返回 [i, n) 的平均值。
// 否则枚举下一组的起始位置 j (i < j < n)，转移计算当前组平均值加上 dfs(j, k - 1)，并用二维数组或装饰器进行记忆化缓存。
// 【图示推演】
// 以 nums = [9, 1, 2, 3, 9], k = 3 为例（前缀和 s = [0, 9, 10, 12, 15, 24]）：
//   dfs(0, 3) 枚举第一段右端 j：
//     j=1: [9] 均值 9.0 + dfs(1, 2)
//       dfs(1, 2) 枚举 j=4 -> [1,2,3] 均值 2.0 + dfs(4, 1)(=9.0) = 11.0
//     汇总最大得分 = 9.0 + 11.0 = 20.0
// 【复杂度分析】
// 时间复杂度：O(n^2 * k)，其中 n 为数组长度，共有 O(nk) 个状态，每个状态需枚举 O(n) 个分割点。
// 空间复杂度：O(nk)，用于存储记忆化表格及递归调用栈。
// ============================================================================
// clang-format on

class Solution {
    private Double[][] f;
    private int[] s;
    private int n;

    public double largestSumOfAverages(int[] nums, int k) {
        n = nums.length;
        s = new int[n + 1];
        f = new Double[n][k + 1];
        // 预处理数组前缀和 s[i + 1]
        for (int i = 0; i < n; ++i) {
            s[i + 1] = s[i] + nums[i];
        }
        return dfs(0, k);
    }

    private double dfs(int i, int k) {
        if (i == n) {
            return 0;
        }
        // 边界情况：仅剩 1 组时返回后缀全部元素的平均值
        if (k == 1) {
            return (s[n] - s[i]) * 1.0 / (n - i);
        }
        // 若 f[i][k] 已计算过则直接复用记忆化结果
        if (f[i][k] != null) {
            return f[i][k];
        }
        double ans = 0;
        // 枚举下一组起点 j，取当前段均值与 dfs(j, k - 1) 之和的最大值
        for (int j = i + 1; j < n; ++j) {
            ans = Math.max(ans, (s[j] - s[i]) * 1.0 / (j - i) + dfs(j, k - 1));
        }
        return f[i][k] = ans;
    }
}
