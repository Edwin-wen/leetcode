// clang-format off
// ============================================================================
// 846. 一手顺子 - 方法二：有序映射（平衡树）贪心
// 【题目描述】
// Alice 手中有一把牌，她想要重新排列这些牌，分成若干组，使每一组的牌数都是 groupSize ，并且由 groupSize 张连续的牌组成。
//
// 给你一个整数数组 hand 其中 hand[i] 是写在第 i 张牌上的数值。如果她可能重新排列这些牌，返回 true ；否则，返回 false 。
//
// 示例 1：
//
// 输入：hand = [1,2,3,6,2,3,4,7,8], groupSize = 3
// 输出：true
// 解释：Alice 手中的牌可以被重新排列为 [1,2,3]，[2,3,4]，[6,7,8]。
//
// 示例 2：
//
// 输入：hand = [1,2,3,4,5], groupSize = 4
// 输出：false
// 解释：Alice 手中的牌无法被重新排列成几个大小为 4 的组。
//
// 提示：
//
// - 1 <= hand.length <= 10^4
//
// - 0 <= hand[i] <= 10^9
//
// - 1 <= groupSize <= hand.length
//
// 注意：此题目与 1296 重复：https://leetcode.cn/problems/divide-array-in-sets-of-k-consecutive-numbers/
//
// 【算法思路】
// 使用有序映射（如 C++ map、Java TreeMap、Python SortedDict）统计每张牌的出现次数，按键自动升序维护。
// 只要有序映射非空，直接取出当前最小键 x 作为下一组顺子的起点，依次检查并扣减 x, x+1, ..., x+groupSize-1 的计数；若某牌不存在则返回 false，若某牌计数归零则将其从有序映射中删除。
// 相比方法一，无需对原数组排序且不会重复扫描已消耗完的牌。
// 【图示推演】
// 以 hand = [1,2,3,6,2,3,4,7,8], groupSize = 3 为例：
//   有序表: {1:1, 2:2, 3:2, 4:1, 6:1, 7:1, 8:1}
//   取最小键 1 -> 扣减 1,2,3 并删 1 -> {2:1, 3:1, 4:1, 6:1, 7:1, 8:1}
//   取最小键 2 -> 扣减 2,3,4 并全删 -> {6:1, 7:1, 8:1}
//   取最小键 6 -> 扣减 6,7,8 并全删 -> 表空，返回 true。
// 【复杂度分析】
// 时间复杂度：O(n log n)，共 n 次有序映射的插入、查找与删除操作。
// 空间复杂度：O(n)，有序映射最多存储 n 个键值对。
// ============================================================================
// clang-format on

class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        if (hand.length % groupSize != 0) {
            return false;
        }
        TreeMap<Integer, Integer> tm = new TreeMap<>();
        for (int x : hand) {
            tm.merge(x, 1, Integer::sum);
        }
        while (!tm.isEmpty()) {
            // 从 TreeMap 中取出当前最小牌面 x 作为顺子起点
            int x = tm.firstKey();
            for (int y = x; y < x + groupSize; ++y) {
                int t = tm.merge(y, -1, Integer::sum);
                // 扣减后小于 0 说明缺牌，返回 false
                if (t < 0) {
                    return false;
                }
                if (t == 0) {
                    // 计数归零时移除该键，保证下次 firstKey 仍为最小剩余牌
                    tm.remove(y);
                }
            }
        }
        return true;
    }
}
