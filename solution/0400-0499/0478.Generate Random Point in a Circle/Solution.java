// clang-format off
// ============================================================================
// 478. 在圆内随机生成点 - 方法一：极坐标平方根变换采样
//
// 【题目描述】
// 给定圆的半径和圆心的位置，实现函数 randPoint ，在圆中产生均匀随机点。
//
// 实现 Solution 类:
//
// - Solution(double radius, double x_center, double y_center) 用圆的半径 radius 和圆心的位置 (x_center, y_center) 初始化对象
//
// - randPoint() 返回圆内的一个随机点。圆周上的一点被认为在圆内。答案作为数组返回 [x, y] 。
//
// 示例 1：
//
// 输入:
// ["Solution","randPoint","randPoint","randPoint"]
// [[1.0, 0.0, 0.0], [], [], []]
// 输出: [null, [-0.02493, -0.38077], [0.82314, 0.38945], [0.36572, 0.17248]]
// 解释:
// Solution solution = new Solution(1.0, 0.0, 0.0);
// solution.randPoint ();//返回[-0.02493，-0.38077]
// solution.randPoint ();//返回[0.82314,0.38945]
// solution.randPoint ();//返回[0.36572,0.17248]
//
// 提示：
//
// - 0 < radius <= 10^8
//
// - -10^7 <= x_center, y_center <= 10^7
//
// - randPoint 最多被调用 3 * 10^4 次
//
// 【算法思路】
// 在圆盘内均匀随机采样点时，若直接按均匀分布选取极径 r in [0, R] 和极角 theta in [0, 2*pi)，则靠近圆心处的单位面积内落点密度会偏高。
// 由于圆环面积微元 dS = r dr d(theta) = (1/2) d(r^2) d(theta) 与 r^2 成正比，因此必须让「极径的平方 r^2」在 [0, R^2] 上均匀分布，即令实际极径 length = R * sqrt(U(0, 1)) = sqrt(U(0, R^2))。
// 极角在 [0, 2*pi) 上均匀随机生成，最后转为直角坐标 [cx + length * cos(angle), cy + length * sin(angle)]。
//
// 【图示推演】
// 设圆心 (0, 0), 半径 R = 1：
// 随机生成面积比例 u = U(0, 1) (例如 u = 0.25) 与角度 a = U(0, 2*pi) (例如 pi/3)
// 极径 length = sqrt(0.25) = 0.5（对应半径 0.5 以内面积恰占总圆面积 0.25）
// 直角坐标 x = 0 + 0.5 * cos(pi/3) = 0.25, y = 0 + 0.5 * sin(pi/3) = 0.433。
//
// 【复杂度分析】
// 时间复杂度：O(1)，单次构造与 randPoint 调用均为常数次数学运算。
// 空间复杂度：O(1)，仅存储圆心与半径三个浮点数。
// ============================================================================
// clang-format on

class Solution {
    double r, cx, cy;

    public Solution(double radius, double x_center, double y_center) {
        // 保存圆半径与圆心坐标
        r = radius;
        cx = x_center;
        cy = y_center;
    }

    public double[] randPoint() {
        // 对 [0, 1) 随机数开平方后再乘以半径 r，保证面积微元均匀分布
        double d = r * Math.sqrt(Math.random());
        // 在 [0, 2*PI) 范围内等概率生成极角，并转换为直角坐标返回
        double a = 2 * Math.PI * Math.random();
        return new double[] {cx + d * Math.cos(a), cy + d * Math.sin(a)};
    }
}

/**
 * Your Solution object will be instantiated and called as such:
 * Solution obj = new Solution(radius, x_center, y_center);
 * double[] param_1 = obj.randPoint();
 */
