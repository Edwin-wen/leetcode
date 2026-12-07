// clang-format off
// ============================================================================
// 2376. 统计特殊整数 - 方法一：状态压缩 + 数位 DP
//
// 【题目描述】
// 如果一个正整数每一个数位都是 互不相同 的，我们称它是 特殊整数 。
//
// 给你一个 正 整数 n ，请你返回区间 [1, n] 之间特殊整数的数目。
//
// 示例 1：
//
// 输入：n = 20
// 输出：19
// 解释：1 到 20 之间所有整数除了 11 以外都是特殊整数。所以总共有 19 个特殊整数。
//
// 示例 2：
//
// 输入：n = 5
// 输出：5
// 解释：1 到 5 所有整数都是特殊整数。
//
// 示例 3：
//
// 输入：n = 135
// 输出：110
// 解释：从 1 到 135 总共有 110 个整数是特殊整数。
// 不特殊的部分数字为：22 ，114 和 131 。
//
// 提示：
//
// - 1 <= n <= 2 * 10^9
//
// 【算法思路】
// 将 n 转为十进制字符串 s，从高位到低位进行记忆化搜索 dfs(i, mask, lead, limit)：i 为当前数位下标，10 位二进制掩码 mask 记录已使用的数字，lead 表示此前是否全为前导零，limit 表示当前位是否受 s[i] 上界约束。
// 枚举当前位数字 j in [0, up]：若 j 已在 mask 中则跳过；若仍处于前导零且 j == 0，不将 0 写入 mask 并保持 lead = true；否则将 j 置入 mask 且 lead = false。仅对 !limit && !lead 的无约束状态记忆化。
//
// 【图示推演】
// 示例：n = 20，s = 「20」，初始 dfs(0, 0, true, true)
//   i=0 (up=2): j=0(前导零 -> 统计 1 位数 1..9 共 9 个)
//               j=1(mask={1}, limit=false -> 10,12..19 共 9 个)
//               j=2(mask={2}, limit=true -> up=0 -> 20 共 1 个)
//   总计：9 + 9 + 1 = 19
//
// 【复杂度分析】
// 时间复杂度：O(m * 2^10 * 10)，其中 m <= 10 为 n 的十进制位数。
// 空间复杂度：O(m * 2^10)，用于记忆化表 f[m][1024]。
// ============================================================================
// clang-format on

class Solution {
public:
    int countSpecialNumbers(int n) {
        string s = to_string(n);
        int m = s.size();
        int f[m][1 << 10];
        memset(f, -1, sizeof(f));
        auto dfs = [&](this auto&& dfs, int i, int mask, bool lead, bool limit) -> int {
            if (i >= m) {
                return lead ^ 1;
            }
            // 仅在无上界约束且非前导零时复用记忆化结果
            if (!limit && !lead && f[i][mask] != -1) {
                return f[i][mask];
            }
            int up = limit ? s[i] - '0' : 9;
            int ans = 0;
            for (int j = 0; j <= up; ++j) {
                // 若数字 j 已在前面数位使用过，跳过以保证各位互不相同
                if (mask >> j & 1) {
                    continue;
                }
                if (lead && j == 0) {
                    // 前导零不计入已用数字集合 mask，否则将 j 加入 mask
                    ans += dfs(i + 1, mask, true, limit && j == up);
                } else {
                    ans += dfs(i + 1, mask | (1 << j), false, limit && j == up);
                }
            }
            if (!limit && !lead) {
                f[i][mask] = ans;
            }
            return ans;
        };
        return dfs(0, 0, true, true);
    }
};
