// clang-format off
// ============================================================================
// 3274. 检查棋盘方格颜色是否相同 - 方法一：数学
// 【题目描述】
// 给你两个字符串 coordinate1 和 coordinate2，代表 8 x 8 国际象棋棋盘上的两个方格的坐标。
//
// 以下是棋盘的参考图。
//
// [图示见题面]
//
// 如果这两个方格颜色相同，返回 true，否则返回 false。
//
// 坐标总是表示有效的棋盘方格。坐标的格式总是先字母（表示列），再数字（表示行）。
//
// 示例 1：
//
// 输入： coordinate1 = "a1", coordinate2 = "c3"
//
// 输出： true
//
// 解释：
//
// 两个方格均为黑色。
//
// 示例 2：
//
// 输入： coordinate1 = "a1", coordinate2 = "h3"
//
// 输出： false
//
// 解释：
//
// 方格 "a1" 是黑色，而 "h3" 是白色。
//
// 提示：
//
// - coordinate1.length == coordinate2.length == 2
//
// - 'a' <= coordinate1[0], coordinate2[0] <= 'h'
//
// - '1' <= coordinate1[1], coordinate2[1] <= '8'
//
// 【算法思路】
// 国际象棋棋盘黑白格交替分布，任意方格的颜色完全由其「列号 + 行号」的奇偶性决定。
// 因此两个方格颜色相同当且仅当两坐标列差 x 与行差 y 之和 (x + y) 为偶数。
// 【图示推演】
// 示例 1: 「a1」 与 「c3」 -> x = 'a'-'c' = -2, y = '1'-'3' = -2 -> (-4) % 2 == 0 -> true
// 示例 2: 「a1」 与 「h3」 -> x = 'a'-'h' = -7, y = '1'-'3' = -2 -> (-9) % 2 != 0 -> false
// 同奇偶则同色，异奇偶则异色。
// 【复杂度分析】
// 时间复杂度 O(1)，空间复杂度 O(1)。
// ============================================================================
// clang-format on

class Solution {
    public boolean checkTwoChessboards(String coordinate1, String coordinate2) {
        // 计算两个坐标的列差与行差
        int x = coordinate1.charAt(0) - coordinate2.charAt(0);
        int y = coordinate1.charAt(1) - coordinate2.charAt(1);
        // 判断行列差之和是否为偶数以确定是否同色
        return (x + y) % 2 == 0;
    }
}
