// clang-format off
// ============================================================================
// 3032. 统计各位数字都不同的数字个数 II - 方法一：状态压缩 + 数位 DP
//
// 【题目描述】
// 给你两个 正整数 a 和 b ，返回 闭区间 [a, b] 内各位数字都不同的数字个数。
//
// 示例 1：
//
// 输入：a = 1, b = 20
// 输出：19
// 解释：除 11 以外，区间 [1, 20] 内的所有数字的各位数字都不同。因此，答案为 19 。
//
// 示例 2：
//
// 输入：a = 9, b = 19
// 输出：10
// 解释：除 11 以外，区间 [1, 20] 内的所有数字的各位数字都不同。因此，答案为 10 。
//
// 示例 3：
//
// 输入：a = 80, b = 120
// 输出：27
// 解释：区间 [80, 120] 内共有 41 个整数，其中 27 个数字的各位数字都不同。
//
// 提示：
//
// - 1 <= a <= b <= 1000
//
// 【算法思路】
// 将闭区间 [a, b] 的计数转化为前缀相减：f(b) - f(a - 1)，其中 f(n) 表示 [1, n] 中各位互异的数。
// 使用记忆化搜索 dfs(pos, mask, limit) 实现数位 DP：pos 为当前处理的数位下标，
// 10 位二进制数 mask 记录已使用过的数字集合（前导零阶段保持 mask == 0），
// limit 表示当前位是否受上界 num[pos] 限制。当不受限时缓存 f[pos][mask]。
//
// 【图示推演】
// 以统计 [1, 20] 为例，num = 「20」：
//   pos=0, mask=0, limit=true: 枚举 i in 0..2
//     i=0 -> 前导零保持 mask=0, limit=false -> 个位可填 1..9（共 9 个）
//     i=1 -> mask=(1<<1), limit=false -> 个位可填除 1 外 0..9（共 9 个）
//     i=2 -> mask=(1<<2), limit=true  -> 个位仅可填 0（共 1 个，即 20）
//   合计 9 + 9 + 1 = 19。
//
// 【复杂度分析】
// 时间复杂度：O(10 * m * 2^10)，其中 m 为 b 的十进制位数。
// 空间复杂度：O(m * 2^10)，记忆化数组所需空间。
// ============================================================================
// clang-format on

class Solution {
public:
    int numberCount(int a, int b) {
        string num = to_string(b);
        int f[num.size()][1 << 10];
        memset(f, -1, sizeof(f));
        function<int(int, int, bool)> dfs = [&](int pos, int mask, bool limit) {
            if (pos >= num.size()) {
                // 搜索完所有数位，mask 非 0 表示构造出了合法正整数
                return mask ? 1 : 0;
            }
            // 非受限状态下直接复用记忆化结果
            if (!limit && f[pos][mask] != -1) {
                return f[pos][mask];
            }
            int up = limit ? num[pos] - '0' : 9;
            int ans = 0;
            for (int i = 0; i <= up; ++i) {
                // 跳过已在 mask 中出现过的数字
                if (mask >> i & 1) {
                    continue;
                }
                // 前导零阶段保持 mask 为 0，否则将当前数字加入集合
                int nxt = mask == 0 && i == 0 ? 0 : mask | 1 << i;
                ans += dfs(pos + 1, nxt, limit && i == up);
            }
            if (!limit) {
                f[pos][mask] = ans;
            }
            return ans;
        };

        int y = dfs(0, 0, true);
        num = to_string(a - 1);
        memset(f, -1, sizeof(f));
        int x = dfs(0, 0, true);
        return y - x;
    }
};