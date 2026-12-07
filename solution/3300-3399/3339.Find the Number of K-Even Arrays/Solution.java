// clang-format off
// ============================================================================
// 3339. 查找 K 偶数数组的数量 - 方法一：记忆化搜索
// 【算法思路】
// 条件 (a*b - a - b) 为偶数等价于 (a-1)(b-1) 为奇数，即 a 和 b 均为偶数！因此问题等价于：数组中有恰好 k 个相邻元素对都是偶数。
// 在 [1, m] 中，偶数个数 cnt0 = floor(m/2)，奇数个数 cnt1 = m - cnt0。
// 设计 dfs(i, j, k)：当前填第 i 位、还需 j 个相邻偶数对、上一位奇偶性为 k（0=偶，1=奇）。填奇数有 cnt1 种不消耗 j；填偶数有 cnt0 种，仅当上一位为偶数（k=0）时 j 减 1。初始调用 dfs(0, k, 1)。
// 【图示推演】
// 示例：n = 3, m = 4, k = 2 -> cnt0 = 2(偶数 2,4), cnt1 = 2(奇数 1,3)
// 需要 2 个相邻偶数对，长度为 3 意味着 3 个位置必须全填偶数
// i=0(last=1) 填偶(2种) -> i=1(last=0, j=2) 填偶(2种, j->1) -> i=2(last=0, j=1) 填偶(2种, j->0)
// 总方案数：2 * 2 * 2 = 8
// 【复杂度分析】
// 时间复杂度：O(n * k)，状态总数 n * (k+1) * 2，每个状态 O(1) 转移。
// 空间复杂度：O(n * k)，记忆化缓存数组与递归栈空间。
// ============================================================================
// clang-format on

class Solution {
    private Integer[][][] f;
    private long cnt0, cnt1;
    private final int mod = (int) 1e9 + 7;

    public int countOfArrays(int n, int m, int k) {
        f = new Integer[n][k + 1][2];
        // 统计 [1, m] 中偶数个数 cnt0 与奇数个数 cnt1
        cnt0 = m / 2;
        cnt1 = m - cnt0;
        return dfs(0, k, 1);
    }

    private int dfs(int i, int j, int k) {
        if (j < 0) {
            return 0;
        }
        if (i >= f.length) {
            return j == 0 ? 1 : 0;
        }
        if (f[i][j][k] != null) {
            return f[i][j][k];
        }
        // 当前位填奇数，不产生相邻偶数对
        int a = (int) (cnt1 * dfs(i + 1, j, 1) % mod);
        // 当前位填偶数，仅当上一位为偶数(k=0)时消耗 1 次
        int b = (int) (cnt0 * dfs(i + 1, j - (k & 1 ^ 1), 0) % mod);
        return f[i][j][k] = (a + b) % mod;
    }
}
