// clang-format off
// ============================================================================
// 2559. 统计范围内的元音字符串数 - 方法二：前缀和
//
// 【题目描述】
// 给你一个下标从 0 开始的字符串数组 words 以及一个二维整数数组 queries 。
//
// 每个查询 queries[i] = [l_i, r_i] 会要求我们统计在 words 中下标在 l_i 到 r_i 范围内（包含 这两个值）并且以元音开头和结尾的字符串的数目。
//
// 返回一个整数数组，其中数组的第 i 个元素对应第 i 个查询的答案。
//
// 注意：元音字母是 'a'、'e'、'i'、'o' 和 'u' 。
//
// 示例 1：
//
// 输入：words = ["aba","bcb","ece","aa","e"], queries = [[0,2],[1,4],[1,1]]
// 输出：[2,3,0]
// 解释：以元音开头和结尾的字符串是 "aba"、"ece"、"aa" 和 "e" 。
// 查询 [0,2] 结果为 2（字符串 "aba" 和 "ece"）。
// 查询 [1,4] 结果为 3（字符串 "ece"、"aa"、"e"）。
// 查询 [1,1] 结果为 0 。
// 返回结果 [2,3,0] 。
//
// 示例 2：
//
// 输入：words = ["a","e","i"], queries = [[0,2],[0,1],[2,2]]
// 输出：[3,2,1]
// 解释：每个字符串都满足这一条件，所以返回 [3,2,1] 。
//
// 提示：
//
// - 1 <= words.length <= 10^5
//
// - 1 <= words[i].length <= 40
//
// - words[i] 仅由小写英文字母组成
//
// - sum(words[i].length) <= 3 * 10^5
//
// - 1 <= queries.length <= 10^5
//
// - 0 <= queries[j][0] <= queries[j][1] < words.length
//
// 【算法思路】
// 将每个字符串是否首尾均为元音映射为 0 或 1，构建长度为 n + 1 的前缀和数组 s：
// s[i] 表示前 i 个字符串中满足条件的数量（s[0] = 0）。
// 预处理完成后，任意区间查询 [l, r] 的答案均可直接通过 s[r + 1] - s[l] 在 O(1) 时间内得到。
//
// 【图示推演】
// 以 words = [「aba」, 「bcb」, 「ece」, 「aa」, 「e」] 为例：
//   0/1 标记：[1, 0, 1, 1, 1]
//   前缀和 s：[0, 1, 1, 2, 3, 4]
//   查询 [0, 2] -> s[3] - s[0] = 2 - 0 = 2
//   查询 [1, 4] -> s[5] - s[1] = 4 - 1 = 3。
//
// 【复杂度分析】
// 时间复杂度：O(n + m)，预处理前缀和 O(n)，每次查询 O(1)。
// 空间复杂度：O(n)，前缀和数组 s 占用 O(n) 空间。
// ============================================================================
// clang-format on

class Solution {
    public int[] vowelStrings(String[] words, int[][] queries) {
        Set<Character> vowels = Set.of('a', 'e', 'i', 'o', 'u');
        int n = words.length;
        int[] s = new int[n + 1];
        for (int i = 0; i < n; ++i) {
            char a = words[i].charAt(0), b = words[i].charAt(words[i].length() - 1);
            // 预处理前缀和 s[i+1]，统计前 i+1 个单词中合法串的数量
            s[i + 1] = s[i] + (vowels.contains(a) && vowels.contains(b) ? 1 : 0);
        }
        int m = queries.length;
        int[] ans = new int[m];
        for (int i = 0; i < m; ++i) {
            int l = queries[i][0], r = queries[i][1];
            // 通过前缀和相减在 O(1) 时间内求得区间答案
            ans[i] = s[r + 1] - s[l];
        }
        // 返回所有查询结果数组
        return ans;
    }
}