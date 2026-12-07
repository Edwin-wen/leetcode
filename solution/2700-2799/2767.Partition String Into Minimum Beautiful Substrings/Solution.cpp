// clang-format off
// ============================================================================
// 2767. 将字符串分割为最少的美丽子字符串 - 方法一：记忆化搜索
// 【算法思路】
// 1. 预先生成所有可能用到的 5 的幂（5^0, 5^1, ...）存入哈希集合 ss，便于 O(1) 判断。
// 2. 定义 dfs(i) 表示将后缀 s[i..n-1] 划分为美丽子串的最少段数：若 i == n 返回 0；若 s[i] == '0'（含前导零）返回无穷大。
// 3. 从 j = i 向右累加二进制值 x，每当 x 属于 ss 时尝试转移 1 + dfs(j + 1)，取最小值并记忆化。
// 【图示推演】
// 例: s = 「1011」, ss = {1, 5, 25, ...}
// dfs(0): j=0 -> x=1(∈ss) -> 1+dfs(1)=∞(s[1]='0')
//         j=2 -> x=5(∈ss) -> 1+dfs(3) = 1 + (1+dfs(4)) = 2
// 最终返回 2 (分割为 「101」 与 「1」)
// 【复杂度分析】
// 时间复杂度：O(n^2)；空间复杂度：O(n)，其中 n 为字符串长度。
// ============================================================================
// clang-format on

class Solution {
public:
    int minimumBeautifulSubstrings(string s) {
        unordered_set<long long> ss;
        int n = s.size();
        long long x = 1;
        // 预处理所有 5 的幂并存入哈希集合
        for (int i = 0; i <= n; ++i) {
            ss.insert(x);
            x *= 5;
        }
        int f[n];
        memset(f, -1, sizeof(f));
        function<int(int)> dfs = [&](int i) {
            if (i >= n) {
                return 0;
            }
            // 含前导 0 的子串不合法，返回哨兵值 n + 1
            if (s[i] == '0') {
                return n + 1;
            }
            if (f[i] != -1) {
                return f[i];
            }
            long long x = 0;
            int ans = n + 1;
            for (int j = i; j < n; ++j) {
                // 按位左移累加 s[i..j] 对应的十进制值，若为 5 的幂则尝试分割
                x = x << 1 | (s[j] - '0');
                if (ss.count(x)) {
                    ans = min(ans, 1 + dfs(j + 1));
                }
            }
            return f[i] = ans;
        };
        int ans = dfs(0);
        return ans > n ? -1 : ans;
    }
};