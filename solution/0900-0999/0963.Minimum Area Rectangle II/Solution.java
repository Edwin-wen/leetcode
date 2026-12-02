// clang-format off
// ============================================================================
// 963. 最小面积矩形 II - 方法一：哈希集合 + 枚举直角三点
// 【算法思路】
// 点数 n <= 50，可直接用三重循环枚举直角顶点 p1 以及相邻两顶点 p2、p3（j < k 避免重复）。
// 若构成以 p1 为直角的矩形，第四个顶点坐标必为 p4 = (x2 - x1 + x3, y2 - y1 + y3)，且向量 p1p2 与 p1p3 点积为 0。先用哈希集合存储所有点（利用坐标范围 [0, 40000] 将 (x, y) 编码为 x * 40001 + y 或元组），验证 p4 在合法范围内且存在于集合中且两向量垂直，再用 64 位整数计算边长平方乘积并开方更新最小面积。
// 【图示推演】
// 例：points = [[1,2], [2,1], [1,0], [0,1]]
// 枚举 p1=(1,2), p2=(2,1), p3=(0,1)：p4=(2-1+0, 1-2+1)=(1,0) 在集合中
// 向量点积：(1)*(-1) + (-1)*(-1) = 0（垂直）
// 两邻边平方均为 2，面积 sqrt(2 * 2) = 2.0，更新最小面积为 2.0。
// 【复杂度分析】
// 时间复杂度：O(n^3)，枚举三点组合。空间复杂度：O(n)，存储所有点的哈希集合。
// ============================================================================
// clang-format on

class Solution {
    public double minAreaFreeRect(int[][] points) {
        int n = points.length;
        Set<Integer> s = new HashSet<>(n);
        for (int[] p : points) {
            s.add(f(p[0], p[1]));
        }
        double ans = Double.MAX_VALUE;
        for (int i = 0; i < n; ++i) {
            int x1 = points[i][0], y1 = points[i][1];
            for (int j = 0; j < n; ++j) {
                if (j != i) {
                    int x2 = points[j][0], y2 = points[j][1];
                    for (int k = j + 1; k < n; ++k) {
                        if (k != i) {
                            int x3 = points[k][0], y3 = points[k][1];
                            // 由直角顶点 p1 及邻点 p2、p3 推导第四点 (x4, y4)
                            int x4 = x2 - x1 + x3, y4 = y2 - y1 + y3;
                            // 检查第四点坐标不越界且存在于点集中
                            if (x4 >= 0 && x4 <= 40000 && y4 >= 0 && y4 <= 40000
                                && s.contains(f(x4, y4))) {
                                // 点积为 0 确认垂直，用 long 计算边长平方避免 32 位溢出
                                if ((x2 - x1) * (x3 - x1) + (y2 - y1) * (y3 - y1) == 0) {
                                    long ww = (long) (x2 - x1) * (x2 - x1)
                                        + (long) (y2 - y1) * (y2 - y1);
                                    long hh = (long) (x3 - x1) * (x3 - x1)
                                        + (long) (y3 - y1) * (y3 - y1);
                                    ans = Math.min(ans, Math.sqrt(ww * hh));
                                }
                            }
                        }
                    }
                }
            }
        }
        return ans == Double.MAX_VALUE ? 0 : ans;
    }

    private int f(int x, int y) {
        return x * 40001 + y;
    }
}