// clang-format off
// ============================================================================
// 1353. 最多可以参加的会议数目 - 方法一：哈希表 + 贪心 + 优先队列
// 【题目描述】
// 给你一个数组 events，其中 events[i] = [startDay_i, endDay_i] ，表示会议 i 开始于 startDay_i ，结束于 endDay_i 。
//
// 你可以在满足 startDay_i <= d <= endDay_i_ 中的任意一天 d 参加会议 i 。在任意一天 d 中只能参加一场会议。
//
// 请你返回你可以参加的 最大 会议数目。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：events = [[1,2],[2,3],[3,4]]
// 输出：3
// 解释：你可以参加所有的三个会议。
// 安排会议的一种方案如上图。
// 第 1 天参加第一个会议。
// 第 2 天参加第二个会议。
// 第 3 天参加第三个会议。
//
// 示例 2：
//
// 输入：events= [[1,2],[2,3],[3,4],[1,2]]
// 输出：4
//
// 提示：
//
// - 1 <= events.length <= 10^5
//
// - events[i].length == 2
//
// - 1 <= startDay_i <= endDay_i <= 10^5
//
// 【算法思路】
// 用哈希表 g 按开始时间分组记录所有会议的结束时间，并统计最小开始日 l 与最大结束日 r。
// 按天 s 从 l 扫描到 r：先将小根堆中已过期（结束时间 < s）的会议弹出，再将第 s 天开始的会议结束时间入堆，最后贪心选择结束最早的会议参加。
// 【图示推演】
// events = [[1,2],[2,3],[3,4],[1,2]] -> g={1:[2,2], 2:[3], 3:[4]}
// s=1: 入堆 [2,2] -> 弹出 2, ans=1, 堆=[2]
// s=2: 入堆 [3]   -> 弹出 2, ans=2, 堆=[3]
// s=3: 入堆 [4]   -> 弹出 3, ans=3, 堆=[4]; s=4 -> 弹出 4, ans=4
// 【复杂度分析】
// 时间复杂度：O((M + n) log n)，空间复杂度：O(n)，其中 M 为最大结束时间，n 为会议数。
// ============================================================================
// clang-format on

class Solution {
    public int maxEvents(int[][] events) {
        Map<Integer, List<Integer>> g = new HashMap<>();
        int l = Integer.MAX_VALUE, r = 0;
        for (int[] event : events) {
            int s = event[0], e = event[1];
            // 按开始时间分组存储结束时间
            g.computeIfAbsent(s, k -> new ArrayList<>()).add(e);
            l = Math.min(l, s);
            r = Math.max(r, e);
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        int ans = 0;
        for (int s = l; s <= r; s++) {
            // 弹出所有结束时间早于当前第 s 天的会议
            while (!pq.isEmpty() && pq.peek() < s) {
                pq.poll();
            }
            for (int e : g.getOrDefault(s, List.of())) {
                pq.offer(e);
            }
            // 贪心参加最早结束的一场会议
            if (!pq.isEmpty()) {
                pq.poll();
                ans++;
            }
        }
        return ans;
    }
}
