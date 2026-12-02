// clang-format off
// ============================================================================
// 1829. 每个查询的最大异或值 - 方法二：前缀异或 + 掩码 O(1) 求解
//
// 【算法思路】
// 先计算全数组异或和 xs，并构造低 maximumBit 位全为 1 的掩码 mask = (1 << maximumBit) - 1。
// 由于数组元素均严格小于 2^maximumBit，xs 的有效位也在低 maximumBit 位内，
// 使 xs ^ k == mask 的最优解直接为 k = xs ^ mask。每次查询后令 xs ^= nums[n - 1 - i] 弹出末尾元素。
//
// 【图示推演】
// 示例: nums = [2, 3, 4, 7], maximumBit = 3, mask = 7 (0b111)
//   初始 xs = 2^3^4^7 = 2 -> k = 2^7 = 5, 删 7 后 xs = 5
//   xs = 5 -> k = 5^7 = 2, 删 4 后 xs = 1
//   xs = 1 -> k = 1^7 = 6, 删 3 后 xs = 2 -> k = 2^7 = 5。
//
// 【复杂度分析】
// 时间复杂度：O(n)，单次查询 O(1) 异或计算。
// 空间复杂度：O(1)，不计结果数组仅使用常数额外空间。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> getMaximumXor(vector<int>& nums, int maximumBit) {
        int xs = 0;
        for (int& x : nums) {
            xs ^= x;
        }
        // 构造低 maximumBit 位全为 1 的掩码
        int mask = (1 << maximumBit) - 1;
        int n = nums.size();
        vector<int> ans(n);
        for (int i = 0; i < n; ++i) {
            int x = nums[n - i - 1];
            // 直接与掩码异或得到最优 k
            int k = xs ^ mask;
            ans[i] = k;
            // 利用异或自反性移除当前末尾元素
            xs ^= x;
        }
        return ans;
    }
};