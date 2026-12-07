// clang-format off
// ============================================================================
// 3108. 带权图里旅途的最小代价 - 方法一：贪心 + 并查集
// 【题目描述】
// 给你一个 n 个节点的带权无向图，节点编号为 0 到 n - 1 。
//
// 给你一个整数 n 和一个数组 edges ，其中 edges[i] = [u_i, v_i, w_i] 表示节点 u_i 和 v_i 之间有一条权值为 w_i 的无向边。
//
// 在图中，一趟旅途包含一系列节点和边。旅途开始和结束点都是图中的节点，且图中存在连接旅途中相邻节点的边。注意，一趟旅途可能访问同一条边或者同一个节点多次。
//
// 如果旅途开始于节点 u ，结束于节点 v ，我们定义这一趟旅途的 代价 是经过的边权按位与 AND 的结果。换句话说，如果经过的边对应的边权为 w_0, w_1, w_2, ..., w_k ，那么代价为w_0 & w_1 & w_2 & ... & w_k ，其中 & 表示按位与 AND 操作。
//
// 给你一个二维数组 query ，其中 query[i] = [s_i, t_i] 。对于每一个查询，你需要找出从节点开始 s_i ，在节点 t_i 处结束的旅途的最小代价。如果不存在这样的旅途，答案为 -1 。
//
// 返回数组 answer ，其中 answer[i] 表示对于查询 i 的 最小 旅途代价。
//
// 示例 1：
//
// 输入：n = 5, edges = [[0,1,7],[1,3,7],[1,2,1]], query = [[0,3],[3,4]]
//
// 输出：[1,-1]
//
// 解释：
//
// [图示见题面]
//
// 第一个查询想要得到代价为 1 的旅途，我们依次访问：0->1（边权为 7 ）1->2 （边权为 1 ）2->1（边权为 1 ）1->3 （边权为 7 ）。
//
// 第二个查询中，无法从节点 3 到节点 4 ，所以答案为 -1 。
//
// 示例 2：
//
// 输入：n = 3, edges = [[0,2,7],[0,1,15],[1,2,6],[1,2,1]], query = [[1,2]]
//
// 输出：[0]
//
// 解释：
//
// [图示见题面]
//
// 第一个查询想要得到代价为 0 的旅途，我们依次访问：1->2（边权为 1 ），2->1（边权 为 6 ），1->2（边权为 1 ）。
//
// 提示：
//
// - 1 <= n <= 10^5
//
// - 0 <= edges.length <= 10^5
//
// - edges[i].length == 3
//
// - 0 <= u_i, v_i <= n - 1
//
// - u_i != v_i
//
// - 0 <= w_i <= 10^5
//
// - 1 <= query.length <= 10^5
//
// - query[i].length == 2
//
// - 0 <= s_i, t_i <= n - 1
//
// 【算法思路】
// 按位与运算具有单调不增性质：参与运算的边越多，结果越小（或保持不变），且题目允许重复经过节点和边。
// 因此同一连通分量内任意两点之间的最小旅途代价，就是该连通分量内所有边权按位与的结果；若起点终点相同则代价为 0，若不在同一连通分量则无法到达返回 -1。
// 使用并查集先将所有边两端合并维护连通分量，再遍历所有边将边权按位与到所属连通分量根节点的 g[root] 上（初值 -1 即全 1），最后逐一回答查询。
// 【图示推演】
// 示例：n = 5, edges = [[0,1,7],[1,3,7],[1,2,1]], query = [[0,3],[3,4]]
// 1. 合并边：(0,1),(1,3),(1,2) -> 连通分量 {0,1,2,3}（设根为 0），独立点 {4}
// 2. 累加边权与值：g[0] = -1 & 7 & 7 & 1 = 1
// 3. 查询 [0,3]：find(0) == find(3) == 0 -> 返回 g[0] = 1
//    查询 [3,4]：find(3) != find(4) -> 返回 -1
// 【复杂度分析】
// 时间复杂度：O((n + m + q) * α(n))，其中 n、m、q 分别为节点数、边数和查询数，α 为反阿克曼函数。
// 空间复杂度：O(n)，用于存储并查集数组与各连通分量的按位与结果。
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

    public int size(int x) {
        return size[find(x)];
    }
}

class Solution {
    private UnionFind uf;
    private int[] g;

    public int[] minimumCost(int n, int[][] edges, int[][] query) {
        uf = new UnionFind(n);
        for (var e : edges) {
            // 将无向边两端节点合并到同一连通分量
            uf.union(e[0], e[1]);
        }
        g = new int[n];
        // 初始化各连通分量的边权按位与结果为 -1（二进制全 1）
        Arrays.fill(g, -1);
        for (var e : edges) {
            int root = uf.find(e[0]);
            // 将该边权按位与到所属连通分量根节点的最小代价中
            g[root] &= e[2];
        }
        int m = query.length;
        int[] ans = new int[m];
        for (int i = 0; i < m; ++i) {
            int s = query[i][0], t = query[i][1];
            ans[i] = f(s, t);
        }
        return ans;
    }

    private int f(int u, int v) {
        if (u == v) {
            return 0;
        }
        int a = uf.find(u), b = uf.find(v);
        // 同连通分量返回该分量全边按位与值，否则不可达返回 -1
        return a == b ? g[a] : -1;
    }
}