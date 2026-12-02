// clang-format off
// ============================================================================
// 2448. 使数组相等的最小开销 - 方法一：前缀和 + 排序 + 枚举
//
// 【算法思路】
// 将所有元素变为目标值 x 的总开销为 sum(|a_i - x| * b_i)，这是关于 x 的分段线性凸函数，其最小值必然在某个 a_i 处取得。
// 将数对 (nums[i], cost[i]) 按 nums[i] 升序排列，并预处理加权前缀和 f[i] = sum(a_j * b_j) 与权重前缀和 g[i] = sum(b_j)。
// 枚举每个 a_i 作为目标值：左侧开销为 a_i * g[i-1] - f[i-1]，右侧开销为 (f[n] - f[i]) - a_i * (g[n] - g[i])，O(1) 计算总开销并取最小值。
//
// 【图示推演】
// 示例：nums = [1, 3, 5, 2], cost = [2, 3, 1, 14]
// 按 a 排序: [(1,2), (2,14), (3,3), (5,1)]
// 前缀和 f(a*b): [0, 2, 30, 39, 44];  g(b): [0, 2, 16, 19, 20]
// 枚举 a=2 (i=2): 左开销 = 2*2 - 2 = 2; 右开销 = (44-30) - 2*(20-16) = 6
// 总开销 = 2 + 6 = 8 (全局最小)
//
// 【复杂度分析】
// - 时间复杂度：O(n log n)，排序耗时 O(n log n)，前缀和与枚举耗时 O(n)。
// - 空间复杂度：O(n)，用于存储排序后的数对及前缀和数组。
// ============================================================================
// clang-format on

class Solution {
    public long minCost(int[] nums, int[] cost) {
        int n = nums.length;
        int[][] arr = new int[n][2];
        for (int i = 0; i < n; ++i) {
            arr[i] = new int[] {nums[i], cost[i]};
        }
        // 按 nums[i] 升序排列所有 (nums[i], cost[i])
        Arrays.sort(arr, (a, b) -> a[0] - b[0]);
        long[] f = new long[n + 1];
        long[] g = new long[n + 1];
        for (int i = 1; i <= n; ++i) {
            long a = arr[i - 1][0], b = arr[i - 1][1];
            // 计算加权前缀和 f 与权重前缀和 g
            f[i] = f[i - 1] + a * b;
            g[i] = g[i - 1] + b;
        }
        long ans = Long.MAX_VALUE;
        for (int i = 1; i <= n; ++i) {
            long a = arr[i - 1][0];
            // 分别 O(1) 计算左侧抬高与右侧降低的开销并更新最小值
            long l = a * g[i - 1] - f[i - 1];
            long r = f[n] - f[i] - a * (g[n] - g[i]);
            ans = Math.min(ans, l + r);
        }
        return ans;
    }
}