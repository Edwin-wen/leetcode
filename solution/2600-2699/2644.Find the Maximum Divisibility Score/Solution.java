// clang-format off
// ============================================================================
// 2644. 找出可整除性得分最大的整数 - 方法一：枚举
// 【题目描述】
// 给你两个整数数组 nums 和 divisors 。
//
// divisors[i] 的 可整除性得分 等于满足 nums[j] 能被 divisors[i] 整除的下标 j 的数量。
//
// 返回 可整除性得分 最大的整数 divisors[i] 。如果有多个整数具有最大得分，则返回数值最小的一个。
//
// 示例 1：
//
// 输入：nums = [2,9,15,50], divisors = [5,3,7,2]
//
// 输出：2
//
// 解释：
//
// divisors[0] 的可整除性分数为 2 因为 nums[2] 和 nums[3] 能被 5 整除。
//
// divisors[1] 的可整除性分数为 2 因为 nums[1] 和 nums[2] 能被 3 整除。
//
// divisors[2] 的可整除性分数为 0 因为 nums 中没有数字能被 7 整除。
//
// divisors[3] 的可整除性分数为 2 因为 nums[0] 和 nums[3] 能够被 2 整除。
//
// 因为 divisors[0] 、divisor[1] 和 divisors[3] 有相同的可整除性分数，我们返回更小的那个 divisors[3]。
//
// 示例 2：
//
// 输入：nums = [4,7,9,3,9], divisors = [5,2,3]
//
// 输出：3
//
// 解释：
//
// divisors[0] 的可整除性分数为 0 因为 nums 中没有数字能被 5 整除。
//
// divisors[1] 的可整除性分数为 1 因为只有 nums[0] 能被 2 整除。
//
// divisors[2] 的可整除性分数为 3 因为 nums[2] ，nums[3] 和 nums[4] 能被 3 整除。
//
// 示例 3：
//
// 输入：nums = [20,14,21,10], divisors = [10,16,20]
//
// 输出：10
//
// 解释：
//
// divisors[0] 的可整除性分数为 2 因为 nums[0] 和 nums[3] 能被 10 整除。
//
// divisors[1] 的可整除性分数为 0 因为 nums 中没有数字能被 16 整除。
//
// divisors[2] 的可整除性分数为 1 因为 nums[0] 能被 20 整除。
//
// 因为 divisors[0] 的可整除性分数最大，我们返回 divisors[0]。
//
// 提示：
//
// - 1 <= nums.length, divisors.length <= 1000
//
// - 1 <= nums[i], divisors[i] <= 10^9
//
// 【算法思路】
// 遍历 divisors 中的每个除数 div，扫描 nums 统计能被 div 整除的元素个数 cnt。
// 维护全局最大得分 mx 与对应除数 ans：若 cnt > mx 则同时更新 mx 和 ans；若 cnt == mx 则取较小的除数 ans = min(ans, div)。
// 【图示推演】
// nums = [2, 9, 15, 50], divisors = [5, 3, 7, 2]：
//   div=5 -> 15,50 可整除 -> cnt=2 -> mx=2, ans=5
//   div=3 -> 9,15  可整除 -> cnt=2 == mx -> ans=min(5,3)=3
//   div=7 -> 0 个  可整除 -> cnt=0 < mx  -> 不变
//   div=2 -> 2,50  可整除 -> cnt=2 == mx -> ans=min(3,2)=2 -> 返回 2
// 【复杂度分析】
// 时间复杂度：O(m * n)，其中 m、n 分别为 nums 和 divisors 的长度。
// 空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
    public int maxDivScore(int[] nums, int[] divisors) {
        int ans = divisors[0];
        int mx = 0;
        for (int div : divisors) {
            int cnt = 0;
            for (int x : nums) {
                // 统计 nums 中能被 div 整除的数量
                if (x % div == 0) {
                    ++cnt;
                }
            }
            // 发现更高得分时更新 mx 和 ans
            if (mx < cnt) {
                mx = cnt;
                ans = div;
            // 得分相同时取较小的除数
            } else if (mx == cnt) {
                ans = Math.min(ans, div);
            }
        }
        return ans;
    }
}