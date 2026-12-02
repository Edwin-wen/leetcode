// clang-format off
// ============================================================================
// 1617. 统计子树中城市之间最大距离 - 方法一：二进制枚举 + DFS 求直径
// 【算法思路】
// 由于城市数 n <= 15，可用长度为 n 的二进制掩码 mask 枚举所有非空城市子集（跳过仅含 1 个节点的 2 的幂）。
// 对每个子集，任取其最高位节点 cur 执行第一次 DFS，访问节点时将其从临时掩码 msk 中清除：若结束后 msk == 0 说明子集连通（是一棵合法子树），且此时找到的最远点 nxt 为直径一端；再从 nxt 执行第二次 DFS 即可求得子树直径 mx，将 ans[mx - 1] 加 1。
// 【图示推演】
// 以 n = 4, edges = [[1,2],[2,3],[2,4]]（0-indexed: 0-1, 1-2, 1-3）为例：
// mask = 0111(2)（节点 {0, 1, 2}）：
// 第 1 次 DFS 从 cur=2 出发 -> 访问 2->1->0，msk 清零（连通），最远点 nxt=0
// 第 2 次 DFS 从 nxt=0 出发 -> 最远到达 2，直径 mx = 2 -> ans[1] += 1
// 【复杂度分析】
// 时间复杂度：O(2^n * n)，枚举 2^n 个子集，每个子集最多执行两次 O(n) 的 DFS。
// 空间复杂度：O(n)，存储邻接表、答案数组及递归栈。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> countSubgraphsForEachDiameter(int n, vector<vector<int>>& edges) {
        vector<vector<int>> g(n);
        for (auto& e : edges) {
            int u = e[0] - 1, v = e[1] - 1;
            g[u].emplace_back(v);
            g[v].emplace_back(u);
        }
        vector<int> ans(n - 1);
        int nxt = 0, msk = 0, mx = 0;
        function<void(int, int)> dfs = [&](int u, int d) {
            // 清除已访问节点 u 的二进制位，避免重复访问并用于判连通
            msk ^= 1 << u;
            if (mx < d) {
                mx = d;
                nxt = u;
            }
            for (int& v : g[u]) {
                if (msk >> v & 1) {
                    dfs(v, d + 1);
                }
            }
        };
        for (int mask = 1; mask < 1 << n; ++mask) {
            // 跳过仅包含单个节点的子集
            if ((mask & (mask - 1)) == 0) {
                continue;
            }
            msk = mask;
            mx = 0;
            int cur = 31 - __builtin_clz(msk);
            dfs(cur, 0);
            // msk 为 0 表示子集连通，从最远点 nxt 再做一次 DFS 求直径
            if (msk == 0) {
                msk = mask;
                mx = 0;
                dfs(nxt, 0);
                ++ans[mx - 1];
            }
        }
        return ans;
    }
};