// clang-format off
// ============================================================================
// 3539. 魔法序列的数组乘积之和 - 方法一：组合数学 + 记忆化搜索
// 【题目描述】
// 给你两个整数 m 和 k，和一个整数数组 nums。
//
// 一个整数序列 seq 如果满足以下条件，被称为 魔法 序列：
//
// - seq 的序列长度为 m。
//
// - 0 <= seq[i] < nums.length
//
// - 2^seq[0] + 2^seq[1] + ... + 2^seq[m - 1] 的 二进制形式 有 k 个 置位。
//
// 这个序列的 数组乘积 定义为 prod(seq) = (nums[seq[0]] * nums[seq[1]] * ... * nums[seq[m - 1]])。
//
// 返回所有有效 魔法 序列的 数组乘积 的 总和 。
//
// 由于答案可能很大，返回结果对 10^9 + 7 取模。
//
// 置位 是指一个数字的二进制表示中值为 1 的位。
//
// 示例 1:
//
// 输入: m = 5, k = 5, nums = [1,10,100,10000,1000000]
//
// 输出: 991600007
//
// 解释:
//
// 所有 [0, 1, 2, 3, 4] 的排列都是魔法序列，每个序列的数组乘积是 10^13。
//
// 示例 2:
//
// 输入: m = 2, k = 2, nums = [5,4,3,2,1]
//
// 输出: 170
//
// 解释:
//
// 魔法序列有 [0, 1]，[0, 2]，[0, 3]，[0, 4]，[1, 0]，[1, 2]，[1, 3]，[1, 4]，[2, 0]，[2, 1]，[2, 3]，[2, 4]，[3, 0]，[3, 1]，[3, 2]，[3, 4]，[4, 0]，[4, 1]，[4, 2] 和 [4, 3]。
//
// 示例 3:
//
// 输入: m = 1, k = 1, nums = [28]
//
// 输出: 28
//
// 解释:
//
// 唯一的魔法序列是 [0]。
//
// 提示:
//
// - 1 <= k <= m <= 30
//
// - 1 <= nums.length <= 50
//
// - 1 <= nums[i] <= 10^8
//
// 【算法思路】
// 序列长度为 m，按 nums 的下标 i 从低位到高位依次决定下标 i 在序列中出现的次数 t (0 <= t <= j)。
// 定义 dfs(i, j, k, st) 表示当前处理到 nums[i]、还需分配 j 个序列位置、还需 k 个二进制置位、来自低位的进位为 st 时的乘积总和。
// 若下标 i 出现 t 次，从剩余 j 个位置中选 t 个的方案数为 C(j, t)，乘积贡献为 nums[i]^t；当前二进制位总和为 nt = t + st，产生置位 nt & 1，向下一位进位 nt >> 1。预处理阶乘与逆元以 O(1) 计算组合数。
// 【图示推演】
// 以 m = 2, k = 1, nums = [2, 3] 为例，调用 dfs(0, 2, 1, 0)：
// 1. i=0 选 t=2 次：C(2,2)*2^2 = 4，nt = 2+0 = 2 -> 当前位 0，进位 st=1，进入 dfs(1, 0, 1, 1)
// 2. i=1 选 t=0 次：nt = 0+1 = 1 -> 当前位 1，剩余 k=0，进位 st=0，进入 dfs(2, 0, 0, 0) 返回 1
// 3. 该分支贡献 4 * 1 = 4（对应序列 [0, 0]，2^0+2^0=2 有 1 个置位）
// 【复杂度分析】
// 时间复杂度：O(n * m^3 * k)，状态数 O(n * m^2 * k)，每个状态枚举 t 需要 O(m)。
// 空间复杂度：O(n * m^2 * k)，四维记忆化数组占用空间。
// ============================================================================
// clang-format on

class Solution {
    static final int N = 31;
    static final long MOD = 1_000_000_007L;
    private static final long[] f = new long[N];
    private static final long[] g = new long[N];
    private Long[][][][] dp;

    // 静态代码块预处理阶乘 f 和阶乘逆元 g
    static {
        f[0] = 1;
        g[0] = 1;
        for (int i = 1; i < N; ++i) {
            f[i] = f[i - 1] * i % MOD;
            g[i] = qpow(f[i], MOD - 2);
        }
    }

    public static long qpow(long a, long k) {
        long res = 1;
        while (k != 0) {
            if ((k & 1) == 1) {
                res = res * a % MOD;
            }
            a = a * a % MOD;
            k >>= 1;
        }
        return res;
    }

    public static long comb(int m, int n) {
        return f[m] * g[n] % MOD * g[m - n] % MOD;
    }

    public int magicalSum(int m, int k, int[] nums) {
        int n = nums.length;
        dp = new Long[n + 1][m + 1][k + 1][N];
        long ans = dfs(0, m, k, 0, nums);
        return (int) ans;
    }

    private long dfs(int i, int j, int k, int st, int[] nums) {
        if (k < 0 || (i == nums.length && j > 0)) {
            return 0;
        }
        // 下标越界且位置已分配完时，统计进位 st 中剩余置位是否恰好等于 k
        if (i == nums.length) {
            while (st > 0) {
                k -= (st & 1);
                st >>= 1;
            }
            return k == 0 ? 1 : 0;
        }

        if (dp[i][j][k][st] != null) {
            return dp[i][j][k][st];
        }

        long res = 0;
        for (int t = 0; t <= j; t++) {
            // 计算当前位总和 nt = t + st，拆分本位置位与高位进位
            int nt = t + st;
            int nk = k - (nt & 1);
            long p = qpow(nums[i], t);
            // 累加 C(j, t) * nums[i]^t * 子问题结果
            long tmp = comb(j, t) * p % MOD * dfs(i + 1, j - t, nk, nt >> 1, nums) % MOD;
            res = (res + tmp) % MOD;
        }

        return dp[i][j][k][st] = res;
    }
}
