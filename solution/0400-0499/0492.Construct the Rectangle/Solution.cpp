// clang-format off
// ============================================================================
// 492. 构造矩形 - 方法一：平方根向下枚举因子
//
// 【算法思路】
// 要求 L * W == area 且 L >= W，这等价于 W <= floor(sqrt(area))。
// 为了使 L - W 最小，只需从 w = floor(sqrt(area)) 开始向下递减试除，遇到的第一个能整除 area 的 w 即为最优宽度，对应长度 L = area / w。
//
// 【图示推演】
// 以 area = 12 为例：
// floor(sqrt(12)) = 3 -> 12 % 3 == 0 命中
// 直接得到 L = 12 / 3 = 4, W = 3（相比 [6, 2] 与 [12, 1]，差值 4 - 3 = 1 最小）
//
// 【复杂度分析】
// 时间复杂度 O(sqrt(area))，空间复杂度 O(1)。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> constructRectangle(int area) {
        // 取 area 平方根下取整作为最大可能宽度 w
        int w = sqrt(1.0 * area);
        // 向下寻找首个能整除 area 的因子，即得 L 与 W 差最小的解
        while (area % w != 0) --w;
        return {area / w, w};
    }
};