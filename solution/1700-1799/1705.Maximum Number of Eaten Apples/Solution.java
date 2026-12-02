// clang-format off
// ============================================================================
// 1705. 吃苹果的最大数目 - 方法一：贪心 + 优先队列
// 【算法思路】
// 每天最多吃 1 个未腐烂苹果，贪心策略是优先吃最早腐烂的苹果，以最大化后续可食用苹果数量。
// 使用小根堆维护二元组 (最后可食用日 i + days[i] - 1, 苹果数量)：每天先把新长出的苹果入堆，再弹出已腐烂的批次，然后从堆顶吃掉 1 个苹果并写回剩余数量，直到第 n 天结束且堆为空。
// 【图示推演】
// 以 apples = [1, 2, 3], days = [3, 2, 1] 为例：
// i=0: 入堆 (2, 1) -> 吃 (2, 1) -> ans=1, 堆空
// i=1: 入堆 (2, 2) -> 吃 (2, 2) -> 剩 (2, 1), ans=2
// i=2: 入堆 (2, 3) -> 吃 (2, 1) -> ans=3；后续 i=3 时 (2, 3) 已过期弹出
// 【复杂度分析】
// 时间复杂度：O((n + M) log n)；空间复杂度：O(n)，其中 n 为天数，M = max(days)。
// ============================================================================
// clang-format on

class Solution {
    public int eatenApples(int[] apples, int[] days) {
        PriorityQueue<int[]> q = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        int n = days.length;
        int ans = 0, i = 0;
        while (i < n || !q.isEmpty()) {
            if (i < n && apples[i] > 0) {
                // 将当天新苹果的 (最后可食用日, 数量) 加入小根堆
                q.offer(new int[] {i + days[i] - 1, apples[i]});
            }
            // 弹出所有已腐烂的批次
            while (!q.isEmpty() && q.peek()[0] < i) {
                q.poll();
            }
            if (!q.isEmpty()) {
                var p = q.poll();
                ++ans;
                // 吃掉堆顶 1 个苹果，若还有剩余且明天未过期则放回堆中
                if (--p[1] > 0 && p[0] > i) {
                    q.offer(p);
                }
            }
            ++i;
        }
        return ans;
    }
}