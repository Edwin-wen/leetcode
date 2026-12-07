// clang-format off
// ============================================================================
// 3406. 从盒子中找出字典序最大的字符串 II - 方法一：双指针求最大后缀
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