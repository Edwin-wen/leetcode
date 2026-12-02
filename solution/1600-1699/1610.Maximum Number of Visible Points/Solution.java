// clang-format off
// ============================================================================
// 1610. 可见点的最大数目 - 方法一：极角排序 + 滑动窗口
// 【算法思路】
// 与观测点 location 重合的点无论朝向如何始终可见，单独统计其个数 same；其余点用 atan2(yi - y, xi - x) 转换为相对极角并升序排序。
// 由于视野可以跨越 -π 与 +π 的分界线，将排序后的极角数组复制一份并全部加上 2π 拼接在末尾，把环形区间转化为线性数组，再用滑动窗口（或二分查找）求极角差不超过 angle（弧度制）的最大窗口长度，最终答案为 mx + same。
// 【图示推演】
// 以 points = [[2,1],[2,2],[3,3]], angle = 90, location = [1,1] 为例：
// 相对极角（角度表示）：[0°, 45°, 45°]，拼接 +360° 得 [0°, 45°, 45°, 360°, 405°, 405°]
// 窗口宽度 t = 90°：区间 [0°, 45°, 45°] 跨度 45° <= 90°，包含 3 个点
// 无重合点 same = 0，故最大可见点数为 3 + 0 = 3
// 【复杂度分析】
// 时间复杂度：O(n log n)，极角排序耗时 O(n log n)，滑动窗口扫描耗时 O(n)。
// 空间复杂度：O(n)，存储加倍后的极角数组。
// ============================================================================
// clang-format on

class Solution {
    public int visiblePoints(List<List<Integer>> points, int angle, List<Integer> location) {
        List<Double> v = new ArrayList<>();
        int x = location.get(0), y = location.get(1);
        int same = 0;
        for (List<Integer> p : points) {
            int xi = p.get(0), yi = p.get(1);
            if (xi == x && yi == y) {
                ++same;
                continue;
            }
            // 将非重合点转换为相对极角（弧度制）
            v.add(Math.atan2(yi - y, xi - x));
        }
        Collections.sort(v);
        int n = v.size();
        for (int i = 0; i < n; ++i) {
            // 拼接加 2π 的副本以消除环形边界问题
            v.add(v.get(i) + 2 * Math.PI);
        }
        int mx = 0;
        Double t = angle * Math.PI / 180;
        for (int i = 0, j = 0; j < 2 * n; ++j) {
            // 滑动窗口维护满足 v[j] - v[i] <= t 的最长区间
            while (i < j && v.get(j) - v.get(i) > t) {
                ++i;
            }
            mx = Math.max(mx, j - i + 1);
        }
        return mx + same;
    }
}