// clang-format off
// ============================================================================
// 3698. 分割数组得到最小绝对差 - 方法一：前缀和 + 双数组记录单调性
//
// 【算法思路】
// 1. 预处理前缀和数组 s，使得 s[i] 表示 nums[0..i] 的元素和；同时预处理布尔数组 f，f[i] 表示前缀 nums[0..i] 是否严格递增。
// 2. 从右向左预处理布尔数组 g，g[i] 表示后缀 nums[i..n-1] 是否严格递减。
// 3. 枚举所有合法分割点 i ∈ [0, n - 2]：当且仅当 f[i] 与 g[i + 1] 同时为真时，左右两段和分别为 s[i] 与 s[n - 1] - s[i]，更新 |s1 - s2| 的最小值；若无合法分割点则返回 -1。
//
// 【图示推演】
// 示例: nums = [1, 2, 4, 3]
//   前缀和 s = [1, 3, 7, 10]
//   前缀严格递增 f = [T, T, T, F]
//   后缀严格递减 g = [F, F, T, T]
//   枚举分割点 i:
//     i=0: f[0]=T, g[1]=F -> 无效
//     i=1: f[1]=T, g[2]=T -> |3 - 7| = 4 -> ans = 4
//     i=2: f[2]=T, g[3]=T -> |7 - 3| = 4 -> ans = 4
//   返回 4
//
// 【复杂度分析】
// 时间复杂度：O(n)，三次线性遍历分别完成前缀、后缀预处理与枚举分割点。
// 空间复杂度：O(n)，用于存储前缀和数组 s 与单调性标记数组 f、g。
// ============================================================================
// clang-format on

class Solution {
    public long splitArray(int[] nums) {
        int n = nums.length;
        long[] s = new long[n];
        s[0] = nums[0];
        boolean[] f = new boolean[n];
        Arrays.fill(f, true);
        boolean[] g = new boolean[n];
        Arrays.fill(g, true);
        // 从左向右计算前缀和并判断前缀是否严格递增
        for (int i = 1; i < n; ++i) {
            s[i] = s[i - 1] + nums[i];
            f[i] = f[i - 1];
            if (nums[i] <= nums[i - 1]) {
                f[i] = false;
            }
        }
        // 从右向左判断后缀是否严格递减
        for (int i = n - 2; i >= 0; --i) {
            g[i] = g[i + 1];
            if (nums[i] <= nums[i + 1]) {
                g[i] = false;
            }
        }
        final long inf = Long.MAX_VALUE;
        long ans = inf;
        for (int i = 0; i < n - 1; ++i) {
            // 枚举合法分割点，更新左右两段和的最小绝对差
            if (f[i] && g[i + 1]) {
                long s1 = s[i];
                long s2 = s[n - 1] - s[i];
                ans = Math.min(ans, Math.abs(s1 - s2));
            }
        }
        return ans < inf ? ans : -1;
    }
}
