// clang-format off
// ============================================================================
// 767. 重构字符串 - 方法二：贪心 + 哈希表 + 优先队列（大根堆）
//
// 【题目描述】
// 给定一个字符串 s ，检查是否能重新排布其中的字母，使得任意两个相邻字符不相同。
//
// 返回 s 的任意可能的重新排列。若不可行，返回空字符串 "" 。
//
// 示例 1:
//
// 输入: s = "aab"
// 输出: "aba"
//
// 示例 2:
//
// 输入: s = "aaab"
// 输出: ""
//
// 提示:
//
// - 1 <= s.length <= 500
//
// - s 只包含小写字母
//
// 【算法思路】
// 本题等价于「间隔 k = 2 重排字符串」的特例。先统计各字符出现次数，将所有 (频次, 字符) 放入大根堆，并维护一个冷却队列 q。
// 每次从堆顶取出当前剩余频次最高的字符拼接到结果末尾，随后将其剩余次数减 1 并压入冷却队列 q。
// 当冷却队列长度达到 k（本题 k = 2）时弹出队首，若其剩余频次仍大于 0 则重新放回大根堆；循环结束后若结果长度等于 n 则返回结果，否则返回空串。
//
// 【图示推演】
// 示例：s = 「aab」，k = 2，堆初始为 [(2, 'a'), (1, 'b')]
// 第1步：弹出 (2, 'a') -> ans=「a」，q=[(1, 'a')]
// 第2步：弹出 (1, 'b') -> ans=「ab」，q=[(1, 'a'), (0, 'b')]，队满2弹出 (1, 'a') 回堆
// 第3步：弹出 (1, 'a') -> ans=「aba」，q=[(0, 'b'), (0, 'a')]，堆空且 len(ans)==3 -> 返回 「aba」
//
// 【复杂度分析】
// - 时间复杂度：O(n log |Sigma|)，其中 n 为字符串长度，|Sigma| <= 26，每次堆操作耗时 O(log |Sigma|)。
// - 空间复杂度：O(|Sigma|)，用于频次表、大根堆与冷却队列（不计结果字符串）。
// ============================================================================
// clang-format on

class Solution {
    public String reorganizeString(String s) {
        return rearrangeString(s, 2);
    }

    public String rearrangeString(String s, int k) {
        int n = s.length();
        // 统计字母频次并构建按频次降序排列的优先队列
        int[] cnt = new int[26];
        for (char c : s.toCharArray()) {
            ++cnt[c - 'a'];
        }
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> b[0] - a[0]);
        for (int i = 0; i < 26; ++i) {
            if (cnt[i] > 0) {
                pq.offer(new int[] {cnt[i], i});
            }
        }
        Deque<int[]> q = new ArrayDeque<>();
        StringBuilder ans = new StringBuilder();
        // 每次取出堆顶可用字符拼接，随后将其减 1 放入冷却队列 q
        while (!pq.isEmpty()) {
            var p = pq.poll();
            int v = p[0], c = p[1];
            ans.append((char) ('a' + c));
            q.offer(new int[] {v - 1, c});
            // 当冷却队列长度达到 k 时，释放队首字符；若剩余次数大于 0 则重回堆中
            if (q.size() >= k) {
                p = q.pollFirst();
                if (p[0] > 0) {
                    pq.offer(p);
                }
            }
        }
        // 仅当构造长度等于 n 时返回结果，否则说明无法满足间隔约束
        return ans.length() == n ? ans.toString() : "";
    }
}