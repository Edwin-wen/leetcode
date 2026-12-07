// clang-format off
// ============================================================================
// 1610. 可见点的最大数目 - 方法一：极角排序 + 滑动窗口
// 【题目描述】
// 给你一个点数组 points 和一个表示角度的整数 angle ，你的位置是 location ，其中 location = [pos_x, pos_y] 且 points[i] = [x_i, y_i] 都表示 X-Y 平面上的整数坐标。
//
// 最开始，你面向东方进行观测。你 不能 进行移动改变位置，但可以通过 自转 调整观测角度。换句话说，pos_x 和 pos_y 不能改变。你的视野范围的角度用 angle 表示， 这决定了你观测任意方向时可以多宽。设 d 为你逆时针自转旋转的度数，那么你的视野就是角度范围 [d - angle/2, d + angle/2] 所指示的那片区域。
//
// Your browser does not support the video tag or this video format.
//
// 对于每个点，如果由该点、你的位置以及从你的位置直接向东的方向形成的角度 位于你的视野中 ，那么你就可以看到它。
//
// 同一个坐标上可以有多个点。你所在的位置也可能存在一些点，但不管你的怎么旋转，总是可以看到这些点。同时，点不会阻碍你看到其他点。
//
// 返回你能看到的点的最大数目。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：points = [[2,1],[2,2],[3,3]], angle = 90, location = [1,1]
// 输出：3
// 解释：阴影区域代表你的视野。在你的视野中，所有的点都清晰可见，尽管 [2,2] 和 [3,3]在同一条直线上，你仍然可以看到 [3,3] 。
//
// 示例 2：
//
// 输入：points = [[2,1],[2,2],[3,4],[1,1]], angle = 90, location = [1,1]
// 输出：4
// 解释：在你的视野中，所有的点都清晰可见，包括你所在位置的那个点。
//
// 示例 3：
//
// [图示见题面]
//
// 输入：points = [[1,0],[2,1]], angle = 13, location = [1,1]
// 输出：1
// 解释：如图所示，你只能看到两点之一。
//
// 提示：
//
// - 1
//
// - points[i].length == 2
//
// - location.length == 2
//
// - 0
//
// - 0
//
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