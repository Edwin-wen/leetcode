// clang-format off
// ============================================================================
// 2791. 树中可以形成回文的路径数 - 方法二：显式栈 + 状态压缩 + 哈希表
//
// 【算法思路】
// 与方法一的状态压缩与哈希表计数原理相同，用 26 位二进制掩码表示根到当前节点的字母奇偶性。
// 为避免树退化为链时递归 DFS 导致栈溢出，改用显式栈进行先序遍历。
// 每次出栈一个节点 (i, xor)，遍历其子节点计算新掩码 x，先查询哈希表累加合法配对数，再更新哈希表并将子节点入栈。
//
// 【图示推演】
// 初始: stk = [(0, 0)], cnt = {0: 1}
// 出栈 (0, 0) -> 处理子节点 1(mask=c), 2(mask=a)，查表累加并入栈
// 出栈 (2, a) -> 处理子节点 5(mask=ac)，匹配相同或仅差 1 位的已访问掩码
// 每对节点恰好在后访问者入库前被统计一次，顺序不影响总和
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
        for (int i = 1; i < n; ++i) {
            // 建图并把边上的字母转为对应的 26 位二进制掩码
            g[parent[i]].emplace_back(i, 1 << (s[i] - 'a'));
        }
        unordered_map<int, int> cnt;
        cnt[0] = 1;
        long long ans = 0;
        // 使用显式栈模拟先序遍历，避免深递归栈溢出
        vector<pair<int, int>> stk{{0, 0}};
        while (!stk.empty()) {
            auto [i, xo] = stk.back();
            stk.pop_back();
            for (auto [j, v] : g[i]) {
                // 异或当前边权，得到根到子节点 j 的路径奇偶掩码
                int x = xo ^ v;
                ans += cnt[x];
                for (int k = 0; k < 26; ++k) {
                    // 枚举恰好有一位不同的掩码，累加可形成回文的路径数
                    ans += cnt[x ^ (1 << k)];
                }
                ++cnt[x];
                stk.emplace_back(j, x);
            }
        }
        return ans;
    }
};
