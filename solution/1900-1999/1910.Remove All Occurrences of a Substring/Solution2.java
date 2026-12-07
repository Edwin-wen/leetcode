// clang-format off
// ============================================================================
// 1910. 删除一个字符串中所有出现的给定子字符串 - 方法二：栈模拟
//
// 【题目描述】
// 给你两个字符串 s 和 part ，请你对 s 反复执行以下操作直到 所有 子字符串 part 都被删除：
//
// - 找到 s 中 最左边 的子字符串 part ，并将它从 s 中删除。
//
// 请你返回从 s 中删除所有 part 子字符串以后得到的剩余字符串。
//
// 一个 子字符串 是一个字符串中连续的字符序列。
//
// 示例 1：
//
// 输入：s = "daabcbaabcbc", part = "abc"
// 输出："dab"
// 解释：以下操作按顺序执行：
// - s = "daabcbaabcbc" ，删除下标从 2 开始的 "abc" ，得到 s = "dabaabcbc" 。
// - s = "dabaabcbc" ，删除下标从 4 开始的 "abc" ，得到 s = "dababc" 。
// - s = "dababc" ，删除下标从 3 开始的 "abc" ，得到 s = "dab" 。
// 此时 s 中不再含有子字符串 "abc" 。
//
// 示例 2：
//
// 输入：s = "axxxxyyyyb", part = "xy"
// 输出："ab"
// 解释：以下操作按顺序执行：
// - s = "axxxxyyyyb" ，删除下标从 4 开始的 "xy" ，得到 s = "axxxyyyb" 。
// - s = "axxxyyyb" ，删除下标从 3 开始的 "xy" ，得到 s = "axxyyb" 。
// - s = "axxyyb" ，删除下标从 2 开始的 "xy" ，得到 s = "axyb" 。
// - s = "axyb" ，删除下标从 1 开始的 "xy" ，得到 s = "ab" 。
// 此时 s 中不再含有子字符串 "xy" 。
//
// 提示：
//
// - 1 <= s.length <= 1000
//
// - 1 <= part.length <= 1000
//
// - s 和 part 只包小写英文字母。
//
// 【算法思路】
// 维护一个字符栈 st，从左到右依次将 s 的字符入栈。每次入栈后，若栈的长度 >= m 且栈顶末尾 m 个字符恰好等于 part，则将这 m 个字符一次性弹出。
// 由于栈中任意时刻都不含完整的 part，每次新凑出的 part 必然以当前入栈字符结尾，且是最左侧的一次出现，与题意完全等价。
//
// 【图示推演】
// 示例: s = 「daabcbaabcbc」, part = 「abc」 (m=3)
// 入栈 「daabc」 -> 末尾匹配 「abc」 弹出 -> st=「da」
// 继续入栈 「baabc」 -> 末尾匹配 「abc」 弹出 -> st=「daba」
// 继续入栈 「bc」 -> st=「dababc」 -> 末尾匹配弹出 -> 最终 st=「dab」
//
// 【复杂度分析】
// - 时间复杂度：O(n * m)，每个字符入栈出栈各至多一次，每次末尾比对 O(m)。
// - 空间复杂度：O(n)，栈最多存储 n 个字符。
// ============================================================================
// clang-format on

class Solution {
    public String removeOccurrences(String s, String part) {
        int m = part.length();
        StringBuilder st = new StringBuilder();
        for (int i = 0; i < s.length(); ++i) {
            st.append(s.charAt(i));
            // 判断 StringBuilder 末尾 m 个字符是否等于 part
            if (st.length() >= m && st.substring(st.length() - m).equals(part)) {
                // 截断末尾 m 个字符完成出栈
                st.setLength(st.length() - m);
            }
        }
        return st.toString();
    }
}
