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
    public int minNumber(int[] nums1, int[] nums2) {
        int mask1 = 0, mask2 = 0;
        for (int x : nums1) {
            // 将数组元素映射到位掩码对应二进制位
            mask1 |= 1 << x;
        }
        for (int x : nums2) {
            mask2 |= 1 << x;
        }
        int mask = mask1 & mask2;
        // 存在公共位时，返回最低位 1 的索引
        if (mask != 0) {
            return Integer.numberOfTrailingZeros(mask);
        }
        // 无公共位时提取两数组最小值并拼接
        int a = Integer.numberOfTrailingZeros(mask1);
        int b = Integer.numberOfTrailingZeros(mask2);
        return Math.min(a * 10 + b, b * 10 + a);
    }
}