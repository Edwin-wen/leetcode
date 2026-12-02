// clang-format off
// ============================================================================
// 502. IPO - 方法一：贪心 + 优先队列（双堆）
//
// 【算法思路】
// 当前总资本 w 只增不减，已满足启动门槛的项目之后始终可用。先将所有项目按启动资本 capital[i] 放入小根堆 q1。
// 每轮在最多 k 次选择内，把 q1 中所有启动资本不超过 w 的项目弹出并把纯利润压入大根堆 q2；随后贪心地从 q2 取出最大纯利润累加到 w，若 q2 为空则提前结束。
//
// 【图示推演】
// 以 k = 2, w = 0, profits = [1, 2, 3], capital = [0, 1, 1] 为例：
// 初始小根堆 q1: [(0,1), (1,2), (1,3)]，大根堆 q2: []
// 第 1 轮 (w=0)：解锁 (0,1) 入 q2=[1] -> 选利润 1，w 增至 1
// 第 2 轮 (w=1)：解锁 (1,2), (1,3) 入 q2=[3, 2] -> 选利润 3，w 增至 4 -> 返回 4
//
// 【复杂度分析】
// 时间复杂度 O((n + k) log n)，空间复杂度 O(n)，其中 n 为项目总数。
// ============================================================================
// clang-format on

class Solution {
    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {
        int n = capital.length;
        PriorityQueue<int[]> q1 = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        // 所有项目按启动资本从小到大加入小根堆 q1
        for (int i = 0; i < n; ++i) {
            q1.offer(new int[] {capital[i], profits[i]});
        }
        PriorityQueue<Integer> q2 = new PriorityQueue<>((a, b) -> b - a);
        while (k-- > 0) {
            // 弹出所有满足启动条件的项目，将其利润放入大根堆 q2
            while (!q1.isEmpty() && q1.peek()[0] <= w) {
                q2.offer(q1.poll()[1]);
            }
            if (q2.isEmpty()) {
                break;
            }
            // 累加当前可选项目的最大利润，若无可做项目则跳出
            w += q2.poll();
        }
        return w;
    }
}