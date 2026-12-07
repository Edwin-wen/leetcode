// clang-format off
// ============================================================================
// 2299. 强密码检验器 II - 方法一：模拟 + 位运算
//
// 【题目描述】
// 如果一个密码满足以下所有条件，我们称它是一个 强 密码：
//
// - 它有至少 8 个字符。
//
// - 至少包含 一个小写英文 字母。
//
// - 至少包含 一个大写英文 字母。
//
// - 至少包含 一个数字 。
//
// - 至少包含 一个特殊字符 。特殊字符为："!@#$%^&*()-+" 中的一个。
//
// - 它 不 包含 2 个连续相同的字符（比方说 "aab" 不符合该条件，但是 "aba" 符合该条件）。
//
// 给你一个字符串 password ，如果它是一个 强 密码，返回 true，否则返回 false 。
//
// 示例 1：
//
// 输入：password = "IloveLe3tcode!"
// 输出：true
// 解释：密码满足所有的要求，所以我们返回 true 。
//
// 示例 2：
//
// 输入：password = "Me+You--IsMyDream"
// 输出：false
// 解释：密码不包含数字，且包含 2 个连续相同的字符。所以我们返回 false 。
//
// 示例 3：
//
// 输入：password = "1aB!"
// 输出：false
// 解释：密码不符合长度要求。所以我们返回 false 。
//
// 提示：
//
// - 1 <= password.length <= 100
//
// - password 包含字母，数字和 "!@#$%^&*()-+" 这些特殊字符。
//
// 【算法思路】
// 首先检查密码长度是否至少为 8，不足则直接返回 false。
// 随后单次遍历密码字符串：若当前字符与前一字符相同则返回 false；同时用 4 位二进制掩码 mask 的不同比特位分别记录是否出现过小写字母、大写字母、数字和特殊字符。
// 遍历结束后检查 mask == 15（即二进制 1111，四类字符全部出现）。
//
// 【图示推演】
// 以 password = 「IloveLe3tcode!」 为例（长度 14 >= 8）：
//   无相邻相同字符；
//   'I' 置大写位，'l' 置小写位，'3' 置数字位，'!' 置特殊字符位
//   遍历结束 mask = 0b1111 = 15 -> 返回 true。
//
// 【复杂度分析】
// 时间复杂度：O(n)，单次遍历密码字符串，其中 n 为密码长度。
// 空间复杂度：O(1)，仅使用整型掩码与常数变量。
// ============================================================================
// clang-format on

class Solution {
    public boolean strongPasswordCheckerII(String password) {
        // 长度不足 8 直接判定为弱密码
        if (password.length() < 8) {
            return false;
        }
        int mask = 0;
        for (int i = 0; i < password.length(); ++i) {
            char c = password.charAt(i);
            // 检查是否包含连续两个相同的字符
            if (i > 0 && c == password.charAt(i - 1)) {
                return false;
            }
            if (Character.isLowerCase(c)) {
                mask |= 1;
            } else if (Character.isUpperCase(c)) {
                mask |= 2;
            } else if (Character.isDigit(c)) {
                mask |= 4;
            } else {
                mask |= 8;
            }
        }
        // 掩码等于 15（0b1111）表示四类字符均已出现
        return mask == 15;
    }
}