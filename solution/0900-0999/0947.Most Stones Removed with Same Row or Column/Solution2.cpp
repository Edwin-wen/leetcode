// clang-format off
// ============================================================================
// 947. 移除最多的同行或同列石头 - 方法二：并查集（行列映射优化）
// 【算法思路】
// 为避免两两枚举石头带来的 O(n^2) 开销，可将行号 x 与列号 y + m（m = 10001 作为偏移量区分行列）直接作为并查集节点。
// 遍历每块石头 (x, y)，将行节点 x 与列节点 y + m 合并；同一行或同一列的石头会自动连通到同一集合。最后统计所有石头行节点的不同根节点个数（即连通分量数），用石头总数减去该值即为答案。
// 【图示推演】
// 例：stones = [[0,0], [0,1], [1,0]]，偏移量 m = 10001
// (0,0)：合并 行0 与 列10001
// (0,1)：合并 行0 与 列10002 -> {行0, 列10001, 列10002}
// (1,0)：合并 行1 与 列10001 -> 全部连通为 1 个集合，答案 = 3 - 1 = 2。
// 【复杂度分析】
// 时间复杂度：O(n * alpha(m))，其中 m = 10001。空间复杂度：O(m)。
// ============================================================================
// clang-format on

class UnionFind {
public:
    UnionFind(int n) {
        p = vector<int>(n);
        size = vector<int>(n, 1);
        iota(p.begin(), p.end(), 0);
    }

    bool unite(int a, int b) {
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

    int find(int x) {
        if (p[x] != x) {
            // 路径压缩查找根节点
            p[x] = find(p[x]);
        }
        return p[x];
    }

private:
    vector<int> p, size;
};

class Solution {
public:
    int removeStones(vector<vector<int>>& stones) {
        int m = 10001;
        UnionFind uf(m << 1);
        for (auto& st : stones) {
            // 将行坐标与偏移后的列坐标合并到同一连通块
            uf.unite(st[0], st[1] + m);
        }
        unordered_set<int> s;
        for (auto& st : stones) {
            // 统计不同连通分量的根节点个数
            s.insert(uf.find(st[0]));
        }
        // 总石头数减去连通分量数即为最大移除数
        return stones.size() - s.size();
    }
};