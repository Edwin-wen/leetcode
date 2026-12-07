// clang-format off
// ============================================================================
// 2154. 将找到的值乘以 2 - 方法一：哈希表
//
// 【题目描述】
// 给你一个整数数组 nums ，另给你一个整数 original ，这是需要在 nums 中搜索的第一个数字。
//
// 接下来，你需要按下述步骤操作：
//
// - 如果在 nums 中找到 original ，将 original 乘以 2 ，得到新 original（即，令 original = 2 * original）。
//
// - 否则，停止这一过程。
//
// - 只要能在数组中找到新 original ，就对新 original 继续 重复 这一过程。
//
// 返回 original 的 最终 值。
//
// 示例 1：
//
// 输入：nums = [5,3,6,1,12], original = 3
// 输出：24
// 解释：
// - 3 能在 nums 中找到。3 * 2 = 6 。
// - 6 能在 nums 中找到。6 * 2 = 12 。
// - 12 能在 nums 中找到。12 * 2 = 24 。
// - 24 不能在 nums 中找到。因此，返回 24 。
//
// 示例 2：
//
// 输入：nums = [2,7,9], original = 4
// 输出：4
// 解释：
// - 4 不能在 nums 中找到。因此，返回 4 。
//
// 提示：
//
// - 1 <= nums.length <= 1000
//
// - 1 <= nums[i], original <= 1000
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