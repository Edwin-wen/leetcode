// clang-format off
// ============================================================================
// 3130. 找出所有稳定的二进制数组 II - 方法二：动态规划
//
// 【算法思路】
// 将记忆化搜索改写为迭代动态规划，避免大数据下的递归栈开销。定义 f[i][j][k] 表示使用 i 个 0、j 个 1 且末位为 k 的稳定数组个数。
// 初始化单色且长度不超过 limit 的状态为 1，按 i、j 升序填表，利用容斥减去连续 limit+1 个相同数字的非法方案，最终返回 f[zero][one][0] + f[zero][one][1] 模 10^9+7。
//
// 【图示推演】
// 示例：zero = 1, one = 2, limit = 1
//   初始：f[1][0][0] = 1, f[0][1][1] = 1
//   填表 (i=1, j=1)：f[1][1][0] = 1, f[1][1][1] = 1
//   填表 (i=1, j=2)：
//     f[1][2][0] = f[0][2][0] + f[0][2][1] - 0 = 0
//     f[1][2][1] = f[1][1][0] + f[1][1][1] - f[1][0][0] = 1
//   答案 = (0 + 1) % mod = 1
//
// 【复杂度分析】
// 时间复杂度：O(zero * one)，双重循环遍历所有状态，每次 O(1) 转移。
// 空间复杂度：O(zero * one)，存储三维 DP 表 f。
// ============================================================================
// clang-format on

class Solution {
public:
    int numberOfStableArrays(int zero, int one, int limit) {
        const int mod = 1e9 + 7;
        using ll = long long;
        vector<vector<array<ll, 2>>> f(zero + 1, vector<array<ll, 2>>(one + 1));
        // 初始化只含 0 且长度不超过 limit 的合法状态
        for (int i = 1; i <= min(zero, limit); ++i) {
            f[i][0][0] = 1;
        }
        for (int j = 1; j <= min(one, limit); ++j) {
            f[0][j][1] = 1;
        }
        for (int i = 1; i <= zero; ++i) {
            for (int j = 1; j <= one; ++j) {
                // 获取末尾连续 limit+1 个 0 对应的非法方案数
                ll x = i - limit - 1 < 0 ? 0 : f[i - limit - 1][j][1];
                ll y = j - limit - 1 < 0 ? 0 : f[i][j - limit - 1][0];
                // 末尾填 0 的状态转移，加 mod 防负数后取模
                f[i][j][0] = (f[i - 1][j][0] + f[i - 1][j][1] - x + mod) % mod;
                f[i][j][1] = (f[i][j - 1][0] + f[i][j - 1][1] - y + mod) % mod;
            }
        }
        return (f[zero][one][0] + f[zero][one][1]) % mod;
    }
};
