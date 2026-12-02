// clang-format off
// ============================================================================
// 1136. 并行课程 - 方法一：拓扑排序
// 【算法思路】
// 将先修关系 [prev, nxt] 建模为有向边 prev -> nxt，并用数组 indeg 统计每门课的入度；每学期可以并行修读所有当前入度为 0 的课程。
// 使用按层 BFS 拓扑排序：初始将所有入度为 0 的课程入队，每处理一整层学期数 ans 加 1，并递减剩余未修课程数 n；同时将后继课程入度减 1，入度归 0 则入队。结束后若 n == 0 返回 ans，否则存在环返回 -1。
// 【图示推演】
// 示例：n = 3, relations = [[1,3],[2,3]]
// 建图(0-based): 0->2, 1->2, indeg = [0, 0, 2]
// 第 1 学期队列: [0, 1] -> 修完 0,1 (剩余 n=1), indeg[2] 减为 0 入队
// 第 2 学期队列: [2]    -> 修完 2   (剩余 n=0), 队列空 -> 返回 ans=2
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 n 为课程数，m 为先修关系数。
// 空间复杂度：O(n + m)，用于邻接表、入度数组与队列。
// ============================================================================
// clang-format on

class Solution {
    public int minimumSemesters(int n, int[][] relations) {
        List<Integer>[] g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        int[] indeg = new int[n];
        for (var r : relations) {
            int prev = r[0] - 1, nxt = r[1] - 1;
            // 建立有向边并统计入度
            g[prev].add(nxt);
            ++indeg[nxt];
        }
        Deque<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < n; ++i) {
            if (indeg[i] == 0) {
                q.offer(i);
            }
        }
        int ans = 0;
        while (!q.isEmpty()) {
            // 每轮清空当前层所有入度为 0 的课程，学期数加 1
            ++ans;
            for (int k = q.size(); k > 0; --k) {
                int i = q.poll();
                --n;
                for (int j : g[i]) {
                    // 后继课程入度减至 0 时加入队列
                    if (--indeg[j] == 0) {
                        q.offer(j);
                    }
                }
            }
        }
        // 若仍有未修课程说明有环，返回 -1
        return n == 0 ? ans : -1;
    }
}