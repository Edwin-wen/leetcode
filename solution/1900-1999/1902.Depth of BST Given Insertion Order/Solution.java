// clang-format off
// ============================================================================
// 1902. 给定二叉搜索树的插入顺序求深度 - 方法一：有序映射维护前驱后继深度
//
// 【算法思路】
// 在二叉搜索树中按序插入新节点 v 时，v 必然挂在当前已插入节点中「最大的小于 v 的节点（前驱）」或「最小的大于 v 的节点（后继）」两者中深度较大的那个节点之下。
// 因此无需实际建树，只需用有序映射（TreeMap / SortedDict）记录「节点值 -> 深度」，并加入哨兵 (0, 0) 与 (+inf, 0) 避免边界特判。
// 每次插入 v 时在 O(log n) 时间内查出前驱与后继的深度，令 depth = 1 + max(lowerDepth, higherDepth)，写入映射并更新全局最大深度。
//
// 【图示推演】
// 示例: order = [2, 1, 4, 3]
// 初始: {0:0, 2:1, inf:0}, ans=1
// 插 1: 前驱0(深0), 后继2(深1) -> depth=2, {0:0, 1:2, 2:1, inf:0}
// 插 4: 前驱2(深1), 后继inf(深0) -> depth=2, {..., 4:2, inf:0}
// 插 3: 前驱2(深1), 后继4(深2) -> depth=3 -> 最终 ans=3
//
// 【复杂度分析】
// - 时间复杂度：O(n log n)，共 n 次有序映射查询与插入操作。
// - 空间复杂度：O(n)，有序映射存储全部 n 个节点及其深度。
// ============================================================================
// clang-format on

class Solution {
    public int maxDepthBST(int[] order) {
        TreeMap<Integer, Integer> tm = new TreeMap<>();
        // 插入左右哨兵节点，避免查询前驱/后继时判空
        tm.put(0, 0);
        tm.put(Integer.MAX_VALUE, 0);
        tm.put(order[0], 1);
        int ans = 1;
        for (int i = 1; i < order.length; ++i) {
            int v = order[i];
            // 在 TreeMap 中 O(log n) 查找 v 的前驱和后继
            Map.Entry<Integer, Integer> lower = tm.lowerEntry(v);
            Map.Entry<Integer, Integer> higher = tm.higherEntry(v);
            // 新节点挂在较深的前驱或后继之下，深度为较大值加 1
            int depth = 1 + Math.max(lower.getValue(), higher.getValue());
            ans = Math.max(ans, depth);
            tm.put(v, depth);
        }
        return ans;
    }
}