// clang-format off
// ============================================================================
// 3566. 等积子集的划分方案 - 方法一：二进制枚举
// 【算法思路】
// 数组长度 n <= 12，所有将元素划分为两个互补子集的方案数仅为 2^n <= 4096，可以直接二进制状态枚举。
// 枚举掩码 i ∈ [0, 2^n - 1]：第 j 位为 1 的元素累乘到 x，为 0 的元素累乘到 y（若任一侧乘积超过 target 可提前剪枝跳出）。
// 若某次枚举结束后满足 x == target 且 y == target，则存在合法划分，返回 true；否则全部枚举完返回 false。
// 【图示推演】
// 以 nums = [3, 1, 6, 8, 4], target = 24 为例：
// 1. 枚举掩码 i = (01001)_2（选中下标 0 和 3）：
//    子集1（位为 1）：[3, 8] -> x = 3 * 8 = 24
//    子集2（位为 0）：[1, 6, 4] -> y = 1 * 6 * 4 = 24
// 2. 两侧乘积均等于 target = 24 -> 返回 true
// 【复杂度分析】
// 时间复杂度：O(n * 2^n)，其中 n <= 12。
// 空间复杂度：O(1)，仅使用常数额外变量。
// ============================================================================
// clang-format on

class Solution {
public:
    bool checkEqualPartitions(vector<int>& nums, long long target) {
        int n = nums.size();
        // 二进制枚举所有 2^n 种二子集划分方案
        for (int i = 0; i < 1 << n; ++i) {
            long long x = 1, y = 1;
            for (int j = 0; j < n; ++j) {
                // 按掩码第 j 位将 nums[j] 分别累乘到子集乘积 x 或 y
                if ((i >> j & 1) == 1) {
                    x *= nums[j];
                } else {
                    y *= nums[j];
                }
                // 乘积已超过 target 时提前剪枝跳出
                if (x > target || y > target) {
                    break;
                }
            }
            // 两子集乘积均等于 target 即找到合法划分
            if (x == target && y == target) {
                return true;
            }
        }
        return false;
    }
};