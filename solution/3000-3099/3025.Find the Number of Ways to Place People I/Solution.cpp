// clang-format off
// ============================================================================
// 3025. 人员站位的方案数 I - 方法一：排序 + 维护纵坐标下界
// 【算法思路】
// 将所有点按横坐标 x 升序排列，x 相同时按纵坐标 y 降序排列。固定左上角点 A = (x1, y1)，向右枚举候选右下角点 B = (x2, y2) 时，自然满足 x2 >= x1。
// 为保证矩形内（含边界）无其他点，在枚举 B 的过程中维护已出现过且不超过 y1 的最大纵坐标 maxY：仅当 maxY < y2 <= y1 时，(A, B) 构成合法空矩形，计数加 1 并更新 maxY = y2。
// 【图示推演】
// 以 points = [[6,2], [4,4], [2,6]] 为例，按 (x 升, y 降) 排序后为 [(2,6), (4,4), (6,2)]：
//   A = (2, 6), maxY = -inf：
//     B = (4, 4): -inf < 4 <= 6 -> 合法 (+1), maxY = 4
//     B = (6, 2): 2 <= maxY(4)  -> (4, 4) 落在矩形内，不合法
//   A = (4, 4), maxY = -inf：
//     B = (6, 2): -inf < 2 <= 4 -> 合法 (+1), maxY = 2
// 最终返回总方案数 2。
// 【复杂度分析】
// 时间复杂度 O(n^2)，排序 O(n log n) 与双重循环 O(n^2)；空间复杂度 O(log n)。
// ============================================================================
// clang-format on

class Solution {
public:
    int numberOfPairs(vector<vector<int>>& points) {
        // 按横坐标升序、纵坐标降序排列，保证后续点均在当前点右侧或正下方
        sort(points.begin(), points.end(), [](const vector<int>& a, const vector<int>& b) {
            return a[0] < b[0] || (a[0] == b[0] && b[1] < a[1]);
        });
        int n = points.size();
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            int y1 = points[i][1];
            // maxY 记录已扫描点中纵坐标不超过 y1 的最大值
            int maxY = INT_MIN;
            for (int j = i + 1; j < n; ++j) {
                int y2 = points[j][1];
                // 仅当 y2 严格大于 maxY 且不超过 y1 时，矩形内不含其他点
                if (maxY < y2 && y2 <= y1) {
                    maxY = y2;
                    ++ans;
                }
            }
        }
        return ans;
    }
};