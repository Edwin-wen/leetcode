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
    public String answerString(String word, int numFriends) {
        // 只有 1 位朋友时无法分割，直接返回原串
        if (numFriends == 1) {
            return word;
        }
        // 双指针求出字典序最大后缀并截断至最大允许长度
        String s = lastSubstring(word);
        return s.substring(0, Math.min(s.length(), word.length() - numFriends + 1));
    }

    public String lastSubstring(String s) {
        int n = s.length();
        int i = 0, j = 1, k = 0;
        while (j + k < n) {
            // 计算当前公共前缀末尾字符的差值
            int d = s.charAt(i + k) - s.charAt(j + k);
            if (d == 0) {
                ++k;
            } else if (d < 0) {
                // i 所在后缀更小，跳过 [i, i+k] 并保证 j > i
                i += k + 1;
                k = 0;
                if (i >= j) {
                    j = i + 1;
                }
            } else {
                // j 所在后缀更小，跳过 [j, j+k]
                j += k + 1;
                k = 0;
            }
        }
        return s.substring(i);
    }
}