// clang-format off
// ============================================================================
// 3558. 给边赋权值的方案数 I - 方法二：显式栈 + 数学
// 【算法思路】
// 从根到最深节点的路径有 d 条边时，使其权值和为奇数的赋权方案数为 2^(d - 1) % (10^9 + 7)。
// 由于 n 可达 10^5，链状树上递归 DFS 可能触发栈溢出。改用显式栈迭代遍历，栈帧记录 (当前节点 i, 父节点 fa, 当前深度 dep)，初始压入 (1, 0, 0)。
// 每次弹出更新最大深度 d，并将非父节点的邻居以 dep + 1 压栈，遍历结束后快速幂计算 2^(d - 1) % (10^9 + 7)。
// 【图示推演】
// 以 edges = [[1, 2], [1, 3], [3, 4], [3, 5]] 为例：
// 1. 初始栈 [(1, 0, 0)] -> 弹出得 dep=0，压入 (2, 1, 1), (3, 1, 1)
// 2. 弹出 (3, 1, 1) -> d=1，压入 (4, 3, 2), (5, 3, 2)
// 3. 弹出深度 2 节点更新 d=2 -> 快速幂计算 2^(2 - 1) = 2
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点入栈、出栈各一次，快速幂 O(log n)。
// 空间复杂度：O(n)，邻接表与显式栈占用 O(n) 空间。
// ============================================================================
// clang-format on

class Solution {
public:
    int assignEdgeWeights(vector<vector<int>>& edges) {
        int n = edges.size() + 1;
        vector<vector<int>> g(n + 1);
        for (auto& e : edges) {
            int u = e[0];
            int v = e[1];
            g[u].push_back(v);
            g[v].push_back(u);
        }
        int d = 0;
        // 显式栈存储 (节点, 父节点, 深度)，避免链状树递归爆栈
        vector<array<int, 3>> stk{{1, 0, 0}};
        while (!stk.empty()) {
            auto [i, fa, dep] = stk.back();
            stk.pop_back();
            // 弹出节点时更新树的最大深度 d
            d = max(d, dep);
            for (int j : g[i]) {
                if (j != fa) {
                    stk.push_back({j, i, dep + 1});
                }
            }
        }
        // 快速幂计算 2^(d-1) % mod
        return pow(2, d - 1, 1000000007);
    }

private:
    long long pow(long long a, int n, int mod) {
        long long res = 1;
        while (n > 0) {
            if (n & 1) {
                res = res * a % mod;
            }
            a = a * a % mod;
            n >>= 1;
        }
        return res;
    }
};
