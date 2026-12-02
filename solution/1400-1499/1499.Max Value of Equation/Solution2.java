// clang-format off
// ============================================================================
// 1499. 满足不等式的最大值 - 方法二：单调队列
// 【算法思路】
// 将目标式变形为 (y_i - x_i) + (x_j + y_j) 后，问题转化为在滑动窗口 x_j - x_i <= k 内求 y_i - x_i 的最大值。
// 维护一个按 y_i - x_i 单调递减的双端队列：队首弹出超出距离 k 的过期点，用队首最优值更新答案，入队前从队尾弹出所有 y_i - x_i 不大于当前 y - x 的点。
// 【图示推演】
// points = [[1,3],[2,0],[5,10],[6,-10]], k = 1
// (1,3): y-x=2, q=[(1,3)]
// (2,0): 队首有效 ans=2+0+2=4; y-x=-2 < 2, q=[(1,3),(2,0)]
// (5,10): 队首全过期清空, q=[(5,10)]; (6,-10): ans=max(4, 6-10+5)=4
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(n)，其中 n 为点的数量。
// ============================================================================
// clang-format on

class Solution {
    public int findMaxValueOfEquation(int[][] points, int k) {
        int ans = -(1 << 30);
        Deque<int[]> q = new ArrayDeque<>();
        for (var p : points) {
            int x = p[0], y = p[1];
            // 队首超出窗口距离 k 时出队
            while (!q.isEmpty() && x - q.peekFirst()[0] > k) {
                q.pollFirst();
            }
            if (!q.isEmpty()) {
                // 利用队首最优 y_i - x_i 更新答案
                ans = Math.max(ans, x + y + q.peekFirst()[1] - q.peekFirst()[0]);
            }
            // 淘汰队尾所有 y_i - x_i 小于等于当前值的点
            while (!q.isEmpty() && y - x >= q.peekLast()[1] - q.peekLast()[0]) {
                q.pollLast();
            }
            q.offerLast(p);
        }
        return ans;
    }
}