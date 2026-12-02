// clang-format off
// ============================================================================
// 56. 合并区间 - 方法二：排序 + 原地更新结果末尾
//
// 【算法思路】
// 按左端点升序排序后，直接将首个区间放入结果列表 ans，把 ans 的最后一个元素当作当前正在合并的活动区间。
// 遍历后续每个区间 [s, e]：若 ans.back()[1] < s（不重叠），直接追加新区间；否则原地把 ans.back()[1] 更新为 max(ans.back()[1], e)，省去额外端点变量与循环结束后的收尾写入。
//
// 【图示推演】
// 以 intervals = [[1,4], [4,5]] 为例：
// 排序后放入首段：ans = [[1, 4]]
// 遍历 [4, 5]: ans[-1][1](4) >= 4（端点接触即重叠）-> 原地改写右端点 ans[-1][1] = max(4, 5) = 5
// 遍历结束，直接返回 ans = [[1, 5]]
//
// 【复杂度分析】
// 时间复杂度 O(n log n)：排序耗时 O(n log n)，单趟合并耗时 O(n)。
// 空间复杂度 O(log n)：排序栈空间开销（不含返回值）。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<vector<int>> merge(vector<vector<int>>& intervals) {
        // 按左端点升序排列区间
        sort(intervals.begin(), intervals.end());
        vector<vector<int>> ans;
        // 先放入首个区间，后续直接以 ans.back() 作为当前活动区间
        ans.emplace_back(intervals[0]);
        for (int i = 1; i < intervals.size(); ++i) {
            if (ans.back()[1] < intervals[i][0]) {
                ans.emplace_back(intervals[i]);
            } else {
                // 重叠时原地扩张结果末尾区间的右端点，无需收尾补写
                ans.back()[1] = max(ans.back()[1], intervals[i][1]);
            }
        }
        return ans;
    }
};