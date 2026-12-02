// clang-format off
// ============================================================================
// 391. 完美矩形 - 方法一：面积校验 + 顶点出现次数奇偶性
//
// 【算法思路】
// 若干小矩形能严丝合缝、无重叠地拼成一个大矩形，必须同时满足两个充要条件：
// 1）面积相等：所有小矩形的面积之和，等于全部矩形的外接大矩形包围盒 [minX, minY, maxX, maxY] 的面积（排除空隙与同向重叠）；
// 2）顶点匹配：统计所有小矩形的 4 个顶点的出现次数，
//    大矩形的 4 个外角顶点必须各出现恰好 1 次，其余所有内部顶点只能出现 2 次（两矩形边拼接）或 4 次（四矩形十字拼合）。
//    若有任何非外角顶点出现 1 次或 3 次，说明存在错位重叠或空洞。
//
// 【图示推演】
// 以两个并排单位正方形 [0,0,1,1] 和 [1,0,2,1] 拼成 [0,0,2,1] 为例：
//   面积和 = 1 + 1 = 2 == (2-0)*(1-0)；
//   顶点频次：(0,0):1, (0,1):1, (2,0):1, (2,1):1（大矩形四角均出现 1 次）；
//   内部共有拼接顶点 (1,0):2, (1,1):2（均为 2 次） -> 返回 true。
//
// 【复杂度分析】
// 时间复杂度：O(n)（使用有序映射如 C++ map 时为 O(n log n)），n 为矩形个数；空间复杂度：O(n)，用于记录顶点出现次数。
// ============================================================================
// clang-format on

#include <bits/stdc++.h>
using namespace std;

class Solution {
public:
    bool isRectangleCover(vector<vector<int>>& rectangles) {
        long long area = 0;
        int minX = rectangles[0][0], minY = rectangles[0][1];
        int maxX = rectangles[0][2], maxY = rectangles[0][3];

        using pii = pair<int, int>;
        map<pii, int> cnt;

        for (auto& r : rectangles) {
            // 累加每个小矩形面积（转 long long 防溢出）并更新整体外接包围盒
            area += (r[2] - r[0]) * 1LL * (r[3] - r[1]);

            minX = min(minX, r[0]);
            minY = min(minY, r[1]);
            maxX = max(maxX, r[2]);
            maxY = max(maxY, r[3]);

            // 统计每个小矩形四个顶点的出现次数
            ++cnt[{r[0], r[1]}];
            ++cnt[{r[0], r[3]}];
            ++cnt[{r[2], r[3]}];
            ++cnt[{r[2], r[1]}];
        }

        // 校验总面积是否等于外接矩形面积，且大矩形四角恰出现 1 次
        if (area != (long long) (maxX - minX) * (maxY - minY) || cnt[{minX, minY}] != 1 || cnt[{minX, maxY}] != 1 || cnt[{maxX, maxY}] != 1 || cnt[{maxX, minY}] != 1) {
            return false;
        }

        cnt.erase({minX, minY});
        cnt.erase({minX, maxY});
        cnt.erase({maxX, maxY});
        cnt.erase({maxX, minY});

        // 去掉大矩形四角后，其余顶点只能出现 2 次或 4 次
        return all_of(cnt.begin(), cnt.end(), [](pair<pii, int> e) {
            return e.second == 2 || e.second == 4;
        });
    }
};