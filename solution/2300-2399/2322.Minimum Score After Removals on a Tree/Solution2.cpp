// clang-format off
// ============================================================================
// 2322. 从树中删除边的最小分数 - 方法二：显式栈 + 子树异或和
// 【算法思路】
// 整体枚举策略与方法一相同：先求整树异或和 s，再枚举第一条被删边 (i, j)，先算含 i 连通块异或和 s1，再枚举块内第二条被删边更新三块极差。
// 为避免链状树上递归 DFS 栈溢出，使用显式栈模拟后序遍历，栈中存放三元组 (节点, 父节点, 状态)。
// 状态 0 时压入自身退出标记 (状态 1) 及所有子节点；状态 1 时子节点子树异或均已就绪，汇总当前子树异或并更新答案。
// 【图示推演】
// 显式栈后序模拟: 弹出 (i, fa, 0) -> 压入 (i, fa, 1) 与子 (j, i, 0)
// 当 (i, fa, 1) 弹出时，所有子节点 sub[j] 已计算完毕
// 汇总 sub[i] = nums[i] ^ XOR(sub[j])，在第二遍遍历中以 s2 = sub[j] 更新极差
// 【复杂度分析】
// 时间复杂度：O(n^2)，枚举 2(n-1) 条有向边，每次显式栈遍历 O(n)。
// 空间复杂度：O(n)，邻接表、sub 数组与显式栈均占 O(n) 空间。
// ============================================================================
// clang-format on

class Solution {
public:
    int minimumScore(vector<int>& nums, vector<vector<int>>& edges) {
        int n = nums.size();
        vector<vector<int>> g(n);
        for (const auto& e : edges) {
            int a = e[0], b = e[1];
            g[a].push_back(b);
            g[b].push_back(a);
        }
        int s = 0;
        for (int x : nums) {
            s ^= x;
        }
        int ans = INT_MAX;
        for (int i = 0; i < n; ++i) {
            for (int j : g[i]) {
                // 枚举第一条被删边 (i, j)，用显式栈先求 s1 再枚举第二条边
                int s1 = componentXor(nums, g, i, j);
                ans = min(ans, collect(nums, g, i, j, s, s1));
            }
        }
        return ans;
    }

private:
    int componentXor(vector<int>& nums, vector<vector<int>>& g, int root, int ban) {
        int n = nums.size();
        vector<int> sub(n);
        vector<array<int, 3>> stk{{root, ban, 0}};
        while (!stk.empty()) {
            auto [i, fa, state] = stk.back();
            stk.pop_back();
            if (state == 0) {
                // 显式栈后序模拟：状态 0 先压入退出标记状态 1 再压入子节点
                stk.push_back({i, fa, 1});
                for (int j : g[i]) {
                    if (j != fa) {
                        stk.push_back({j, i, 0});
                    }
                }
            } else {
                int res = nums[i];
                for (int j : g[i]) {
                    if (j != fa) {
                        res ^= sub[j];
                    }
                }
                sub[i] = res;
            }
        }
        return sub[root];
    }

    int collect(vector<int>& nums, vector<vector<int>>& g, int root, int ban, int s, int s1) {
        int n = nums.size();
        int ans = INT_MAX;
        vector<int> sub(n);
        vector<array<int, 3>> stk{{root, ban, 0}};
        while (!stk.empty()) {
            auto [i, fa, state] = stk.back();
            stk.pop_back();
            if (state == 0) {
                stk.push_back({i, fa, 1});
                for (int j : g[i]) {
                    if (j != fa) {
                        stk.push_back({j, i, 0});
                    }
                }
            } else {
                int res = nums[i];
                for (int j : g[i]) {
                    if (j != fa) {
                        int s2 = sub[j];
                        res ^= s2;
                        // 状态 1 时子树异或 s2 已就绪，计算三块极差更新答案
                        int mx = max({s ^ s1, s2, s1 ^ s2});
                        int mn = min({s ^ s1, s2, s1 ^ s2});
                        ans = min(ans, mx - mn);
                    }
                }
                sub[i] = res;
            }
        }
        return ans;
    }
};
