// clang-format off
// ============================================================================
// 3378. 统计最小公倍数图中的连通块数目 - 方法一：倍数枚举 + 并查集
// 【算法思路】
// 若两数 a, b 满足 lcm(a, b) <= threshold，则它们的公倍数 m = lcm(a, b) 也在 [1, threshold] 范围内。因此无需两两枚举数对，只需将数组中每个不超过 threshold 的数 num 与其所有倍数 j = num, 2*num, ... <= threshold 在并查集中合并。
// 所有大于 threshold 的数无法与任何其他数连边，各自独立成为一个连通块；最后统计所有元素在并查集中的不同根节点数（大于 threshold 的数直接计入）即可。
// 【图示推演】
// 示例: nums = [2, 4, 8, 3, 9], threshold = 5
// num=2: 合并 (2, 2), (2, 4)
// num=4: 合并 (4, 4); num=3: 合并 (3, 3)
// num=8, 9 > 5: 各自独立成块
// 最终不同连通块: {2, 4}, {3}, {8}, {9} -> 返回 4
// 【复杂度分析】
// 时间复杂度：O((n + threshold * log(threshold)) * alpha(threshold))，调和级数枚举倍数。空间复杂度：O(threshold)。
// ============================================================================
// clang-format on

typedef struct DSU {
    unordered_map<int, int> par, rank;
    DSU(int n) {
        for (int i = 0; i < n; ++i) {
            par[i] = i;
            rank[i] = 0;
        }
    }

    void makeSet(int v) {
        par[v] = v;
        rank[v] = 1;
    }

    // 带路径压缩的并查集查找根节点
    int find(int x) {
        if (par[x] == x) {
            return x;
        }
        return par[x] = find(par[x]);
    }

    void unionSet(int u, int v) {
        u = find(u);
        v = find(v);
        if (u != v) {
            if (rank[u] < rank[v]) swap(u, v);
            par[v] = u;
            if (rank[u] == rank[v]) rank[u]++;
        }
    }
// 将每个 num 与其不超过 threshold 的所有倍数合并
} DSU;

class Solution {
public:
    int countComponents(vector<int>& nums, int threshold) {
        DSU dsu(threshold);
        for (auto& num : nums) {
            for (int j = num; j <= threshold; j += num) {
                dsu.unionSet(num, j);
            }
        }
        unordered_set<int> par;
        for (auto& num : nums) {
            // 大于 threshold 的数各自独立成块，其余数按并查集根去重
            if (num > threshold) {
                par.insert(num);
            } else {
                par.insert(dsu.find(num));
            }
        }
        return par.size();
    }
};
