// clang-format off
// ============================================================================
// 2147. 分隔长廊的方案数 - 方法一：记忆化搜索
// 【算法思路】
// 定义 dfs(i, k) 表示处理到位置 i、且当前段已包含 k 个座位时的合法划分方案数（k 取值 0, 1, 2）。
// 若当前字符为 'S' 则 k 加 1，若 k > 2 则非法返回 0；否则可以继续留在当前段 dfs(i + 1, k)，当 k == 2 时还可额外选择在此处放屏风开启新段 dfs(i + 1, 0)，用记忆化数组 f 缓存状态。
// 【图示推演】
// 以 corridor = 「SSPPSPS」 为例：
//   位置 0..1 凑齐 2 个 'S' (k = 2)，位置 2, 3 为 'P'
//   在位置 1, 2, 3 之后均有机会放置屏风 (共 3 种切法)，后续恰剩 2 个 'S'
//   故 dfs(0, 0) = 3
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(n)，其中 n 为走廊字符串长度。
// ============================================================================
// clang-format on

class Solution {
public:
    int numberOfWays(string corridor) {
        int n = corridor.size();
        int f[n][3];
        memset(f, -1, sizeof(f));
        const int mod = 1e9 + 7;
        auto dfs = [&](this auto&& dfs, int i, int k) -> int {
            if (i >= n) {
                // 走到走廊末尾，恰好凑齐 2 个座位才算一种合法方案
                return k == 2;
            }
            if (f[i][k] != -1) {
                return f[i][k];
            }
            k += corridor[i] == 'S';
            if (k > 2) {
                return 0;
            }
            // 不放屏风，继续将后续位置归入当前段
            f[i][k] = dfs(i + 1, k);
            if (k == 2) {
                // 当前段已有 2 个座位时，可选择放置屏风开启新段
                f[i][k] = (f[i][k] + dfs(i + 1, 0)) % mod;
            }
            return f[i][k];
        };
        return dfs(0, 0);
    }
};
