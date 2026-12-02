// clang-format off
// ============================================================================
// 207. 课程表 - 方法一：拓扑排序（Kahn 算法 / BFS）
//
// 【算法思路】
// 将每门课程视作有向图顶点，先修关系 [a, b] 表示有向边 b -> a（学完 b 才能学 a），并统计每个顶点的入度 indeg[a]。
// 能否修完所有课程等价于有向图是否为有向无环图（DAG）：初始将所有入度为 0 的课程（无先修要求）加入队列。
// 不断出队课程 i，将其后继课程 j 的入度减 1，若某课程入度降为 0 则入队；最终若所有 numCourses 门课都曾出队（即图无环），返回 true。
//
// 【图示推演】
// 例：numCourses = 3, prerequisites = [[1,0], [2,1]]
//   有向图：0 -> 1 -> 2，入度：indeg = [0, 1, 1]
//   初始入队：q = [0]
//   弹出 0 (剩余 2)：1 入度减为 0 -> q = [1]
//   弹出 1 (剩余 1)：2 入度减为 0 -> q = [2]
//   弹出 2 (剩余 0)：队列空，剩余未学课程数为 0，返回 true
//
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 n 为课程数，m 为先修关系数，每个点与每条边各访问一次。
// 空间复杂度：O(n + m)，邻接表与入度数组及队列占用空间。
// ============================================================================
// clang-format on

class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<Integer>[] g = new List[numCourses];
        Arrays.setAll(g, k -> new ArrayList<>());
        int[] indeg = new int[numCourses];
        for (var p : prerequisites) {
            int a = p[0], b = p[1];
            // b 是 a 的先修课，故连边 b -> a 并增加 a 的入度
            g[b].add(a);
            ++indeg[a];
        }
        Deque<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < numCourses; ++i) {
            // 入度为 0 的课程可直接修读，率先入队
            if (indeg[i] == 0) {
                q.offer(i);
            }
        }
        while (!q.isEmpty()) {
            int i = q.poll();
            // 弹出当前可修课程，未修课程数减 1
            --numCourses;
            for (int j : g[i]) {
                // 减少后续课程入度，归零后说明其先修条件已全部满足
                if (--indeg[j] == 0) {
                    q.offer(j);
                }
            }
        }
        return numCourses == 0;
    }
}
