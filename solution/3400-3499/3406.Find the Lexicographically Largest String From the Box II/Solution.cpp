// clang-format off
// ============================================================================
// 3406. 从盒子中找出字典序最大的字符串 II - 方法一：双指针求最大后缀
//
// 【题目描述】
// 给你一个字符串 word 和一个整数 numFriends。
//
// Alice 正在为她的 numFriends 位朋友组织一个游戏。游戏分为多个回合，在每一回合中：
//
// - word 被分割成 numFriends 个 非空 字符串，且该分割方式与之前的任意回合所采用的都 不完全相同 。
//
// - 所有分割出的字符串都会被放入一个盒子中。
//
// 在所有回合结束后，找出盒子中 字典序最大的 字符串。
//
// 字符串 a 的字典序 小于 字符串 b 的前提是：在两个字符串上第一处不同的位置上，a 的字母在字母表中的顺序早于 b 中对应的字母。
//
// 如果前 min(a.length, b.length) 个字符都相同，那么较短的字符串字典序更小。
//
// 示例 1：
//
// 输入: word = "dbca", numFriends = 2
//
// 输出: "dbc"
//
// 解释:
//
// 所有可能的分割方式为：
//
// - "d" 和 "bca"。
//
// - "db" 和 "ca"。
//
// - "dbc" 和 "a"。
//
// 示例 2：
//
// 输入: word = "gggg", numFriends = 4
//
// 输出: "g"
//
// 解释:
//
// 唯一可能的分割方式为："g", "g", "g", 和 "g"。
//
// 提示:
//
// - 1 <= word.length <= 2 * 10^5
//
// - word 仅由小写英文字母组成。
//
// - 1 <= numFriends <= word.length
//
// 【算法思路】
// 当 numFriends == 1 时无法切分，直接返回原串 word；否则任意合法分割子串的长度上限为 n - numFriends + 1。
// 盒子中字典序最大的子串必然是整串字典序最大后缀的前缀（截断至最大允许长度），因此先用双指针 O(n) 求出字典序最大后缀。
// 双指针维护当前最优起点 i 与候选起点 j，按公共前缀长度 k 推进；失配时直接跳过必劣区间，避免重复比较。
//
// 【图示推演】
// 示例: word = 「dbca」, numFriends = 2, 最大允许长度 = 4 - 2 + 1 = 3
// 求最大后缀 lastSubstring(「dbca」):
//   i=0('d'), j=1('b'), k=0 -> 'd' > 'b' -> j 跳到 2
//   i=0('d'), j=2('c'), k=0 -> 'd' > 'c' -> j 跳到 3
//   i=0('d'), j=3('a'), k=0 -> 'd' > 'a' -> j 跳到 4 结束，最大后缀 「dbca」
// 截取前 min(4, 3) = 3 个字符 -> 返回 「dbc」
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 是字符串 word 的长度，双指针各最多移动 n 次。
// 空间复杂度：O(1)（不计返回子串所需空间）。
// ============================================================================
// clang-format on

class Solution {
public:
    string answerString(string word, int numFriends) {
        // 只有 1 位朋友时无法分割，直接返回原串
        if (numFriends == 1) {
            return word;
        }
        // 双指针求出字典序最大后缀并截断至最大允许长度
        string s = lastSubstring(word);
        return s.substr(0, min(s.length(), word.length() - numFriends + 1));
    }

    string lastSubstring(string& s) {
        int n = s.size();
        int i = 0, j = 1, k = 0;
        // 比较后缀 s[i..] 与 s[j..] 的第 k 个字符
        while (j + k < n) {
            if (s[i + k] == s[j + k]) {
                ++k;
            // s[i+k] < s[j+k] 说明 [i, i+k] 均不如对应后缀，跳过并保持 i < j
            } else if (s[i + k] < s[j + k]) {
                i += k + 1;
                k = 0;
                if (i >= j) {
                    j = i + 1;
                }
            } else {
                // s[i+k] > s[j+k] 说明 [j, j+k] 均不更优，j 直接后移
                j += k + 1;
                k = 0;
            }
        }
        return s.substr(i);
    }
};