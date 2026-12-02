// ============================================================================
// 33. 搜索旋转排序数组 - 方法一：二分查找
//
// 【算法思路】
// 旋转数组虽整体不再单调，但任取中点 mid 将区间一分为二后，左半段与右半段中至少有一段保持严格升序。
// 通过比较 nums[0] 与 nums[mid]（或 nums[l] 与 nums[mid]）即可判定哪一侧是有序区间。
// 若 target 落在有序那一半的值域闭区间内，则直接丢弃另一半；否则必定只可能出现在无序那一半，从而每轮将搜索空间减半。
//
// 【图示推演】
// nums = [4, 5, 6, 7, 0, 1, 2], target = 0
//   初始: left=0, right=6, mid=3 -> nums[3]=7
//   判定: nums[0]=4 <= nums[3]=7 (左半 [4,5,6,7] 有序)
//         0 不在 [4, 7] 内 -> 舍弃左半, left = mid + 1 = 4
//   下轮: left=4, right=6, mid=5 -> nums[5]=1
//         nums[0]=4 > nums[5]=1 (右半 [1, 2] 有序), 0 不在 (1, 2] -> right = 5
//   最终: left=4, right=4 -> nums[4] == 0, 返回 4
//
// 【复杂度分析】
// 时间复杂度：O(log n)，每轮二分严格将搜索区间缩小至少一半。
// 空间复杂度：O(1)，仅使用常数个指针变量。
// ============================================================================

class Solution {
    /**
     * @param Integer[] $nums
     * @param Integer $target
     * @return Integer
     */
    function search($nums, $target) {
        $n = count($nums);
        $left = 0;
        $right = $n - 1;
        while ($left < $right) {
            // 取中间下标 mid 分割当前搜索区间
            $mid = ($left + $right) >> 1;
            // 左半部分有序时优先在有序半段内判定归属
            if ($nums[0] <= $nums[$mid]) {
                // target 处于左半有序区间内则收缩 right = mid
                if ($nums[0] <= $target && $target <= $nums[$mid]) {
                    $right = $mid;
                } else {
                    $left = $mid + 1;
                }
            } else {
                // 右半部分有序时判断是否应向右半段移动 left = mid + 1
                if ($nums[$mid] < $target && $target <= $nums[$n - 1]) {
                    $left = $mid + 1;
                } else {
                    $right = $mid;
                }
            }
        }
        return $nums[$left] == $target ? $left : -1;
    }
}
