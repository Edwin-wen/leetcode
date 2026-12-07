// clang-format off
// ============================================================================
// 3394. 判断网格图能否被切割成块 - 方法一：坐标投影 + 扫描线
// 【算法思路】
// 两条平行切割线把所有互不重叠的矩形分成三块非空区域，等价于矩形在 x 轴或 y 轴上的投影区间合并后至少形成 3 个互不相交（允许端点相接）的独立区间块。
// 分别在 x 轴和 y 轴上构造扫描线事件：起点记为 1（覆盖数 +1），终点记为 0（覆盖数 -1），同坐标时终点 0 排在起点 1 之前以允许在贴边处切割。扫描过程中每当覆盖数 overlap 降回 0 即完成一个独立块，若独立块数 lines >= 3 则存在合法的两条切割线。
// 【图示推演】
// 示例 1: y 轴投影区间 [0,2], [2,4], [2,3], [4,5]
// 扫描线排序后: (0,+1)->(2,-1)[overlap=0, lines=1]->(2,+1)->(2,+1)->(3,-1)->(4,-1)[overlap=0, lines=2]->(4,+1)->(5,-1)[overlap=0, lines=3]
// lines = 3 >= 3（对应 y=2 与 y=4 两条水平切割线）-> 返回 true
// 【复杂度分析】
// 时间复杂度：O(m log m)，其中 m 为矩形数量，主要开销为排序。空间复杂度：O(m)。
// ============================================================================
// clang-format on

class Solution {
#define pii pair<int, int>

    bool countLineIntersections(vector<pii>& coordinates) {
        int lines = 0;
        int overlap = 0;
        for (int i = 0; i < coordinates.size(); ++i) {
            // 终点事件 (0) 使覆盖数减 1，起点事件 (1) 使覆盖数加 1
            if (coordinates[i].second == 0)
                overlap--;
            else
                overlap++;
            // 覆盖数归零表示当前独立区间块结束，累计块数 >= 3 即可切两刀
            if (overlap == 0)
                lines++;
        }
        return lines >= 3;
    }

public:
    bool checkValidCuts(int n, vector<vector<int>>& rectangles) {
        vector<pii> y_cordinates, x_cordinates;
        for (auto& rectangle : rectangles) {
            y_cordinates.push_back(make_pair(rectangle[1], 1));
            y_cordinates.push_back(make_pair(rectangle[3], 0));
            x_cordinates.push_back(make_pair(rectangle[0], 1));
            x_cordinates.push_back(make_pair(rectangle[2], 0));
        }
        // 按坐标升序排序，同坐标时终点 0 自然排在起点 1 之前
        sort(y_cordinates.begin(), y_cordinates.end());
        sort(x_cordinates.begin(), x_cordinates.end());

        // Line-Sweep on x and y cordinates
        return (countLineIntersections(y_cordinates) or countLineIntersections(x_cordinates));
    }
};