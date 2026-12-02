// clang-format off
// ============================================================================
// 1684. 统计一致字符串的数目 - 方法二：位运算
//
// 【算法思路】
// 由于仅包含 26 个小写字母，可用一个 32 位整数的二进制位掩码表示字符串中出现的字符集合。
// 先计算 allowed 的掩码 mask，再对每个单词 w 计算掩码 f(w)；若 (mask | f(w)) == mask，说明 w 的字符集是 allowed 的子集，答案加一。
//
// 【图示推演】
// 以 allowed = 「ab」 为例，mask = 0b11：
//   「ad」 -> f=0b1001，mask|f = 0b1011 != 0b11 (不一致)
//   「aaab」 -> f=0b11，mask|f = 0b11 == 0b11 (一致，+1)
//   「baa」 -> f=0b11，mask|f = 0b11 == 0b11 (一致，+1)
//
// 【复杂度分析】
// 时间复杂度：O(m)，遍历所有字符构造位掩码。
// 空间复杂度：O(1)，仅使用常数个整型变量。
// ============================================================================
// clang-format on

class Solution {
    public int countConsistentStrings(String allowed, String[] words) {
        // 计算 allowed 的字符位掩码
        int mask = f(allowed);
        int ans = 0;
        for (String w : words) {
            // 若按位或后掩码不变则该单词一致
            if ((mask | f(w)) == mask) {
                ++ans;
            }
        }
        return ans;
    }

    private int f(String w) {
        int mask = 0;
        for (int i = 0; i < w.length(); ++i) {
            // 将每个字母对应的二进制位置 1
            mask |= 1 << (w.charAt(i) - 'a');
        }
        return mask;
    }
}