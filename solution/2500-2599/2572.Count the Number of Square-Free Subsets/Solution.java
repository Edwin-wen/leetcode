// clang-format off
// ============================================================================
// 2572. 无平方子集计数 - 方法一：状态压缩动态规划
//
// 【算法思路】
// 由于 nums[i] <= 30，不超过 30 的质数只有 10 个：[2, 3, 5, 7, 11, 13, 17, 19, 23, 29]。
// 无平方子集要求子集乘积中每个质因数最多出现一次，因此可用 10 位二进制掩码 state 表示已选质因数集合。
// 先统计每个值 1..30 的频次 cnt[x]：数字 1 可任意选或不选，故初始 f[0] = 2^cnt[1] mod (10^9+7)。
// 枚举 x = 2..30，跳过未出现或含平方因子（4、9、25 的倍数）的数，求出 x 的质因数掩码 mask，
// 按 0-1 背包倒序枚举 state，若 (state & mask) == mask 则转移 f[state] += cnt[x] * f[state ^ mask]。
// 最后将所有 f[state] 求和并减去空集 1 即为答案。
//
// 【图示推演】
// 以 nums = [3, 4, 4, 5] 为例（cnt[1]=0, cnt[3]=1, cnt[4]=2, cnt[5]=1）：
//   初始 f[0] = 1；x=4 被 4 整除跳过
//   x=3 (mask=0b010): f[0b010] += 1 * f[0] = 1
//   x=5 (mask=0b100): f[0b110] += 1 * f[0b010] = 1, f[0b100] += 1 * f[0] = 1
//   总和 (1 + 1 + 1 + 1) - 1（空集）= 3。
//
// 【复杂度分析】
// 时间复杂度：O(n + M * 2^P)，其中 M = 30，P = 10 为不超过 30 的质数个数。
// 空间复杂度：O(2^P)，DP 数组 f 大小为 2^10 = 1024。
// ============================================================================
// clang-format on

class Solution {
    public int squareFreeSubsets(int[] nums) {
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
            // 数字 1 不引入任何质因数，初始化 f[0] = 2^cnt[1] % mod
            f[0] = (f[0] * 2) % mod;
        }
        for (int x = 2; x < 31; ++x) {
            // 跳过含平方因子或未在 nums 中出现的数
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
                    // 按 0-1 背包倒序转移状态 f[state]
                    f[state] = (f[state] + cnt[x] * f[state ^ mask]) % mod;
                }
            }
        }
        long ans = 0;
        for (int i = 0; i < 1 << n; ++i) {
            ans = (ans + f[i]) % mod;
        }
        ans -= 1;
        return (int) ans;
    }
}