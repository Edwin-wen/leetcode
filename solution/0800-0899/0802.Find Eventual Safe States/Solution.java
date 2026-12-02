// clang-format off
// ============================================================================
// 802. 找到最终的安全状态 - 方法一：反图 + 拓扑排序
// 【算法思路】
// 原图中出度为 0 的终端节点一定是安全节点；若一个节点的所有出边都指向安全节点，则该节点也是安全节点。
// 将原图的所有有向边反向构造反图 rg，原节点的出度即为反图中的入度 indeg。
// 在反图上执行 BFS 拓扑排序：从所有入度为 0 的节点出发，不断削减反图邻接点的入度，入度降为 0 则入队。最终所有入度为 0 的节点即为全部安全节点。
// 【图示推演】
// 以 graph = [[1,2],[2,3],[5],[0],[5],[],[]] 为例：
//   初始反图入度(原出度): indeg = [2, 2, 1, 1, 1, 0, 0]，队列 q = [5, 6]
//   弹出 5 -> 反图边 5->2, 5->4 使 indeg[2]=0, indeg[4]=0 -> 入队 2, 4
//   弹出 6, 2, 4 -> indeg[0]=1, indeg[1]=1 无法归零（0->1->3->0 成环）
//   最终 indeg == 0 的节点为 [2, 4, 5, 6]。
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 n 为节点数，m 为边数，建反图与拓扑排序均为线性。
// 空间复杂度：O(n + m)，用于存储反图邻接表、入度数组和队列。
// ============================================================================
// clang-format on

class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        int n = graph.length;
        int[] indeg = new int[n];
        List<Integer>[] rg = new List[n];
        Arrays.setAll(rg, k -> new ArrayList<>());
        Deque<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < n; ++i) {
            for (int j : graph[i]) {
                // 反转有向边建立反图，并将出度为 0 的终端节点入队
                rg[j].add(i);
            }
            indeg[i] = graph[i].length;
            if (indeg[i] == 0) {
                q.offer(i);
            }
        }
        while (!q.isEmpty()) {
            int i = q.pollFirst();
            for (int j : rg[i]) {
                // 反图拓扑排序，削减入度并将新产生的安全节点入队
                if (--indeg[j] == 0) {
                    q.offer(j);
                }
            }
        }
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < n; ++i) {
            // 所有最终入度为 0 的节点均为安全节点
            if (indeg[i] == 0) {
                ans.add(i);
            }
        }
        return ans;
    }
}