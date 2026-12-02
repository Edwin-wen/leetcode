// clang-format off
// ============================================================================
// 1449. 数位成本和为目标值的最大数字 - 方法一：完全背包动态规划 + 路径回溯
// 【算法思路】
// 要构造数值最大的整数，首要目标是位数尽可能多，其次在位数相同时尽量选择更大的数字放在高位。
// 定义 f[i][j] 表示仅使用数位 1..i、总成本恰好为 j 时能得到的最大位数（完全背包），同时用 g[i][j] 记录转移前驱的剩余成本（不选 i 则为 j，选 i 则为 j - c；当位数相等时优先选更大的数字 i）。
// 若 f[9][target] < 0 说明无解返回 「0」；否则从 i=9, j=target 出发依据 g 倒推拼接出最大数字。
// 【图示推演】
// cost = [4,3,2,5,6,7,2,5,5], target = 9
// 完全背包求最大位数：选 3 个 '7'(成本 6) + 1 个 '2'(成本 3) = 4 位 (成本 9)
// 回溯 i=9..1: i=7 时连续选 3 次 '7' (j: 9->7->5->3), i=2 时选 1 次 '2' (j: 3->0)
// 拼接结果：「7772」
// 【复杂度分析】
// 时间复杂度 O(9 * target)，空间复杂度 O(9 * target)。
// ============================================================================
// clang-format on

class Solution {
    public String largestNumber(int[] cost, int target) {
        final int inf = 1 << 30;
        int[][] f = new int[10][target + 1];
        int[][] g = new int[10][target + 1];
        for (var e : f) {
            Arrays.fill(e, -inf);
        }
        f[0][0] = 0;
        for (int i = 1; i <= 9; ++i) {
            int c = cost[i - 1];
            for (int j = 0; j <= target; ++j) {
                // 不选数字 i 时继承上一行状态，g 记录为 j
                if (j < c || f[i][j - c] + 1 < f[i - 1][j]) {
                    f[i][j] = f[i - 1][j];
                    g[i][j] = j;
                } else {
                    // 选数字 i 时从 f[i][j - c] + 1 转移，g 记录为 j - c
                    f[i][j] = f[i][j - c] + 1;
                    g[i][j] = j - c;
                }
            }
        }
        if (f[9][target] < 0) {
            return "0";
        }
        StringBuilder sb = new StringBuilder();
        // 从 9 到 1 按前驱表 g 倒推拼接最大数字
        for (int i = 9, j = target; i > 0;) {
            if (j == g[i][j]) {
                --i;
            } else {
                sb.append(i);
                j = g[i][j];
            }
        }
        return sb.toString();
    }
}