// clang-format off
// ============================================================================
// 3528. 单位转换 I - 方法一：DFS
// 【算法思路】
// n 个单位由 n - 1 条从 0 可达的有向转换关系连接，构成一棵以 0 为根的有向树。
// 使用邻接表 g 存储每个源单位 s 到目标单位 t 的转换因子 w，从根节点 0（累计转换因子 mul = 1）出发进行深度优先搜索。
// 访问节点 s 时记录 ans[s] = mul，并递归访问所有子节点 t，传递 (mul * w) % (10^9 + 7)。
// 【图示推演】
// 以 conversions = [[0, 1, 2], [1, 2, 3]] 为例：
// 有向树结构：0 --(*2)--> 1 --(*3)--> 2
// 1. dfs(0, 1): ans[0] = 1
// 2. dfs(1, 1*2=2): ans[1] = 2
// 3. dfs(2, 2*3=6): ans[2] = 6 -> 返回 [1, 2, 6]
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为单位数量，每个节点与每条边各访问一次。
// 空间复杂度：O(n)，邻接表与递归调用栈均占用 O(n) 空间。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> baseUnitConversions(vector<vector<int>>& conversions) {
        const int mod = 1e9 + 7;
        int n = conversions.size() + 1;
        vector<vector<pair<int, int>>> g(n);
        vector<int> ans(n);
        for (const auto& e : conversions) {
            // 构建有向树邻接表，存储 (目标单位, 转换因子)
            g[e[0]].push_back({e[1], e[2]});
        }
        auto dfs = [&](this auto&& dfs, int s, long long mul) -> void {
            // 记录 1 个单位 0 对应的当前单位 s 数量
            ans[s] = mul;
            for (auto [t, w] : g[s]) {
                // 沿有向边累乘转换因子并对 mod 取模后继续递归
                dfs(t, mul * w % mod);
            }
        };
        dfs(0, 1);
        return ans;
    }
};
