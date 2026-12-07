// clang-format off
// ============================================================================
// 684. 冗余连接 - 方法二：并查集（按秩合并模板）
//
// 【题目描述】
// 树可以看成是一个连通且 无环 的 无向 图。
//
// 给定一个图，该图从一棵 n 个节点 (节点值 1～n) 的树中添加一条边后获得。添加的边的两个不同顶点编号在 1 到 n 中间，且这条附加的边不属于树中已存在的边。图的信息记录于长度为 n 的二维数组 edges ，edges[i] = [a_i, b_i] 表示图中在 ai 和 bi 之间存在一条边。
//
// 请找出一条可以删去的边，删除后可使得剩余部分是一个有着 n 个节点的树。如果有多个答案，则返回数组 edges 中最后出现的那个。
//
// 示例 1：
//
// [图示见题面]
//
// 输入: edges = [[1,2], [1,3], [2,3]]
// 输出: [2,3]
//
// 示例 2：
//
// [图示见题面]
//
// 输入: edges = [[1,2], [2,3], [3,4], [1,4], [1,5]]
// 输出: [1,4]
//
// 提示:
//
// - n == edges.length
//
// - 3 <= n <= 1000
//
// - edges[i].length == 2
//
// - 1 <= ai < bi <= edges.length
//
// - ai != bi
//
// - edges 中无重复元素
//
// - 给定的图是连通的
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
