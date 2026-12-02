// clang-format off
// ============================================================================
// 1135. 最低成本连通所有城市 - 方法一：Kruskal 最小生成树 + 并查集
//
// 【算法思路】
// 将城市视为图顶点、连接视为无向带权边，求连通所有 n 个城市的最小总成本即求无向图的最小生成树（MST）权值和。
// 使用 Kruskal 算法：先将所有边按连接成本从小到大排序，并用带路径压缩的并查集维护连通分量数（初值为 n）。
// 依次考察每条边 (x, y, cost)：若两城市尚不连通则合并并累加 cost，同时连通分量数减 1；当连通分量数降为 1 时说明全图已连通，提前返回累加成本，若遍历完所有边仍大于 1 则返回 -1。
//
// 【图示推演】
// 示例：n = 3, connections = [[1,2,5],[1,3,6],[2,3,1]]
// 按成本排序：[[2,3,1], [1,2,5], [1,3,6]]；初始连通块数 n=3
// 边 (2,3,1): 未连通 -> 合并 {2,3}, ans=1, 连通块数 n=2
// 边 (1,2,5): 未连通 -> 合并 {1,2,3}, ans=6, 连通块数 n=1 -> 立即返回 6
//
// 【复杂度分析】
// - 时间复杂度：O(m log m + m * α(n))，其中 m 为边数，排序耗时 O(m log m)，并查集操作近似线性。
// - 空间复杂度：O(n)（不含排序栈空间），用于维护长度为 n 的并查集父指针数组。
// ============================================================================
// clang-format on

class Solution {
    private int[] p;

    public int minimumCost(int n, int[][] connections) {
        // 依据边权 connections[i][2] 升序排序以执行 Kruskal 算法
        Arrays.sort(connections, Comparator.comparingInt(a -> a[2]));
        p = new int[n];
        for (int i = 0; i < n; ++i) {
            p[i] = i;
        }
        int ans = 0;
        for (int[] e : connections) {
            int x = e[0] - 1, y = e[1] - 1, cost = e[2];
            // 若端点已属同一集合则丢弃该边；否则合并集合并累加费用
            if (find(x) == find(y)) {
                continue;
            }
            p[find(x)] = find(y);
            ans += cost;
            // 每合并一次连通分量减 1，降至 1 时直接返回结果
            if (--n == 1) {
                return ans;
            }
        }
        return -1;
    }

    private int find(int x) {
        if (p[x] != x) {
            p[x] = find(p[x]);
        }
        return p[x];
    }
}