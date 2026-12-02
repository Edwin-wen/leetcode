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

/**
 * @param {number[]} nums1
 * @param {number[]} nums2
 * @return {number[][]}
 */
var findDifference = function (nums1, nums2) {
    const s1 = new Set(nums1);
    const s2 = new Set(nums2);
    // 从 s2 中删除所有出现在 nums1 中的元素，得到 s2 - s1
    nums1.forEach(num => s2.delete(num));
    // 从 s1 中删除所有出现在 nums2 中的元素，得到 s1 - s2
    nums2.forEach(num => s1.delete(num));
    return [Array.from(s1), Array.from(s2)];
};
