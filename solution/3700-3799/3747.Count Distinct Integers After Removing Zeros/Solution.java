// clang-format off
// ============================================================================
// 3747. 统计移除零后不同整数的数目 - 方法一：数位 DP
//
// 【题目描述】
// 给你一个 正 整数 n。
//
// 对于从 1 到 n 的每个整数 x，我们记下通过移除 x 的十进制表示中的所有零而得到的整数。
//
// 返回一个整数，表示记下的 不同 整数的数量。
//
// 示例 1：
//
// 输入：n = 10
//
// 输出：9
//
// 解释：
//
// 我们记下的整数是 1, 2, 3, 4, 5, 6, 7, 8, 9, 1。有 9 个不同的整数 (1, 2, 3, 4, 5, 6, 7, 8, 9)。
//
// 示例 2：
//
// 输入：n = 3
//
// 输出：3
//
// 解释：
//
// 我们记下的整数是 1, 2, 3。有 3 个不同的整数 (1, 2, 3)。
//
// 提示：
//
// - 1 <= n <= 10^15
//
// 【算法思路】
// 任意 x in [1, n] 移除十进制中的所有 0 后，得到的数 y 不含数字 0 且满足 1 <= y <= x <= n；
// 反之，[1, n] 中任何不含 0 的整数 y 去零后仍为自身。因此问题等价于统计 [1, n] 中不含数字 0 的整数个数。
// 使用数位 DP：dfs(i, zero, lead, limit) 表示处理到第 i 位、是否已出现非前导 0、是否仍处前导零、是否贴合上界时的合法方案数。
// 仅在非贴上界（!limit）状态下进行记忆化，最终返回 dfs(0, 0, 1, 1)。
//
// 【图示推演】
// 以 n = 10 为例（s = 「10」）：
// 第 0 位 d = 0（lead=1, limit=0）：第 1 位可填 1..9 -> 贡献 9 个无零数 (1..9)。
// 第 0 位 d = 1（lead=0, limit=1）：第 1 位仅可填 0（触发 zero=1）-> 贡献 0。
// 总计返回 9。
//
// 【复杂度分析】
// 时间复杂度：O(D * log10(n))，其中 D = 10 为数位枚举个数。
// 空间复杂度：O(log10(n))，用于记忆化数组与递归栈。
// ============================================================================
// clang-format on

class Solution {
    private char[] s;
    private Long[][][][] f;

    public long countDistinct(long n) {
        s = String.valueOf(n).toCharArray();
        f = new Long[s.length][2][2][2];
        return dfs(0, 0, 1, 1);
    }

    private long dfs(int i, int zero, int lead, int limit) {
        if (i == s.length) {
            // 数位填完后，不含非前导 0 且非全前导零则计数为 1
            return (zero == 0 && lead == 0) ? 1 : 0;
        }

        if (limit == 0 && f[i][zero][lead][limit] != null) {
            return f[i][zero][lead][limit];
        }

        // 根据是否贴上界决定当前位最大值 up
        int up = limit == 1 ? s[i] - '0' : 9;
        long ans = 0;
        for (int d = 0; d <= up; d++) {
            // 脱离前导零后填入 0 即标记包含非法 0
            int nxtZero = zero == 1 || (d == 0 && lead == 0) ? 1 : 0;
            int nxtLead = (lead == 1 && d == 0) ? 1 : 0;
            int nxtLimit = (limit == 1 && d == up) ? 1 : 0;
            ans += dfs(i + 1, nxtZero, nxtLead, nxtLimit);
        }

        if (limit == 0) {
            f[i][zero][lead][limit] = ans;
        }
        return ans;
    }
}
