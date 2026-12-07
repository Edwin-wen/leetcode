// clang-format off
// ============================================================================
// 316. 去除重复字母 - 方法一：单调栈 + 最后出现下标
//
// 【题目描述】
// 给你一个字符串 s ，请你去除字符串中重复的字母，使得每个字母只出现一次。必须保留未删除字母的相对顺序。需保证 返回结果的字典序最小（要求不能打乱其他字符的相对位置）。
//
// 示例 1：
//
// 输入：s = "bcabc"
// 输出："abc"
//
// 示例 2：
//
// 输入：s = "cbacdcbc"
// 输出："acdb"
//
// 提示：
//
// - 1 <= s.length <= 10^4
//
// - s 由小写英文字母组成
//
// 注意：该题与 1081 https://leetcode.cn/problems/smallest-subsequence-of-distinct-characters 相同
//
// 【算法思路】
// 要求去重且保持原相对顺序，同时使结果字符串字典序最小。
// 先预处理出每个字母在 s 中最后一次出现的下标 last[c]。
// 从左到右扫描字符串，用单调递增栈维护当前最优前缀，并用集合或位掩码记录哪些字母已在栈中：
// 1. 若当前字母 c 已在栈中，直接跳过（保留更靠前位置的字母才能在已有最优结构下满足唯一性）；
// 2. 否则，在压入 c 前检查栈顶字符 top：如果 top > c 且 last[top] > i（说明 top 在后面还会再出现，现在弹掉以后还能补回），则不断弹出 top 并清除其在栈标记；
// 3. 将 c 入栈并标记已在栈中。
//
// 【图示推演】
// 示例：s = 「cbacdcbc」, last = {'a':2, 'b':6, 'c':7, 'd':4}
// i=0 'c': 栈=['c']
// i=1 'b': 'c'>'b' 且 last['c']=7>1 -> 弹'c', 压'b' -> 栈=['b']
// i=2 'a': 'b'>'a' 且 last['b']=6>2 -> 弹'b', 压'a' -> 栈=['a']
// i=3 'c': 栈=['a','c'];  i=4 'd': 栈=['a','c','d'];  i=5 'c' 已在栈跳过
// i=6 'b': 'd'>'b' 但 last['d']=4<6 不能弹 -> 压'b' -> 栈=['a','c','d','b'] -> 「acdb」
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个字符至多入栈、出栈各一次，n 为字符串长度。
// - 空间复杂度：O(|Σ|)，|Σ| = 26，栈及辅助状态数组规模不超过字符集大小。
// ============================================================================
// clang-format on

class Solution {
    public String removeDuplicateLetters(String s) {
        int n = s.length();
        int[] last = new int[26];
        for (int i = 0; i < n; ++i) {
            // 记录每个字母最后出现索引，用于判断栈顶能否安全弹出
            last[s.charAt(i) - 'a'] = i;
        }
        Deque<Character> stk = new ArrayDeque<>();
        int mask = 0;
        for (int i = 0; i < n; ++i) {
            char c = s.charAt(i);
            // 利用整型位掩码判断字母是否已在栈内
            if (((mask >> (c - 'a')) & 1) == 1) {
                continue;
            }
            // 栈顶大于当前字符且后面仍有该字符时弹出栈顶
            while (!stk.isEmpty() && stk.peek() > c && last[stk.peek() - 'a'] > i) {
                mask ^= 1 << (stk.pop() - 'a');
            }
            stk.push(c);
            mask |= 1 << (c - 'a');
        }
        StringBuilder ans = new StringBuilder();
        for (char c : stk) {
            ans.append(c);
        }
        return ans.reverse().toString();
    }
}