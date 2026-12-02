// clang-format off
// ============================================================================
// 1632. 矩阵转换后的排名 - 方法一：按值分组排序 + 并查集
// 【算法思路】
// 若所有元素互不相同，按值从小到大贪心赋秩即可：每个格子的秩为所在行和列已有最大秩加 1。当存在相同元素时，同行或同列的相同元素必须拥有相同秩，且会通过行列关系产生连锁传递。
// 将矩阵元素按值分组并升序处理：对同一数值的所有位置 (i, j)，在并查集中合并行节点 i 与列节点 j + m，使连锁同值格子归入同一连通块；每个连通块共享其覆盖所有行、列的最大已有秩加 1，更新 ans、rowMax、colMax 后重置本轮用过的并查集节点。
// 【图示推演】
// 以 matrix = [[1, 2], [3, 4]] 为例：
// 值 1 在 (0,0)：rowMax[0]=0, colMax[0]=0 -> rank = 1, 更新 rowMax[0]=1, colMax[0]=1
// 值 2 在 (0,1)：max(rowMax[0]=1, colMax[1]=0) + 1 = 2；值 3 在 (1,0)：max(0, 1) + 1 = 2
// 值 4 在 (1,1)：max(rowMax[1]=2, colMax[1]=2) + 1 = 3 -> 结果 [[1,2],[2,3]]
// 【复杂度分析】
// 时间复杂度：O(mn log(mn))，按元素值排序耗时 O(mn log(mn))，每轮并查集操作与重置均摊近 O(1)。
// 空间复杂度：O(mn)，存储按值分组的坐标表、并查集与行列最大秩数组。
// ============================================================================
// clang-format on

class UnionFind {
public:
    UnionFind(int n) {
        p = vector<int>(n);
        size = vector<int>(n, 1);
        iota(p.begin(), p.end(), 0);
    }

    void unite(int a, int b) {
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

    int find(int x) {
        if (p[x] != x) {
            p[x] = find(p[x]);
        }
        return p[x];
    }

    void reset(int x) {
        p[x] = x;
        size[x] = 1;
    }

private:
    vector<int> p, size;
};

class Solution {
public:
    vector<vector<int>> matrixRankTransform(vector<vector<int>>& matrix) {
        int m = matrix.size(), n = matrix[0].size();
        map<int, vector<pair<int, int>>> d;
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                d[matrix[i][j]].push_back({i, j});
            }
        }
        vector<int> rowMax(m);
        vector<int> colMax(n);
        vector<vector<int>> ans(m, vector<int>(n));
        UnionFind uf(m + n);
        vector<int> rank(m + n);
        for (auto& [_, ps] : d) {
            for (auto& [i, j] : ps) {
                // 将同一数值格子的行节点 i 与列节点 j+m 合并，处理同行同列连锁关系
                uf.unite(i, j + m);
            }
            for (auto& [i, j] : ps) {
                // 统计每个连通块所涉及行、列的历史最大秩
                rank[uf.find(i)] = max({rank[uf.find(i)], rowMax[i], colMax[j]});
            }
            for (auto& [i, j] : ps) {
                // 连通块内所有相同值格子统一赋值为最大历史秩 + 1，并重置并查集
                ans[i][j] = rowMax[i] = colMax[j] = 1 + rank[uf.find(i)];
            }
            for (auto& [i, j] : ps) {
                uf.reset(i);
                uf.reset(j + m);
            }
        }
        return ans;
    }
};