// clang-format off
// ============================================================================
// 1755. 最接近目标值的子序列和 - 方法一：折半枚举 + 二分查找
//
// 【题目描述】
// 给你一个整数数组 nums 和一个目标值 goal 。
//
// 你需要从 nums 中选出一个子序列，使子序列元素总和最接近 goal 。也就是说，如果子序列元素和为 sum ，你需要 最小化绝对差 abs(sum - goal) 。
//
// 返回 abs(sum - goal) 可能的 最小值 。
//
// 注意，数组的子序列是通过移除原始数组中的某些元素（可能全部或无）而形成的数组。
//
// 示例 1：
//
// 输入：nums = [5,-7,3,5], goal = 6
// 输出：0
// 解释：选择整个数组作为选出的子序列，元素和为 6 。
// 子序列和与目标值相等，所以绝对差为 0 。
//
// 示例 2：
//
// 输入：nums = [7,-9,15,-2], goal = -5
// 输出：1
// 解释：选出子序列 [7,-9,-2] ，元素和为 -4 。
// 绝对差为 abs(-4 - (-5)) = abs(1) = 1 ，是可能的最小值。
//
// 示例 3：
//
// 输入：nums = [1,2,3], goal = -7
// 输出：7
//
// 提示：
//
// - 1 <= nums.length <= 40
//
// - -10^7 <= nums[i] <= 10^7
//
// - -10^9 <= goal <= 10^9
//
// 【算法思路】
// 数组长度 n <= 40，直接枚举所有 2^n 个子序列会超时，因此采用折半搜索（Meet in the Middle）。
// 将数组均分为左右两半，分别通过 DFS 枚举所有可能的子序列和，得到 lsum 与 rsum（规模均不超过 2^(n/2)）。
// 对 rsum 排序后，遍历每个左半部分和 x，在 rsum 中二分查找最接近 goal - x 的值，比较左右相邻元素更新最小绝对差。
//
// 【图示推演】
// 以 nums = [5, -7, 3, 5], goal = 6 为例：
//   左半 [5, -7] -> lsum = {0, 5, -7, -2}
//   右半 [3, 5]  -> rsum 排序后 = [0, 3, 5, 8]
//   遍历 x = -2 -> target = 6 - (-2) = 8 -> 二分命中 rsum[3]=8 -> 差值 |8-8|=0
//   遍历其余 x 均不小于 0 -> 最终最小绝对差为 0
//
// 【复杂度分析】
// 时间复杂度：O(n * 2^(n/2))，枚举子序列和耗时 O(2^(n/2))，排序与二分查找耗时 O(n * 2^(n/2))。
// 空间复杂度：O(2^(n/2))，用于存储左右两半的所有子序列和。
// ============================================================================
// clang-format on

class Solution {
    public int minAbsDifference(int[] nums, int goal) {
        int n = nums.length;
        List<Integer> lsum = new ArrayList<>();
        List<Integer> rsum = new ArrayList<>();
        // 折半枚举左右两半数组的所有子序列和
        dfs(nums, lsum, 0, n / 2, 0);
        dfs(nums, rsum, n / 2, n, 0);

        // 将右半部分子序列和排序以便二分搜索
        rsum.sort(Integer::compareTo);
        int res = Integer.MAX_VALUE;

        for (Integer x : lsum) {
            int target = goal - x;
            int left = 0, right = rsum.size();
            // 二分查找 rsum 中第一个 >= target 的位置
            while (left < right) {
                int mid = (left + right) >> 1;
                if (rsum.get(mid) < target) {
                    left = mid + 1;
                } else {
                    right = mid;
                }
            }
            // 检查 left 与 left-1 两个最接近的候选值并更新答案
            if (left < rsum.size()) {
                res = Math.min(res, Math.abs(target - rsum.get(left)));
            }
            if (left > 0) {
                res = Math.min(res, Math.abs(target - rsum.get(left - 1)));
            }
        }

        return res;
    }

    private void dfs(int[] nums, List<Integer> sum, int i, int n, int cur) {
        if (i == n) {
            sum.add(cur);
            return;
        }

        // 递归枚举不选与选择当前元素 nums[i] 两种情况
        dfs(nums, sum, i + 1, n, cur);
        dfs(nums, sum, i + 1, n, cur + nums[i]);
    }
}