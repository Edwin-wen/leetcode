// clang-format off
// ============================================================================
// 3816. 删除重复字符后的字典序最小字符串 - 方法一：单调栈
// 【题目描述】
// 给你一个字符串 s，它由小写英文字母组成。
//
// 你可以进行如下操作任意次（可能为零次）：
//
// - 选择当前字符串 s 中 至少出现两次 的任意一个字母并删除其中的一次出现。
//
// 返回可以通过这种方式形成的 字典序最小 的结果字符串。
//
// 如果字符串 a 的某个位置与字符串 b 不同，且 a 在该位置的字母比 b 对应位置的字母在字母表中更靠前，则 a 被认为是 字典序更小 的字符串。如果 a 的前 min(a.length, b.length) 个字符都与 b 相同，则较短的字符串字典序更小。
//
// 示例 1：
//
// 输入: s = "aaccb"
//
// 输出: "aacb"
//
// 解释:
//
// 可以形成字符串 "acb"、"aacb"、"accb" 和 "aaccb"。其中 "aacb" 是字典序最小的。
//
// 例如，可以选择字母 'c' 并删除它的第一次出现，得到 "aacb"。
//
// 示例 2：
//
// 输入: s = "z"
//
// 输出: "z"
//
// 解释:
//
// 无法进行任何操作。只能形成字符串 "z"。
//
// 提示：
//
// - 1 <= s.length <= 10^5
//
// - s 仅包含小写英文字母。
//
// 【算法思路】
// 题目允许删除任意出现至少两次的字符的一次出现，等价于每种字符至少保留一次，求能得到的字典序最小子序列。
// 先统计每个字符在 s 中的总出现次数 cnt；从左到右遍历字符 c，维护单调栈 stk：只要栈顶字符大于 c 且其剩余计数 cnt[top] > 1，就弹出栈顶并将计数减一。
// 遍历完成后，若栈尾字符的剩余计数仍大于 1（说明该字符在栈中重复且删去末尾可使串更短、字典序更小），继续弹出栈尾直到栈顶计数为 1。
// 【图示推演】
// 示例：s = 「aaccb」，初始 cnt = {'a':2, 'c':2, 'b':1}
//   读 'a': stk=[a]
//   读 'a': stk=[a, a]
//   读 'c': stk=[a, a, c]
//   读 'c': stk=[a, a, c, c]
//   读 'b': 栈顶 'c'>'b' 且 cnt['c']=2>1 -> 弹出 'c' (cnt['c']=1)；再次栈顶 'c' 计数为 1 停止 -> 压入 'b' 得 [a, a, c, b]
//   收尾检查：栈顶 'b' 的 cnt['b']=1 -> 结束，返回 「aacb」
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(n)，其中 n 为字符串 s 的长度。
// ============================================================================
// clang-format on

class Solution {
    public String lexSmallestAfterDeletion(String s) {
        int[] cnt = new int[26];
        int n = s.length();
        for (int i = 0; i < n; ++i) {
            // 预统计 26 个小写字母的出现次数
            ++cnt[s.charAt(i) - 'a'];
        }
        StringBuilder stk = new StringBuilder();
        for (int i = 0; i < n; ++i) {
            char c = s.charAt(i);
            // 栈顶大于当前字符且该字符还有多余出现时弹出栈顶
            while (stk.length() > 0 && stk.charAt(stk.length() - 1) > c
                && cnt[stk.charAt(stk.length() - 1) - 'a'] > 1) {
                --cnt[stk.charAt(stk.length() - 1) - 'a'];
                stk.setLength(stk.length() - 1);
            }
            stk.append(c);
        }
        // 清理栈尾计数仍大于 1 的多余重复字符
        while (cnt[stk.charAt(stk.length() - 1) - 'a'] > 1) {
            --cnt[stk.charAt(stk.length() - 1) - 'a'];
            stk.setLength(stk.length() - 1);
        }
        return stk.toString();
    }
}
