// clang-format off
// ============================================================================
// 2065. 最大化一张图中的路径价值 - 方法一：DFS
// 【题目描述】
// 给你一张 无向 图，图中有 n 个节点，节点编号从 0 到 n - 1 （都包括）。同时给你一个下标从 0 开始的整数数组 values ，其中 values[i] 是第 i 个节点的 价值 。同时给你一个下标从 0 开始的二维整数数组 edges ，其中 edges[j] = [u_j, v_j, time_j] 表示节点 u_j 和 v_j 之间有一条需要 time_j 秒才能通过的无向边。最后，给你一个整数 maxTime 。
//
// 合法路径 指的是图中任意一条从节点 0 开始，最终回到节点 0 ，且花费的总时间 不超过 maxTime 秒的一条路径。你可以访问一个节点任意次。一条合法路径的 价值 定义为路径中 不同节点 的价值 之和 （每个节点的价值 至多 算入价值总和中一次）。
//
// 请你返回一条合法路径的 最大 价值。
//
// 注意：每个节点 至多 有 四条 边与之相连。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：values = [0,32,10,43], edges = [[0,1,10],[1,2,15],[0,3,10]], maxTime = 49
// 输出：75
// 解释：
// 一条可能的路径为：0 -> 1 -> 0 -> 3 -> 0 。总花费时间为 10 + 10 + 10 + 10 = 40 <= 49 。
// 访问过的节点为 0 ，1 和 3 ，最大路径价值为 0 + 32 + 43 = 75 。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：values = [5,10,15,20], edges = [[0,1,10],[1,2,10],[0,3,10]], maxTime = 30
// 输出：25
// 解释：
// 一条可能的路径为：0 -> 3 -> 0 。总花费时间为 10 + 10 = 20 <= 30 。
// 访问过的节点为 0 和 3 ，最大路径价值为 5 + 20 = 25 。
//
// 示例 3：
//
// [图示见题面]
//
// 输入：values = [1,2,3,4], edges = [[0,1,10],[1,2,11],[2,3,12],[1,3,13]], maxTime = 50
// 输出：7
// 解释：
// 一条可能的路径为：0 -> 1 -> 3 -> 1 -> 0 。总花费时间为 10 + 13 + 13 + 10 = 46 <= 50 。
// 访问过的节点为 0 ，1 和 3 ，最大路径价值为 1 + 2 + 4 = 7 。
//
// 示例 4：
//
// [图示见题面]
//
// 输入：values = [0,1,2], edges = [[1,2,10]], maxTime = 10
// 输出：0
// 解释：
// 唯一一条路径为 0 。总花费时间为 0 。
// 唯一访问过的节点为 0 ，最大路径价值为 0 。
//
// 提示：
//
// - n == values.length
//
// - 1 <= n <= 1000
//
// - 0 <= values[i] <= 10^8
//
// - 0 <= edges.length <= 2000
//
// - edges[j].length == 3
//
// - 0 <= u_j < v_j <= n - 1
//
// - 10 <= time_j, maxTime <= 100
//
// - [u_j, v_j] 所有节点对 互不相同 。
//
// - 每个节点 至多有四条 边。
//
// - 图可能不连通。
//
// 【算法思路】
// 题目中 maxTime <= 100 且每条边耗时 >= 10，因此合法路径最多经过 10 条边；又每个节点度数至多为 4，直接 DFS 枚举所有不超过 maxTime 的路径总状态数很小。
// 维护当前节点 u、已耗时 cost、累计价值 value 及访问标记 vis：每次回到节点 0 时更新最大价值 ans；遍历邻居 (v, t) 且 cost + t <= maxTime 时，若 v 已访问则不重复加价值直接递归，否则标记 vis[v] 并累加 values[v] 递归，回溯时还原 vis[v]。
// 【图示推演】
// 示例：values = [0, 32, 10, 43], edges = [[0,1,10],[1,2,15],[0,3,10]], maxTime = 49
//   起点 0：vis={0}, value=0 -> 更新 ans=0
//   0 -> 1(cost=10, val=32) -> 0(cost=20, val=32, ans=32)
//     -> 3(cost=30, val=75) -> 0(cost=40, val=75, ans=75)
// 最终最大路径价值为 75。
// 【复杂度分析】
// 时间复杂度：O(n + m + 4^(maxTime / minTime))，其中 maxTime / minTime <= 10。
// 空间复杂度：O(n + m)，用于存储邻接表、访问数组及递归栈。
// ============================================================================
// clang-format on

class Solution {
    private List<int[]>[] g;
    private boolean[] vis;
    private int[] values;
    private int maxTime;
    private int ans;

    public int maximalPathQuality(int[] values, int[][] edges, int maxTime) {
        int n = values.length;
        g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (var e : edges) {
            int u = e[0], v = e[1], t = e[2];
            g[u].add(new int[] {v, t});
            g[v].add(new int[] {u, t});
        }
        vis = new boolean[n];
        vis[0] = true;
        this.values = values;
        this.maxTime = maxTime;
        dfs(0, 0, values[0]);
        return ans;
    }

    private void dfs(int u, int cost, int value) {
        // 路径回到起点 0 时更新全局最大价值
        if (u == 0) {
            ans = Math.max(ans, value);
        }
        for (var e : g[u]) {
            int v = e[0], t = e[1];
            // 仅扩展总耗时不超过 maxTime 的相邻边
            if (cost + t <= maxTime) {
                if (vis[v]) {
                    dfs(v, cost + t, value);
                } else {
                    // 首次访问节点 v 时累加 values[v]，回溯时清除 vis[v]
                    vis[v] = true;
                    dfs(v, cost + t, value + values[v]);
                    vis[v] = false;
                }
            }
        }
    }
}