// clang-format off
// ============================================================================
// 1794. 统计距离最小的子串对个数 - 方法一：贪心 + 哈希表
//
// 【算法思路】
// 要使 firstString[i..j] == secondString[a..b] 且 j - a 最小，可以将相等子串收缩为单个字符：
// 即只取长度为 1 的公共字符，令 i = j 尽可能靠左、a = b 尽可能靠右，此时 j - a 必然最小。
// 先用数组或哈希表 last 记录 secondString 中每个字符最后一次出现的位置（存下标加 1 便于判空），
// 再从左到右遍历 firstString，对每个在 secondString 中出现过的字符计算差值 t = i - last[c]，维护最小差值 mi 及其出现次数 ans。
//
// 【图示推演】
// 示例: firstString = 「abcd」, secondString = 「bccda」
// 记录 secondString 末次出现位置(1-based): a->5, b->1, c->3, d->4
// 遍历 firstString:
//   i=0 ('a'): j=5, t = 0 - 5 = -5 -> 更新 mi=-5, ans=1
//   i=1 ('b'): j=1, t = 1 - 1 =  0 > mi
//   i=2 ('c'): j=3, t = 2 - 3 = -1 > mi
//   i=3 ('d'): j=4, t = 3 - 4 = -1 > mi
// 最终返回 ans = 1。
//
// 【复杂度分析】
// 时间复杂度：O(m + n)，分别线性遍历两个字符串。
// 空间复杂度：O(C)，字符集大小 C = 26。
// ============================================================================
// clang-format on

class Solution {
    public int countQuadruples(String firstString, String secondString) {
        int[] last = new int[26];
        for (int i = 0; i < secondString.length(); ++i) {
            // 记录 secondString 中每个字符最后一次出现的 1-based 下标
            last[secondString.charAt(i) - 'a'] = i + 1;
        }
        int ans = 0, mi = 1 << 30;
        for (int i = 0; i < firstString.length(); ++i) {
            // 查询当前字符在 secondString 中的最右位置
            int j = last[firstString.charAt(i) - 'a'];
            if (j > 0) {
                int t = i - j;
                // 发现更小差值，重置最小差并计数为 1
                if (mi > t) {
                    mi = t;
                    ans = 1;
                // 差值等于当前最小值，累加合法四元组个数
                } else if (mi == t) {
                    ++ans;
                }
            }
        }
        return ans;
    }
}