// ============================================================================
// 18. 四数之和 - 方法一：排序 + 双指针
//
// 【题目描述】
// 给你一个由 n 个整数组成的数组 nums ，和一个目标值 target 。请你找出并返回满足下述全部条件且不重复的四元组 [nums[a], nums[b], nums[c], nums[d]] （若两个四元组元素一一对应，则认为两个四元组重复）：
//
// - 0 <= a, b, c, d < n
//
// - a、b、c 和 d 互不相同
//
// - nums[a] + nums[b] + nums[c] + nums[d] == target
//
// 你可以按 任意顺序 返回答案 。
//
// 示例 1：
//
// 输入：nums = [1,0,-1,0,-2,2], target = 0
// 输出：[[-2,-1,1,2],[-2,0,0,2],[-1,0,0,1]]
//
// 示例 2：
//
// 输入：nums = [2,2,2,2,2], target = 8
// 输出：[[2,2,2,2]]
//
// 提示：
//
// - 1 <= nums.length <= 200
//
// - -10^9 <= nums[i] <= 10^9
//
// - -10^9 <= target <= 10^9
//
// 【算法思路】
// 先对数组升序排序，使相等元素相邻以便去重，并为内层双指针提供单调性；若数组长度不足 4 则直接返回空列表。
// 使用两层循环分别枚举四元组的前两个元素 nums[i] 与 nums[j]（i < j），并在每一层跳过与前一个相同的元素避免重复组合。
// 固定前两个数后，用左右指针 k = j + 1 与 l = n - 1 在剩余有序区间中夹逼：计算四数之和 x（部分强类型语言需用 64 位整数防溢出），小于 target 右移 k，大于 target 左移 l，相等则记录四元组并对 k、l 进行相邻去重。
//
// 【图示推演】
// 示例：nums = [1, 0, -1, 0, -2, 2], target = 0 -> 排序后 [-2, -1, 0, 0, 1, 2]
// i=0(-2), j=1(-1): k=2(0), l=5(2) -> sum=-1 < 0 -> k=3(0) -> sum=-1 < 0 -> k=4(1) -> sum=0 收集 [-2,-1,1,2]
// i=0(-2), j=2(0):  k=3(0), l=5(2) -> sum=0 收集 [-2,0,0,2]
// i=1(-1), j=2(0):  k=3(0), l=4(1) -> sum=0 收集 [-1,0,0,1]
//
// 【复杂度分析】
// - 时间复杂度：O(n^3)，排序耗时 O(n log n)，两层枚举加双指针夹逼耗时 O(n^3)，n 为数组长度。
// - 空间复杂度：O(log n)，排序所需的额外栈空间（不计返回值）。
// ============================================================================

class Solution {
    /**
     * @param int[] $nums
     * @param int $target
     * @return int[][]
     */

    function fourSum($nums, $target) {
        $result = [];
        $n = count($nums);

        // 先对数组升序排序
        sort($nums);

        for ($i = 0; $i < $n - 3; $i++) {
            // 外层跳过重复的 nums[i]
            if ($i > 0 && $nums[$i] === $nums[$i - 1]) {
                continue;
            }

            for ($j = $i + 1; $j < $n - 2; $j++) {
                // 次层跳过重复的 nums[j]
                if ($j > $i + 1 && $nums[$j] === $nums[$j - 1]) {
                    continue;
                }

                $left = $j + 1;
                $right = $n - 1;

                while ($left < $right) {
                    $sum = $nums[$i] + $nums[$j] + $nums[$left] + $nums[$right];

                    if ($sum === $target) {
                        $result[] = [$nums[$i], $nums[$j], $nums[$left], $nums[$right]];

                        // 收集合法四元组后跳过左右指针的重复数值
                        while ($left < $right && $nums[$left] === $nums[$left + 1]) {
                            $left++;
                        }

                        while ($left < $right && $nums[$right] === $nums[$right - 1]) {
                            $right--;
                        }

                        $left++;
                        $right--;
                    } elseif ($sum < $target) {
                        $left++;
                    } else {
                        $right--;
                    }
                }
            }
        }
        return $result;
    }
}
