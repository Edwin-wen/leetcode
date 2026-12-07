// clang-format off
// ============================================================================
// 3965. 任务完成时间 I - 方法一：DFS
//
// 【算法思路】
// 任务依赖构成以 0 为根的有向树，非叶任务的完成时间依赖于其所有子任务的最早与最晚完成时间，适合自底向上后序 DFS。
// 叶子节点直接返回 baseTime[i]；非叶节点遍历子节点求出 earliest 与 latest，自身耗时 ownDuration = (latest - earliest) + baseTime[i]，总完成时间为 latest + ownDuration。
//
// 【图示推演】
// 示例：n = 3, edges = [[0,1],[1,2]], baseTime = [9,5,3]
// 树结构：0(9) -> 1(5) -> 2(3)
// 自底向上计算：
//   dfs(2) = 3 (叶子)
//   dfs(1)：earliest=3, latest=3, own=(3-3)+5=5 -> 3+5 = 8
//   dfs(0)：earliest=8, latest=8, own=(8-8)+9=9 -> 8+9 = 17
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个节点与每条边恰好访问一次。
// - 空间复杂度：O(n)，邻接表与递归栈空间均为 O(n)。
// ============================================================================
// clang-format on

class Solution {
    List<Integer>[] g;
    int[] baseTime;

    long dfs(int i) {
        // 叶子节点直接返回 baseTime[i]
        if (g[i].isEmpty()) {
            return baseTime[i];
        }

        long earliest = Long.MAX_VALUE / 4;
        long latest = Long.MIN_VALUE / 4;

        // 递归汇总所有子节点的最早与最晚完成时间
        for (int j : g[i]) {
            long a = dfs(j);
            earliest = Math.min(earliest, a);
            latest = Math.max(latest, a);
        }

        // 根据公式计算自身耗时与当前节点完成时间
        long ownDuration = (latest - earliest) + baseTime[i];
        return latest + ownDuration;
    }

    public long finishTime(int n, int[][] edges, int[] baseTime) {
        this.baseTime = baseTime;
        g = new ArrayList[n];
        Arrays.setAll(g, k -> new ArrayList<>());

        for (int[] e : edges) {
            g[e[0]].add(e[1]);
        }

        return dfs(0);
    }
}
