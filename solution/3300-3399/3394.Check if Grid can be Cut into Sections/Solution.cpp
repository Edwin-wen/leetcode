// clang-format off
// ============================================================================
// 3394. 判断网格图能否被切割成块 - 方法一：坐标投影 + 扫描线
// 【题目描述】
// 给你一个整数 n 表示一个 n x n 的网格图，坐标原点是这个网格图的左下角。同时给你一个二维坐标数组 rectangles ，其中 rectangles[i] 的格式为 [start_x, start_y, end_x, end_y] ，表示网格图中的一个矩形。每个矩形定义如下：
//
// - (start_x, start_y)：矩形的左下角。
//
// - (end_x, end_y)：矩形的右上角。
//
// 注意 ，矩形相互之间不会重叠。你的任务是判断是否能找到两条 要么都垂直要么都水平 的 两条切割线 ，满足：
//
// - 切割得到的三个部分分别都 至少 包含一个矩形。
//
// - 每个矩形都 恰好仅 属于一个切割得到的部分。
//
// 如果可以得到这样的切割，请你返回 true ，否则返回 false 。
//
// 示例 1：
//
// 输入：n = 5, rectangles = [[1,0,5,2],[0,2,2,4],[3,2,5,3],[0,4,4,5]]
//
// 输出：true
//
// 解释：
//
// [图示见题面]
//
// 网格图如上所示，我们可以在 y = 2 和 y = 4 处进行水平切割，所以返回 true 。
//
// 示例 2：
//
// 输入：n = 4, rectangles = [[0,0,1,1],[2,0,3,4],[0,2,2,3],[3,0,4,3]]
//
// 输出：true
//
// 解释：
//
// [图示见题面]
//
// 我们可以在 x = 2 和 x = 3 处进行竖直切割，所以返回 true 。
//
// 示例 3：
//
// 输入：n = 4, rectangles = [[0,2,2,4],[1,0,3,2],[2,2,3,4],[3,0,4,2],[3,2,4,4]]
//
// 输出：false
//
// 解释：
//
// 我们无法进行任何两条水平或者两条竖直切割并且满足题目要求，所以返回 false 。
//
// 提示：
//
// - 3 <= n <= 10^9
//
// - 3 <= rectangles.length <= 10^5
//
// - 0 <= rectangles[i][0] < rectangles[i][2] <= n
//
// - 0 <= rectangles[i][1] < rectangles[i][3] <= n
//
// - 矩形之间两两不会有重叠。
//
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