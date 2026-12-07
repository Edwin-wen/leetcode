// clang-format off
// ============================================================================
// 2655. 寻找最大长度的未覆盖区间 - 方法一：排序
// 【算法思路】
// 将所有给定覆盖区间 ranges 按左端点升序排序，并用变量 last 维护当前已覆盖到的最右端点（初始 last = -1）。
// 依次扫描每个区间 [l, r]：若 last + 1 < l，说明 [last + 1, l - 1] 是一段极大未覆盖区间，加入结果；随后更新 last = max(last, r)。
// 遍历结束后，若 last + 1 < n，说明末尾 [last + 1, n - 1] 也未被覆盖，一并加入结果。
// 【图示推演】
// n = 10, ranges = [[3, 5], [7, 8]] (初始 last = -1)：
//   区间 [3, 5]: last+1=0 < 3 -> 输出 [0, 2]，更新 last = 5
//   区间 [7, 8]: last+1=6 < 7 -> 输出 [6, 6]，更新 last = 8
//   收尾检查:    last+1=9 < 10 -> 输出 [9, 9] -> 返回 [[0,2],[6,6],[9,9]]
// 【复杂度分析】
// 时间复杂度：O(m log m)，其中 m 为 ranges 的长度。
// 空间复杂度：O(log m)，排序所需栈空间。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<vector<int>> findMaximalUncoveredRanges(int n, vector<vector<int>>& ranges) {
        // 按区间左端点升序排序
        sort(ranges.begin(), ranges.end(), [](const vector<int>& a, const vector<int>& b) {
            return a[0] < b[0];
        });
        int last = -1;
        vector<vector<int>> ans;
        for (auto& range : ranges) {
            int l = range[0], r = range[1];
            // 当前左端点与已覆盖最右端断开，收集未覆盖空隙 [last + 1, l - 1]
            if (last + 1 < l) {
                ans.push_back({last + 1, l - 1});
            }
            last = max(last, r);
        }
        // 补上末尾可能存在的未覆盖区间 [last + 1, n - 1]
        if (last + 1 < n) {
            ans.push_back({last + 1, n - 1});
        }
        return ans;
    }
};