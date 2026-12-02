// clang-format off
// ============================================================================
// 839. 相似字符串组 - 方法一：并查集
// 【算法思路】
// 题目保证 strs 中所有字符串互为字母异位词，因此两个字符串相似（相等或交换两个位置后相等）当且仅当它们对应位置字符不同的个数 diff <= 2。
// 相似关系具有传递性，相似字符串组的数量即无向图的连通分量个数，适合用带路径压缩和按秩合并的并查集维护。
// 初始连通分量数为 n，枚举所有字符串对 (i, j)：若 diff <= 2 且并查集合并成功，则连通分量数减 1；最终剩余的连通分量数即为答案。
// 【图示推演】
// 以 strs = [「tars」, 「rats」, 「arts」, 「star」] 为例（初始 cnt = 4）：
//   (0,1) tars vs rats: diff=2 -> 合并，cnt=3 ({0,1}, {2}, {3})
//   (1,2) rats vs arts: diff=2 -> 合并，cnt=2 ({0,1,2}, {3})
//   star 与其余串 diff 均 > 2 -> 独立成组，最终返回 2。
// 【复杂度分析】
// 时间复杂度：O(n^2 * (m + α(n)))，枚举 O(n^2) 对字符串，每对比较耗时 O(m)。
// 空间复杂度：O(n)，用于并查集的父指针数组与集合大小数组。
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
            // 并查集查找根节点并进行路径压缩
            p[x] = find(p[x]);
        }
        return p[x];
    }

private:
    vector<int> p, size;
};

class Solution {
public:
    int numSimilarGroups(vector<string>& strs) {
        int n = strs.size(), m = strs[0].size();
        int cnt = n;
        UnionFind uf(n);
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < i; ++j) {
                int diff = 0;
                for (int k = 0; k < m; ++k) {
                    // 统计两异位词在对应位置上字符不同的数量
                    diff += strs[i][k] != strs[j][k];
                }
                // 不同位置不超过 2 即相似，合并成功则连通分量数减 1
                if (diff <= 2 && uf.unite(i, j)) {
                    --cnt;
                }
            }
        }
        return cnt;
    }
};
