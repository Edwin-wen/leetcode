// ============================================================================
// 744. 寻找比目标字母大的最小字母 - 方法一：二分查找上界
//
// 【题目描述】
// 给你一个字符数组 letters，该数组按 非递减顺序 排序，以及一个字符 target。letters 里至少有两个不同的字符。
//
// 返回 letters 中大于 target 的最小的字符。如果不存在这样的字符，则返回 letters 的第一个字符。
//
// 示例 1：
//
// 输入: letters = ['c', 'f', 'j'], target = 'a'
// 输出: 'c'
// 解释：letters 中字典上比 'a' 大的最小字符是 'c'。
//
// 示例 2:
//
// 输入: letters = ['c','f','j'], target = 'c'
// 输出: 'f'
// 解释：letters 中字典顺序上大于 'c' 的最小字符是 'f'。
//
// 示例 3:
//
// 输入: letters = ['x','x','y','y'], target = 'z'
// 输出: 'x'
// 解释：letters 中没有一个字符在字典上大于 'z'，所以我们返回 letters[0]。
//
// 提示：
//
// - 2 <= letters.length <= 10^4
//
// - letters[i] 是一个小写字母
//
// - letters 按非递减顺序排序
//
// - letters 最少包含两个不同的字母
//
// - target 是一个小写字母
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
