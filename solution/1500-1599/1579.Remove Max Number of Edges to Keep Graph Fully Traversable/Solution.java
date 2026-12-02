// clang-format off
// ============================================================================
// 1579. 保证图可完全遍历 - 方法一：贪心 + 并查集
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