// clang-format off
// ============================================================================
// 2605. 从两个数字数组里生成最小数字 - 方法三：位运算
// 【算法思路】
// 数字范围仅为 1~9，可用两个整型位掩码 mask1、mask2 的第 x 位分别表示数字 x 是否在对应数组中出现。
// 若按位与 mask = mask1 & mask2 非 0，说明存在公共数字，其最低位 1 对应的位置（尾随零个数）即为最小公共一位数。
// 否则分别取 mask1 和 mask2 的最低位 1 位置 a、b（即两数组最小值），返回 min(10*a + b, 10*b + a)。
// 【图示推演】
// nums1 = [4, 1, 3] -> mask1 = 0b00011010 (位 1,3,4)
// nums2 = [5, 7]    -> mask2 = 0b10100000 (位 5,7)
//   mask1 & mask2 = 0 (无公共数字)
//   ctz(mask1) = 1, ctz(mask2) = 5 -> min(15, 51) = 15
// 【复杂度分析】
// 时间复杂度：O(m + n)。
// 空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
public:
    int minNumber(vector<int>& nums1, vector<int>& nums2) {
        int mask1 = 0, mask2 = 0;
        // 将 nums1 中的数字压缩到位掩码 mask1 中
        for (int x : nums1) {
            mask1 |= 1 << x;
        }
        for (int x : nums2) {
            mask2 |= 1 << x;
        }
        // 按位与得到公共数字掩码，非零则取最低位 1 的位置
        int mask = mask1 & mask2;
        if (mask) {
            return __builtin_ctz(mask);
        }
        // 无公共数字时分别提取两掩码最低位 1 并拼接
        int a = __builtin_ctz(mask1);
        int b = __builtin_ctz(mask2);
        return min(a * 10 + b, b * 10 + a);
    }
};