// clang-format off
// ============================================================================
// 1288. 删除被覆盖区间 - 方法一：排序 + 贪心维护最大右端点
// 【算法思路】
// 将所有区间按左端点升序排序；若左端点相同，则按右端点降序排序。
// 如此排序后，靠前的区间绝不会被后面的区间覆盖（因后面区间左端点更大，或左端点相同但右端点更小）。
// 线性遍历排序后的区间，维护已遍历区间的最大右端点 pre：若当前右端点 cur > pre，说明当前区间未被覆盖，答案加 1 并更新 pre = cur；否则被覆盖直接忽略。
// 【图示推演】
// 示例：intervals = [[1,4], [3,6], [2,8]]
//   排序后：[[1,4], [2,8], [3,6]]，初始 pre = -inf, ans = 0
//   [1,4]: cur=4 > -inf -> 不被覆盖，ans=1, pre=4
//   [2,8]: cur=8 > 4    -> 不被覆盖，ans=2, pre=8
//   [3,6]: cur=6 <= 8   -> 被 [2,8] 覆盖，跳过
//   最终返回 ans = 2
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序耗时；空间复杂度：O(log n)，排序递归栈空间。
// ============================================================================
// clang-format on

class Solution {
public:
    int removeCoveredIntervals(vector<vector<int>>& intervals) {
        // 按左端点升序、左端点相同时右端点降序排序
        ranges::sort(intervals, [](const vector<int>& a, const vector<int>& b) {
            return a[0] == b[0] ? a[1] > b[1] : a[0] < b[0];
        });
        int ans = 0, pre = INT_MIN;
        for (const auto& e : intervals) {
            int cur = e[1];
            // 当前右端点超过此前最大右端点 pre，说明未被覆盖
            if (cur > pre) {
                ++ans;
                // 更新已见最大右端点
                pre = cur;
            }
        }
        return ans;
    }
};
