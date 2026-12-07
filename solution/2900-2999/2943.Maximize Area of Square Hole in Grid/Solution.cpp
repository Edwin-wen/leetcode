// clang-format off
// ============================================================================
// 2943. 最大化网格图中正方形空洞的面积 - 方法一：排序 + 最长连续段
//
// 【算法思路】
// 移除 k 条连续编号的水平线（或竖直线），会在对应方向上合并出长度为 k + 1 的空隙。正方形空洞的最大边长受限于水平方向与竖直方向最大空隙的较小值。
// 分别对 hBars 和 vBars 排序，线性扫描求出各自最长的连续递增 1 的子段长度 ans，得到最大可形成边长 ans + 1，取两个方向的较小值平方即为最大正方形面积。
//
// 【图示推演】
// 以 hBars = [2, 3], vBars = [2, 4] 为例：
//   hBars 排序后 [2, 3]：最长连续段 [2, 3] 长度 2 -> 水平最大空隙 = 2 + 1 = 3
//   vBars 排序后 [2, 4]：最长连续段长度 1         -> 竖直最大空隙 = 1 + 1 = 2
//   最大正方形边长 x = min(3, 2) = 2 -> 最大面积 = 2 * 2 = 4
//
// 【复杂度分析】
// 时间复杂度：O(h log h + v log v)，其中 h、v 分别为 hBars 与 vBars 的长度，主要开销在排序。
// 空间复杂度：O(log h + log v)，排序所需的栈空间。
// ============================================================================
// clang-format on

class Solution {
public:
    int maximizeSquareHoleArea(int n, int m, vector<int>& hBars, vector<int>& vBars) {
        auto f = [](vector<int>& nums) {
            int ans = 1, cnt = 1;
            sort(nums.begin(), nums.end());
            for (int i = 1; i < nums.size(); ++i) {
                // 若当前线条与前一条连续，则连续可拆段长度加一并更新最大值
                if (nums[i] == nums[i - 1] + 1) {
                    ans = max(ans, ++cnt);
                } else {
                    cnt = 1;
                }
            }
            // 移除 ans 条连续线条可形成长度为 ans + 1 的空隙
            return ans + 1;
        };
        // 正方形边长取水平与竖直最大空隙的较小值
        int x = min(f(hBars), f(vBars));
        return x * x;
    }
};