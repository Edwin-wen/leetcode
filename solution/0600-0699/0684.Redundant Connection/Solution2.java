// clang-format off
// ============================================================================
// 684. 冗余连接 - 方法二：并查集（按秩合并模板）
//
// 【算法思路】
// 在方法一基础上将并查集封装为独立结构 UnionFind，同时使用「路径压缩」与「按集合大小合并（按秩合并）」两种优化。
// 每次调用 union(a - 1, b - 1) 时，若两节点根节点相同则返回 false，表示该边导致成环；否则将较小集合并入较大集合并返回 true。
// 按 edges 顺序逐条合并，遇到的第一条使 union 返回 false 的边即为环中最后出现的冗余边。
//
// 【图示推演】
// 示例：edges = [[1,2], [2,3], [3,4], [1,4], [1,5]]（0-based：0..4）
// 初始 p = [0,1,2,3,4], size = [1,1,1,1,1]
// 1) [1,2] -> 合并 {0,1}，size=2
// 2) [2,3] -> 合并 {0,1,2}，size=3
// 3) [3,4] -> 合并 {0,1,2,3}，size=4
// 4) [1,4] -> find(0) 与 find(3) 根相同，union 返回 false -> 返回 [1,4]
//
// 【复杂度分析】
// - 时间复杂度：O(n * alpha(n))，其中 alpha 为反阿克曼函数，可视为近似 O(n)。
// - 空间复杂度：O(n)，维护父节点数组 p 与集合大小数组 size。
// ============================================================================
// clang-format on

class UnionFind {
    private final int[] p;
    private final int[] size;

    public UnionFind(int n) {
        // 初始化父数组 p 与集合大小数组 size
        p = new int[n];
        size = new int[n];
        for (int i = 0; i < n; ++i) {
            p[i] = i;
            size[i] = 1;
        }
    }

    public int find(int x) {
        // 查找根节点同时完成路径压缩
        if (p[x] != x) {
            p[x] = find(p[x]);
        }
        return p[x];
    }

    public boolean union(int a, int b) {
        int pa = find(a), pb = find(b);
        // 若已连通则返回 false，表示构成环
        if (pa == pb) {
            return false;
        }
        // 按秩（集合大小）合并，控制树高增长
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
    public int[] findRedundantConnection(int[][] edges) {
        UnionFind uf = new UnionFind(edges.length);
        for (int i = 0;; ++i) {
            // 顺序遍历边集，首次 union 返回 false 时即为答案
            if (!uf.union(edges[i][0] - 1, edges[i][1] - 1)) {
                return edges[i];
            }
        }
    }
}
