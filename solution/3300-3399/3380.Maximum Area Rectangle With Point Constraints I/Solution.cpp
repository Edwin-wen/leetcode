// clang-format off
// ============================================================================
// 3380. 用点构造面积最大的矩形 I - 方法一：枚举对角顶点 + 合法性检查
// 【算法思路】
// 点的数量 n <= 10，可直接枚举任意两个点作为矩形的对角顶点，取坐标最小/最大值确定矩形的左下角 (x3, y3) 和右上角 (x4, y4)。
// 遍历所有点检查该矩形是否合法：矩形外部的点跳过；若点落在矩形四个角上则计数 cnt++；若落在矩形内部或边上非角处则直接判定非法。最终仅当 cnt == 4 时更新最大面积。
// 【图示推演】
// 示例 3: points = [[1,1],[1,3],[3,1],[3,3],[1,2],[3,2]]
// 1. 枚举对角 (1,1) 与 (3,3): 矩形 [1..3]x[1..3]，点 (1,2) 落在左边界非角处 -> 非法
// 2. 枚举对角 (1,2) 与 (3,3): 矩形 [1..3]x[2..3]，四角 (1,2),(1,3),(3,2),(3,3) 均在且内部无点
// 3. 合法，面积 = (3 - 1) * (3 - 2) = 2 -> 返回 2
// 【复杂度分析】
// 时间复杂度：O(n^3)，枚举对角 O(n^2)，每次检查 O(n)。空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
public:
    int maxRectangleArea(vector<vector<int>>& points) {
        auto check = [&](int x1, int y1, int x2, int y2) -> bool {
            int cnt = 0;
            for (const auto& point : points) {
                int x = point[0];
                int y = point[1];
                // 位于矩形外部的点直接跳过
                if (x < x1 || x > x2 || y < y1 || y > y2) {
                    continue;
                }
                // 恰好落在矩形四个顶点之一则计数，否则落在内部或边上即非法
                if ((x == x1 || x == x2) && (y == y1 || y == y2)) {
                    cnt++;
                    continue;
                }
                return false;
            }
            return cnt == 4;
        };

        int ans = -1;
        for (int i = 0; i < points.size(); i++) {
            int x1 = points[i][0], y1 = points[i][1];
            for (int j = 0; j < i; j++) {
                int x2 = points[j][0], y2 = points[j][1];
                // 由任意两点确定规范化的左下角 (x3, y3) 与右上角 (x4, y4)
                int x3 = min(x1, x2), y3 = min(y1, y2);
                int x4 = max(x1, x2), y4 = max(y1, y2);
                if (check(x3, y3, x4, y4)) {
                    ans = max(ans, (x4 - x3) * (y4 - y3));
                }
            }
        }
        return ans;
    }
};
