// clang-format off
// ============================================================================
// 296. 最佳的碰头地点 - 方法一：曼哈顿距离维度拆分 + 中位数
//
// 【算法思路】
// 两点间的曼哈顿距离 |x1 - x2| + |y1 - y2| 可以将横坐标与纵坐标完全独立开来，分别求最小值再相加。
// 在一维数轴上，给定若干点坐标，到所有点距离绝对值之和最小的点恰为这些坐标的中位数（任意中位数均可使左右两侧点数平衡）。
// 按行序扫描网格收集所有 1 的行坐标 rows 和列坐标 cols：由于按行遍历，rows 天然有序；只需对 cols 排序。分别取 rows 和 cols 的中位数作为最佳碰头点 (i, j)，累加各点到中位数的绝对差即可。
//
// 【图示推演】
// 示例：grid = [[1,0,0,0,1],[0,0,0,0,0],[0,0,1,0,0]]
// 三个 1 的位置：(0,0), (0,4), (2,2)
// rows = [0, 0, 2] (已有序)   -> 中位数 i = 0 -> 行距离 = |0-0|+|0-0|+|2-0| = 2
// cols = [0, 4, 2] -> 排序 [0, 2, 4] -> 中位数 j = 2 -> 列距离 = |0-2|+|2-2|+|4-2| = 4
// 最小总距离 = 2 + 4 = 6
//
// 【复杂度分析】
// - 时间复杂度：O(mn + k log k)，k 为 1 的个数（最多 mn），遍历网格 O(mn)，对 cols 排序 O(k log k)。
// - 空间复杂度：O(k)，用于存储所有 1 的行坐标与列坐标数组。
// ============================================================================
// clang-format on

class Solution {
    public int minTotalDistance(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        List<Integer> rows = new ArrayList<>();
        List<Integer> cols = new ArrayList<>();
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                // 按行遍历收集行坐标 rows（已有序）和列坐标 cols
                if (grid[i][j] == 1) {
                    rows.add(i);
                    cols.add(j);
                }
            }
        }
        // 仅需对列坐标列表排序即可找到列中位数
        Collections.sort(cols);
        int i = rows.get(rows.size() >> 1);
        int j = cols.get(cols.size() >> 1);
        // 分别计算到行中位数与列中位数的绝对距离之和
        return f(rows, i) + f(cols, j);
    }

    private int f(List<Integer> arr, int x) {
        int s = 0;
        for (int v : arr) {
            s += Math.abs(v - x);
        }
        return s;
    }
}