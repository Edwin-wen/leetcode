// clang-format off
// ============================================================================
// 2810. 故障键盘 - 方法一：模拟
//
// 【算法思路】
// 维护一个可变字符序列 t 模拟当前屏幕上的文本。
// 顺序遍历字符串 s 的每个字符 c：若 c == 'i'，则反转当前序列 t；否则将 c 追加到 t 末尾。
// 遍历结束后将 t 转为字符串返回即可。
//
// 【图示推演】
// s = 「string」
// 's' -> 「s」 | 't' -> 「st」 | 'r' -> 「str」
// 'i' -> 反转得 「rts」
// 'n' -> 「rtsn」 | 'g' -> 「rtsng」
// 最终返回 「rtsng」
//
// 【复杂度分析】
// 时间复杂度 O(n^2)，空间复杂度 O(n)，其中 n 为字符串 s 的长度。
// ============================================================================
// clang-format on

class Solution {
    public String finalString(String s) {
        StringBuilder t = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (c == 'i') {
                // 遇到故障键 'i' 时反转当前屏幕文本
                t.reverse();
            } else {
                // 其余字符正常追加到末尾
                t.append(c);
            }
        }
        return t.toString();
    }
}