// clang-format off
// ============================================================================
// 799. 香槟塔 - 方法二：模拟（一维滚动数组优化）
// 【算法思路】
// 观察状态转移可知，第 i 行每个杯子的香槟量只来自第 i-1 行相邻两个杯子的溢出，无需保留整个二维表。
// 使用一维数组 f 表示当前行，遍历当前行时将超出 1 的香槟均分累加到下一行数组 g[j] 与 g[j+1] 中，随后令 f = g 滚动推进。
// 由于循环结束时目标行尚未做截断，返回 min(1.0, f[query_glass]) 即可。
// 【图示推演】
// 以 poured = 4, query_row = 2, query_glass = 1 为例：
//   初始 f = [4]
//   i=1: f[0]=4 溢出 3 -> g = [1.5, 1.5] -> f = [1.5, 1.5]
//   i=2: f[0],f[1] 各溢出 0.5 -> g = [0.25, 0.5, 0.25] -> f = [0.25, 0.5, 0.25]
//   返回 min(1.0, f[1]) = 0.5。
// 【复杂度分析】
// 时间复杂度：O(R^2)，其中 R = query_row。
// 空间复杂度：O(R)，仅需维护当前行与下一行两个一维数组。
// ============================================================================
// clang-format on

class Solution {
public:
    double champagneTower(int poured, int query_row, int query_glass) {
        double f[101] = {(double) poured};
        double g[101];
        for (int i = 1; i <= query_row; ++i) {
            memset(g, 0, sizeof g);
            for (int j = 0; j < i; ++j) {
                if (f[j] > 1) {
                    // 当前杯子溢出时，将超出部分的一半累加到下一行数组 g
                    double half = (f[j] - 1) / 2.0;
                    g[j] += half;
                    g[j + 1] += half;
                }
            }
            // 滚动更新当前行数组 f
            memcpy(f, g, sizeof g);
        }
        // 目标杯可能超出容积 1，需与 1.0 取较小值
        return min(1.0, f[query_glass]);
    }
};