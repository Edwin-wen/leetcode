// clang-format off
// ============================================================================
// 3535. 单位转换 II - 方法一：DFS + 模逆元
// 【算法思路】
// 转换关系构成一棵以 0 为根的有向树。先从根节点 0 出发 DFS 累乘边权，求出 res[i] 表示 1 个单位 0 等于多少个单位 i（对 MOD = 10^9 + 7 取模）。
// 对于任意查询 (unitA, unitB)，1 个 unitA 等于 res[unitB] / res[unitA] 个 unitB。
// 由于 MOD = 10^9 + 7 是质数，根据费马小定理，res[unitA] 的乘法逆元为 res[unitA]^(MOD - 2) % MOD，用快速幂计算即可。
// 【图示推演】
// 以 conversions = [[0, 1, 2], [0, 2, 6]], queries = [[1, 2], [1, 0]] 为例：
// 1. DFS 求基准转换值：res[0] = 1, res[1] = 2, res[2] = 6
// 2. 查询 [1, 2]：res[2] * inv(res[1]) = 6 * 2^(-1) ≡ 3 (mod 10^9+7)
// 3. 查询 [1, 0]：res[0] * inv(res[1]) = 1 * 2^(-1) ≡ 500000004 (mod 10^9+7)
// 【复杂度分析】
// 时间复杂度：O(n + q log MOD)，DFS 遍历 O(n)，每次查询快速幂求逆元 O(log MOD)。
// 空间复杂度：O(n)，用于存储邻接表、res 数组与递归栈。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> queryConversions(vector<vector<int>>& conversions, vector<vector<int>>& queries) {
        const int mod = 1e9 + 7;
        int n = conversions.size() + 1;
        vector<vector<pair<int, int>>> g(n);
        for (auto& e : conversions) {
            g[e[0]].emplace_back(e[1], e[2]);
        }

        vector<int> res(n);

        auto dfs = [&](this auto&& dfs, int s, long long mul) -> void {
            res[s] = mul;
            for (auto [t, w] : g[s]) {
                // 从根节点 0 递归累乘边权，求出每个单位相对单位 0 的倍数
                dfs(t, mul * w % mod);
            }
        };
        dfs(0, 1);

        // 快速幂计算模意义下的幂次，用于求费马小定理逆元
        auto qpow = [&](long long x, int n) {
            long long res = 1;
            while (n) {
                if (n & 1) {
                    res = res * x % mod;
                }
                x = x * x % mod;
                n >>= 1;
            }
            return res;
        };

        vector<int> ans;
        for (auto& q : queries) {
            // 利用 res[y] * res[x]^(mod-2) % mod 计算 unitA 到 unitB 的转换比
            ans.push_back(res[q[1]] * qpow(res[q[0]], mod - 2) % mod);
        }
        return ans;
    }
};
