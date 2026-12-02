// clang-format off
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
//
// 【语言实现说明】
// Java 中利用「严格大于 target」等价于「大于等于 (char)(target + 1)」的技巧调用 Arrays.binarySearch，并在未命中返回负插入点时通过 -i - 1 还原上界索引。
// ============================================================================
// clang-format on

class Solution {
    public char nextGreatestLetter(char[] letters, char target) {
        // 查找 >= target + 1 的位置，等价于严格大于 target 的最小下标
        int i = Arrays.binarySearch(letters, (char) (target + 1));
        // binarySearch 未找到时返回 -(插入点) - 1，由此还原真实插入位置
        i = i < 0 ? -i - 1 : i;
        return letters[i % letters.length];
    }
}