// clang-format off
// ============================================================================
// 2322. 从树中删除边的最小分数 - 方法一：DFS + 子树异或和
// 【算法思路】
// 先计算整棵树的异或和 s。枚举每个节点 i 及其邻接点 j，将边 (i, j) 作为第一条被删除的边，把树分成两个连通块。
// 先用 dfs(i, j) 求出包含 i 且不经过 j 的连通块异或和 s1（则另一块异或和为 s ^ s1）。
// 再用 dfs2(i, j) 遍历该连通块，对块内每棵子树异或和 s2（对应删除该子树与父节点的边），三块异或和为 s ^ s1、s2、s1 ^ s2，更新极差最小值。
// 【图示推演】
// nums = [1, 5, 5, 4, 11], 整树异或 s = 1^5^5^4^11 = 14
// 删第一条边 (1, 0): 含 1 的块 {1,2,3,4} 异或 s1 = 15, 另一块 {0} 异或 s^s1 = 1
// 在 {1,2,3,4} 中删边 (1, 2): 子树 {2} 异或 s2 = 5, 剩余 {1,3,4} 异或 s1^s2 = 10
// 三块异或 {1, 5, 10} -> 分数 = 10 - 1 = 9
// 【复杂度分析】
// 时间复杂度：O(n^2)，树有 n-1 条边，枚举有向边 2(n-1) 次，每次 DFS 遍历 O(n)。
// 空间复杂度：O(n)，邻接表与递归栈空间均为 O(n)。
// ============================================================================
// clang-format on

class Solution {
public:
    int minimumScore(vector<int>& nums, vector<vector<int>>& edges) {
        int n = nums.size();
        vector<int> g[n];
        for (const auto& e : edges) {
            int a = e[0], b = e[1];
            g[a].push_back(b);
            g[b].push_back(a);
        }
        int s = 0, s1 = 0;
        int ans = INT_MAX;
        for (int x : nums) {
            // 先求整棵树所有节点值的异或和 s
            s ^= x;
        }
        auto dfs = [&](this auto&& dfs, int i, int fa) -> int {
            int res = nums[i];
            for (int j : g[i]) {
                if (j != fa) {
                    res ^= dfs(j, i);
                }
            }
            return res;
        };
        auto dfs2 = [&](this auto&& dfs2, int i, int fa) -> int {
            int res = nums[i];
            for (int j : g[i]) {
                if (j != fa) {
                    int s2 = dfs2(j, i);
                    res ^= s2;
                    // 三块异或和分别为 s^s1、s2、s1^s2，计算极差更新最小分数
                    int mx = max({s ^ s1, s2, s1 ^ s2});
                    int mn = min({s ^ s1, s2, s1 ^ s2});
                    ans = min(ans, mx - mn);
                }
            }
            return res;
        };
        for (int i = 0; i < n; ++i) {
            for (int j : g[i]) {
                // 枚举第一条被删边 (i, j)，先求含 i 块异或 s1 再枚举第二条边
                s1 = dfs(i, j);
                dfs2(i, j);
            }
        }
        return ans;
    }
};
