// clang-format off
// ============================================================================
// 2479. 两个不重叠子树的最大异或值 - 方法一：递归 + 0-1 前缀树
// 【题目描述】
// 有一个无向树，有 n 个节点，节点标记为从 0 到 n - 1。给定整数 n 和一个长度为 n - 1 的 2 维整数数组 edges，其中 edges[i] = [a_i, b_i] 表示在树中的节点 a_i 和 b_i 之间有一条边。树的根节点是标记为 0 的节点。
//
// 每个节点都有一个相关联的 值。给定一个长度为 n 的数组 values，其中 values[i] 是第 i 个节点的 值。
//
// 选择任意两个 不重叠 的子树。你的 分数 是这些子树中值的和的逐位异或。
//
// 返回你能达到的最大分数。如果不可能找到两个不重叠的子树，则返回 0。
//
// 注意：
//
// - 节点的 子树 是由该节点及其所有子节点组成的树。
//
// - 如果两个子树不共享 任何公共 节点，则它们是 不重叠 的。
//
// 示例 1：
//
// [图示见题面]
//
// 输入: n = 6, edges = [[0,1],[0,2],[1,3],[1,4],[2,5]], values = [2,8,3,6,2,5]
// 输出: 24
// 解释: 节点 1 的子树的和值为 16，而节点 2 的子树的和值为 8，因此选择这些节点将得到 16 XOR 8 = 24 的分数。可以证明，这是我们能得到的最大可能分数。
//
// 示例 2：
//
// [图示见题面]
//
// 输入: n = 3, edges = [[0,1],[1,2]], values = [4,6,1]
// 输出: 0
// 解释: 不可能选择两个不重叠的子树，所以我们只返回 0。
//
// 提示：
//
// - 2 <= n <= 5 * 10^4
//
// - edges.length == n - 1
//
// - 0 <= a_i, b_i < n
//
// - values.length == n
//
// - 1 <= values[i] <= 10^9
//
// - 保证 edges 代表一个有效的树。
//
// 【算法思路】
// 先通过第一次 DFS 计算出每个节点的子树权值和 s[i]。
// 为保证参与异或的两棵子树不重叠，在第二次 DFS 中采用「先查询、再递归子树、最后插入」的顺序：访问节点 i 时，0-1 前缀树中仅包含与当前子树完全不相交的已遍历子树和，查询 s[i] 的最大异或值并更新答案；待 i 的所有子节点遍历完毕回溯时，再将 s[i] 插入前缀树。
// 由于子树和最大可达 5 * 10^13 < 2^48，0-1 前缀树从第 47 位到第 0 位按位贪心选择相反位。
// 【图示推演】
// 示例: 根 0(2), 左子 1(8)->{3(6), 4(2)}, 右子 2(3)->{5(5)}
// 子树和: s[3]=6, s[4]=2, s[1]=16, s[5]=5, s[2]=8, s[0]=26
// dfs2 过程:
//   访问 1 -> 树空 -> 递归 3,4 并插入 s[3]=6, s[4]=2 -> 回溯插入 s[1]=16
//   访问 2 -> 查询 s[2]=8 与 {6, 2, 16} 最大异或 = 8 ^ 16 = 24 -> 更新 ans=24
// 最终返回 24。
// 【复杂度分析】
// 时间复杂度：O(n log M)，其中 n 为节点数，M 为最大子树和（log M <= 48）。
// 空间复杂度：O(n log M)，0-1 前缀树最多存储 n 个 48 位二进制数。
// ============================================================================
// clang-format on

using ll = long long;

class Trie {
public:
    vector<Trie*> children;
    string v;
    Trie()
        : children(2) {}

    void insert(ll x) {
        Trie* node = this;
        for (int i = 47; ~i; --i) {
            int v = (x >> i) & 1;
            if (!node->children[v]) node->children[v] = new Trie();
            node = node->children[v];
        }
    }

    ll search(ll x) {
        Trie* node = this;
        ll res = 0;
        for (int i = 47; ~i; --i) {
            if (!node) return res;
            int v = (x >> i) & 1;
            // 0-1 前缀树贪心：优先走相反二进制位以最大化异或结果
            if (node->children[v ^ 1]) {
                res = res << 1 | 1;
                node = node->children[v ^ 1];
            } else {
                res <<= 1;
                node = node->children[v];
            }
        }
        return res;
    }
};

class Solution {
public:
    long long maxXor(int n, vector<vector<int>>& edges, vector<int>& values) {
        vector<vector<int>> g(n);
        for (auto& e : edges) {
            int a = e[0], b = e[1];
            g[a].emplace_back(b);
            g[b].emplace_back(a);
        }
        vector<ll> s(n);
        function<ll(int, int)> dfs1 = [&](int i, int fa) -> ll {
            ll t = values[i];
            for (int j : g[i]) {
                if (j != fa) t += dfs1(j, i);
            }
            s[i] = t;
            return t;
        };
        dfs1(0, -1);
        Trie tree;
        ll ans = 0;
        function<void(int, int)> dfs2 = [&](int i, int fa) {
            // 进入节点 i 时先查询，此时树中均为与 i 不重叠的子树和
            ans = max(ans, tree.search(s[i]));
            for (int j : g[i]) {
                if (j != fa) {
                    dfs2(j, i);
                }
            }
            // 子树 i 遍历完毕回溯后再插入 s[i]，避免与自身后代重叠
            tree.insert(s[i]);
        };
        dfs2(0, -1);
        return ans;
    }
};
