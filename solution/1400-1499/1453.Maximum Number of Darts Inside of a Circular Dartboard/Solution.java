// clang-format off
// ============================================================================
// 1453. 圆形靶内的最大飞镖数量 - 方法一：枚举两点确定候选圆心
// 【题目描述】
// Alice 向一面非常大的墙上掷出 n 支飞镖。给你一个数组 darts ，其中 darts[i] = [x_i, y_i] 表示 Alice 掷出的第 i 支飞镖落在墙上的位置。
//
// Bob 知道墙上所有 n 支飞镖的位置。他想要往墙上放置一个半径为 r 的圆形靶。使 Alice 掷出的飞镖尽可能多地落在靶上。
//
// 给你整数 r ，请返回能够落在 任意 半径为 r 的圆形靶内或靶上的最大飞镖数。
//
// 示例 1 ：
//
// [图示见题面]
//
// 输入：darts = [[-2,0],[2,0],[0,2],[0,-2]], r = 2
// 输出：4
// 解释：如果圆形靶的圆心为 (0,0) ，半径为 2 ，所有的飞镖都落在靶上，此时落在靶上的飞镖数最大，值为 4 。
//
// 示例 2 ：
//
// [图示见题面]
//
// 输入：darts = [[-3,0],[3,0],[2,6],[5,4],[0,9],[7,8]], r = 5
// 输出：5
// 解释：如果圆形靶的圆心为 (0,4) ，半径为 5 ，则除了 (7,8) 之外的飞镖都落在靶上，此时落在靶上的飞镖数最大，值为 5 。
//
// 提示：
//
// - 1 <= darts.length <= 100
//
// - darts[i].length == 2
//
// - -10^4 <= x_i, y_i <= 10^4
//
// - darts 中的元素互不相同
//
// - 1 <= r <= 5000
//
// 【算法思路】
// 若最优圆至少覆盖 2 个点，总可将圆平移直至至少有 2 个飞镖落在圆周上；否则答案至少为 1。
// 枚举任意两点 P1, P2，若其距离 d <= 2r，由中垂线几何性质可算出以半径 r 过两点的两个候选圆心；对每个候选圆心统计落在圆内或圆周上（加 1e-7 浮点容差）的飞镖数并取最大值。
// 【图示推演】
// 已知 P1(x1,y1), P2(x2,y2), 距离 d <= 2r, 中点 M((x1+x2)/2, (y1+y2)/2)
// 圆心到中点距离 h = sqrt(r^2 - (d/2)^2)
// 单位法向量 n = (dy/d, -dx/d)
// 两个候选圆心：C1 = M + h*n, C2 = M - h*n -> 分别统计距离 <= r + 1e-7 的点数
// 【复杂度分析】
// 时间复杂度 O(n^3)，空间复杂度 O(1)，其中 n <= 100 为飞镖数量。
// ============================================================================
// clang-format on

class Solution {
    public int numPoints(int[][] darts, int r) {
        int n = darts.length;
        int maxDarts = 1;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                List<double[]> centers
                    // 枚举两点计算过这两点且半径为 r 的候选圆心
                    = possibleCenters(darts[i][0], darts[i][1], darts[j][0], darts[j][1], r);
                for (double[] center : centers) {
                    maxDarts = Math.max(maxDarts, countDarts(center[0], center[1], darts, r));
                }
            }
        }
        return maxDarts;
    }

    private List<double[]> possibleCenters(int x1, int y1, int x2, int y2, int r) {
        List<double[]> centers = new ArrayList<>();
        double dx = x2 - x1;
        double dy = y2 - y1;
        double d = Math.sqrt(dx * dx + dy * dy);
        if (d > 2 * r) {
            return centers;
        }
        double midX = (x1 + x2) / 2.0;
        double midY = (y1 + y2) / 2.0;
        // 由勾股定理计算中点到圆心的距离及法向偏移
        double distToCenter = Math.sqrt(r * r - (d / 2.0) * (d / 2.0));
        double offsetX = distToCenter * dy / d;
        double offsetY = distToCenter * -dx / d;

        centers.add(new double[] {midX + offsetX, midY + offsetY});
        centers.add(new double[] {midX - offsetX, midY - offsetY});
        return centers;
    }

    private int countDarts(double x, double y, int[][] darts, int r) {
        int count = 0;
        for (int[] dart : darts) {
            // 加上 1e-7 容差统计落在圆内或圆上的飞镖数
            if (Math.sqrt(Math.pow(dart[0] - x, 2) + Math.pow(dart[1] - y, 2)) <= r + 1e-7) {
                count++;
            }
        }
        return count;
    }
}
