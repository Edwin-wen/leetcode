// clang-format off
// ============================================================================
// 973. 最接近原点的 K 个点 - 方法一：自定义排序
//
// 【算法思路】
// 点到原点的欧氏距离随 x^2 + y^2 单调递增。
// 直接按点到原点的距离从小到大排序整个数组，再截取前 k 个点作为结果返回。
//
// 【图示推演】
// 以 points = [[3,3],[5,-1],[-2,4]], k = 2 为例：
//   计算距离平方：[3,3]->18, [5,-1]->26, [-2,4]->20
//   升序排序后：[[3,3], [-2,4], [5,-1]]
//   取前 k=2 个：[[3,3], [-2,4]]。
//
// 【复杂度分析】
// 时间复杂度 O(n log n)，空间复杂度 O(log n)（排序栈空间），其中 n 为点数。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<vector<int>> kClosest(vector<vector<int>>& points, int k) {
        // 按欧氏距离 hypot(x, y) 从小到大排序
        sort(points.begin(), points.end(), [](const vector<int>& p1, const vector<int>& p2) {
            return hypot(p1[0], p1[1]) < hypot(p2[0], p2[1]);
        });
        // 截取排序后的前 k 个点返回
        return vector<vector<int>>(points.begin(), points.begin() + k);
    }
};
