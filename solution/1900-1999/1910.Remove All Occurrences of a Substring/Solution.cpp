// clang-format off
// ============================================================================
// 1910. 删除一个字符串中所有出现的给定子字符串 - 方法一：循环查找替换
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
// 由于删除最左侧的 part 后，其左右残留字符拼接起来可能产生新的 part，因此不能只扫描一遍。
// 在循环中反复查找 s 中最左侧出现的 part 并将其删除（替换为空串），直到 s 中不再包含 part 为止。
//
// 【图示推演】
// 示例: s = 「daabcbaabcbc」, part = 「abc」
// 第 1 轮删除最左 「abc」 -> 「dabaabcbc」
// 第 2 轮删除最左 「abc」 -> 「dababc」
// 第 3 轮删除最左 「abc」 -> 「dab」 (不含 「abc」，结束)
//
// 【复杂度分析】
// - 时间复杂度：O(n^2 / m * m) = O(n^2)，其中 n、m 分别为 s 与 part 的长度。
// - 空间复杂度：O(n)，字符串替换产生的新串空间。
// ============================================================================
// clang-format on

class Solution {
public:
    string removeOccurrences(string s, string part) {
        int m = part.size();
        // 只要 s 中仍包含 part，就持续删除最左侧的匹配
        while (s.find(part) != -1) {
            // 从最左侧出现位置删除长度为 m 的子串
            s = s.erase(s.find(part), m);
        }
        return s;
    }
};