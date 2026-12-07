// clang-format off
// ============================================================================
// 1971. 寻找图中是否存在路径 - 方法三：并查集
//
// 【题目描述】
// 有一个具有 n 个顶点的 双向 图，其中每个顶点标记从 0 到 n - 1（包含 0 和 n - 1）。图中的边用一个二维整数数组 edges 表示，其中 edges[i] = [u_i, v_i] 表示顶点 ui 和顶点 vi 之间的双向边。 每个顶点对由 最多一条 边连接，并且没有顶点存在与自身相连的边。
//
// 请你确定是否存在从顶点 source 开始，到顶点 destination 结束的 有效路径 。
//
// 给你数组 edges 和整数 n、source 和 destination，如果从 source 到 destination 存在 有效路径 ，则返回 true，否则返回 false 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：n = 3, edges = [[0,1],[1,2],[2,0]], source = 0, destination = 2
// 输出：true
// 解释：存在由顶点 0 到顶点 2 的路径:
// - 0 → 1 → 2
// - 0 → 2
//
// 示例 2：
//
// [图示见题面]
//
// 输入：n = 6, edges = [[0,1],[0,2],[3,5],[5,4],[4,3]], source = 0, destination = 5
// 输出：false
// 解释：不存在由顶点 0 到顶点 5 的路径.
//
// 提示：
//
// - 1 <= n <= 2 * 10^5
//
// - 0 <= edges.length <= 2 * 10^5
//
// - edges[i].length == 2
//
// - 0 <= u_i, v_i <= n - 1
//
// - u_i != v_i
//
// - 0 <= source, destination <= n - 1
//
// - 不存在重复边
//
// - 不存在指向顶点自身的边
//
// 【算法思路】
// 1. 本题仅需判断无向图中两点是否连通，无需输出具体路径，适合使用并查集维护连通分量。
// 2. 遍历每条边 [u, v]，调用 union(u, v) 合并两端点所在集合（配合路径压缩与按秩/按大小合并）。
// 3. 最终只需判断 find(source) == find(destination) 即可。
//
// 【图示推演】
// 示例：n = 3, edges = [[0,1],[1,2],[2,0]], source = 0, destination = 2
//   union(0, 1) -> {0, 1}, {2}
//   union(1, 2) -> {0, 1, 2}
//   find(0) == find(2) -> 返回 true
//
// 【复杂度分析】
// 时间复杂度：O(n + m * α(n))，其中 α 为反阿克曼函数，近似线性。
// 空间复杂度：O(n)，仅需存储并查集的父节点与集合大小数组，无需建邻接表。
// ============================================================================
// clang-format on

class UnionFind {
    private int[] p;
    private int[] size;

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
            // 路径压缩查找根节点
            p[x] = find(p[x]);
        }
        return p[x];
    }

    public void union(int a, int b) {
        int pa = find(a), pb = find(b);
        if (pa != pb) {
            if (size[pa] > size[pb]) {
                p[pb] = pa;
                size[pa] += size[pb];
            } else {
                p[pa] = pb;
                size[pb] += size[pa];
            }
        }
    }
}

class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        UnionFind uf = new UnionFind(n);
        for (var e : edges) {
            // 将无向边两端点合并到同一连通分量
            uf.union(e[0], e[1]);
        }
        // 判断起点与终点是否属于同一连通分量
        return uf.find(source) == uf.find(destination);
    }
}
