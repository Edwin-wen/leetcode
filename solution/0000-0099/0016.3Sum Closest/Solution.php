// ============================================================================
// 16. 最接近的三数之和 - 方法一：排序 + 双指针
//
// 【题目描述】
// 给定一个长度为 n 的整数数组 nums 和 一个整数 target。
//
// 请你从 nums 中选出三个在 不同下标位置 的整数，使它们的和与 target 最接近。
//
// 返回这三个数的和。
//
// 假定每组输入只存在 恰好 一个解。
//
// 示例 1：
//
// 输入：nums = [-1,2,1,-4], target = 1
// 输出：2
// 解释：与 target 最接近的和是 2 (-1 + 2 + 1 = 2)。
//
// 示例 2：
//
// 输入：nums = [0,0,0], target = 1
// 输出：0
// 解释：与 target 最接近的和是 0（0 + 0 + 0 = 0）。
//
// 提示：
//
// - 3 <= nums.length <= 1000
//
// - -1000 <= nums[i] <= 1000
//
// - -10^4 <= target <= 10^4
//
// 【算法思路】
// 将数组升序排序后，枚举三元组的第一个元素 nums[i]，在右侧区间 [i + 1, n - 1] 内用双指针 j、k 夹逼寻找使三数之和 t 最接近 target 的组合。
// 每轮计算 t = nums[i] + nums[j] + nums[k]：若 t == target，偏差为 0 已达最优，直接返回；否则比较 |t - target| 与当前最优偏差 |ans - target|，更小则更新 ans。
// 若 t > target 说明当前和偏大，左移右指针 k 以减小总和；若 t < target 说明偏小，右移左指针 j 以增大总和。
//
// 【图示推演】
// 示例：nums = [-1, 2, 1, -4], target = 1 -> 排序后 [-4, -1, 1, 2]
// i=0(-4): j=1(-1), k=3(2) -> t=-3 < 1, ans=-3; j=2(1), k=3(2) -> t=-1 < 1, ans=-1
// i=1(-1): j=2(1),  k=3(2) -> t=2 > 1, |2-1|=1 < |-1-1|=2 -> ans=2
// 最终返回最接近之和 2
//
// 【复杂度分析】
// - 时间复杂度：O(n^2)，排序耗时 O(n log n)，外层枚举与双指针夹逼总计 O(n^2)，n 为数组长度。
// - 空间复杂度：O(log n)，排序所需的额外栈空间。
// ============================================================================

class Solution {
    /**
     * @param int[] $nums
     * @param int $target
     * @return int
     */

    function threeSumClosest($nums, $target) {
        $n = count($nums);
        $closestSum = $nums[0] + $nums[1] + $nums[2];
        $minDiff = abs($closestSum - $target);

        // 升序排序为双指针夹逼奠定单调性
        sort($nums);

        for ($i = 0; $i < $n - 2; $i++) {

            $left = $i + 1;
            $right = $n - 1;

            while ($left < $right) {
                $sum = $nums[$i] + $nums[$left] + $nums[$right];
                $diff = abs($sum - $target);

                // 当前偏差更小时刷新最小差值与最接近之和
                if ($diff < $minDiff) {
                    $minDiff = $diff;
                    $closestSum = $sum;
                // 和偏小向右移动左指针，偏大向左移动右指针，相等则直接返回
                } elseif ($sum < $target) {
                    $left++;
                } elseif ($sum > $target) {
                    $right--;
                } else {
                    return $sum;
                }
            }
        }

        return $closestSum;
    }
}
