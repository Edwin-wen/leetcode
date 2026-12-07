// clang-format off
// ============================================================================
// 2479. 两个不重叠子树的最大异或值 - 方法二：显式栈 + 0-1 前缀树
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
// 当树退化为长度为 5 * 10^4 的链时，递归 DFS 可能导致栈溢出，因此将两趟遍历均改写为显式栈。
// 第一趟用显式栈做后序遍历（state=0 进入压入离开标记与子节点，state=1 离开时汇总子节点子树和 s[j]）求出所有 s[i]。
// 第二趟用显式栈实现「先查后插」：state=0 进入节点 i 时用 48 位 0-1 前缀树查询 s[i] 的最大异或值并展开子节点；state=1 离开节点 i 时再将 s[i] 插入前缀树，严格保证两棵子树不相交。
// 【图示推演】
// 第一趟显式栈 (后序算子树和):
//   (i, fa, 0) -> 压入 (i, fa, 1) 与子节点 (j, i, 0)
//   (i, fa, 1) -> s[i] = values[i] + sum(s[j])
// 第二趟显式栈 (先查后插):
//   (i, fa, 0) -> ans = max(ans, trie.search(s[i])), 压入 (i, fa, 1) 与子节点
//   (i, fa, 1) -> trie.insert(s[i]) (此时子树 i 已全部访问完毕)
// 【复杂度分析】
// 时间复杂度：O(n log M)，其中 n 为节点数，M 为最大子树和（log M <= 48）。
// 空间复杂度：O(n log M)，显式栈占 O(n)，0-1 前缀树占 O(n log M)。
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
        vector<array<int, 3>> stk{{0, -1, 0}};
        while (!stk.empty()) {
            auto [i, fa, state] = stk.back();
            stk.pop_back();
            if (state == 0) {
                stk.push_back({i, fa, 1});
                for (int k = (int) g[i].size() - 1; k >= 0; --k) {
                    int j = g[i][k];
                    if (j != fa) {
                        stk.push_back({j, i, 0});
                    }
                }
            } else {
                ll t = values[i];
                for (int j : g[i]) {
                    // 第一趟后序离开阶段：累加所有子节点子树和
                    if (j != fa) {
                        t += s[j];
                    }
                }
                s[i] = t;
            }
        }
        Trie tree;
        ll ans = 0;
        stk.push_back({0, -1, 0});
        while (!stk.empty()) {
            auto [i, fa, state] = stk.back();
            stk.pop_back();
            if (state == 0) {
                // 第二趟进入阶段：先查询与不相交子树的最大异或值
                ans = max(ans, tree.search(s[i]));
                stk.push_back({i, fa, 1});
                for (int k = (int) g[i].size() - 1; k >= 0; --k) {
                    int j = g[i][k];
                    if (j != fa) {
                        stk.push_back({j, i, 0});
                    }
                }
            } else {
                // 第二趟离开阶段：子树全部处理完后再插入 s[i]
                tree.insert(s[i]);
            }
        }
        return ans;
    }
};
