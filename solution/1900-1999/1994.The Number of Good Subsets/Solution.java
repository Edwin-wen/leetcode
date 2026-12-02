// clang-format off
// ============================================================================
// 1994. 好子集的数目 - 方法一：状态压缩动态规划（0-1 背包）
//
// 【算法思路】
// 1. nums[i] 范围为 [1, 30]，其中质数共有 10 个：{2, 3, 5, 7, 11, 13, 17, 19, 23, 29}。好子集要求乘积不含平方因子（即 4, 9, 25 的倍数均不可选），每个合法数 x 可用 10 位二进制掩码 mask 表示其质因子集合。
// 2. 设 f[state] 表示质因子集合恰好为 state 的好子集数目。数字 1 可任意选或不选（共有 2^cnt[1] 种组合），直接初始化 f[0] = 2^cnt[1] mod (10^9+7)。
// 3. 枚举 x ∈ [2, 30]：跳过未出现或含平方因子的数，计算其质因子掩码 mask；倒序枚举状态 state（类似 0-1 背包），若 state 包含 mask，则 f[state] += cnt[x] * f[state ^ mask]。
// 4. 最终将所有非空状态 f[1..2^10-1] 累加取模即为答案。
//
// 【图示推演】
// 示例：nums = [1, 2, 3, 4]
//   cnt[1]=1 -> f[0] = 2^1 = 2；4 含平方因子跳过
//   x=2 (mask=01): f[01] += 1 * f[00] = 2
//   x=3 (mask=10): f[11] += 1 * f[01] = 2, f[10] += 1 * f[00] = 2
//   非空状态和 = f[01] + f[10] + f[11] = 2 + 2 + 2 = 6
//
// 【复杂度分析】
// 时间复杂度：O(n + C * 2^10)，其中 n 为数组长度，C = 30 为值域上限。
// 空间复杂度：O(2^10)，用于存储状态压缩 DP 数组 f。
// ============================================================================
// clang-format on

class Solution {
    public int numberOfGoodSubsets(int[] nums) {
        int[] primes = {2, 3, 5, 7, 11, 13, 17, 19, 23, 29};
        int[] cnt = new int[31];
        for (int x : nums) {
            ++cnt[x];
        }
        final int mod = (int) 1e9 + 7;
        int n = primes.length;
        long[] f = new long[1 << n];
        f[0] = 1;
        for (int i = 0; i < cnt[1]; ++i) {
            // 数字 1 可任意选择，将 2^cnt[1] 直接计入初始空集状态 f[0]
            f[0] = (f[0] * 2) % mod;
        }
        for (int x = 2; x < 31; ++x) {
            // 跳过未出现或含平方因子（4、9、25 的倍数）的数
            if (cnt[x] == 0 || x % 4 == 0 || x % 9 == 0 || x % 25 == 0) {
                continue;
            }
            int mask = 0;
            for (int i = 0; i < n; ++i) {
                if (x % primes[i] == 0) {
                    mask |= 1 << i;
                }
            }
            for (int state = (1 << n) - 1; state > 0; --state) {
                if ((state & mask) == mask) {
                    // 0-1 背包倒序转移：将当前数 x 的质因子掩码并入状态 state
                    f[state] = (f[state] + cnt[x] * f[state ^ mask]) % mod;
                }
            }
        }
        long ans = 0;
        for (int i = 1; i < 1 << n; ++i) {
            ans = (ans + f[i]) % mod;
        }
        return (int) ans;
    }
}