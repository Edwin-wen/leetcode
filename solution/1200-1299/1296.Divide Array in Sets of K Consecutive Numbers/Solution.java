// clang-format off
// ============================================================================
// 1296. 划分数组为连续数字的集合 - 方法一：排序 + 哈希表贪心
// 【算法思路】
// 若数组长度不能被 k 整除，必然无法划分为若干大小为 k 的集合，直接返回 false。
// 先对数组 nums 升序排序，并用哈希表 cnt 统计每个数字的剩余出现次数。
// 从小到大遍历排序后的数组：每当遇到仍有剩余次数（cnt[x] > 0）的最小数字 x，它必然作为某个长度为 k 的连续段的起点，因此贪心地将 [x, x + k - 1] 的计数各减 1；若其中任一数字缺失则返回 false。
// 【图示推演】
// 示例 1：nums = [1,2,3,3,4,4,5,6], k = 4
//   排序并计数：{1:1, 2:1, 3:2, 4:2, 5:1, 6:1}
//   遇到最小剩余数 1 -> 消耗 [1,2,3,4] -> 剩余 {3:1, 4:1, 5:1, 6:1}
//   跳过已归零的 2，遇到最小剩余数 3 -> 消耗 [3,4,5,6] -> 全部归零
//   返回 true
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序为瓶颈；空间复杂度：O(n)，用于哈希表计数。
// ============================================================================
// clang-format on

class Solution {
    public boolean isPossibleDivide(int[] nums, int k) {
        // 长度无法被 k 整除直接返回 false
        if (nums.length % k != 0) {
            return false;
        }
        Arrays.sort(nums);
        Map<Integer, Integer> cnt = new HashMap<>();
        for (int x : nums) {
            cnt.merge(x, 1, Integer::sum);
        }
        for (int x : nums) {
            // 从当前最小的剩余数字 x 开始贪心匹配连续 k 个数
            if (cnt.getOrDefault(x, 0) > 0) {
                for (int y = x; y < x + k; ++y) {
                    // 将 y 的计数减 1，若小于 0 说明该数字不足
                    if (cnt.merge(y, -1, Integer::sum) < 0) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
