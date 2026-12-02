// clang-format off
// ============================================================================
// 1766. 互质树 - 方法二：预处理 + 枚举 + 显式栈
//
// 【算法思路】
// 当树退化为长度为 10^5 的链时，递归 DFS 可能导致栈溢出，因此使用显式栈模拟先序遍历与回溯。
// 预处理 1..50 的互质表 f，显式栈帧保存 (当前节点 i, 父节点 fa, 深度 depth, 下一个邻接点下标 k)。
// 首次访问 (k == 0) 时查询各互质值栈顶的最大深度祖先记录 ans[i]；每次向孩子推进前将 (i, depth) 压入 stks[nums[i]]，返回时弹出。
//
// 【图示推演】
// 以链 0(val=2) - 1(val=3) - 2(val=3) 为例：
//   帧 (0,-1,0,0): k=0 算 ans[0]=-1 -> 压 stks[2]=(0,0)，推帧 (1,0,1,0)
//   帧 (1,0,1,0):  k=0 查 stks[2] 得 ans[1]=0 -> 压 stks[3]=(1,1)，推帧 (2,1,2,0)
//   帧 (2,1,2,0):  k=0 查 stks[2] 得 ans[2]=0 -> 无未访孩子，弹帧
//   回到帧 1: k>0 弹出 stks[3] 中 (1,1)，完成回溯
//
// 【复杂度分析】
// 时间复杂度：O(n * M + M^2)，其中 n 为节点数，M = 50 为值域上限。
// 空间复杂度：O(n + M^2)，显式栈深度最坏为 O(n)。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> getCoprimes(vector<int>& nums, vector<vector<int>>& edges) {
        int n = nums.size();
        vector<vector<int>> g(n);
        vector<vector<int>> f(51);
        vector<vector<pair<int, int>>> stks(51);
        for (auto& e : edges) {
            int u = e[0], v = e[1];
            g[u].emplace_back(v);
            g[v].emplace_back(u);
        }
        for (int i = 1; i < 51; ++i) {
            for (int j = 1; j < 51; ++j) {
                // 预处理 [1, 50] 的互质关系表 f
                if (__gcd(i, j) == 1) {
                    f[i].emplace_back(j);
                }
            }
        }
        vector<int> ans(n);
        vector<array<int, 4>> stk{{0, -1, 0, 0}};
        while (!stk.empty()) {
            auto& cur = stk.back();
            int i = cur[0], fa = cur[1], depth = cur[2], k = cur[3];
            // k == 0 表示首次访问节点 i，查询所有互质值栈顶确定最近互质祖先
            if (k == 0) {
                int t = -1, mx = -1;
                for (int v : f[nums[i]]) {
                    auto& s = stks[v];
                    if (!s.empty() && s.back().second > mx) {
                        t = s.back().first;
                        mx = s.back().second;
                    }
                }
                ans[i] = t;
            } else {
                int jprev = g[i][k - 1];
                if (jprev != fa) {
                    // 从上一个孩子回溯返回，弹出此前压入的当前节点
                    stks[nums[i]].pop_back();
                }
            }
            while (k < (int) g[i].size() && g[i][k] == fa) {
                ++k;
            }
            if (k == (int) g[i].size()) {
                stk.pop_back();
                continue;
            }
            int j = g[i][k];
            cur[3] = k + 1;
            // 向孩子 j 深入前将 (i, depth) 压入对应值栈并推入新栈帧
            stks[nums[i]].emplace_back(i, depth);
            stk.push_back({j, i, depth + 1, 0});
        }
        return ans;
    }
};
