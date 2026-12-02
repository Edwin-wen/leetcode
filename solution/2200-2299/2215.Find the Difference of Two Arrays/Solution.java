// clang-format off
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
// clang-format on

class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        // 将两数组分别转为 HashSet 去重
        Set<Integer> s1 = convert(nums1);
        Set<Integer> s2 = convert(nums2);
        List<Integer> l1 = new ArrayList<>();
        List<Integer> l2 = new ArrayList<>();
        for (int v : s1) {
            // 求差集 s1 - s2 存入 l1
            if (!s2.contains(v)) {
                l1.add(v);
            }
        }
        for (int v : s2) {
            // 求差集 s2 - s1 存入 l2
            if (!s1.contains(v)) {
                l2.add(v);
            }
        }
        return List.of(l1, l2);
    }

    private Set<Integer> convert(int[] nums) {
        Set<Integer> s = new HashSet<>();
        for (int v : nums) {
            s.add(v);
        }
        return s;
    }
}