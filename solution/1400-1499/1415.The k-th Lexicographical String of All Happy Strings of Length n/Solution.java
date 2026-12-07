// clang-format off
// ============================================================================
// 1415. 长度为 n 的开心字符串中字典序第 k 小的字符串 - 方法一：DFS
// 【题目描述】
// 一个 「开心字符串」定义为：
//
// - 仅包含小写字母 ['a', 'b', 'c'].
//
// - 对所有在 1 到 s.length - 1 之间的 i ，满足 s[i] != s[i + 1] （字符串的下标从 1 开始）。
//
// 比方说，字符串 "abc"，"ac"，"b" 和 "abcbabcbcb" 都是开心字符串，但是 "aa"，"baa" 和 "ababbc" 都不是开心字符串。
//
// 给你两个整数 n 和 k ，你需要将长度为 n 的所有开心字符串按字典序排序。
//
// 请你返回排序后的第 k 个开心字符串，如果长度为 n 的开心字符串少于 k 个，那么请你返回 空字符串 。
//
// 示例 1：
//
// 输入：n = 1, k = 3
// 输出："c"
// 解释：列表 ["a", "b", "c"] 包含了所有长度为 1 的开心字符串。按照字典序排序后第三个字符串为 "c" 。
//
// 示例 2：
//
// 输入：n = 1, k = 4
// 输出：""
// 解释：长度为 1 的开心字符串只有 3 个。
//
// 示例 3：
//
// 输入：n = 3, k = 9
// 输出："cab"
// 解释：长度为 3 的开心字符串总共有 12 个 ["aba", "abc", "aca", "acb", "bab", "bac", "bca", "bcb", "cab", "cac", "cba", "cbc"] 。第 9 个字符串为 "cab"
//
// 示例 4：
//
// 输入：n = 2, k = 7
// 输出：""
//
// 示例 5：
//
// 输入：n = 10, k = 100
// 输出："abacbabacb"
//
// 提示：
//
// - 1 <= n <= 10
//
// - 1 <= k <= 100
//
// 【算法思路】
// 按 「a」、「b」、「c」 的字典序进行深度优先搜索，每次仅追加与当前串尾不同的字符，从而按字典序依次生成所有长度为 n 的开心字符串。
// 当已收集的结果数达到 k 时立即剪枝返回；搜索结束后若总数不足 k 返回空串，否则返回第 k - 1 个字符串。
// 【图示推演】
// 以 n = 3, k = 9 为例：
// a 开头：aba, abc, aca, acb（4 个）
// b 开头：bab, bac, bca, bcb（4 个，累计 8 个）
// c 开头：第 1 个为 cab（第 9 个），达到 k=9 剪枝返回 「cab」
// 【复杂度分析】
// 时间复杂度：O(n * min(k, 3 * 2^(n-1)))；空间复杂度：O(n * k)。
// ============================================================================
// clang-format on

class Solution {
    private List<String> ans = new ArrayList<>();
    private StringBuilder s = new StringBuilder();
    private int n, k;

    public String getHappyString(int n, int k) {
        this.n = n;
        this.k = k;
        dfs();
        return ans.size() < k ? "" : ans.get(k - 1);
    }

    private void dfs() {
        // 长度达到 n，收集一个合法开心字符串
        if (s.length() == n) {
            ans.add(s.toString());
            return;
        }
        // 已收集满 k 个时剪枝提前返回
        if (ans.size() >= k) {
            return;
        }
        for (char c : "abc".toCharArray()) {
            // 保证相邻字符不同，按字典序递归回溯
            if (s.isEmpty() || s.charAt(s.length() - 1) != c) {
                s.append(c);
                dfs();
                s.deleteCharAt(s.length() - 1);
            }
        }
    }
}
