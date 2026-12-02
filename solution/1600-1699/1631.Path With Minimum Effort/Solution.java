// clang-format off
// ============================================================================
// 1631. 最小体力消耗路径 - 方法一：Kruskal 思想 + 并查集
// 【算法思路】
// 将每个格子视为图的顶点，相邻两格的高度差绝对值视为无向边权，问题等价于求起点 (0, 0) 到终点 (m-1, n-1) 的最小瓶颈路径。
// 收集所有向右、向下的相邻边并按边权升序排序，依次用并查集合并边的两端点；一旦起点 0 与终点 m*n-1 首次连通，当前加入的边权即为最小体力消耗值。
// 【图示推演】
// 以 heights = [[1,2,2],[3,8,2],[5,3,5]] 为例：
// 边权 0：(0,1)-(0,2), (0,2)-(1,2) 合并
// 边权 1：(0,0)-(0,1) 合并
// 边权 2：(0,0)-(1,0), (1,0)-(2,0), (2,0)-(2,1), (2,1)-(2,2) 合并 -> 起点与终点连通，返回 2
// 【复杂度分析】
// 时间复杂度：O(mn log(mn))，边数约为 2mn，排序耗时 O(mn log(mn))。
// 空间复杂度：O(mn)，存储边集与并查集数组。
// ============================================================================
// clang-format on

class UnionFind {
    private final int[] p;
    private final int[] size;

    public UnionFind(int n) {
        p = new int[n];
        size = new int[n];
        for (int i = 0; i < n; ++i) {
            p[i] = i;
            size[i] = 1;
        }
    }

    public int find(int x) {
        if (p[x] != x) {
            p[x] = find(p[x]);
        }
        return p[x];
    }

    public boolean union(int a, int b) {
        int pa = find(a), pb = find(b);
        if (pa == pb) {
            return false;
        }
        if (size[pa] > size[pb]) {
            p[pb] = pa;
            size[pa] += size[pb];
        } else {
            p[pa] = pb;
            size[pb] += size[pa];
        }
        return true;
    }

    public boolean connected(int a, int b) {
        return find(a) == find(b);
    }
}

class Solution {
    public int minimumEffortPath(int[][] heights) {
        int m = heights.length, n = heights[0].length;
        UnionFind uf = new UnionFind(m * n);
        List<int[]> edges = new ArrayList<>();
        int[] dirs = {1, 0, 1};
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                for (int k = 0; k < 2; ++k) {
                    int x = i + dirs[k], y = j + dirs[k + 1];
                    if (x >= 0 && x < m && y >= 0 && y < n) {
                        int d = Math.abs(heights[i][j] - heights[x][y]);
                        // 添加相邻格子之间的边及高度差权重
                        edges.add(new int[] {d, i * n + j, x * n + y});
                    }
                }
            }
        }
        // 按边权升序排序
        Collections.sort(edges, (a, b) -> a[0] - b[0]);
        for (int[] e : edges) {
            uf.union(e[1], e[2]);
            // 合并至起点与终点连通时立即返回当前边权
            if (uf.connected(0, m * n - 1)) {
                return e[0];
            }
        }
        return 0;
    }
}