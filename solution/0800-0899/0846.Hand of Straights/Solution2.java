// clang-format off
// ============================================================================
// 846. 一手顺子 - 方法二：有序映射（平衡树）贪心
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
