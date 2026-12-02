// clang-format off
// ============================================================================
// 2309. 兼具大小写的最好英文字母 - 方法二：位运算（空间优化）
// 【算法思路】
// 使用两个 32 位整数 mask1 与 mask2 分别以二进制位记录 s 中出现过的小写字母和大写字母。
// 计算 mask = mask1 & mask2，其第 i 位为 1 当且仅当第 i 个字母的大小写均出现过。
// 若 mask 不为 0，提取其最高位 1 的下标并加上 'A' 即可直接得到最大的兼具大小写字母。
// 【图示推演】
// s = 「lEeTcOdE」
// mask1(小写): e(第4位), l(11), c(2), d(3) 置 1
// mask2(大写): E(第4位), T(19), O(14) 置 1
// mask = mask1 & mask2 -> 仅第 4 位为 1 -> 最高位下标 4 -> 'A'+4 = 「E」
// 【复杂度分析】
// 时间复杂度：O(n)，单次遍历字符串更新两个位掩码。
// 空间复杂度：O(1)，仅使用常数个整型变量。
// ============================================================================
// clang-format on

class Solution {
    public String greatestLetter(String s) {
        int mask1 = 0, mask2 = 0;
        for (int i = 0; i < s.length(); ++i) {
            char c = s.charAt(i);
            if (Character.isLowerCase(c)) {
                // 用位掩码 mask1 记录小写字母，mask2 记录大写字母
                mask1 |= 1 << (c - 'a');
            } else {
                mask2 |= 1 << (c - 'A');
            }
        }
        // 按位与得到大小写同时出现的字母掩码
        int mask = mask1 & mask2;
        // 通过前导零个数计算最高位 1 的位置并转为大写字母
        return mask > 0 ? String.valueOf((char) (31 - Integer.numberOfLeadingZeros(mask) + 'A'))
                        : "";
    }
}