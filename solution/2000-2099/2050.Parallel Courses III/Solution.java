// clang-format off
// ============================================================================
// 2050. 并行课程 III - 方法一：拓扑排序 + 动态规划
// 【算法思路】
// 课程先修关系构成有向无环图（DAG），由于任意无依赖课程可并行学习，完成所有课程的最少月份数等于 DAG 上的最长带权路径（关键路径）。
// 设 f[i] 表示完成课程 i 的最早时间：入度为 0 的课程初始化 f[i] = time[i] 并入队；拓扑排序弹出 i 时，对每条有向边 i -> j 转移 f[j] = max(f[j], f[i] + time[j])，入度减为 0 时将 j 入队，最终所有 f[i] 的最大值即为答案。
// 【图示推演】
// 示例：n = 3, relations = [[1,3],[2,3]], time = [3,2,5]
//   初始入度：[0, 0, 2]，队列 [0, 1]，f = [3, 2, 0]
//   弹出 0：更新 f[2] = max(0, 3+5) = 8，indeg[2] -> 1
//   弹出 1：更新 f[2] = max(8, 2+5) = 8，indeg[2] -> 0 入队
//   弹出 2：无后继。最终答案 ans = max(f) = 8。
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 n 为课程数，m 为先修关系数。
// 空间复杂度：O(n + m)，用于存储邻接表、入度数组、DP 数组与队列。
// ============================================================================
// clang-format on

class Solution {
    public int minimumTime(int n, int[][] relations, int[] time) {
        List<Integer>[] g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        int[] indeg = new int[n];
        for (int[] e : relations) {
            int a = e[0] - 1, b = e[1] - 1;
            // 建图并累加后继课程的入度
            g[a].add(b);
            ++indeg[b];
        }
        Deque<Integer> q = new ArrayDeque<>();
        int[] f = new int[n];
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            int v = indeg[i], t = time[i];
            if (v == 0) {
                // 将所有入度为 0 的课程入队，初始化 f[i] = time[i]
                q.offer(i);
                f[i] = t;
                ans = Math.max(ans, t);
            }
        }
        while (!q.isEmpty()) {
            int i = q.pollFirst();
            for (int j : g[i]) {
                // 状态转移：后继课程需等所有先修课结束后才能开始
                f[j] = Math.max(f[j], f[i] + time[j]);
                ans = Math.max(ans, f[j]);
                if (--indeg[j] == 0) {
                    q.offer(j);
                }
            }
        }
        return ans;
    }
}