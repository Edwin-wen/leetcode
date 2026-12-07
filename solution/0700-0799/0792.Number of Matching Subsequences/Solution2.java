// clang-format off
// ============================================================================
// 792. 匹配子序列的单词数 - 方法二：分桶（下标指针优化）
// 【题目描述】
// 给定字符串 s 和字符串数组 words, 返回 words[i] 中是s的子序列的单词个数 。
//
// 字符串的 子序列 是从原始字符串中生成的新字符串，可以从中删去一些字符(可以是none)，而不改变其余字符的相对顺序。
//
// - 例如， “ace” 是 “abcde” 的子序列。
//
// 示例 1:
//
// 输入: s = "abcde", words = ["a","bb","acd","ace"]
// 输出: 3
// 解释: 有三个是 s 的子序列的单词: "a", "acd", "ace"。
//
// Example 2:
//
// 输入: s = "dsahjpjauf", words = ["ahjpjau","ja","ahbwzgqnuk","tnmlanowax"]
// 输出: 2
//
// 提示:
//
// - 1 <= s.length <= 5 * 10^4
//
// - 1 <= words.length <= 5000
//
// - 1 <= words[i].length <= 50
//
// - words[i]和 s 都只由小写字母组成。
//
// 【算法思路】
// 方法一每次推进匹配时都要切片生成新的后缀字符串，带来额外的时间和内存分配开销。
// 优化为在 26 个桶中只存储二元组 (i, j)，表示第 i 个单词当前等待匹配下标 j 处的字符。
// 扫描 s 的字符 c 时，取出桶 d[c] 中所有 (i, j) 并将 j 加 1：若 j == len(words[i]) 则匹配完成，否则将 (i, j) 放入 words[i][j] 对应的桶中。
// 【图示推演】
// 以 s = 「abcde」, words = [「a」, 「bb」, 「acd」, 「ace」] 为例：
//   初始分桶: a:[(0,0), (2,0), (3,0)], b:[(1,0)]
//   扫到 'a': (0,0)->j=1 完成(ans=1); (2,0)->(2,1)入c桶; (3,0)->(3,1)入c桶
//   扫到 'b': (1,0)->(1,1)入b桶
//   扫到 'c'->'d'->'e': (2,1)->(2,2)完成(ans=2), (3,1)->(3,2)完成(ans=3)。
// 【复杂度分析】
// 时间复杂度：O(n + sum(|w_i|))，其中 n 为 s 的长度，每个单词的每个字符仅进出桶一次。
// 空间复杂度：O(m)，其中 m 为 words 的长度，每个单词在任意时刻只存在于一个桶中。
// ============================================================================
// clang-format on

class Solution {
    public int numMatchingSubseq(String s, String[] words) {
        Deque<int[]>[] d = new Deque[26];
        Arrays.setAll(d, k -> new ArrayDeque<>());
        for (int i = 0; i < words.length; ++i) {
            // 将 (单词下标, 匹配位置 0) 放入首字母对应的桶
            d[words[i].charAt(0) - 'a'].offer(new int[] {i, 0});
        }
        int ans = 0;
        for (char c : s.toCharArray()) {
            var q = d[c - 'a'];
            for (int t = q.size(); t > 0; --t) {
                var p = q.pollFirst();
                // 取出二元组并将待匹配下标 j 向后推进一位
                int i = p[0], j = p[1] + 1;
                if (j == words[i].length()) {
                    ++ans;
                } else {
                    // 未匹配完则转移到新待匹配字符对应的桶
                    d[words[i].charAt(j) - 'a'].offer(new int[] {i, j});
                }
            }
        }
        return ans;
    }
}