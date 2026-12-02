// ============================================================================
// 16. 最接近的三数之和 - 方法一：排序 + 双指针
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
