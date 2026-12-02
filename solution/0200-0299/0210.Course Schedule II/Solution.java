// clang-format off
// ============================================================================
// 210. 课程表 II - 方法一：拓扑排序（Kahn 算法 / BFS）
//
// 【算法思路】
// 将先修关系 [a, b] 建为有向边 b -> a，并记录每门课程的入度 indeg[a]（前置依赖数）。
// 将所有入度为 0 的课程放入队列，它们没有任何先修要求，可直接修读并作为拓扑序起点。
// 不断出队课程 i 并记录到结果序列 ans 中，同时将 i 的后继课程入度减 1；若后继课程入度归零则入队。最终若收集满 numCourses 门课则返回 ans，否则存在环返回空数组。
//
// 【图示推演】
// 例：numCourses = 4, prerequisites = [[1,0],[2,0],[3,1],[3,2]]
//   邻接边：0 -> {1, 2}, 1 -> {3}, 2 -> {3}；入度：[0, 1, 1, 2]
//   初始队列：[0]
//   出队 0 -> ans=[0], 1 和 2 入度减为 0 入队 -> q=[1, 2]
//   出队 1 -> ans=[0,1], 3 入度减为 1
//   出队 2 -> ans=[0,1,2], 3 入度减为 0 入队 -> q=[3]
//   出队 3 -> ans=[0,1,2,3]，长度等于 4，返回 [0, 1, 2, 3]
//
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 n 为课程数，m 为先修关系数。
// 空间复杂度：O(n + m)，邻接表、入度数组和队列所需空间。
// ============================================================================
// clang-format on

class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<Integer>[] g = new List[numCourses];
        Arrays.setAll(g, k -> new ArrayList<>());
        int[] indeg = new int[numCourses];
        for (var p : prerequisites) {
            int a = p[0], b = p[1];
            // 先修关系 [a, b] 对应有向边 b -> a
            g[b].add(a);
            ++indeg[a];
        }
        Deque<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < numCourses; ++i) {
            // 入度为 0 的起点课程率先入队
            if (indeg[i] == 0) {
                q.offer(i);
            }
        }
        int[] ans = new int[numCourses];
        int cnt = 0;
        while (!q.isEmpty()) {
            int i = q.poll();
            // 将出队课程写入拓扑序结果数组
            ans[cnt++] = i;
            for (int j : g[i]) {
                // 若后继课程依赖全部解除则加入队列
                if (--indeg[j] == 0) {
                    q.offer(j);
                }
            }
        }
        return cnt == numCourses ? ans : new int[0];
    }
}