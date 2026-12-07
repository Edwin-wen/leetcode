// clang-format off
// ============================================================================
// 3825. 按位与结果非零的最长上升子序列 - 方法一：枚举 + 最长递增子序列
//
// 【算法思路】
// 子序列所有元素的按位与结果非零，等价于存在至少一个二进制位 i，使得子序列中每个数在该位上均为 1。
// 因此枚举最高有效位以内的每一位 i（0 <= i < bit_length(max(nums))），筛选出第 i 位为 1 的所有元素保持原顺序组成数组 arr，并在 arr 上使用「贪心 + 二分查找」求最长严格递增子序列（LIS）的长度，取所有位的最大值即为答案。
//
// 【图示推演】
// 以 nums = [5, 4, 7] (二进制: 101, 100, 111) 为例：
//   i=0 (末位为1): 筛出 [5, 7]    -> LIS 长度 = 2
//   i=1 (次位为1): 筛出 [7]       -> LIS 长度 = 1
//   i=2 (高位为1): 筛出 [5, 4, 7] -> LIS 长度 = 2 ([5,7] 或 [4,7])
//   取各二进制位最大值 -> 答案 = 2。
//
// 【复杂度分析】
// - 时间复杂度：O(n log n * log M)，其中 n 为数组长度，M = max(nums)，最多枚举 O(log M) 个二进制位，每次求 LIS 耗时 O(n log n)。
// - 空间复杂度：O(n)，用于存储筛选后的子数组与 LIS 贪心数组 g。
// ============================================================================
// clang-format on

class Solution {
public:
    int longestSubsequence(vector<int>& nums) {
        auto lis = [&](const vector<int>& arr) {
            vector<int> g;
            for (int x : arr) {
                // 二分查找 g 中首个 >= x 的位置，维护各长度递增子序列的最小结尾
                auto it = lower_bound(g.begin(), g.end(), x);
                if (it == g.end()) {
                    g.push_back(x);
                } else {
                    *it = x;
                }
            }
            return (int) g.size();
        };

        int ans = 0;
        int mx = ranges::max(nums);
        int m = mx == 0 ? 0 : 32 - __builtin_clz(mx);

        // 枚举二进制位 i，筛出该位为 1 的元素后求 LIS
        for (int i = 0; i < m; ++i) {
            vector<int> arr;
            ranges::copy_if(nums, back_inserter(arr), [&](int x) {
                return (x >> i) & 1;
            });
            // 用当前二进制位对应的最长严格递增子序列长度更新答案
            ans = max(ans, lis(arr));
        }

        return ans;
    }
};
