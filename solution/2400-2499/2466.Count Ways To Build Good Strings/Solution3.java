// clang-format off
// ============================================================================
// 2466. 统计构造好字符串的方案数 - 方法三：动态规划（逆序）
// 【算法思路】
// 将记忆化搜索改写为自底向上的逆序 DP：f[i] 表示当前长度已为 i 时还能构造出的好字符串数目。
// 从 i = high 递减到 0 填表：若 i 在 [low, high] 内则初始计 1，再分别累加未越界的 f[i + zero] 与 f[i + one]。
// 避免了递归调用栈溢出风险，最终返回 f[0]。
// 【图示推演】
// 示例: low = 2, high = 3, zero = 1, one = 2
// i=3: 在 [2,3] 内 -> f[3] = 1
// i=2: 在 [2,3] 内 -> f[2] = 1 + f[3] = 2
// i=1: 不在区间内  -> f[1] = f[2] + f[3] = 3
// i=0: 不在区间内  -> f[0] = f[1] + f[2] = 5 -> 返回 5。
// 【复杂度分析】
// 时间复杂度：O(high)，从 high 到 0 线性填表。
// 空间复杂度：O(high)，一维 DP 数组占用 O(high) 空间。
// ============================================================================
// clang-format on

class Solution {
    private static final int MOD = (int) 1e9 + 7;

    public int countGoodStrings(int low, int high, int zero, int one) {
        int[] f = new int[high + 1];
        // 从长度 high 逆序递推到 0
        for (int i = high; i >= 0; --i) {
            // 当前长度位于 [low, high] 时初始化为 1
            long ans = i >= low && i <= high ? 1 : 0;
            // 累加追加 zero 个 0 的后续方案数
            if (i + zero <= high) {
                ans += f[i + zero];
            }
            if (i + one <= high) {
                ans += f[i + one];
            }
            f[i] = (int) (ans % MOD);
        }
        return f[0];
    }
}
