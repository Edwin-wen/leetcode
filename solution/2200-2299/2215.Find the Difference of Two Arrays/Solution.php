// ============================================================================
// 2215. 找出两数组的不同 - 方法一：哈希集合
// 【算法思路】
// 题目要求分别找出仅在 nums1 中出现和仅在 nums2 中出现的去重整数列表。先将 nums1 和 nums2 分别转换为哈希集合 s1、s2 完成去重。
// 然后分别计算集合差集 s1 - s2 与 s2 - s1：遍历 s1 将不在 s2 中的元素加入 answer[0]，遍历 s2 将不在 s1 中的元素加入 answer[1]。
// 【图示推演】
// 以 nums1 = [1, 2, 3, 3], nums2 = [1, 1, 2, 2] 为例：
// 转集合去重：s1 = {1, 2, 3}, s2 = {1, 2}
// s1 - s2 = {3} -> answer[0] = [3]
// s2 - s1 = {}  -> answer[1] = []
// 返回 [[3], []]
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 n、m 分别为两数组长度，建集与求差集均为线性。
// 空间复杂度：O(n + m)，用于存储两个哈希集合。
// ============================================================================

class Solution {
    /**
     * @param Integer[] $nums1
     * @param Integer[] $nums2
     * @return Integer[][]
     */
    function findDifference($nums1, $nums2) {
        // 利用 array_flip 将数组值转为键实现去重集合
        $s1 = array_flip($nums1);
        $s2 = array_flip($nums2);

        // 使用 array_diff_key 分别求两个集合的键差集
        $diff1 = array_diff_key($s1, $s2);
        $diff2 = array_diff_key($s2, $s1);

        // 提取差集键列表返回结果
        return [array_keys($diff1), array_keys($diff2)];
    }
}