// clang-format off
// ============================================================================
// 973. 最接近原点的 K 个点 - 方法三：二分查找距离阈值
//
// 【算法思路】
// 随着距离阈值 d 的增大，到原点距离平方 <= d 的点数单调不减，具备二段性。
// 先预处理每个点的距离平方 dist[i] = x^2 + y^2，在 [0, max(dist)] 区间内二分查找满足「不超过 mid 的点数 >= k」的最小距离阈值 l。
// 由于题目保证前 k 近的点唯一确定（不存在并列第 k 与第 k+1 导致截断歧义），最后收集所有 dist[i] <= l 的点即可（等价于恰好 k 个）。
//
// 【图示推演】
// 以 dist = [18, 26, 20], k = 2 为例，搜索区间 [0, 26]：
//   mid = 13 -> cnt(<=13) = 0 < 2 -> l = 14
//   mid = 20 -> cnt(<=20) = 2 >= 2 -> r = 20
//   继续收缩直至 l = r = 20，收集 dist <= 20 的点 [3,3] 和 [-2,4]。
//
// 【复杂度分析】
// 时间复杂度 O(n log M)，空间复杂度 O(n)，其中 M 为最大距离平方。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<vector<int>> kClosest(vector<vector<int>>& points, int k) {
        int n = points.size();
        int dist[n];
        int r = 0;
        for (int i = 0; i < n; ++i) {
            // 预处理各点距离平方并统计二分上界 r
            int x = points[i][0], y = points[i][1];
            dist[i] = x * x + y * y;
            r = max(r, dist[i]);
        }
        int l = 0;
        while (l < r) {
            int mid = (l + r) >> 1;
            // 统计距离平方不超过 mid 的点数 cnt
            int cnt = 0;
            for (int d : dist) {
                cnt += d <= mid;
            }
            // 点数达到或超过 k 时说明临界距离不超过 mid，收缩右边界
            if (cnt >= k) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        vector<vector<int>> ans;
        for (int i = 0; i < n; ++i) {
            // 收集所有距离平方 <= l 的点作为结果
            if (dist[i] <= l) {
                ans.emplace_back(points[i]);
            }
        }
        return ans;
    }
};
