// clang-format off
// ============================================================================
// 3248. 矩阵中的蛇 - 方法一：模拟
// 【算法思路】
// 无需构建二维矩阵，仅维护蛇当前所在的行坐标 x 和列坐标 y（初始为 (0, 0)）。
// 遍历 commands，根据命令首字母 U/D/L/R 分别更新 x 或 y，最终按公式 x * n + y 计算单元格编号。
// 【图示推演】
// 示例: n = 3, commands = [「DOWN」, 「RIGHT」, 「UP」]
// 初始: (0, 0)
// DOWN -> (1, 0), RIGHT -> (1, 1), UP -> (0, 1)
// 最终单元格编号 = 0 * 3 + 1 = 1
// 【复杂度分析】
// 时间复杂度 O(k)，空间复杂度 O(1)，其中 k 为命令数组 commands 的长度。
// ============================================================================
// clang-format on

class Solution {
public:
    int finalPositionOfSnake(int n, vector<string>& commands) {
        int x = 0, y = 0;
        for (const auto& c : commands) {
            // 根据方向命令首字母更新蛇的行列坐标
            switch (c[0]) {
            case 'U': x--; break;
            case 'D': x++; break;
            case 'L': y--; break;
            case 'R': y++; break;
            }
        }
        // 将最终二维坐标 (x, y) 转换为一维单元格编号
        return x * n + y;
    }
};
