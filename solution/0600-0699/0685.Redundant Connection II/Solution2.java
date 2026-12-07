// clang-format off
// ============================================================================
// 685. 冗余连接 II - 方法二：入度统计 + 并查集（按秩合并模板）
//
// 【题目描述】
// 在本问题中，有根树指满足以下条件的 有向 图。该树只有一个根节点，所有其他节点都是该根节点的后继。该树除了根节点之外的每一个节点都有且只有一个父节点，而根节点没有父节点。
//
// 输入一个有向图，该图由一个有着 n 个节点（节点值不重复，从 1 到 n）的树及一条附加的有向边构成。附加的边包含在 1 到 n 中的两个不同顶点间，这条附加的边不属于树中已存在的边。
//
// 结果图是一个以边组成的二维数组 edges 。 每个元素是一对 [u_i, v_i]，用以表示 有向 图中连接顶点 u_i 和顶点 v_i 的边，其中 u_i 是 v_i 的一个父节点。
//
// 返回一条能删除的边，使得剩下的图是有 n 个节点的有根树。若有多个答案，返回最后出现在给定二维数组的答案。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：edges = [[1,2],[1,3],[2,3]]
// 输出：[2,3]
//
// 示例 2：
//
// [图示见题面]
//
// 输入：edges = [[1,2],[2,3],[3,4],[4,1],[1,5]]
// 输出：[4,1]
//
// 提示：
//
// - n == edges.length
//
// - 3 <= n <= 1000
//
// - edges[i].length == 2
//
// - 1 <= u_i, v_i <= n
//
// 【算法思路】
// 与方法一分类讨论完全一致，将并查集封装为带「路径压缩」与「按集合大小合并」的 UnionFind 模板。
// 先统计每个节点的入度，若存在入度为 2 的节点，收集指向它的两条边索引 dup[0]、dup[1]；优先假设删除靠后的 dup[1]，用 uf.union 校验其余边是否无环，若成环则改删 dup[0]。
// 若无入度为 2 的节点，则附加边必然指向原根节点形成有向环，顺序调用 uf.union 直到首次返回 false 即为冗余边。
//
// 【图示推演】
// 示例：edges = [[1,2], [1,3], [2,3]]
// 入度统计：ind = [0, 1, 2] -> 节点 3 入度为 2，dup = [1([1,3]), 2([2,3])]
// 跳过 dup[1]=[2,3]，检验 [1,2] 与 [1,3]：uf.union 均返回 true（无环）
// 因此保留前边、删去较后出现的 dup[1] = [2,3]
//
// 【复杂度分析】
// - 时间复杂度：O(n * alpha(n))，其中 alpha 为反阿克曼函数。
// - 空间复杂度：O(n)，入度数组与并查集各占用 O(n) 空间。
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
        // 同根合并失败，表明当前边构成环
        if (pa == pb) {
            return false;
        }
        // 按集合大小合并，减少查找深度
        if (size[pa] > size[pb]) {
            p[pb] = pa;
            size[pa] += size[pb];
        } else {
            p[pa] = pb;
            size[pb] += size[pa];
        }
        return true;
    }
}

class Solution {
    public int[] findRedundantDirectedConnection(int[][] edges) {
        int n = edges.length;
        int[] ind = new int[n];
        // 统计各节点入度
        for (var e : edges) {
            ++ind[e[1] - 1];
        }
        List<Integer> dup = new ArrayList<>();
        for (int i = 0; i < n; ++i) {
            // 记录指向入度为 2 节点的两条边索引
            if (ind[edges[i][1] - 1] == 2) {
                dup.add(i);
            }
        }
        UnionFind uf = new UnionFind(n);
        if (!dup.isEmpty()) {
            for (int i = 0; i < n; ++i) {
                // 先假设删除 dup.get(1)，若剩余边仍有环则返回 dup.get(0)
                if (i == dup.get(1)) {
                    continue;
                }
                if (!uf.union(edges[i][0] - 1, edges[i][1] - 1)) {
                    return edges[dup.get(0)];
                }
            }
            return edges[dup.get(1)];
        }
        for (int i = 0;; ++i) {
            // 无入度 2 节点时，首次 union 返回 false 的边即为冗余边
            if (!uf.union(edges[i][0] - 1, edges[i][1] - 1)) {
                return edges[i];
            }
        }
    }
}
