// clang-format off
// ============================================================================
// 2581. 统计可能的树根数目 - 方法一：树形 DP（换根）
//
// 【算法思路】
// 若对每个节点分别作为根做一次 DFS 统计猜中次数，时间复杂度为 O(n^2) 会超时。
// 使用换根 DP：首先用哈希表 gs 统计每条有向猜测 (u, v) 的出现次数，再以 0 为根执行第一次 DFS（dfs1），
// 累加所有由父指向子的边 (i, j) 在 gs 中的次数，得到以 0 为根时的猜中总数 cnt。
// 随后执行第二次 DFS（dfs2）进行换根：当树根从父节点 i 移动到子节点 j 时，全树只有边 (i, j) 反转方向：
//   - 原父子边 (i, j) 失效：cnt -= gs[(i, j)]；
//   - 新父子边 (j, i) 生效：cnt += gs[(j, i)]。
// 访问每个节点时若当前 cnt >= k 则答案加 1，回溯时恢复 cnt。
//
// 【图示推演】
// 以 edges=[[0,1],[1,2],[1,3],[4,2]], guesses=[[1,3],[0,1],[1,0],[2,4]], k=3 为例：
//   dfs1 以 0 为根：猜中 (0,1), (1,3), (2,4) -> cnt = 3 >= 3 (节点 0 合法)
//   换根 0->1：失去 (0,1) 得 -1，获得 (1,0) 得 +1 -> cnt = 3 >= 3 (节点 1 合法)
//   换根 1->2：边 (1,2),(2,1) 均不在 guesses -> cnt = 3 >= 3 (节点 2 合法)
//   换根 1->3：失去 (1,3) -> cnt = 2 < 3；换根 2->4：失去 (2,4) -> cnt = 2 < 3 -> 返回 3。
//
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 n 为节点数，m 为猜测数，两次 DFS 遍历整棵树各 O(n)。
// 空间复杂度：O(n + m)，邻接表、猜测哈希表及递归栈占用 O(n + m) 空间。
// ============================================================================
// clang-format on

class Solution {
public:
    int rootCount(vector<vector<int>>& edges, vector<vector<int>>& guesses, int k) {
        int n = edges.size() + 1;
        vector<int> g[n];
        unordered_map<long long, int> gs;
        auto f = [&](int i, int j) {
            // 将有向边 (i, j) 编码为 64 位整数键，便于哈希表计数
            return 1LL * i * n + j;
        };
        for (auto& e : edges) {
            int a = e[0], b = e[1];
            g[a].push_back(b);
            g[b].push_back(a);
        }
        for (auto& e : guesses) {
            int a = e[0], b = e[1];
            gs[f(a, b)]++;
        }
        int ans = 0;
        int cnt = 0;

        function<void(int, int)> dfs1 = [&](int i, int fa) {
            for (int& j : g[i]) {
                if (j != fa) {
                    // 第一次 DFS：统计以 0 为根时猜中的有向边总数 cnt
                    cnt += gs[f(i, j)];
                    dfs1(j, i);
                }
            }
        };

        function<void(int, int)> dfs2 = [&](int i, int fa) {
            ans += cnt >= k;
            for (int& j : g[i]) {
                if (j != fa) {
                    int a = gs[f(i, j)];
                    int b = gs[f(j, i)];
                    // 换根至子节点 j：减去失效的 (i, j)，加上新生效的 (j, i)，回溯时恢复
                    cnt -= a;
                    cnt += b;
                    dfs2(j, i);
                    cnt -= b;
                    cnt += a;
                }
            }
        };
        dfs1(0, -1);
        dfs2(0, -1);
        return ans;
    }
};
