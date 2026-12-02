// clang-format off
// ============================================================================
// 2044. 统计按位或能得到最大值的子集数目 - 方法二：二进制枚举
// 【算法思路】
// 由于数组长度 n <= 16，可用整数 mask 的第 i 个二进制位表示是否选取 nums[i]，从而枚举 [0, 2^n - 1] 内的所有子集。
// 对每个 mask 计算子集按位或值 t，动态维护当前最大按位或值 mx 与出现次数 ans：若 t > mx 则更新 mx = t 并重置 ans = 1；若 t == mx 则 ans 加 1。
// 【图示推演】
// 示例：nums = [3, 1]（n = 2），枚举 mask = 1..3：
//   mask=01(选3): t=3 > mx=0 -> mx=3, ans=1
//   mask=10(选1): t=1 < mx=3 -> 忽略
//   mask=11(选3,1): t=3 == mx -> ans=2
// 最终返回 ans = 2。
// 【复杂度分析】
// 时间复杂度：O(n * 2^n)，共枚举 2^n 个掩码，每个掩码扫描 n 位。
// 空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
    public int countMaxOrSubsets(int[] nums) {
        int n = nums.length;
        int ans = 0;
        int mx = 0;
        // 枚举所有非空子集的二进制掩码 mask
        for (int mask = 1; mask < 1 << n; ++mask) {
            int t = 0;
            for (int i = 0; i < n; ++i) {
                if (((mask >> i) & 1) == 1) {
                    // 若第 i 位为 1，则将 nums[i] 纳入当前子集的按位或结果
                    t |= nums[i];
                }
            }
            // 维护全局最大按位或值 mx 及达到该最大值的子集数量
            if (mx < t) {
                mx = t;
                ans = 1;
            } else if (mx == t) {
                ++ans;
            }
        }
        return ans;
    }
}