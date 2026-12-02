// clang-format off
// ============================================================================
// 1943. 描述绘画结果 - 方法一：有序差分 + 扫描线
//
// 【算法思路】
// 由于每条线段颜色独一无二，只要有线段开始或结束，混合颜色集合就必然发生变化（即使颜色和碰巧相同也需切分）。
// 用有序映射（或哈希表后排序）记录差分：在左端点 l 处 d[l] += c，右端点 r 处 d[r] -= c。
// 按端点坐标升序扫描并累加前缀和 cur，相邻两个端点 [i, j) 之间若 cur > 0，则输出一段混合区间 [i, j, cur]。
//
// 【图示推演】
// 以 segments = [[1,4,5], [1,7,7]] 为例：
//   差分表 d：{1: +12, 4: -5, 7: -7}
//   扫描：x=1 → cur=12；x=4 → 输出 [1, 4, 12], cur=7；x=7 → 输出 [4, 7, 7], cur=0
// 最终结果：[[1, 4, 12], [4, 7, 7]]。
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，其中 n 为线段数量，主要开销为端点排序或有序映射维护。
// 空间复杂度：O(n)，用于存储至多 2n 个端点的差分值。
// ============================================================================
// clang-format on

class Solution {
    public List<List<Long>> splitPainting(int[][] segments) {
        TreeMap<Integer, Long> d = new TreeMap<>();
        for (int[] e : segments) {
            int l = e[0], r = e[1], c = e[2];
            // 用 TreeMap 按端点坐标有序维护颜色差分
            d.put(l, d.getOrDefault(l, 0L) + c);
            d.put(r, d.getOrDefault(r, 0L) - c);
        }
        List<List<Long>> ans = new ArrayList<>();
        long i = 0, j = 0;
        long cur = 0;
        for (Map.Entry<Integer, Long> e : d.entrySet()) {
            if (Objects.equals(e.getKey(), d.firstKey())) {
                i = e.getKey();
            } else {
                j = e.getKey();
                // 若当前半开区间 [i, j) 颜色和 cur > 0，加入结果列表
                if (cur > 0) {
                    ans.add(Arrays.asList(i, j, cur));
                }
                i = j;
            }
            // 累加当前端点的差分值更新前缀和
            cur += e.getValue();
        }
        return ans;
    }
}