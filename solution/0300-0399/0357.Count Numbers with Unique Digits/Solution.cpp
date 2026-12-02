// clang-format off
// ============================================================================
// 357. 统计各位数字都不同的数字个数 - 方法一：状态压缩 + 数位 DP
//
// 【算法思路】
// 统计区间 [0, 10^n - 1] 内各位数字均不相同的整数个数，等价于构造最多 n 位的十进制数（允许前导零）。
// 采用数位 DP 记忆化搜索 dfs(i, mask, lead)：i 表示当前正在填第 i 位（从高位 n - 1 递减到 0）；mask 用 10 位二进制掩码记录已使用过的数字集合；lead 表示高位是否全为前导零。
// 当 i < 0 时说明构造完毕返回 1（含全零情况即数字 0）。枚举当前位填入数字 j ∈ [0, 9]：若 mask 已包含 j 则跳过；若仍处于前导零且 j == 0，则保持 lead = true 且不占用掩码；否则将数字 j 标记入 mask 并置 lead = false。非前导零状态记入缓存 f[i][mask]。
//
// 【图示推演】
// 以 n = 2（统计 0..99）为例，从 i = 1, mask = 0, lead = true 出发：
//   第 1 位选 j=0 (保持前导零): 转移到 dfs(0, 0, true) -> 第 0 位可选 0..9 共 10 个数 (0..9)
//   第 1 位选 j∈[1..9] (非前导零): 转移到 dfs(0, 1<<j, false) -> 第 0 位除 j 外有 9 种选择
//   总计 = 10 + 9 * 9 = 91
//
// 【复杂度分析】
// 时间复杂度：O(n * 2^10 * 10)，n <= 8 时有效状态数极少，实际接近常数级。
// 空间复杂度：O(n * 2^10)，用于存储记忆化状态表。
// ============================================================================
// clang-format on

class Solution {
public:
    int countNumbersWithUniqueDigits(int n) {
        int f[n + 1][1 << 10];
        memset(f, -1, sizeof(f));
        auto dfs = [&](this auto&& dfs, int i, int mask, bool lead) -> int {
            if (i < 0) {
                return 1;
            }
            // 非前导零状态下命中记忆化缓存则直接返回
            if (!lead && f[i][mask] != -1) {
                return f[i][mask];
            }
            int ans = 0;
            for (int j = 0; j <= 9; ++j) {
                // 数字 j 已在掩码 mask 中出现过则跳过
                if (mask >> j & 1) {
                    continue;
                }
                // 处于前导零且当前填 0 时，不记录到 mask 且延续前导零状态
                if (lead && j == 0) {
                    ans += dfs(i - 1, mask, true);
                } else {
                    // 递归处理下一数位并解除前导零状态
                    ans += dfs(i - 1, mask | 1 << i, false);
                }
            }
            // 仅缓存非前导零状态对应的合法方案数
            if (!lead) {
                f[i][mask] = ans;
            }
            return ans;
        };
        return dfs(n - 1, 0, true);
    }
};
