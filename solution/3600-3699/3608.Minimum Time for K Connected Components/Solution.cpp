// clang-format off
// ============================================================================
// 3608. 包含 K 个连通分量需要的最小时间 - 方法一：并查集
//
// 【算法思路】
// 正面随时间推移不断删边难以直接用并查集维护，因此将过程倒流：将所有边按移除时间升序排序，再从时间最大的边开始逆序加回图中。
// 初始时图中无边，连通分量数 cnt = n。每成功合并两个不同连通分量，cnt 减 1。
// 一旦 cnt 首次严格小于 k，说明若保留当前边（即 t 小于当前边的时间），连通分量数就不足 k，因此必须移除当前边，当前边的时间 t 即为最小时间；若全部边加完后 cnt 仍 >= k，则返回 0。
//
// 【图示推演】
// 以 n = 3, edges = [[0,1,2], [1,2,4]], k = 3 为例：
// 按时间降序加边，初始 cnt = 3
// 加入边 [1,2,4]：合并 1 与 2，cnt = 2 < 3 -> 立即返回 t = 4
// 说明在 t = 4 移除 [1,2] 及更早边后，图恰好有 3 个连通分量
//
// 【复杂度分析】
// 时间复杂度 O(m log m + m * alpha(n))，空间复杂度 O(n)，其中 n 为点数，m 为边数。
// ============================================================================
// clang-format on

class UnionFind {
public:
    vector<int> p;
    vector<int> size;

    UnionFind(int n) {
        p.resize(n);
        size.resize(n, 1);
        for (int i = 0; i < n; i++) {
            p[i] = i;
        }
    }

    int find(int x) {
        if (p[x] != x) {
            p[x] = find(p[x]);
        }
        return p[x];
    }

    bool unite(int a, int b) {
        int pa = find(a);
        int pb = find(b);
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
};

class Solution {
public:
    int minTime(int n, vector<vector<int>>& edges, int k) {
        // 将所有边按移除时间升序排序，便于后续逆序加边
        sort(edges.begin(), edges.end(), [](const vector<int>& a, const vector<int>& b) {
            return a[2] < b[2];
        });

        UnionFind uf(n);
        int cnt = n;

        // 时间倒流：从最晚被移除的边开始依次合并连通分量
        for (int i = edges.size() - 1; i >= 0; i--) {
            int u = edges[i][0];
            int v = edges[i][1];
            int t = edges[i][2];

            if (uf.unite(u, v)) {
                cnt--;
                // 连通分量数首次小于 k 时，当前边的时间即为必须移除的最小时间
                if (cnt < k) {
                    return t;
                }
            }
        }
        return 0;
    }
};
