// clang-format off
// ============================================================================
// 3535. 单位转换 II - 方法二：显式栈 + 模逆元
// 【题目描述】
// 有 n 种单位，编号从 0 到 n - 1。
//
// 给定一个二维整数数组 conversions，长度为 n - 1，其中 conversions[i] = [sourceUnit_i, targetUnit_i, conversionFactor_i] ，表示一个 sourceUnit_i 类型的单位等于 conversionFactor_i 个 targetUnit_i 类型的单位。
//
// 同时给定一个长度为 q 的 2 维整数数组 queries，其中 queries[i] = [unitA_i, unitB_i]。
//
// 返回一个长度为 q 的数组 answer，其中 answer[i] 表示多少个 unitB_i 类型的单位等于 1 个 unitA_i 类型的单位，并且当 p 和 q 互质的时候可以表示为 p/q。以 pq^-1 返回每个 answer[i] 对 10^9 + 7 取模 的值，其中 q^-1 表示 q 模 10^9 + 7 的乘法逆元。
//
// 示例 1：
//
// 输入：conversions = [[0,1,2],[0,2,6]], queries = [[1,2],[1,0]]
//
// 输出：[3,500000004]
//
// 解释：
//
// - 在第一次查询中，我们可以反向使用 conversions[0]，然后使用 conversions[1] 将单位 1 转换为 3 个单位的类型 2。
//
// - 在第二次查询中，我们可以反向使用 conversions[0] 将单位 1 转换为 1/2 个单位的类型 0。我们返回 500000004 因为它是 2 的乘法逆元。
//
// [图示见题面]
//
// 示例 2：
//
// 输入：conversions = [[0,1,2],[0,2,6],[0,3,8],[2,4,2],[2,5,4],[3,6,3]], queries = [[1,2],[0,4],[6,5],[4,6],[6,1]]
//
// 输出：[3,12,1,2,83333334]
//
// 解释：
//
// - 在第一次查询中，我们可以反向使用 conversions[0]，然后使用 conversions[1] 将单位 1 转换为 3 个单位的类型 2。
//
// - 在第二次查询中，我们可以使用 conversions[1]，然后使用 conversions[3] 将单位 0 转换为 12 个单位的类型 4。
//
// - 在第三次查询中，我们可以使用 conversions[5]，反向使用 conversions[2]，conversions[1]，然后使用 conversions[4] 将单位 6 转换为 1 个单位的类型 5。
//
// - 在第四次查询中，我们可以反向使用 conversions[3]，反向使用 conversions[1]，conversions[2]，然后使用 conversions[5] 将单位 4 转换为 2 个单位的类型 6。
//
// - 在第五次查询中，我们可以反向使用 conversions[5]，反向使用 conversions[2]，然后使用 conversions[0] 将单位 6 转换为 1/12 个单位的类型 1。我们返回 83333334 因为它是 12 的乘法逆元。
//
// [图示见题面]
//
// 提示：
//
// - 2 <= n <= 10^5
//
// - conversions.length == n - 1
//
// - 0 <= sourceUnit_i, targetUnit_i < n
//
// - 1 <= conversionFactor_i <= 10^9
//
// - 1 <= q <= 10^5
//
// - queries.length == q
//
// - 0 <= unitA_i, unitB_i < n
//
// - 保证 0 单位可以通过正向或反向转换的组合唯一地转换为任何其他单位。
//
// 【算法思路】
// 转换关系构成以 0 为根的有向树，为避免链状树导致递归 DFS 栈溢出，改用显式栈迭代遍历求出每个单位相对于单位 0 的转换倍数 res[i]。
// 栈中存放 (单位 s, 累计因子 mul)，初始压入 (0, 1)；每次弹出后写入 res[s]，并将后继 (t, mul * w % MOD) 压栈。
// 处理查询 (unitA, unitB) 时，利用费马小定理快速幂计算 res[unitB] * res[unitA]^(MOD - 2) % MOD。
// 【图示推演】
// 以 conversions = [[0, 1, 2], [0, 2, 6]] 为例：
// 1. 初始栈 [(0, 1)] -> 弹出 (0, 1)，res[0]=1，压入 (1, 2), (2, 6)
// 2. 依次弹出得 res[2]=6, res[1]=2
// 3. 查询 [1, 2] 得 6 * inv(2) % MOD = 3；查询 [1, 0] 得 1 * inv(2) % MOD = 500000004
// 【复杂度分析】
// 时间复杂度：O(n + q log MOD)，显式栈遍历 O(n)，每次查询快速幂求逆元 O(log MOD)。
// 空间复杂度：O(n)，邻接表、res 数组与显式栈共占用 O(n) 空间。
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
        // 使用显式栈迭代遍历有向树，避免深链递归爆栈
        vector<pair<int, long long>> stk{{0, 1}};
        while (!stk.empty()) {
            auto [s, mul] = stk.back();
            stk.pop_back();
            res[s] = mul;
            for (auto [t, w] : g[s]) {
                stk.push_back({t, mul * w % mod});
            }
        }
        // 快速幂求模意义下的乘法逆元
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
            // 利用费马小定理计算 res[q[1]] * res[q[0]]^(mod-2) % mod
            ans.push_back(res[q[1]] * qpow(res[q[0]], mod - 2) % mod);
        }
        return ans;
    }
};
