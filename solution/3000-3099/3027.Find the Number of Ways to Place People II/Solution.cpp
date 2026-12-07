// clang-format off
// ============================================================================
// 3027. 人员站位的方案数 II - 方法一：排序 + 枚举
//
// 【算法思路】
// 将所有点按横坐标 x 升序排序；若 x 相同，则按纵坐标 y 降序排序。
// 固定左上角点 (x1, y1) 后，其右侧（含同 x 下方）的点按序出现，满足 x2 >= x1。
// 要使以 (x1, y1) 和 (x2, y2) 为对角的矩形内部及边界不含其它点，需满足 y2 <= y1，
// 且 y2 必须严格大于此前已选出的合法右下角点的最大纵坐标 maxY（否则旧点会落入新矩形中）。
//
// 【图示推演】
// 假设排序后点为 A(1,5), B(2,2), C(3,4), D(4,3)，固定左上角 A(1,5)，maxY = -inf：
//   枚举 B(2,2): -inf < 2 <= 5 合法 -> ans+1, maxY = 2
//   枚举 C(3,4): 2 < 4 <= 5    合法 -> ans+1, maxY = 4（B 在 C 左下方，不落入 A-C 矩形）
//   枚举 D(4,3): 3 <= maxY(4)  非法（C(3,4) 落入 A-D 矩形内）
// 通过维护单调递增的 maxY，O(1) 判定矩形内是否为空。
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，其中 n 为点的数量，排序耗时 O(n log n)，双重循环枚举点对耗时 O(n^2)。
// 空间复杂度：O(log n)，排序所需的栈空间。
// ============================================================================
// clang-format on

class Solution {
public:
    int numberOfPairs(vector<vector<int>>& points) {
        // 按 x 升序、x 相同时按 y 降序排序
        sort(points.begin(), points.end(), [](const vector<int>& a, const vector<int>& b) {
            return a[0] < b[0] || (a[0] == b[0] && b[1] < a[1]);
        });
        int n = points.size();
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            int y1 = points[i][1];
            // 记录当前已匹配合法右下角点的最大纵坐标
            int maxY = INT_MIN;
            for (int j = i + 1; j < n; ++j) {
                int y2 = points[j][1];
                // y2 须落在 (maxY, y1] 区间内，才能保证矩形内无其它点
                if (maxY < y2 && y2 <= y1) {
                    maxY = y2;
                    ++ans;
                }
            }
        }
        return ans;
    }
};