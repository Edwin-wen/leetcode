// clang-format off
// ============================================================================
// 2791. 树中可以形成回文的路径数 - 方法一：DFS + 状态压缩 + 哈希表
//
// 【算法思路】
// 路径上的字符重排后能形成回文，当且仅当路径上至多有一种字母出现奇数次。
// 用 26 位二进制掩码表示从根到节点 i 的路径上各字母出现次数的奇偶性，则 u 到 v 路径的奇偶掩码为 mask[u] ^ mask[v]。
// DFS 遍历整棵树并用哈希表 cnt 记录已访问节点的掩码频次：到达新节点掩码 x 时，累加 cnt[x]（全偶）与所有 cnt[x ^ (1 << k)]（恰一位为奇），再将 x 计入 cnt。
//
// 【图示推演】
// parent = [-1,0,0,1,1,2], s = 「acaabc」
// 边权掩码: 0->1('c'), 0->2('a'), 1->3('a'), 1->4('b'), 2->5('c')
// 初始 cnt = {0: 1} (根节点 0)
// 访问 1: mask=c, 匹配 {0} (差1位) -> ans+=1, cnt={0:1, c:1}
// 访问 3: mask=c^a, 匹配 {c} (差a) -> ans+=1, cnt={0:1, c:1, ac:1}
// 访问 2: mask=a, 匹配 {0, ac} -> ans+=2 ...
// 遍历完所有节点累计得 ans = 8
//
// 【复杂度分析】
// 时间复杂度 O(n * |Sigma|)，空间复杂度 O(n)，其中 n 为节点数，|Sigma| = 26 为字母表大小。
// ============================================================================
// clang-format on

class Solution {
public:
    long long countPalindromePaths(vector<int>& parent, string s) {
        int n = parent.size();
        vector<vector<pair<int, int>>> g(n);
        unordered_map<int, int> cnt;
        // 根节点 0 的初始掩码为 0，预先计入哈希表
        cnt[0] = 1;
        for (int i = 1; i < n; ++i) {
            int p = parent[i];
            // 建图并把边上的字母转为对应的 26 位二进制掩码
            g[p].emplace_back(i, 1 << (s[i] - 'a'));
        }
        long long ans = 0;
        function<void(int, int)> dfs = [&](int i, int xo) {
            for (auto [j, v] : g[i]) {
                // 异或当前边权，得到根到子节点 j 的路径奇偶掩码
                int x = xo ^ v;
                ans += cnt[x];
                for (int k = 0; k < 26; ++k) {
                    // 枚举恰好有一位不同的掩码，累加可形成奇数长度回文的路径数
                    ans += cnt[x ^ (1 << k)];
                }
                ++cnt[x];
                dfs(j, x);
            }
        };
        dfs(0, 0);
        return ans;
    }
};
