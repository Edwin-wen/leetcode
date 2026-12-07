// clang-format off
// ============================================================================
// 345. 反转字符串中的元音字母 - 方法一：双指针
//
// 【题目描述】
// 给你一个字符串 s ，仅反转字符串中的所有元音字母，并返回结果字符串。
//
// 元音字母包括 'a'、'e'、'i'、'o'、'u'，且可能以大小写两种形式出现不止一次。
//
// 示例 1：
//
// 输入：s = "IceCreAm"
//
// 输出："AceCreIm"
//
// 解释：
//
// s 中的元音是 ['I', 'e', 'e', 'A']。反转这些元音，s 变为 "AceCreIm".
//
// 示例 2：
//
// 输入：s = "leetcode"
//
// 输出："leotcede"
//
// 提示：
//
// - 1 <= s.length <= 3 * 10^5
//
// - s 由 可打印的 ASCII 字符组成
//
// 【算法思路】
// 将大小写元音字母「aeiouAEIOU」存入查找表（布尔数组、哈希集合或字符串）。
// 设置左右双指针 i = 0 和 j = n - 1 相向移动：i 跳过所有非元音字符，j 也跳过所有非元音字符；若此时仍有 i < j，则交换 s[i] 与 s[j] 并各自向内移动一步，直到双指针相遇。
//
// 【图示推演】
// 以 s = 「IceCreAm」 为例：
//   初始: i=0('I'), j=7('m')->左移至6('A') -> 交换 I 与 A -> 「AceCreIm」
//   下轮: i=1('c')->2('e'), j=5('e') -> 交换 e 与 e -> 「AceCreIm」
//   下轮: i=3('e'), j=4('r')->3('e'), 相遇结束
//
// 【复杂度分析】
// 时间复杂度：O(n)，双指针各自单向扫描总计不超过 n 步。
// 空间复杂度：O(|Σ|) 或 O(n)（取决于语言是否需转为可变字符数组）。
// ============================================================================
// clang-format on

class Solution {
    public String reverseVowels(String s) {
        boolean[] vowels = new boolean[128];
        // 建立大小为 128 的 ASCII 元音布尔标记表
        for (char c : "aeiouAEIOU".toCharArray()) {
            vowels[c] = true;
        }
        char[] cs = s.toCharArray();
        int i = 0, j = cs.length - 1;
        while (i < j) {
            // 左指针向右寻找下一个元音字母
            while (i < j && !vowels[cs[i]]) {
                ++i;
            }
            // 右指针向左寻找上一个元音字母
            while (i < j && !vowels[cs[j]]) {
                --j;
            }
            if (i < j) {
                // 交换找到的一对元音字母
                char t = cs[i];
                cs[i] = cs[j];
                cs[j] = t;
                ++i;
                --j;
            }
        }
        return String.valueOf(cs);
    }
}