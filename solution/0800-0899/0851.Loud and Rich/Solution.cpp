// clang-format off
// ============================================================================
// 851. 喧闹和富有 - 方法一：记忆化 DFS
// 【算法思路】
// richer[i] = [a, b] 表示 a 比 b 更有钱，且关系逻辑自洽构成有向无环图（DAG）。构建从穷人 b 指向富人 a 的有向边。
// 对每个人 i 进行记忆化 DFS：先初始化 ans[i] = i，再递归求解所有更富有邻居 j 的答案 ans[j]，取其中 quiet 值最小者更新 ans[i]。
// 记忆化保证每个节点仅被深入计算一次，避免重复遍历共用子图。
//
// 【图示推演】
// richer: 5─>3, 4─>3, 6─>3, 3─>1─>0 (边按「更富─>较穷」表示，建图为反向边 0─>1─>3─>{4,5,6})
// quiet = [3,2,5,4,6,1,7,0]
// dfs(3): 遍历 4(q=6), 5(q=1), 6(q=7), 加上自身 3(q=4) ─> ans[3] = 5
// dfs(1): 复用 ans[3]=5(q=1) < quiet[1]=2 ─> ans[1] = 5
// dfs(0): 复用 ans[1]=5(q=1) < quiet[0]=3 ─> ans[0] = 5
//
// 【复杂度分析】
// 时间复杂度：O(n + m)，n 为人数，m 为 richer 边数，每个点与每条边仅访问一次。
// 空间复杂度：O(n + m)，用于存储邻接表、答案数组及递归栈。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> loudAndRich(vector<vector<int>>& richer, vector<int>& quiet) {
        int n = quiet.size();
        vector<vector<int>> g(n);
        for (auto& r : richer) {
            // 建立从较穷者 r[1] 指向更富有者 r[0] 的有向边
            g[r[1]].push_back(r[0]);
        }
        vector<int> ans(n, -1);
        function<void(int)> dfs = [&](int i) {
            // 已计算过则直接复用记忆化结果
            if (ans[i] != -1) {
                return;
            }
            ans[i] = i;
            for (int j : g[i]) {
                dfs(j);
                // 在所有比 i 更有钱的候选答案中选取安静值最小的人
                if (quiet[ans[j]] < quiet[ans[i]]) {
                    ans[i] = ans[j];
                }
            }
        };
        for (int i = 0; i < n; ++i) {
            dfs(i);
        }
        return ans;
    }
};