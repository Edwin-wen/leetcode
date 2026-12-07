// clang-format off
// ============================================================================
// 3453. 分割正方形 I - 方法一：实数二分查找
//
// 【算法思路】
// 随着水平分割线高度 y1 增大，位于 y1 以下的正方形总面积单调非减，因此可以在区间 [0, max(yi + li)] 上进行实数二分查找。
// 判定函数 check(y1) 遍历所有正方形：若底边 y < y1，则该正方形在 y1 以下的切入高度为 min(y1 - y, l)，贡献面积 l * min(y1 - y, l)；若总和 >= s / 2 则收缩右边界 r = mid，否则收缩左边界 l = mid。
// 迭代至 r - l <= 1e-5 即可满足精度要求。
//
// 【图示推演】
// 示例: squares = [[0, 0, 2], [1, 1, 1]], 总面积 s = 4 + 1 = 5, 目标 s/2 = 2.5
// 二分区间 [0, 2]:
//   mid=1.0 -> 下方面积 = 2*1 + 0 = 2.0 < 2.5 -> l = 1.0
//   mid=1.5 -> 下方面积 = 2*1.5 + 1*0.5 = 3.5 >= 2.5 -> r = 1.5
//   持续二分收敛至 y = 7/6 ≈ 1.16667。
//
// 【复杂度分析】
// 时间复杂度：O(n log(U / eps))，其中 n 为正方形数，U = max(yi + li)，eps = 1e-5。
// 空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<vector<int>>* squares;
    double s;

    bool check(double y1) {
        double t = 0.0;
        for (const auto& a : *squares) {
            int y = a[1];
            int l = a[2];
            // 累加每个正方形位于水平线 y1 以下的面积
            if (y < y1) {
                t += (double) l * min(y1 - y, (double) l);
            }
        }
        return t >= s / 2.0;
    }

    double separateSquares(vector<vector<int>>& squares) {
        this->squares = &squares;
        s = 0.0;
        double l = 0.0;
        double r = 0.0;
        // 计算所有正方形总面积 s 以及二分上界 r
        for (const auto& a : squares) {
            s += (double) a[2] * a[2];
            r = max(r, (double) a[1] + a[2]);
        }
        const double eps = 1e-5;
        // 实数二分查找使下方面积达到 s / 2 的最小 y 坐标
        while (r - l > eps) {
            double mid = (l + r) / 2.0;
            if (check(mid)) {
                r = mid;
            } else {
                l = mid;
            }
        }
        return r;
    }
};
