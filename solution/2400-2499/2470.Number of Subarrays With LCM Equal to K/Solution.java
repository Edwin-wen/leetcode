// clang-format off
// ============================================================================
// 2470. 最小公倍数等于 K 的子数组数目 - 方法一：枚举 + 剪枝
// 【算法思路】
// 枚举每个下标 i 作为子数组左端点，向右扩展右端点 j 并维护当前子数组的最小公倍数 a。
// 若当前元素 nums[j] 不能整除 k，则包含它的任何更长子数组的最小公倍数都不可能等于 k，直接 break 剪枝，同时也保证了运行中的最小公倍数始终整除 k 而不会溢出。
// 每当更新后的最小公倍数 a 等于 k 时，将答案加一。
// 【图示推演】
// 示例: nums = [3, 6, 2, 7, 1], k = 6
// i=0: [3](lcm=3) -> [3,6](lcm=6, +1) -> [3,6,2](lcm=6, +1) -> 遇 7 不整除 6, break
// i=1: [6](lcm=6, +1) -> [6,2](lcm=6, +1) -> 遇 7, break
// i=2: [2](lcm=2) -> 遇 7, break
// i=3: 遇 7, break; i=4: [1](lcm=1)
// 总计 4 个合法子数组。
// 【复杂度分析】
// 时间复杂度：O(n^2 * log k)，其中 n 为数组长度，每次求最小公倍数耗时 O(log k)。
// 空间复杂度：O(1)，仅使用常数个辅助变量。
// ============================================================================
// clang-format on

class Solution {
    public int subarrayLCM(int[] nums, int k) {
        int ans = 0;
        for (int i = 0; i < nums.length; ++i) {
            int a = 1;
            for (int j = i; j < nums.length; ++j) {
                // 剪枝：若 nums[j] 不能整除 k，则无需继续向右扩展
                if (k % nums[j] != 0) {
                    break;
                }
                // 更新子数组 [i, j] 的最小公倍数（先除后乘防溢出）
                a = lcm(a, nums[j]);
                // LCM 恰好等于 k 时答案加一
                if (a == k) {
                    ++ans;
                }
            }
        }
        return ans;
    }

    private int lcm(int a, int b) {
        return a / gcd(a, b) * b;
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}
