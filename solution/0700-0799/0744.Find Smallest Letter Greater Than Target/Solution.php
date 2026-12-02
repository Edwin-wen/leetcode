// ============================================================================
// 744. 寻找比目标字母大的最小字母 - 方法一：二分查找上界
//
// 【算法思路】
// 数组 letters 按非递减顺序排列，需要找第一个严格大于 target 的字符下标 idx。
// 在区间 [0, n) 上二分查找满足 letters[mid] > target 的左边界：若命中则收缩右边界 r = mid，否则收缩左边界 l = mid + 1。
// 若所有字符均 <= target，则查找结果 idx == n；由题意循环返回第一个字符，直接取 letters[idx % n] 即可。
//
// 【图示推演】
// letters = ['c', 'f', 'j'], n = 3
// 1. target = 'c': l=0, r=3 -> mid=1('f'>'c') -> r=1 -> mid=0('c'<='c') -> l=1 -> letters[1%3] = 'f'
// 2. target = 'z': 一路右移至 l = 3 == n -> letters[3 % 3] = letters[0] = 'c'
//
// 【复杂度分析】
// 时间复杂度 O(log n)，空间复杂度 O(1)，其中 n 为数组 letters 的长度。
// ============================================================================

class Solution {
    /**
     * @param String[] $letters
     * @param String $target
     * @return String
     */
    function nextGreatestLetter($letters, $target) {
        $l = 0;
        $r = count($letters);
        // 在半开区间 [l, r) 内执行二分查找
        while ($l < $r) {
            $mid = ($l + $r) >> 1;
            // 当前字符严格大于 target，可能是答案，向左半区间继续收缩
            if ($letters[$mid] > $target) {
                $r = $mid;
            } else {
                $l = $mid + 1;
            }
        }
        // 若 l == n 说明不存在更大字符，取模回绕至下标 0
        return $letters[$l % count($letters)];
    }
}
