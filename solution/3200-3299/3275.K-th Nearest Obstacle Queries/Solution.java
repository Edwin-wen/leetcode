// clang-format off
// ============================================================================
// 3275. 第 K 近障碍物查询 - 方法一：优先队列（大根堆）
// 【算法思路】
// 障碍物逐个加入，每次需要查询当前所有障碍物中离原点第 k 近的曼哈顿距离。
// 使用容量上限为 k 的大根堆维护当前最小的 k 个距离：每加入一个新距离，若堆大小超过 k 则弹出堆顶最大值；当堆大小恰好为 k 时，堆顶即为第 k 近的距离，否则返回 -1。
// 【图示推演】
// 示例: queries = [[1,2],[3,4],[2,3],[-3,0]], k = 2
// i=0 (1,2)  d=3  -> 堆:[3]       (size<2) -> ans=-1
// i=1 (3,4)  d=7  -> 堆:[7,3]     (size=2) -> ans=7
// i=2 (2,3)  d=5  -> 堆:[7,5,3]弹出7 -> [5,3] -> ans=5
// i=3 (-3,0) d=3  -> 堆:[5,3,3]弹出5 -> [3,3] -> ans=3
// 【复杂度分析】
// 时间复杂度 O(n log k)，空间复杂度 O(k)，其中 n 为查询次数。
// ============================================================================
// clang-format on

class Solution {
    public int[] resultsArray(int[][] queries, int k) {
        int n = queries.length;
        int[] ans = new int[n];
        // 构造大根堆维护当前最小的 k 个曼哈顿距离
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for (int i = 0; i < n; ++i) {
            // 计算当前障碍物到原点的曼哈顿距离
            int x = Math.abs(queries[i][0]) + Math.abs(queries[i][1]);
            pq.offer(x);
            // 超过 k 个元素时弹出堆顶最大值
            if (i >= k) {
                pq.poll();
            }
            // 障碍物数量达到 k 时堆顶即第 k 近距离
            ans[i] = i >= k - 1 ? pq.peek() : -1;
        }
        return ans;
    }
}
