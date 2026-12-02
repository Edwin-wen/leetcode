// clang-format off
// ============================================================================
// 358. K 距离间隔重排字符串 - 方法一：贪心 + 大根堆 + 冷却队列
//
// 【算法思路】
// 为避免高频字母在末尾堆积导致无法满足至少间隔 k 的要求，应当贪心地优先安排当前剩余次数最多的字母。
// 先统计 26 个字母的出现频次并全部放入大根堆 pq；同时维护一个冷却队列 q。
// 每次从大根堆顶弹出剩余次数最多的字母，写入结果字符串并将其剩余次数减 1 后放入冷却队列 q 尾部；一旦队列长度达到 k，说明队首字母距离上次写入已间隔了至少 k 个位置（或 k=0/1 时直接放行），将其弹出冷却队列，若仍有剩余次数则重新压回大根堆。
// 循环结束后，若结果长度等于原串长度则成功返回，否则说明冷却队列卡死无解，返回空串。
//
// 【图示推演】
// 以 s = 「aabbcc」, k = 3 为例：
//   初始堆: [(2,'a'), (2,'b'), (2,'c')], 队列 q=[]
//   取 'a' -> ans=「a」, q=[(1,'a')] (len<3)
//   取 'b' -> ans=「ab」, q=[(1,'a'), (1,'b')] (len<3)
//   取 'c' -> ans=「abc」, q=[(1,'a'), (1,'b'), (1,'c')] (len==3 -> 弹 'a' 回堆)
//   依次续取 'a','b','c' -> ans=「abcabc」(长度 6 == 6)
//
// 【复杂度分析】
// 时间复杂度：O(n log |Σ|)，其中 n 为字符串长度，字符集大小 |Σ| = 26，每次堆操作耗时 O(log 26)。
// 空间复杂度：O(|Σ|)，堆与冷却队列最多同时保存 26 个字母。
// ============================================================================
// clang-format on

class Solution {
    public String rearrangeString(String s, int k) {
        int[] cnt = new int[26];
        for (char c : s.toCharArray()) {
            ++cnt[c - 'a'];
        }
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> b[0] - a[0]);
        for (int i = 0; i < cnt.length; ++i) {
            // 非零频次字母入大根堆
            if (cnt[i] > 0) {
                pq.offer(new int[] {cnt[i], i});
            }
        }
        Deque<int[]> q = new ArrayDeque<>();
        StringBuilder ans = new StringBuilder();
        while (!pq.isEmpty()) {
            // 弹出剩余次数最高的字母并写入结果
            var p = pq.poll();
            p[0] -= 1;
            ans.append((char) ('a' + p[1]));
            q.offerLast(p);
            // 冷却队列达到间隔 k 时弹出队首
            if (q.size() >= k) {
                p = q.pollFirst();
                // 剩余次数大于 0 则放回大根堆
                if (p[0] > 0) {
                    pq.offer(p);
                }
            }
        }
        // 检查最终拼接结果是否涵盖全部字符
        return ans.length() < s.length() ? "" : ans.toString();
    }
}
