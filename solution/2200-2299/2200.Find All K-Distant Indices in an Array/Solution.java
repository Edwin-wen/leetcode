// clang-format off
// ============================================================================
// 2200. 找出数组中的所有 K 近邻下标 - 方法一：枚举
// 【算法思路】
// 按升序枚举每个下标 i，内层枚举下标 j，检查是否存在满足 |i - j| <= k 且 nums[j] == key 的位置。
// 一旦找到满足条件的 j，就将 i 加入答案列表并立即跳出内层循环，既避免重复添加又天然保证结果递增。
// 【图示推演】
// 以 nums = [3, 4, 9, 1, 3, 9, 5], key = 9, k = 1 为例：
// i=0: 无 |0-j|<=1 且 nums[j]==9 -> 不加入
// i=1: j=2 满足 |1-2|<=1 且 nums[2]==9 -> 加入 1 并 break
// i=2,3: j=2 满足 -> 加入 2, 3；i=4,5,6: j=5 满足 -> 加入 4, 5, 6
// 返回 [1, 2, 3, 4, 5, 6]
// 【复杂度分析】
// 时间复杂度：O(n^2)，其中 n 为数组长度。
// 空间复杂度：O(1)（不计返回结果数组空间）。
// ============================================================================
// clang-format on

class Solution {
    public List<Integer> findKDistantIndices(int[] nums, int key, int k) {
        int n = nums.length;
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < n; ++j) {
                // 判断是否存在与 i 距离不超过 k 且等于 key 的下标 j
                if (Math.abs(i - j) <= k && nums[j] == key) {
                    ans.add(i);
                    // 加入 i 后立即跳出内层循环
                    break;
                }
            }
        }
        return ans;
    }
}