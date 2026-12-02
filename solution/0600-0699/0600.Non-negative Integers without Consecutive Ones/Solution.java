// clang-format off
// ============================================================================
// 600. 不含连续1的非负整数 - 方法一：数位 DP（二进制记忆化搜索）
//
// 【算法思路】
// 将 [0, n] 中的每个整数视为长度为 m 的二进制串，从最高位向最低位依次填 0 或 1。
// 定义 dfs(i, pre, limit)：i 为当前二进制位下标，pre 为上一位是否填了 1，limit 表示当前位是否受限于 n 的对应二进制位。
// 当 pre == 1 时本位禁止再填 1（防止连续 1）；仅对无上限约束（!limit）的状态做记忆化缓存即可在 O(log n) 时间内完成统计。
//
// 【图示推演】
//   n = 5 (二进制 101, 共 3 位 i=2,1,0), 初态 dfs(2, pre=0, limit=true):
//   i=2 可选 0(无限制) 或 1(受限): 填 0 得 0xx 共 3 个合法(000,001,010);
//   i=2 填 1 后 i=1 受限为 0: 只能填 0 -> i=0 无限制可选 0,1 -> 100, 101 (2 个);
//   总计 3 + 2 = 5 个 (排除了 011=3)。
//
// 【复杂度分析】
// 时间复杂度 O(log n)，空间复杂度 O(log n)，二进制位长为 O(log n)。
// ============================================================================
// clang-format on

class Solution {
    private int n;
    private Integer[][] f;

    public int findIntegers(int n) {
        this.n = n;
        // 求出 n 的二进制长度 m
        int m = Integer.SIZE - Integer.numberOfLeadingZeros(n);
        f = new Integer[m][2];
        return dfs(m - 1, 0, true);
    }

    private int dfs(int i, int pre, boolean limit) {
        if (i < 0) {
            return 1;
        }
        // 非受限状态命中记忆化表 f[i][pre] 时直接返回
        if (!limit && f[i][pre] != null) {
            return f[i][pre];
        }
        int up = limit ? (n >> i & 1) : 1;
        int ans = 0;
        for (int j = 0; j <= up; ++j) {
            // 禁止出现连续两个 1，跳过 j == 1 && pre == 1 的分支
            if (j == 1 && pre == 1) {
                continue;
            }
            ans += dfs(i - 1, j, limit && j == up);
        }
        if (!limit) {
            f[i][pre] = ans;
        }
        return ans;
    }
}
