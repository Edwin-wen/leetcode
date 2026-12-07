// clang-format off
// ============================================================================
// 3854. 使数组奇偶交替的最少操作 - 方法一：贪心
// 【算法思路】
// 奇偶交替只有两种目标模式 k ∈ {0, 1}（偶数下标为偶或为奇），用 ((x - i) & 1) != k 判断下标 i 是否错位，每个错位元素只需 ±1 一次。
// 为使最终极差 max - min 最小，错位元素若等于原数组最小值 mn 则贪心 +1，若等于原数组最大值 mx 则贪心 -1，其余元素无论 +1 或 -1 都不超出 [mn, mx]；分别计算两种模式的 [操作次数, 极差] 取字典序较小者。
// 【图示推演】
// 以 nums = [-2, -3, 1, 4] 为例，mn = -3, mx = 4：
//   模式 k=0（偶位偶、奇位奇）：
//     i=0(-2,偶) 匹配；i=1(-3,奇) 匹配；i=2(1,奇) 错位 cnt=1；i=3(4,偶) 错位且为 mx -> 减 1 得 3, cnt=2
//     a = -3, b = 3 ==> 返回 [2, 6]
//   模式 k=1（偶位奇、奇位偶）：cnt = 2，极差更大，故取 [2, 6]
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为数组 nums 的长度；空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
    private int[] nums;
    private int mn;
    private int mx;
    private static final int INF = Integer.MAX_VALUE / 2;

    public int[] makeParityAlternating(int[] nums) {
        if (nums.length == 1) {
            return new int[] {0, 0};
        }
        this.nums = nums;

        mn = INF;
        mx = -INF;
        // 扫描得到原数组的全局最小值 mn 与最大值 mx
        for (int x : nums) {
            mn = Math.min(mn, x);
            mx = Math.max(mx, x);
        }

        int[] r0 = f(0);
        int[] r1 = f(1);

        if (r0[0] != r1[0]) {
            return r0[0] < r1[0] ? r0 : r1;
        }
        return r0[1] <= r1[1] ? r0 : r1;
    }

    private int[] f(int k) {
        int cnt = 0;
        int a = INF;
        int b = -INF;

        for (int i = 0; i < nums.length; i++) {
            int x = nums[i];
            // 判断下标 i 处元素是否违背模式 k 的奇偶要求
            if (((x - i) & 1) != k) {
                cnt++;
                // 若为全局最小值则 +1 避免拉大极差
                if (x == mn) {
                    x += 1;
                // 若为全局最大值则 -1 避免拉大极差
                } else if (x == mx) {
                    x -= 1;
                }
            }
            a = Math.min(a, x);
            b = Math.max(b, x);
        }
        // 返回操作次数与最小极差（至少为 1）
        return new int[] {cnt, Math.max(1, b - a)};
    }
}
