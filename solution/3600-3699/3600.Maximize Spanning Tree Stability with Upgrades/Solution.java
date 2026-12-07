// clang-format off
// ============================================================================
// 3600. 升级后最大生成树稳定性 - 方法一：二分查找 + 并查集
//
// 【题目描述】
// 给你一个整数 n，表示编号从 0 到 n - 1 的 n 个节点，以及一个 edges 列表，其中 edges[i] = [u_i, v_i, s_i, must_i]：
//
// - u_i 和 v_i 表示节点 u_i 和 v_i 之间的一条无向边。
//
// - s_i 是该边的强度。
//
// - must_i 是一个整数（0 或 1）。如果 must_i == 1，则该边 必须 包含在生成树中，且 不能升级 。
//
// 你还有一个整数 k，表示你可以执行的最多 升级 次数。每次升级会使边的强度 翻倍 ，且每条可升级边（即 must_i == 0）最多只能升级一次。
//
// 一个生成树的 稳定性 定义为其中所有边的 最小 强度。
//
// 返回任何有效生成树可能达到的 最大 稳定性。如果无法连接所有节点，返回 -1。
//
// 注意： 图的一个 生成树（spanning tree）是该图中边的一个子集，它满足以下条件：
//
// - 将所有节点连接在一起（即图是 连通的 ）。
//
// - 不 形成任何环。
//
// - 包含 恰好 n - 1 条边，其中 n 是图中节点的数量。
//
// 示例 1：
//
// 输入： n = 3, edges = [[0,1,2,1],[1,2,3,0]], k = 1
//
// 输出： 2
//
// 解释：
//
// - 边 [0,1] 强度为 2，必须包含在生成树中。
//
// - 边 [1,2] 是可选的，可以使用一次升级将其强度从 3 提升到 6。
//
// - 最终的生成树包含这两条边，强度分别为 2 和 6。
//
// - 生成树中的最小强度是 2，即最大可能稳定性。
//
// 示例 2：
//
// 输入： n = 3, edges = [[0,1,4,0],[1,2,3,0],[0,2,1,0]], k = 2
//
// 输出： 6
//
// 解释：
//
// - 所有边都是可选的，且最多可以进行 k = 2 次升级。
//
// - 将边 [0,1] 从 4 升级到 8，将边 [1,2] 从 3 升级到 6。
//
// - 生成树包含这两条边，强度分别为 8 和 6。
//
// - 生成树中的最小强度是 6，即最大可能稳定性。
//
// 示例 3：
//
// 输入： n = 3, edges = [[0,1,1,1],[1,2,1,1],[2,0,1,1]], k = 0
//
// 输出： -1
//
// 解释：
//
// - 所有边都是必选的，构成了一个环，这违反了生成树无环的性质。因此返回 -1。
//
// 提示：
//
// - 2 <= n <= 10^5
//
// - 1 <= edges.length <= 10^5
//
// - edges[i] = [u_i, v_i, s_i, must_i]
//
// - 0 <= u_i, v_i < n
//
// - u_i != v_i
//
// - 1 <= s_i <= 10^5
//
// - must_i 是 0 或 1。
//
// - 0 <= k <= n
//
// - 没有重复的边。
//
// 【算法思路】
// 生成树的稳定性是所有树边强度的最小值，具有单调性，因此可对答案稳定性 lim 进行二分查找。
// 先检验可行性与上界：将所有必选边加入并查集，若必选边成环则直接返回 -1，并记录必选边的最小强度 mn 作为二分上界；再加入所有边检查整图是否连通，不连通则返回 -1。
// 判定函数 check(lim) 中，先无代价合并所有强度 >= lim 的边，再最多消耗 k 次升级合并满足 2 * s >= lim 且能连通不同分量的边，最终判断连通分量数是否为 1。
//
// 【图示推演】
// 以 n = 3, edges = [[0,1,2,1], [1,2,3,0]], k = 1 为例：
// 必选边 [0,1] 强度 2 -> 上界 mn = 2，整图连通
// 二分检查 lim = 2：边 [0,1](2>=2) 与 [1,2](3>=2) 均无需升级即可连通全图 -> check(2) = true
// 最终返回最大稳定性 2
//
// 【复杂度分析】
// 时间复杂度 O((m * alpha(n) + n) * log M)，空间复杂度 O(n)，其中 n 为节点数，m 为边数，M 为边强度最大值。
// ============================================================================
// clang-format on

class UnionFind {
    int[] p, size;
    int cnt;

    UnionFind(int n) {
        p = new int[n];
        size = new int[n];
        cnt = n;
        for (int i = 0; i < n; i++) {
            p[i] = i;
            size[i] = 1;
        }
    }

    int find(int x) {
        if (p[x] != x) {
            p[x] = find(p[x]);
        }
        return p[x];
    }

    boolean union(int a, int b) {
        int pa = find(a), pb = find(b);
        if (pa == pb) return false;
        if (size[pa] > size[pb]) {
            p[pb] = pa;
            size[pa] += size[pb];
        } else {
            p[pa] = pb;
            size[pb] += size[pa];
        }
        cnt--;
        return true;
    }
}

class Solution {

    int n;
    int[][] edges;
    int k;

    private boolean check(int lim) {
        UnionFind uf = new UnionFind(n);

        for (int[] e : edges) {
            int u = e[0], v = e[1], s = e[2];
            // 优先无代价合并所有原始强度已达到 lim 的边
            if (s >= lim) {
                uf.union(u, v);
            }
        }

        int rem = k;
        for (int[] e : edges) {
            int u = e[0], v = e[1], s = e[2];
            // 再利用至多 k 次升级机会，合并升级后满足 2*s >= lim 的边
            if (s * 2 >= lim && rem > 0) {
                if (uf.union(u, v)) {
                    rem--;
                }
            }
        }

        return uf.cnt == 1;
    }

    public int maxStability(int n, int[][] edges, int k) {
        this.n = n;
        this.edges = edges;
        this.k = k;

        UnionFind uf = new UnionFind(n);
        int mn = (int) 1e6;

        for (int[] e : edges) {
            int u = e[0], v = e[1], s = e[2], must = e[3];
            if (must == 1) {
                mn = Math.min(mn, s);
                // 必选边不能成环，且其最小强度 mn 决定稳定性的上界
                if (!uf.union(u, v)) {
                    return -1;
                }
            }
        }

        for (int[] e : edges) {
            uf.union(e[0], e[1]);
        }

        if (uf.cnt > 1) {
            return -1;
        }

        int l = 1, r = mn;
        while (l < r) {
            // 在 [1, mn] 范围内二分查找最大可行稳定性
            int mid = (l + r + 1) >> 1;
            if (check(mid)) {
                l = mid;
            } else {
                r = mid - 1;
            }
        }

        return l;
    }
}
