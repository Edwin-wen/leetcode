// clang-format off
// ============================================================================
// 1851. 包含每个查询的最小区间 - 方法一：离线排序 + 优先队列（小根堆）
//
// 【算法思路】
// 1. 将所有区间按左端点升序排序，将所有查询附带原始下标后按查询值升序排序（离线处理）。
// 2. 维护一个小根堆 pq，存储候选区间的 (区间长度, 右端点)。按查询值 x 从小到大依次处理：
//    - 将所有左端点 <= x 的区间加入小根堆；
//    - 将堆顶所有右端点 < x 的已过期区间弹出；
//    - 此时若堆非空，堆顶区间必覆盖 x 且长度最小，将其长度填入对应答案位置。
//
// 【图示推演】
// 以 intervals = [[1,4],[2,4],[3,6],[4,4]], queries = [2,3,4,5] 为例：
//   x=2: 入堆 [1,4](len=4), [2,4](len=3) -> 堆顶 (3,4) -> ans[0]=3
//   x=3: 入堆 [3,6](len=4) -> 堆顶 (3,4) 仍有效 -> ans[1]=3
//   x=4: 入堆 [4,4](len=1) -> 堆顶 (1,4) -> ans[2]=1
//   x=5: 弹出右端 < 5 的 (1,4),(3,4),(4,4) -> 堆顶 (4,6) -> ans[3]=4
//
// 【复杂度分析】
// - 时间复杂度：O(n log n + m log m)，排序及每个区间最多入堆和出堆各一次，其中 n 为区间数，m 为查询数。
// - 空间复杂度：O(n + m)，小根堆与离线查询数组。
// ============================================================================
// clang-format on

class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {
        int n = intervals.length, m = queries.length;
        // 区间按左端点升序排序
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
        int[][] qs = new int[m][0];
        for (int i = 0; i < m; ++i) {
            qs[i] = new int[] {queries[i], i};
        }
        // 查询附带下标按坐标升序排序
        Arrays.sort(qs, (a, b) -> a[0] - b[0]);
        int[] ans = new int[m];
        Arrays.fill(ans, -1);
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        int i = 0;
        for (int[] q : qs) {
            // 左端点 <= q[0] 的区间以 [长度, 右端点] 入小根堆
            while (i < n && intervals[i][0] <= q[0]) {
                int a = intervals[i][0], b = intervals[i][1];
                pq.offer(new int[] {b - a + 1, b});
                ++i;
            }
            // 移除堆顶右端点 < q[0] 的过期区间
            while (!pq.isEmpty() && pq.peek()[1] < q[0]) {
                pq.poll();
            }
            if (!pq.isEmpty()) {
                // 堆顶区间长度即为该查询答案
                ans[q[1]] = pq.peek()[0];
            }
        }
        return ans;
    }
}