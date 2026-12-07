// clang-format off
// ============================================================================
// 1296. 划分数组为连续数字的集合 - 方法二：有序字典（TreeMap）贪心
// 【题目描述】
// 给你一个整数数组 nums 和一个正整数 k，请你判断是否可以把这个数组划分成一些由 k 个连续数字组成的集合。
//
// 如果可以，请返回 true；否则，返回 false。
//
// 示例 1：
//
// 输入：nums = [1,2,3,3,4,4,5,6], k = 4
// 输出：true
// 解释：数组可以分成 [1,2,3,4] 和 [3,4,5,6]。
//
// 示例 2：
//
// 输入：nums = [3,2,1,2,3,4,3,4,5,9,10,11], k = 3
// 输出：true
// 解释：数组可以分成 [1,2,3] , [2,3,4] , [3,4,5] 和 [9,10,11]。
//
// 示例 4：
//
// 输入：nums = [1,2,3,4], k = 3
// 输出：false
// 解释：数组不能分成几个大小为 3 的子数组。
//
// 提示：
//
// - 1 <= k <= nums.length <= 10^5
//
// - 1 <= nums[i] <= 10^9
//
// 注意：此题目与 846 重复：https://leetcode.cn/problems/hand-of-straights/
//
// 【算法思路】
// 若数组长度不能被 k 整除，直接返回 false。否则将所有数字及其频次存入按键有序的平衡树映射（如 C++ map / Java TreeMap / Python SortedDict）。
// 每次直接取出有序映射中的最小键 x 作为当前连续段的起点，依次检查并扣减 x, x+1, ..., x+k-1 的出现次数。
// 若某数字不存在则返回 false；若某数字扣减后次数归零则从有序映射中删除，直至映射为空返回 true。
// 【图示推演】
// 示例 1：nums = [1,2,3,3,4,4,5,6], k = 4
//   有序映射初始：{1:1, 2:1, 3:2, 4:2, 5:1, 6:1}
//   第 1 轮：最小键 1 -> 扣减 1..4，删除归零键 1, 2 -> 剩余 {3:1, 4:1, 5:1, 6:1}
//   第 2 轮：最小键 3 -> 扣减 3..6，删除全部键 -> 映射为空 -> 返回 true
// 【复杂度分析】
// 时间复杂度：O(n log n)，每个元素插入、查询、删除各 O(log n)；空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
    public boolean isPossibleDivide(int[] nums, int k) {
        if (nums.length % k != 0) {
            return false;
        }
        // 使用 TreeMap 按键有序统计每个数字的出现次数
        TreeMap<Integer, Integer> tm = new TreeMap<>();
        for (int x : nums) {
            tm.merge(x, 1, Integer::sum);
        }
        while (!tm.isEmpty()) {
            // 取当前最小键 x 开启新的连续段
            int x = tm.firstKey();
            for (int y = x; y < x + k; ++y) {
                int t = tm.merge(y, -1, Integer::sum);
                if (t < 0) {
                    return false;
                }
                // 频次降为 0 时从 TreeMap 中移除该键
                if (t == 0) {
                    tm.remove(y);
                }
            }
        }
        return true;
    }
}
