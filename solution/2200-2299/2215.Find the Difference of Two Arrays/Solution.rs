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
//
// 【语言实现说明】
// Rust 实现直接在原切片上调用 contains 过滤，再通过 HashSet 去重，时间复杂度为 O(n * m)。
// ============================================================================

use std::collections::HashSet;
impl Solution {
    pub fn find_difference(nums1: Vec<i32>, nums2: Vec<i32>) -> Vec<Vec<i32>> {
        vec![
            nums1
                .iter()
                // 过滤出 nums1 中未在 nums2 出现的元素并通过 HashSet 去重
                .filter_map(|&v| if nums2.contains(&v) { None } else { Some(v) })
                .collect::<HashSet<i32>>()
                .into_iter()
                .collect(),
            nums2
                .iter()
                // 过滤出 nums2 中未在 nums1 出现的元素并通过 HashSet 去重
                .filter_map(|&v| if nums1.contains(&v) { None } else { Some(v) })
                .collect::<HashSet<i32>>()
                .into_iter()
                // 将去重后的集合转换回 Vec 返回
                .collect(),
        ]
    }
}
