// clang-format off
// ============================================================================
// 2014. 重复 K 次的最长子序列 - 方法一：BFS + 贪心校验
//
// 【题目描述】
// 给你一个长度为 n 的字符串 s ，和一个整数 k 。请你找出字符串 s 中 重复 k 次的 最长子序列 。
//
// 子序列 是由其他字符串删除某些（或不删除）字符派生而来的一个字符串。
//
// 如果 seq * k 是 s 的一个子序列，其中 seq * k 表示一个由 seq 串联 k 次构造的字符串，那么就称 seq 是字符串 s 中一个 重复 k 次 的子序列。
//
// - 举个例子，"bba" 是字符串 "bababcba" 中的一个重复 2 次的子序列，因为字符串 "bbabba" 是由 "bba" 串联 2 次构造的，而 "bbabba" 是字符串 "bababcba" 的一个子序列。
//
// 返回字符串 s 中 重复 k 次的最长子序列 。如果存在多个满足的子序列，则返回 字典序最大 的那个。如果不存在这样的子序列，返回一个 空 字符串。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：s = "letsleetcode", k = 2
// 输出："let"
// 解释：存在两个最长子序列重复 2 次：let" 和 "ete" 。
// "let" 是其中字典序最大的一个。
//
// 示例 2：
//
// 输入：s = "bb", k = 2
// 输出："b"
// 解释：重复 2 次的最长子序列是 "b" 。
//
// 示例 3：
//
// 输入：s = "ab", k = 2
// 输出：""
// 解释：不存在重复 2 次的最长子序列。返回空字符串。
//
// 提示：
//
// - n == s.length
//
// - 2 <= k <= 2000
//
// - 2 <= n < min(2001, k * 8)
//
// - s 由小写英文字母组成
//
// 【算法思路】
// 因为 n < 8k，重复 k 次的子序列长度至多为 7，且每个组成字符在 s 中至少出现 k 次；先筛选出频次 >= k 的字符按字典序升序存入 cs。
// 从空串出发进行 BFS：每次从队首取出合法前缀 cur，依次按升序尝试在末尾追加 cs 中的字符得到 nxt，并用双指针 check(nxt, k) 判断 nxt*k 是否为 s 的子序列。
// 由于 BFS 按长度从小到大、同长度按字典序从小到大扩展，最后一个通过校验的 nxt 必然是最长且字典序最大的答案。
//
// 【图示推演】
// 以 s = 「letsleetcode」, k = 2 为例，频次 >= 2 的字符 cs = ['e', 'l', 't']：
//   长度 1 合法：e, l, t
//   长度 2 合法：et, le, lt, te
//   长度 3 合法：ete, let（最后入队，字典序更大） ==> 返回 「let」
//
// 【复杂度分析】
// 时间复杂度：O(n * Σ 合法候选串数)，其中长度不超过 7 且候选字符数不超过 7，合法状态数极少。
// 空间复杂度：O(合法候选串数)。
// ============================================================================
// clang-format on

class Solution {
    private char[] s;

    public String longestSubsequenceRepeatedK(String s, int k) {
        this.s = s.toCharArray();
        int[] cnt = new int[26];
        for (char c : this.s) {
            cnt[c - 'a']++;
        }

        List<Character> cs = new ArrayList<>();
        for (char c = 'a'; c <= 'z'; ++c) {
            // 收集频次 >= k 的小写字母，按字典序升序存入 cs
            if (cnt[c - 'a'] >= k) {
                cs.add(c);
            }
        }
        Deque<String> q = new ArrayDeque<>();
        q.offer("");
        String ans = "";
        while (!q.isEmpty()) {
            String cur = q.poll();
            for (char c : cs) {
                String nxt = cur + c;
                // BFS 逐层扩展合法前缀，最后更新的 ans 最长且字典序最大
                if (check(nxt, k)) {
                    ans = nxt;
                    q.offer(nxt);
                }
            }
        }
        return ans;
    }

    // 贪心双指针校验 t*k 是否为原串 s 的子序列
    private boolean check(String t, int k) {
        int i = 0;
        for (char c : s) {
            if (c == t.charAt(i)) {
                i++;
                if (i == t.length()) {
                    if (--k == 0) {
                        return true;
                    }
                    i = 0;
                }
            }
        }
        return false;
    }
}