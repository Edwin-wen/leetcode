// clang-format off
// ============================================================================
// 3613. 最小化连通分量的最大成本 - 方法一：排序 + 并查集
//
// 【算法思路】
// 若 k == n，可移除所有边使每个节点成为孤立分量，最大成本为 0。
// 否则采用 Kruskal 最小生成树思想：将所有边按边权升序排序，初始时有 n 个独立连通分量。
// 从小到大依次合并边的两个端点，每成功合并一次连通分量数 cnt 减 1；当 cnt 首次 <= k 时，剩余更大的边均可移除，当前边权 w 即为最小的最大连通分量成本。
//
// 【图示推演】
// 以 n = 5, edges = [[0,1,4],[1,2,3],[1,3,2],[3,4,6]], k = 2 为例：
// 按权排序：[1,3,2], [1,2,3], [0,1,4], [3,4,6]，初始 cnt = 5
// 加 [1,3,2] -> cnt = 4；加 [1,2,3] -> cnt = 3
// 加 [0,1,4] -> cnt = 2 <= k，立即返回 w = 4
//
// 【复杂度分析】
// 时间复杂度 O(m log m + m * alpha(n))，空间复杂度 O(n)，其中 n 为节点数，m 为边数。
// ============================================================================
// clang-format on

class Solution {
public:
    int minCost(int n, vector<vector<int>>& edges, int k) {
        // 当允许的连通分量数等于节点数时，移除全部边即可得最大成本 0
        if (k == n) {
            return 0;
        }
        vector<int> p(n);
        ranges::iota(p, 0);
        // 按边权升序排序，按 Kruskal 顺序逐步合并
        ranges::sort(edges, {}, [](const auto& e) { return e[2]; });
        auto find = [&](this auto&& find, int x) -> int {
            if (p[x] != x) {
                p[x] = find(p[x]);
            }
            return p[x];
        };
        int cnt = n;
        for (const auto& e : edges) {
            int u = e[0], v = e[1], w = e[2];
            int pu = find(u), pv = find(v);
            if (pu != pv) {
                p[pu] = pv;
                // 连通分量数首次降至不超过 k 时，当前边权即为最小最大成本
                if (--cnt <= k) {
                    return w;
                }
            }
        }
        return 0;
    }
};