// clang-format off
// ============================================================================
// 1401. 圆和矩形是否有重叠 - 方法一：数学
// 【算法思路】
// 圆与轴对齐矩形有重叠，当且仅当矩形内（含边界）距离圆心最近的点 (x, y) 到圆心的距离不超过半径 radius。
// 由于横、纵坐标相互独立，最近点到圆心的横向距离 a = f(x1, x2, xCenter)（若圆心在区间内则为 0，否则为到最近端点的距离），纵向距离 b = f(y1, y2, yCenter)；直接比较 a^2 + b^2 <= radius^2 即可避免浮点开方。
// 【图示推演】
// 以 radius=1, 圆心=(0,0), 矩形=[1,-1,3,1] 为例：
// x 轴：0 < 1 -> 最近横向距离 a = 1 - 0 = 1
// y 轴：-1 <= 0 <= 1 -> 最近纵向距离 b = 0
// 判断 a^2 + b^2 = 1 <= 1^2 -> 返回 true（切点 (1,0)）
// 【复杂度分析】
// 时间复杂度：O(1)；空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
public:
    bool checkOverlap(int radius, int xCenter, int yCenter, int x1, int y1, int x2, int y2) {
        auto f = [](int i, int j, int k) -> int {
            // 计算点 k 到闭区间 [i, j] 的最短一维距离
            if (i <= k && k <= j) {
                return 0;
            }
            return k < i ? i - k : k - j;
        };
        int a = f(x1, x2, xCenter);
        int b = f(y1, y2, yCenter);
        // 用距离平方与半径平方比较，避免开方精度问题
        return a * a + b * b <= radius * radius;
    }
};