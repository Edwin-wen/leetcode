// clang-format off
// ============================================================================
// 2145. 统计隐藏数组数目 - 方法一：前缀和
// 【算法思路】
// 差分数组 differences 唯一决定了隐藏数组的相对起伏形状，确定首项 hidden[0] 即可确定整个数组。
// 不妨设相对首项为 0，遍历 differences 计算前缀和并记录最小值 mi 与最大值 mx；则整个数组的极差为 mx - mi，合法首项的取值区间长度为 (upper - lower) - (mx - mi) + 1，若小于 0 则返回 0。
// 【图示推演】
// 以 differences = [1, -3, 4], lower = 1, upper = 6 为例：
//   相对序列 (首项 0): [0, 1, -2, 2] -> mi = -2, mx = 2, 极差 = 4
//   可用范围跨度 upper - lower = 5 -> 合法方案数 = 5 - 4 + 1 = 2
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(1)，其中 n 为数组 differences 的长度。
// ============================================================================
// clang-format on

class Solution {
    public int numberOfArrays(int[] differences, int lower, int upper) {
        long x = 0, mi = 0, mx = 0;
        for (int d : differences) {
            // 累加差分值计算相对前缀和，并维护最小值 mi 与最大值 mx
            x += d;
            mi = Math.min(mi, x);
            mx = Math.max(mx, x);
        }
        // 根据极差与目标区间宽度计算合法首项个数
        return (int) Math.max(upper - lower - (mx - mi) + 1, 0);
    }
}
