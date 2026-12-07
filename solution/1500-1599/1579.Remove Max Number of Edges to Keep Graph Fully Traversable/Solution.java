// clang-format off
// ============================================================================
// 1579. 保证图可完全遍历 - 方法一：贪心 + 并查集
//
// 【题目描述】
// Alice 和 Bob 共有一个无向图，其中包含 n 个节点和 3 种类型的边：
//
// - 类型 1：只能由 Alice 遍历。
//
// - 类型 2：只能由 Bob 遍历。
//
// - 类型 3：Alice 和 Bob 都可以遍历。
//
// 给你一个数组 edges ，其中 edges[i] = [type_i, u_i, v_i] 表示节点 u_i 和 v_i 之间存在类型为 type_i 的双向边。请你在保证图仍能够被 Alice和 Bob 完全遍历的前提下，找出可以删除的最大边数。如果从任何节点开始，Alice 和 Bob 都可以到达所有其他节点，则认为图是可以完全遍历的。
//
// 返回可以删除的最大边数，如果 Alice 和 Bob 无法完全遍历图，则返回 -1 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：n = 4, edges = [[3,1,2],[3,2,3],[1,1,3],[1,2,4],[1,1,2],[2,3,4]]
// 输出：2
// 解释：如果删除 [1,1,2] 和 [1,1,3] 这两条边，Alice 和 Bob 仍然可以完全遍历这个图。再删除任何其他的边都无法保证图可以完全遍历。所以可以删除的最大边数是 2 。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：n = 4, edges = [[3,1,2],[3,2,3],[1,1,4],[2,1,4]]
// 输出：0
// 解释：注意，删除任何一条边都会使 Alice 和 Bob 无法完全遍历这个图。
//
// 示例 3：
//
// [图示见题面]
//
// 输入：n = 4, edges = [[3,2,3],[1,1,2],[2,3,4]]
// 输出：-1
// 解释：在当前图中，Alice 无法从其他节点到达节点 4 。类似地，Bob 也不能达到节点 1 。因此，图无法完全遍历。
//
// 提示：
//
// - 1 <= n <= 10^5
//
// - 1 <= edges.length <= min(10^5, 3 * n * (n-1) / 2)
//
// - edges[i].length == 3
//
// - 1 <= edges[i][0] <= 3
//
// - 1 <= edges[i][1] < edges[i][2] <= n
//
// - 所有元组 (type_i, u_i, v_i) 互不相同
//
// 【算法思路】
// 1. 类型 3 公共边可同时连通 Alice 与 Bob 两张图，性价比高于独占边，因此贪心优先处理所有类型 3 边。
// 2. 使用两个并查集 ufa、ufb 分别维护 Alice 与 Bob 的连通分量数：遍历类型 3 边，若两端已连通则该边冗余（ans 加 1），否则在两个并查集中同步合并。
// 3. 再遍历类型 1 与类型 2 边，分别在 ufa、ufb 中尝试合并，若两端已连通则计数删除；最后仅当 ufa.cnt == 1 且 ufb.cnt == 1 时返回 ans，否则返回 -1。
//
// 【图示推演】
// n = 4, edges = [[3,1,2],[3,2,3],[1,1,3],[1,2,4],[1,1,2],[2,3,4]]
// 公共边(type=3): 合并 (1,2),(2,3) -> ufa, ufb 连通块均为 {1,2,3}, {4}
// 独占边(type=1): (1,3)已连通->删; (2,4)合并->ufa连通; (1,2)已连通->删 (ans=2)
// 独占边(type=2): (3,4)合并->ufb连通 -> 双方连通块数均为 1，返回 2
//
// 【复杂度分析】
// - 时间复杂度：O(m * α(n))，其中 m 为边数，n 为节点数，α 为反阿克曼函数。
// - 空间复杂度：O(n)，两个并查集各需 O(n) 空间。
// ============================================================================
// clang-format on

class UnionFind {
    private int[] p;
    private int[] size;
    public int cnt;

    public UnionFind(int n) {
        p = new int[n];
        size = new int[n];
        for (int i = 0; i < n; ++i) {
            p[i] = i;
            size[i] = 1;
        }
        cnt = n;
    }

    public int find(int x) {
        if (p[x] != x) {
            p[x] = find(p[x]);
        }
        return p[x];
    }

    public boolean union(int a, int b) {
        int pa = find(a - 1), pb = find(b - 1);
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
        --cnt;
        return true;
    }
}

class Solution {
    public int maxNumEdgesToRemove(int n, int[][] edges) {
        UnionFind ufa = new UnionFind(n);
        UnionFind ufb = new UnionFind(n);
        int ans = 0;
        for (var e : edges) {
            int t = e[0], u = e[1], v = e[2];
            // 优先处理类型 3 公共边：若两端尚未连通则双方同时合并，否则计为可删除
            if (t == 3) {
                if (ufa.union(u, v)) {
                    ufb.union(u, v);
                } else {
                    ++ans;
                }
            }
        }
        for (var e : edges) {
            int t = e[0], u = e[1], v = e[2];
            // 处理类型 1（Alice）与类型 2（Bob）独占边，已连通则冗余可删
            if (t == 1 && !ufa.union(u, v)) {
                ++ans;
            }
            if (t == 2 && !ufb.union(u, v)) {
                ++ans;
            }
        }
        // 仅当 Alice 与 Bob 的图均完全连通（连通分量数为 1）时有解
        return ufa.cnt == 1 && ufb.cnt == 1 ? ans : -1;
    }
}