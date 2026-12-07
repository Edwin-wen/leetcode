// clang-format off
// ============================================================================
// 3186. 施咒的最大总伤害 - 方法二：二分查找 + 动态规划
//
// 【题目描述】
// 一个魔法师有许多不同的咒语。
//
// 给你一个数组 power ，其中每个元素表示一个咒语的伤害值，可能会有多个咒语有相同的伤害值。
//
// 已知魔法师使用伤害值为 power[i] 的咒语时，他们就 不能 使用伤害为 power[i] - 2 ，power[i] - 1 ，power[i] + 1 或者 power[i] + 2 的咒语。
//
// 每个咒语最多只能被使用 一次 。
//
// 请你返回这个魔法师可以达到的伤害值之和的 最大值 。
//
// 示例 1：
//
// 输入：power = [1,1,3,4]
//
// 输出：6
//
// 解释：
//
// 可以使用咒语 0，1，3，伤害值分别为 1，1，4，总伤害值为 6 。
//
// 示例 2：
//
// 输入：power = [7,1,6,6]
//
// 输出：13
//
// 解释：
//
// 可以使用咒语 1，2，3，伤害值分别为 1，6，6，总伤害值为 13 。
//
// 提示：
//
// - 1 <= power.length <= 10^5
//
// - 1 <= power[i] <= 10^9
//
// 【算法思路】
// 与方法一状态定义相同，但改为自底向上的逆序迭代动态规划，避免极端情况下递归深度达到 O(n) 导致栈溢出。
// 先对 power 排序，统计频次 cnt 并二分预计算每个下标对应的下一个合法位置 nxt[i]（首个大于 power[i] + 2 的下标）。
// 从 i = n - 1 倒序递推至 0：f[i] = max(f[i + cnt[x]], x * cnt[x] + f[nxt[i]])，最终返回 f[0]。
//
// 【图示推演】
// 以 power = [1, 1, 3, 4] 为例，f 初始 [0, 0, 0, 0, 0]：
//   i=3 (4): max(f[4]=0, 4*1 + f[4]=4) -> f[3] = 4
//   i=2 (3): max(f[3]=4, 3*1 + f[4]=3) -> f[2] = 4
//   i=1 (1): max(f[3]=4, 1*2 + f[3]=6) -> f[1] = 6
//   i=0 (1): max(f[2]=4, 1*2 + f[3]=6) -> f[0] = 6
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，空间复杂度：O(n)，其中 n 为数组 power 的长度。
// ============================================================================
// clang-format on

class Solution {
    public long maximumTotalDamage(int[] power) {
        Arrays.sort(power);
        int n = power.length;
        Map<Integer, Integer> cnt = new HashMap<>(n);
        int[] nxt = new int[n];
        for (int i = 0; i < n; ++i) {
            cnt.merge(power[i], 1, Integer::sum);
            // 二分定位第一个大于等于 power[i] + 3 的下标
            int l = Arrays.binarySearch(power, power[i] + 3);
            l = l < 0 ? -l - 1 : l;
            nxt[i] = l;
        }
        long[] f = new long[n + 1];
        for (int i = n - 1; i >= 0; --i) {
            int j = i + cnt.get(power[i]);
            // 不选当前值时转移自 f[i + cnt]
            long a = j <= n ? f[j] : 0;
            // 全选当前值时转移自 x * cnt + f[nxt[i]]
            long b = 1L * power[i] * cnt.get(power[i]) + f[nxt[i]];
            f[i] = Math.max(a, b);
        }
        return f[0];
    }
}
