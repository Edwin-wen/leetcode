// clang-format off
// ============================================================================
// 3791. 给定范围内平衡整数的数目 - 方法一：数位 DP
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
