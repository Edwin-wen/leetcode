// clang-format off
// ============================================================================
// 1766. 互质树 - 方法一：预处理 + 枚举 + 栈 + 回溯
//
// 【算法思路】
// 节点值域 nums[i] 仅在 [1, 50] 范围内，因此可预先枚举 1..50 之间所有互质数对，存入表 f[x]。
// 从根节点 0 开始 DFS 遍历树，为每个数值 v ∈ [1, 50] 维护一个栈 stks[v]，记录当前根到节点路径上值为 v 的祖先 (节点编号, 深度)。
// 访问节点 i 时，遍历所有与 nums[i] 互质的值 v，取各非空栈顶中深度最大的祖先作为 ans[i]；进入子树前压栈，回溯时弹栈。
//
// 【图示推演】
// 以 nums = [2, 3, 3, 2], edges = [[0,1],[1,2],[1,3]] 为例：
//   访问 0(val=2, dep=0): 无祖先 -> ans[0]=-1；压栈 stks[2]=[(0,0)]
//   访问 1(val=3, dep=1): 互质值 2 栈顶 (0,0) -> ans[1]=0；压栈 stks[3]=[(1,1)]
//   访问 2(val=3, dep=2): 互质值 2 栈顶 (0,0) -> ans[2]=0
//   访问 3(val=2, dep=2): 互质值 3 栈顶 (1,1) -> ans[3]=1
//   最终 ans = [-1, 0, 0, 1]
//
// 【复杂度分析】
// 时间复杂度：O(n * M + M^2)，其中 n 为节点数，M = 50 为值域上限。
// 空间复杂度：O(n + M^2)，用于存储邻接表、互质表及递归与路径栈。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> getCoprimes(vector<int>& nums, vector<vector<int>>& edges) {
        int n = nums.size();
        vector<vector<int>> g(n);
        vector<vector<int>> f(51);
        vector<stack<pair<int, int>>> stks(51);
        for (auto& e : edges) {
            int u = e[0], v = e[1];
            g[u].emplace_back(v);
            g[v].emplace_back(u);
        // 预处理 [1, 50] 内所有互质数对，存入 f[i]
        }
        for (int i = 1; i < 51; ++i) {
            for (int j = 1; j < 51; ++j) {
                if (__gcd(i, j) == 1) {
                    f[i].emplace_back(j);
                }
            }
        }
        vector<int> ans(n);
        function<void(int, int, int)> dfs = [&](int i, int fa, int depth) {
            int t = -1, k = -1;
            // 枚举与 nums[i] 互质的所有值 v，取对应栈顶中深度最大的祖先
            for (int v : f[nums[i]]) {
                auto& stk = stks[v];
                if (!stk.empty() && stk.top().second > k) {
                    t = stk.top().first;
                    k = stk.top().second;
                }
            }
            ans[i] = t;
            for (int j : g[i]) {
                if (j != fa) {
                    // 进入子树前将当前节点压入对应值栈，回溯返回后弹出
                    stks[nums[i]].push({i, depth});
                    dfs(j, i, depth + 1);
                    stks[nums[i]].pop();
                }
            }
        };
        dfs(0, -1, 0);
        return ans;
    }
};
