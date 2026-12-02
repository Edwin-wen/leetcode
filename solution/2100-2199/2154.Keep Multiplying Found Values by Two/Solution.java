// clang-format off
// ============================================================================
// 2154. 将找到的值乘以 2 - 方法一：哈希表
//
// 【算法思路】
// 将数组 nums 中的所有元素存入哈希集合 s，实现 O(1) 时间复杂度的存在性查询。
// 循环检查 original 是否在集合 s 中，只要存在就将其乘以 2（等价于左移一位），直到不在集合中为止并返回最终值。
//
// 【图示推演】
// 以 nums = [5, 3, 6, 1, 12], original = 3 为例：
//   集合 s = {1, 3, 5, 6, 12}
//   original = 3  -> 在 s 中 -> 3 << 1 = 6
//   original = 6  -> 在 s 中 -> 6 << 1 = 12
//   original = 12 -> 在 s 中 -> 12 << 1 = 24
//   original = 24 -> 不在 s 中 -> 停止并返回 24
//
// 【复杂度分析】
// - 时间复杂度：O(n)，其中 n 为数组 nums 的长度，建集合需 O(n)，翻倍查找最多 O(log M) 次。
// - 空间复杂度：O(n)，哈希集合存储最多 n 个元素。
// ============================================================================
// clang-format on

class Solution {

    public int findFinalValue(int[] nums, int original) {
        // 用 HashSet 存储数组中的全部元素
        Set<Integer> s = new HashSet<>();
        for (int num : nums) {
            s.add(num);
        }
        while (s.contains(original)) {
            // 若集合包含 original，则将其左移一位翻倍
            original <<= 1;
        }
        return original;
    }
}