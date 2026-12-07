// clang-format off
// ============================================================================
// 261. 以图判树 - 方法二：边数校验 + DFS 判连通
//
// 【题目描述】
// 给定编号从 0 到 n - 1 的 n 个结点。给定一个整数 n 和一个 edges 列表，其中 edges[i] = [a_i, b_i] 表示图中节点 a_i 和 b_i 之间存在一条无向边。
//
// 如果这些边能够形成一个合法有效的树结构，则返回 true ，否则返回 false 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入: n = 5, edges = [[0,1],[0,2],[0,3],[1,4]]
// 输出: true
//
// 示例 2:
//
// [图示见题面]
//
// 输入: n = 5, edges = [[0,1],[1,2],[2,3],[1,3],[1,4]]
// 输出: false
//
// 提示：
//
// - 1 <= n <= 2000
//
// - 0 <= edges.length <= 5000
//
// - edges[i].length == 2
//
// - 0 <= a_i, b_i < n
//
// - a_i != b_i
//
// - 不存在自循环或重复的边
//
// 【算法思路】
// 图论定理表明：拥有 n 个节点的无向图是树的充要条件为「恰好有 n - 1 条边」且「全图连通」（边数等于 n - 1 时，连通即等价于无环）。
// 先快速判断 edges.length == n - 1，不满足直接返回 false；否则构建无向邻接表，从节点 0 出发执行深度优先搜索（DFS），统计可访问到的节点总数。
// 若最终已访问节点数等于 n（即所有节点均可达），则说明图连通且无环，返回 true。
//
// 【图示推演】
// 以 n = 5, edges = [[0,1], [1,2], [2,3], [1,3], [1,4]] 为例：
//   边数 len(edges) = 5 != n - 1 (4) => 必含环路，直接返回 false
// 若 n = 4, edges = [[0,1], [2,3]]：边数 2 != 3 => 直接返回 false
// 若边数 == n - 1 且 dfs(0) 遍历完 {0..n-1} 全部 n 个节点 => 返回 true
//
// 【复杂度分析】
// 时间复杂度：O(n)，由于提前剪枝了边数不等于 n - 1 的情形，建图与 DFS 均为线性时间。
// 空间复杂度：O(n)，邻接表、访问标记数组及 DFS 递归栈均为 O(n)。
// ============================================================================
// clang-format on

class Solution {
    private List<Integer>[] g;
    private Set<Integer> vis = new HashSet<>();

    public boolean validTree(int n, int[][] edges) {
        // 校验边数是否恰好为 n - 1
        if (edges.length != n - 1) {
            return false;
        }
        g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (var e : edges) {
            // 构建无向图的邻接表
            int a = e[0], b = e[1];
            g[a].add(b);
            g[b].add(a);
        }
        dfs(0);
        return vis.size() == n;
    }

    private void dfs(int i) {
        vis.add(i);
        for (int j : g[i]) {
            // 从 0 出发 DFS 遍历连通分量，避免重复访问
            if (!vis.contains(j)) {
                dfs(j);
            }
        }
    }
}