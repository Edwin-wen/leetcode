// clang-format off
// ============================================================================
// 310. 最小高度树 - 方法一：拓扑排序（由外向内剥离叶子节点）
//
// 【算法思路】
// 一棵树的最小高度树根节点，等价于这棵树最长路径（直径）的中点（至多有 1 个或 2 个）。
// 当节点数 n == 1 时，唯一的节点 0 即为答案。当 n > 1 时，所有度数为 1 的节点都是叶子节点，叶子节点不可能成为最小高度树的根（其唯一邻居做根高度一定更小或相等）。
// 因此采用类似拓扑排序的多源 BFS，每轮同时将当前队列中的所有叶子节点剥离，并把与它们相连的邻接点度数减 1；当邻居度数降为 1 时成为新的叶子节点入队。循环直到队列为空，最后一层留在 ans 中的 1 个或 2 个节点即为所有最小高度树的根。
//
// 【图示推演】
// 示例：n = 6, edges = [[3,0],[3,1],[3,2],[3,4],[5,4]]
// 初始度数：deg[0]=1, deg[1]=1, deg[2]=1, deg[3]=4, deg[4]=2, deg[5]=1
// 第 1 层叶子入队：[0, 1, 2, 5] -> 剥离后 deg[3]=1, deg[4]=1
// 第 2 层叶子入队：[3, 4] -> 剥离后队列为空 -> 最后一层 ans = [3, 4]
//
// 【复杂度分析】
// - 时间复杂度：O(n)，建图与拓扑剥离每条边、每个节点均仅访问常数次。
// - 空间复杂度：O(n)，邻接表、度数数组与队列均占用线性空间。
// ============================================================================
// clang-format on

class Solution {
    public List<Integer> findMinHeightTrees(int n, int[][] edges) {
        // 仅有一个节点时直接返回 [0]
        if (n == 1) {
            return List.of(0);
        }
        List<Integer>[] g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        int[] degree = new int[n];
        for (int[] e : edges) {
            int a = e[0], b = e[1];
            g[a].add(b);
            g[b].add(a);
            ++degree[a];
            ++degree[b];
        }
        Deque<Integer> q = new ArrayDeque<>();
        // 找出全部度数为 1 的外围叶子入队
        for (int i = 0; i < n; ++i) {
            if (degree[i] == 1) {
                q.offer(i);
            }
        }
        List<Integer> ans = new ArrayList<>();
        while (!q.isEmpty()) {
            // 按层剥离叶子并更新邻居度数，新叶子继续入队，最后一层即为答案
            ans.clear();
            for (int i = q.size(); i > 0; --i) {
                int a = q.poll();
                ans.add(a);
                for (int b : g[a]) {
                    if (--degree[b] == 1) {
                        q.offer(b);
                    }
                }
            }
        }
        return ans;
    }
}