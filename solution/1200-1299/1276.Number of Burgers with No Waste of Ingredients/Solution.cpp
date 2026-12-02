// clang-format off
// ============================================================================
// 1276. 不浪费原料的汉堡制作方案 - 方法一：数学（解二元一次方程组）
// 【算法思路】
// 设巨无霸汉堡数量为 x、小皇堡数量为 y，不浪费原料等价于满足方程组：4x + 2y = tomatoSlices 且 x + y = cheeseSlices。
// 消元可得 2y = 4 * cheeseSlices - tomatoSlices，记 k = 4 * cheeseSlices - tomatoSlices，则 y = k / 2，x = cheeseSlices - y。
// 当且仅当 k 为偶数且 x >= 0、y >= 0 时存在合法方案 [x, y]，否则返回空数组。
// 【图示推演】
// 示例 1：tomatoSlices = 16, cheeseSlices = 7
//   k = 4 * 7 - 16 = 12（偶数）
//   y = 12 / 2 = 6 >= 0
//   x = 7 - 6 = 1 >= 0  -> 返回 [1, 6]
// 示例 2：tomatoSlices = 17, cheeseSlices = 4 -> k = -1（奇数且负）-> 返回 []
// 【复杂度分析】
// 时间复杂度：O(1)；空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> numOfBurgers(int tomatoSlices, int cheeseSlices) {
        // 由 4x + 2y = tomato 与 x + y = cheese 消元得 2y = 4*cheese - tomato
        int k = 4 * cheeseSlices - tomatoSlices;
        int y = k / 2;
        int x = cheeseSlices - y;
        // 校验解为非负整数：k 须为偶数且 x、y 均非负
        return k % 2 || x < 0 || y < 0 ? vector<int>{} : vector<int>{x, y};
    }
};