// clang-format off
// ============================================================================
// 2801. 统计范围内的步进数字数目 - 方法一：数位 DP
//
// 【算法思路】
// 将闭区间 [low, high] 内的步进数计数转化为 F(high) - F(low - 1)，其中 F(num) 表示 [1, num] 内的步进数个数。
// 设计记忆化搜索 dfs(pos, pre, lead, limit)：pos 为当前处理数位，pre 为前一位数字，lead 标记是否仍处于前导零，limit 标记是否受上界约束。
// 若当前填 0 且处于前导零，则继续保持 lead = true；否则仅当尚无前一位（pre == -1）或 |i - pre| == 1 时转移，非前导零且无上界限制的状态记入 f[pos][pre]。
//
// 【图示推演】
// low = 「90」, high = 「101」 -> 计算 F(101) - F(89)
// 在 dfs 构造 3 位数 <= 101 时:
//   pos=0 填 0(lead=true) -> 退化为 1~2 位步进数 (1..9, 10, 12, ..., 98)
//   pos=0 填 1(limit=true) -> pos=1 只能填 0 -> pos=2 只能填 1 -> 得到 101
// 相减后仅保留 [90, 101] 内的 98 与 101，共 2 个。
//
// 【复杂度分析】
// 时间复杂度 O(m * D^2)，空间复杂度 O(m * D)，其中 m 为 high 的位数，D = 10 为进制基数。
// ============================================================================
// clang-format on

class Solution {
public:
    int countSteppingNumbers(string low, string high) {
        const int mod = 1e9 + 7;
        int m = high.size();
        int f[m + 1][10];
        memset(f, -1, sizeof(f));
        string num = high;

        function<int(int, int, bool, bool)> dfs = [&](int pos, int pre, bool lead, bool limit) {
            if (pos >= num.size()) {
                return lead ? 0 : 1;
            }
            // 非前导零且不受上界约束时直接复用记忆化结果
            if (!lead && !limit && f[pos][pre] != -1) {
                return f[pos][pre];
            }
            int up = limit ? num[pos] - '0' : 9;
            int ans = 0;
            for (int i = 0; i <= up; ++i) {
                if (i == 0 && lead) {
                    ans += dfs(pos + 1, pre, true, limit && i == up);
                // 仅当为首个非零位或与前一位差值恰为 1 时允许转移
                } else if (pre == -1 || abs(pre - i) == 1) {
                    ans += dfs(pos + 1, i, false, limit && i == up);
                }
                ans %= mod;
            }
            if (!lead && !limit) {
                f[pos][pre] = ans;
            }
            return ans;
        };

        int a = dfs(0, -1, true, true);
        memset(f, -1, sizeof(f));
        // 大整数字符串 low 原地减 1，用于计算 F(low - 1)
        for (int i = low.size() - 1; i >= 0; --i) {
            if (low[i] == '0') {
                low[i] = '9';
            } else {
                low[i] -= 1;
                break;
            }
        }
        num = low;
        int b = dfs(0, -1, true, true);
        // 区间 [low, high] 的答案为 F(high) - F(low - 1) 并取非负模
        return (a - b + mod) % mod;
    }
};