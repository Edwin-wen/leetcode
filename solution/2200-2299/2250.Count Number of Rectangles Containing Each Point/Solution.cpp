// clang-format off
// ============================================================================
// 2250. 统计包含每个点的矩形数目 - 方法一：按高度分组 + 排序二分
// 【算法思路】
// 矩形高度 h 的范围很小（1 <= h <= 100），而宽度 l 可达 10^9，因此按高度 h 将所有矩形的宽度 l 分组存入 d[h]，并对每组宽度升序排序。
// 点 (x, y) 被矩形 (l, h) 包含当且仅当 l >= x 且 h >= y。
// 对每个查询点 (x, y)，枚举高度 h in [y, 100]，在有序数组 d[h] 中二分查找首个 >= x 的位置，累加该高度下宽度 >= x 的矩形数量。
// 【图示推演】
// 以 rectangles = [[1,2],[2,3],[2,5]], points = [[2,1],[1,4]] 为例：
// 按高度分组排序：d[2]=[1], d[3]=[2], d[5]=[2]
// 查询 (2, 1): h=2 得 0, h=3 得 1, h=5 得 1 -> 共 2 个
// 查询 (1, 4): h=5 得 1 -> 共 1 个
// 返回 [2, 1]。
// 【复杂度分析】
// 时间复杂度：O(n log n + q * H log n)，其中 n 为矩形数，q 为查询点数，H = 100 为最大高度。
// 空间复杂度：O(n + H)，用于按高度分组存储所有矩形的宽度。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> countRectangles(vector<vector<int>>& rectangles, vector<vector<int>>& points) {
        int n = 101;
        vector<vector<int>> d(n);
        // 按矩形高度分组存储对应的宽度，并对每组宽度升序排序
        for (auto& r : rectangles) d[r[1]].push_back(r[0]);
        for (auto& v : d) sort(v.begin(), v.end());
        vector<int> ans;
        for (auto& p : points) {
            int x = p[0], y = p[1];
            int cnt = 0;
            // 枚举所有高度 h >= y 的分组
            for (int h = y; h < n; ++h) {
                auto& xs = d[h];
                // 二分查找首个宽度 >= x 的位置，累加满足条件的矩形数
                cnt += xs.size() - (lower_bound(xs.begin(), xs.end(), x) - xs.begin());
            }
            ans.push_back(cnt);
        }
        return ans;
    }
};