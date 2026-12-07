// clang-format off
// ============================================================================
// 3951. 维持亮度的最小总能量 - 方法一：区间合并
//
// 【算法思路】
// 每个开启的灯泡最多照亮自身及左右相邻共 3 个位置，因此每个需要照明的单位时间至少要开启 ceil(brightness / 3) = (brightness + 2) / 3 个灯泡。
// 由于重叠时间区间只需满足一次照明要求，先将 intervals 按左端点排序并合并重叠区间，再将每个合并后区间覆盖的单位时间长度 (end - start + 1) 乘以单时刻最小能量并累加。
//
// 【图示推演】
// 示例：brightness = 5, intervals = [[6, 12]]
// 单时刻最少开启灯泡数：ceil(5 / 3) = (5 + 2) / 3 = 2
// 合并后区间：[6, 12]，覆盖时间点数 m = 12 - 6 + 1 = 7
// 总最小能量 = 2 * 7 = 14
//
// 【复杂度分析】
// 时间复杂度：O(m log m)，其中 m 为区间数组 intervals 的长度，主要耗时在排序。
// 空间复杂度：O(m)，用于存储合并后的区间列表。
// ============================================================================
// clang-format on

class Solution {
public:
    long long minEnergy(int n, int brightness, vector<vector<int>>& intervals) {
        // 按区间左端点升序排序以便合并
        sort(intervals.begin(), intervals.end());
        vector<vector<int>> merged = {intervals[0]};
        for (int i = 1; i < intervals.size(); ++i) {
            auto& x = intervals[i];
            // 无重叠则追加新区间，有重叠则扩展右端点
            if (merged.back()[1] < x[0]) {
                merged.push_back(x);
            } else {
                merged.back()[1] = max(merged.back()[1], x[1]);
            }
        }
        long long ans = 0;
        for (const auto& interval : merged) {
            int start = interval[0];
            int end = interval[1];
            int m = end - start + 1;
            // 每单位时间需开启 (brightness + 2) / 3 个灯泡，乘以区间长度累加
            ans += (brightness + 2LL) / 3 * m;
        }
        return ans;
    }
};