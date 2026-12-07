// clang-format off
// ============================================================================
// 3009. 折线图上的最大交点数量 - 方法一：坐标倍增 + 差分扫描线
// 【算法思路】
// 每条折线段在纵轴上的投影为一个区间，水平线与折线的最大交点数即纵轴上被覆盖次数最多的点（含半整数点 y + 0.5）。
// 将所有纵坐标乘以 2 以把半整数化为整数；为避免相邻折线段在公共顶点处被重复计数，除最后一段外，每段终点向起点方向内缩 1 个单位，再用有序差分表做区间 +1/-1，扫描前缀和求最大值。
// 【图示推演】
// 以 y = [1, 2, 1] 为例（坐标乘 2 后为 [2, 4, 2]）：
//   段 1 (1->2)：start=2, 非末段且上升故 end=4-1=3 -> 覆盖 [2, 3]
//   段 2 (2->1)：start=4, 末段故 end=2             -> 覆盖 [2, 4]
//   差分扫描：点 2(+2) -> 点 3(2) -> 点 4(-1 变 1) -> 点 5(-1 变 0)
// 最大覆盖数为 2（对应原图 y = 1.5 与 y = 1 处各相交 2 次）。
// 【复杂度分析】
// 时间复杂度 O(n log n)，有序表插入/排序主导；空间复杂度 O(n)。
// ============================================================================
// clang-format on

class Solution {
    public int maxIntersectionCount(int[] y) {
        final int n = y.length;
        int ans = 0;
        int intersectionCount = 0;
        TreeMap<Integer, Integer> line = new TreeMap<>();

        for (int i = 1; i < n; ++i) {
            final int start = 2 * y[i - 1];
            // 坐标倍增后，非末段终点向内收缩 1 避免公共顶点重复计数
            final int end = 2 * y[i] + (i == n - 1 ? 0 : y[i] > y[i - 1] ? -1 : 1);
            // 利用有序 TreeMap 对投影区间进行差分标记
            line.merge(Math.min(start, end), 1, Integer::sum);
            line.merge(Math.max(start, end) + 1, -1, Integer::sum);
        }

        for (final int count : line.values()) {
            // 顺序累加差分前缀和，更新最大交点数
            intersectionCount += count;
            ans = Math.max(ans, intersectionCount);
        }

        return ans;
    }
}
