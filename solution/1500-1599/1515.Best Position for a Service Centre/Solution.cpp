// clang-format off
// ============================================================================
// 1515. 服务中心的最佳位置 - 方法一：梯度下降法
// 【算法思路】
// 目标是求平面上到所有客户欧氏距离之和最小的点（几何中位数），该目标函数为凸函数，可用梯度下降逼近全局最优解。
// 以所有客户坐标的质心作为初始位置，每轮累加各客户方向的单位向量得到梯度 (gradX, gradY)，分母加 1e-8 防止除零。
// 按步长 alpha 沿负梯度方向更新坐标，并令学习率按 decay=0.999 衰减，当坐标变化量均 <= 1e-6 时收敛返回距离和。
// 【图示推演】
// 以 positions = [[0,1],[1,0],[1,2],[2,1]] 为例：
//   初始质心: x = (0+1+1+2)/4 = 1.0, y = (1+0+2+1)/4 = 1.0
//   第 1 轮迭代: 到 4 点距离均为 1, dist = 4.0
//   梯度: gradX = 1+0+0-1 = 0, gradY = 0+1-1+0 = 0
//   步长 dx=0, dy=0 <= 1e-6 -> 立即收敛，返回 4.0。
// 【复杂度分析】
// 时间复杂度：O(n * k)，n 为客户数量，k 为梯度下降收敛所需迭代轮数。
// 空间复杂度：O(1)，仅使用常数级浮点变量。
// ============================================================================
// clang-format on

class Solution {
public:
    double getMinDistSum(vector<vector<int>>& positions) {
        int n = positions.size();
        double x = 0, y = 0;
        for (auto& p : positions) {
            x += p[0];
            y += p[1];
        }
        // 以所有客户坐标的质心作为梯度下降初始点
        x /= n;
        y /= n;
        double decay = 0.999;
        double eps = 1e-6;
        double alpha = 0.5;
        while (true) {
            double gradX = 0, gradY = 0;
            double dist = 0;
            for (auto& p : positions) {
                double a = x - p[0], b = y - p[1];
                double c = sqrt(a * a + b * b);
                // 累加各点方向单位向量求梯度，加 1e-8 避免除零
                gradX += a / (c + 1e-8);
                gradY += b / (c + 1e-8);
                dist += c;
            }
            double dx = gradX * alpha, dy = gradY * alpha;
            // 坐标更新量足够小时认为收敛，返回当前距离和
            if (abs(dx) <= eps && abs(dy) <= eps) {
                return dist;
            }
            x -= dx;
            y -= dy;
            // 按衰减系数逐步缩小学习率以保证收敛精度
            alpha *= decay;
        }
    }
};