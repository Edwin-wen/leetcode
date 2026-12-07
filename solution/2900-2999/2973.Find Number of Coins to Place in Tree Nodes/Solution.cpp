// clang-format off
// ============================================================================
// 2973. 树中每个节点放置的金币数目 - 方法一：DFS + 排序
//
// 【算法思路】
// 子树节点数 < 3 时放 1 枚金币；否则需在子树中选 3 个不同节点使开销乘积最大（若为负则放 0）。
// 三个数的最大乘积只可能来自「最大的 3 个数」或「最小的 2 个数（可能为负）与最大的 1 个数」。
// 因此 DFS 后序合并当前节点与各子节点返回的列表，排序后若长度 >= 3 则计算最大乘积更新 ans[a]，随后仅保留前 2 个最小值和后 3 个最大值（最多 5 个）向上返回。
//
// 【图示推演】
// 以 edges = [[0,1],[0,2],[0,3]], cost = [1, -5, -4, 6] 为例：
//   叶节点 1([-5]), 2([-4]), 3([6]) 子树大小均 < 3 -> ans[1]=ans[2]=ans[3]=1
//   根节点 0 合并得 [-5, -4, 1, 6] (m=4 >= 3)：
//     最大三数积：6 * 1 * (-4) = -24
//     两小一大积：(-5) * (-4) * 6 = 120 -> ans[0] = max(0, -24, 120) = 120
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，每个节点最多向父节点上传 5 个值，所有节点合并与排序总开销 O(n log n)。
// 空间复杂度：O(n)，存储邻接表与递归栈。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<long long> placedCoins(vector<vector<int>>& edges, vector<int>& cost) {
        int n = cost.size();
        vector<long long> ans(n, 1);
        vector<int> g[n];
        for (auto& e : edges) {
            int a = e[0], b = e[1];
            g[a].push_back(b);
            g[b].push_back(a);
        }
        function<vector<int>(int, int)> dfs = [&](int a, int fa) -> vector<int> {
            vector<int> res = {cost[a]};
            for (int b : g[a]) {
                if (b != fa) {
                    auto t = dfs(b, a);
                    // 后序遍历合并各子树上传的极值开销列表
                    res.insert(res.end(), t.begin(), t.end());
                }
            }
            sort(res.begin(), res.end());
            int m = res.size();
            if (m >= 3) {
                // 候选最大乘积：最大三数之积与最小两数乘最大数之积，负数则取 0
                long long x = 1LL * res[m - 1] * res[m - 2] * res[m - 3];
                long long y = 1LL * res[0] * res[1] * res[m - 1];
                ans[a] = max({0LL, x, y});
            }
            if (m >= 5) {
                // 截断仅保留最小 2 个与最大 3 个开销，保证向上传递常数大小
                res = {res[0], res[1], res[m - 1], res[m - 2], res[m - 3]};
            }
            return res;
        };
        dfs(0, -1);
        return ans;
    }
};
