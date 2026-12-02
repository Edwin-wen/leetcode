// clang-format off
// ============================================================================
// 2581. 统计可能的树根数目 - 方法二：换根 DP + 显式栈
//
// 【算法思路】
// 换根 DP 原理与方法一完全一致，但当树退化为长度为 10^5 的链时，递归 DFS 可能导致调用栈溢出。
// 本方法用两个显式栈迭代完成两遍遍历：
//   1) 第一遍栈 stk 存放 (i, fa)，从 0 出发累加所有顺向边 gs[(i, j)] 得到以 0 为根的猜中数 cnt；
//   2) 第二遍栈 walk 存放 (i, fa, c)，直接将换根后的猜中数 c - gs[(i, j)] + gs[(j, i)] 随栈帧压入，
//      出栈时若 c >= k 则 ans++，无需回溯恢复全局变量。
//
// 【图示推演】
// 以 0 - 1 - 2 为例，guesses = [[0,1], [1,0]]：
//   第一遍栈：从 0 到 1 命中 (0,1) -> cnt = 1
//   第二遍栈：初始 (0, -1, 1) -> 压入 (1, 0, 1 - 1 + 1 = 1) -> 压入 (2, 1, 1 - 0 + 0 = 1)
//   每次弹出检查 c >= k 并累计合法树根数。
//
// 【复杂度分析】
// 时间复杂度：O(n + m)，每个节点与每条边均只处理常数次。
// 空间复杂度：O(n + m)，邻接表、哈希表及显式栈共占 O(n + m) 空间。
// ============================================================================
// clang-format on

class Solution {
public:
    int rootCount(vector<vector<int>>& edges, vector<vector<int>>& guesses, int k) {
        int n = edges.size() + 1;
        vector<vector<int>> g(n);
        for (auto& e : edges) {
            int a = e[0], b = e[1];
            g[a].push_back(b);
            g[b].push_back(a);
        }
        unordered_map<long long, int> gs;
        for (auto& e : guesses) {
            gs[1LL * e[0] * n + e[1]]++;
        }
        auto get = [&](int i, int j) {
            auto it = gs.find(1LL * i * n + j);
            return it == gs.end() ? 0 : it->second;
        };
        int cnt = 0;
        // 第一遍显式栈迭代遍历，求出以 0 为根的初始猜中数 cnt
        vector<pair<int, int>> stk{{0, -1}};
        while (!stk.empty()) {
            auto [i, fa] = stk.back();
            stk.pop_back();
            for (int j : g[i]) {
                if (j != fa) {
                    cnt += get(i, j);
                    stk.push_back({j, i});
                }
            }
        }
        int ans = 0;
        // 第二遍显式栈携带换根后的猜中数 c 进行遍历，避免递归爆栈
        vector<array<int, 3>> walk{{0, -1, cnt}};
        while (!walk.empty()) {
            auto [i, fa, c] = walk.back();
            walk.pop_back();
            ans += c >= k;
            for (int j : g[i]) {
                if (j != fa) {
                    // 将换根至 j 后的新计数 c - gs(i,j) + gs(j,i) 压入栈帧
                    walk.push_back({j, i, c - get(i, j) + get(j, i)});
                }
            }
        }
        return ans;
    }
};
