// clang-format off
// ============================================================================
// 1101. 彼此熟识的最早时间 - 方法二：排序 + 按秩（大小）合并并查集
// 【算法思路】
// 与方法一相同，先将日志按时间戳升序排序，再依次合并结交的两人并维护剩余连通分量数 n。
// 本方法将并查集封装为独立的 UnionFind 类，同时结合路径压缩与按集合大小合并（小树挂到大树下），union 仅在真正发生合并时返回 true，进一步保证树高平衡。
// 【图示推演】
// 以 n=4, logs=[[1,0,1], [2,2,3], [3,0,2]] 为例：
//   t=1 unite(0,1) 返回 true -> n=3, size[root]=2
//   t=2 unite(2,3) 返回 true -> n=2, size[root]=2
//   t=3 unite(0,2) 返回 true -> n=1 -> 全体连通，返回 3
// 【复杂度分析】
// 时间复杂度：O(m log m + m * α(n))，m 为日志条数；空间复杂度：O(n)，存储父节点与集合大小数组。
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
        // 按集合大小合并，将小树合并到大树下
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
            // 查找根节点并执行路径压缩
            p[x] = find(p[x]);
        }
        return p[x];
    }

private:
    vector<int> p, size;
};

class Solution {
public:
    int earliestAcq(vector<vector<int>>& logs, int n) {
        sort(logs.begin(), logs.end());
        UnionFind uf(n);
        for (auto& log : logs) {
            int t = log[0], x = log[1], y = log[2];
            // 若两人原本不连通则合并，连通块减为 1 时返回当前时间戳
            if (uf.unite(x, y) && --n == 1) {
                return t;
            }
        }
        return -1;
    }
};