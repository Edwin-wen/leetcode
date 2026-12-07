// clang-format off
// ============================================================================
// 2709. 最大公约数遍历 - 方法一：质因数分解 + 并查集
//
// 【算法思路】
// 两个下标可通行当且仅当它们对应的数值共享至少一个质因数，因此可将连通性问题转化为并查集维护。
// 预处理值域内每个数的质因数列表；对每个下标 i，将其与 nums[i] 的每个质因数对应的虚拟节点 j + n 合并。最后检查所有下标 0..n-1 是否属于同一个连通块。
//
// 【图示推演】
// 以 nums = [2, 3, 6] (n = 3) 为例：
//   下标 0 (值2, 质因子2): union(0, 2+3=5)
//   下标 1 (值3, 质因子3): union(1, 3+3=6)
//   下标 2 (值6, 质因子2,3): union(2, 5), union(2, 6)
//   连通图: 0 -- 5(质因子2) -- 2 -- 6(质因子3) -- 1
//   下标 0, 1, 2 根节点唯一 -> 返回 true
//
// 【复杂度分析】
// 时间复杂度：预处理 O(M sqrt(M))，单次查询 O(n * omega(M) * alpha(n + M))，其中 M = max(nums)。
// 空间复杂度：O(n + M + M log log M)，质因数表与并查集空间。
// ============================================================================
// clang-format on

int MX = 100010;
vector<int> P[100010];

int init = []() {
    // 预处理值域内每个正整数的所有不同质因数
    for (int x = 1; x < MX; ++x) {
        int v = x;
        int i = 2;
        while (i <= v / i) {
            if (v % i == 0) {
                P[x].push_back(i);
                while (v % i == 0) {
                    v /= i;
                }
            }
            ++i;
        }
        if (v > 1) {
            P[x].push_back(v);
        }
    }
    return 0;
}();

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
            p[x] = find(p[x]);
        }
        return p[x];
    }

private:
    vector<int> p, size;
};

class Solution {
public:
    bool canTraverseAllPairs(vector<int>& nums) {
        int m = *max_element(nums.begin(), nums.end());
        int n = nums.size();
        UnionFind uf(m + n + 1);
        for (int i = 0; i < n; ++i) {
            for (int j : P[nums[i]]) {
                // 将下标 i 与其质因数虚拟节点 j + n 合并
                uf.unite(i, j + n);
            }
        }
        unordered_set<int> s;
        for (int i = 0; i < n; ++i) {
            s.insert(uf.find(i));
        }
        // 判断所有下标是否处于同一个连通分量
        return s.size() == 1;
    }
};