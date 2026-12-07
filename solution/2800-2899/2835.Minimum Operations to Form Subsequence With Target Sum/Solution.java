// clang-format off
// ============================================================================
// 2835. 使子序列的和等于目标的最少操作次数 - 方法一：贪心 + 位运算
//
// 【算法思路】
// 每次拆分不改变数组总和，因此若 sum(nums) < target 则无解返回 -1；否则一定有解。
// 用 cnt[i] 统计 nums 中 2^i 的个数。从低位到高位扫描 target 中为 1 的第 i 位：
// 先将低位 j < i 富余的 2^j 两两合并进位到高位；若 cnt[i] > 0 直接消耗 1 个；
// 否则向更高位寻找最小的 j 满足 cnt[j] > 0，将其一路拆到第 i 位，产生 j - i 次操作，且中间位各留 1 个。
//
// 【图示推演】
// 以 nums = [1, 2, 8], target = 7 (二进制 111) 为例：
//   cnt = [1, 1, 0, 1] (对应 2^0, 2^1, 2^2, 2^3)
//   i=0: cnt[0]=1 -> 消耗，cnt[0]=0，ans=0
//   i=1: cnt[1]=1 -> 消耗，cnt[1]=0，ans=0
//   i=2: cnt[2]=0 -> 向上找到 j=3 (cnt[3]=1)，拆分 3-2=1 次，cnt[3]=0, ans=1
//   最终返回 ans = 1
//
// 【复杂度分析】
// 时间复杂度：O(n + log M)，其中 n 为数组长度，log M <= 32 为二进制位数。
// 空间复杂度：O(log M)，仅需长度为 32 的计数数组。
// ============================================================================
// clang-format on

class Solution {
    public int minOperations(List<Integer> nums, int target) {
        long s = 0;
        int[] cnt = new int[32];
        for (int x : nums) {
            s += x;
            for (int i = 0; i < 32; ++i) {
                if ((x >> i & 1) == 1) {
                    ++cnt[i];
                }
            }
        }
        // 总和小于 target 必无解
        if (s < target) {
            return -1;
        }
        int i = 0, j = 0;
        int ans = 0;
        while (true) {
            while (i < 32 && (target >> i & 1) == 0) {
                ++i;
            }
            if (i == 32) {
                return ans;
            }
            // 将低位富余的幂次两两合并进位到第 i 位
            while (j < i) {
                cnt[j + 1] += cnt[j] / 2;
                cnt[j] %= 2;
                ++j;
            }
            // 第 i 位不足时，向高位寻找最近的非空位并沿途拆出 1
            while (cnt[j] == 0) {
                cnt[j] = 1;
                ++j;
            }
            // 从第 j 位拆到第 i 位共需 j - i 次操作
            ans += j - i;
            --cnt[j];
            j = i;
            ++i;
        }
    }
}