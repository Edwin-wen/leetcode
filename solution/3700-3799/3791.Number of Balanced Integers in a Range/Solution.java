// clang-format off
// ============================================================================
// 3791. 给定范围内平衡整数的数目 - 方法一：数位 DP
// 【题目描述】
// 给你两个整数 low 和 high。
//
// 如果一个整数同时满足以下 两个 条件，则称其为 平衡 整数：
//
// - 它 至少 包含两位数字。
//
// - 偶数位置上的数字之和 等于 奇数位置上的数字之和（最左边的数字位置为 1）。
//
// 返回一个整数，表示区间 [low, high]（包含两端）内平衡整数的数量。
//
// 示例 1：
//
// 输入： low = 1, high = 100
//
// 输出： 9
//
// 解释：
//
// 1 到 100 之间共有 9 个平衡数，分别是 11、22、33、44、55、66、77、88 和 99。
//
// 示例 2：
//
// 输入： low = 120, high = 129
//
// 输出： 1
//
// 解释：
//
// 只有 121 是平衡的，因为偶数位置与奇数位置上的数字之和都为 2。
//
// 示例 3：
//
// 输入： low = 1234, high = 1234
//
// 输出： 0
//
// 解释：
//
// 1234 不是平衡的，因为奇数位置上的数字之和 (1 + 3 = 4) 不等于偶数位置上的数字之和 (2 + 4 = 6)。
//
// 提示：
//
// - 1 <= low <= high <= 10^15
//
// 【算法思路】
// 平衡整数至少有两位且奇偶位数字和相等，因此最小的平衡整数为 11；若 high < 11 直接返回 0，否则将 low 提升至 max(low, 11)。
// 采用前缀相减 calc(high) - calc(low - 1) 求解，其中 calc(x) 用记忆化数位 DP dfs(pos, diff, lim) 统计 [0, x] 内奇偶位数字和之差 diff == 0 的数字个数。
// 由于前导零不会改变奇偶位数字和之差（0 贡献为 0），且 low - 1 >= 10 已自动将 0（唯一的一位 diff==0 的数）在 b - a 中抵消，因此无需额外维护前导零状态。
// 【图示推演】
// 以 low = 120, high = 129 为例：
// 计算 calc(129) 与 calc(119) 之差：
// pos=0(偶索引, +): 选 1 -> diff = +1
// pos=1(奇索引, -): 选 2 -> diff = 1 - 2 = -1
// pos=2(偶索引, +): 选 1 -> diff = -1 + 1 = 0（平衡数 121）
// 在 [120, 129] 内仅有 121 满足 diff == 0 -> 返回 1
// 【复杂度分析】
// 时间复杂度：O(D^2 * log^2 M)，其中 M = high，D = 10，状态数约为位数乘以差值范围。
// 空间复杂度：O(D * log^2 M)，用于记忆化数组存储状态。
// ============================================================================
// clang-format on

class Solution {
    private char[] num;
    private Long[][] f;
    private final int base = 90;

    public long countBalanced(long low, long high) {
        if (high < 11) {
            return 0;
        }
        // 最小平衡整数为 11，将下界钳制到 11 后做前缀差分
        low = Math.max(low, 11);
        num = String.valueOf(low - 1).toCharArray();
        f = new Long[num.length][base << 1 | 1];
        long a = dfs(0, 0, true);
        num = String.valueOf(high).toCharArray();
        f = new Long[num.length][base << 1 | 1];
        long b = dfs(0, 0, true);
        return b - a;
    }

    // 数位 DP：维护当前位 pos、奇偶位差值 diff 与上界标记 lim
    private long dfs(int pos, int diff, boolean lim) {
        if (pos >= num.length) {
            return diff == 0 ? 1 : 0;
        }
        if (!lim && f[pos][diff + base] != null) {
            return f[pos][diff + base];
        }
        int up = lim ? num[pos] - '0' : 9;
        long res = 0;
        for (int i = 0; i <= up; ++i) {
            // 按位奇偶性交替加减当前数字 i 并转移至下一位
            res += dfs(pos + 1, diff + i * (pos % 2 == 0 ? 1 : -1), lim && i == up);
        }
        if (!lim) {
            f[pos][diff + base] = res;
        }
        return res;
    }
}
