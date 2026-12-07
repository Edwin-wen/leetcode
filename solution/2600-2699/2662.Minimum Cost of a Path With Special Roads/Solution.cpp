// clang-format off
// ============================================================================
// 2662. 前往目标的最小代价 - 方法一：Dijkstra
// 【题目描述】
// 给你一个数组 start ，其中 start = [startX, startY] 表示你的初始位置位于二维空间上的 (startX, startY) 。另给你一个数组 target ，其中 target = [targetX, targetY] 表示你的目标位置 (targetX, targetY) 。
//
// 从位置 (x1, y1) 到空间中任一其他位置 (x2, y2) 的 代价 是 |x2 - x1| + |y2 - y1| 。
//
// 给你一个二维数组 specialRoads ，表示空间中存在的一些 特殊路径。其中 specialRoads[i] = [x1_i, y1_i, x2_i, y2_i, cost_i] 表示第 i 条特殊路径可以从 (x1_i, y1_i) 到 (x2_i, y2_i) ，但成本等于 cost_i 。你可以使用每条特殊路径任意次数。
//
// 返回从 (startX, startY) 到 (targetX, targetY) 所需的 最小 代价。
//
// 示例 1：
//
// 输入：start = [1,1], target = [4,5], specialRoads = [[1,2,3,3,2],[3,4,4,5,1]]
//
// 输出：5
//
// 解释：
//
// - (1,1) 到 (1,2) 花费为 |1 - 1| + |2 - 1| = 1。
//
// - (1,2) 到 (3,3)。使用 specialRoads[0] 花费为 2。
//
// - (3,3) 到 (3,4) 花费为 |3 - 3| + |4 - 3| = 1。
//
// - (3,4) 到 (4,5)。使用 specialRoads[1] 花费为 1。
//
// 所以总花费是 1 + 2 + 1 + 1 = 5。
//
// 示例 2：
//
// 输入：start = [3,2], target = [5,7], specialRoads = [[5,7,3,2,1],[3,2,3,4,4],[3,3,5,5,5],[3,4,5,6,6]]
//
// 输出：7
//
// 解释：
//
// 不使用任何特殊路径，直接从开始到结束位置是最优的，花费为 |5 - 3| + |7 - 2| = 7。
//
// 注意 specialRoads[0] 直接从 (5,7) 到 (3,2)。
//
// 示例 3：
//
// 输入：start = [1,1], target = [10,4], specialRoads = [[4,2,1,1,3],[1,2,7,4,4],[10,3,6,1,2],[6,1,1,2,3]]
//
// 输出：8
//
// 解释：
//
// - (1,1) 到 (1,2) 花费为 |1 - 1| + |2 - 1| = 1。
//
// - (1,2) 到 (7,4)。使用 specialRoads[1] 花费为 4。
//
// - (7,4) 到 (10,4) 花费为 |10 - 7| + |4 - 4| = 3。
//
// 提示：
//
// - start.length == target.length == 2
//
// - 1 <= startX <= targetX <= 10^5
//
// - 1 <= startY <= targetY <= 10^5
//
// - 1 <= specialRoads.length <= 200
//
// - specialRoads[i].length == 5
//
// - startX <= x1_i, x2_i <= targetX
//
// - startY <= y1_i, y2_i <= targetY
//
// - 1 <= cost_i <= 10^5
//
// 【算法思路】
// 最优路径只会在起点、终点以及各条特殊路径的端点之间转移，因此可以把这些关键点看作图节点，使用 Dijkstra 算法求最短路。
// 小根堆 pq 维护三元组 (d, x, y)，表示到达 (x, y) 的当前最小代价 d，初始将 (0, startX, startY) 入堆。
// 每次弹出最小代价状态 (d, x, y) 并用集合 vis 去重：先尝试直接按曼哈顿距离走到终点更新答案 ans，再枚举每条特殊路径 (x1,y1)->(x2,y2)，以代价 d + dist(x,y,x1,y1) + cost 压入出口 (x2, y2)。
// 【图示推演】
// start=(1,1), target=(4,5), roads=[(1,2)->(3,3) cost 2, (3,4)->(4,5) cost 1]：
//   出堆 (0, 1, 1): 直达终点 ans=7；入堆 (0+1+2=3, 3, 3) 等
//   出堆 (3, 3, 3): 直达终点 ans=6；经第 2 条路入堆 (3+1+1=5, 4, 5)
//   出堆 (5, 4, 5): 直达终点 ans=min(6, 5+0)=5 -> 返回 5
// 【复杂度分析】
// 时间复杂度：O(k^2 log k)，其中 k 为特殊路径数量。
// 空间复杂度：O(k^2)，优先队列中最多压入 O(k^2) 条转移边。
// ============================================================================
// clang-format on

class Solution {
public:
    int minimumCost(vector<int>& start, vector<int>& target, vector<vector<int>>& specialRoads) {
        auto dist = [](int x1, int y1, int x2, int y2) {
            return abs(x1 - x2) + abs(y1 - y2);
        };
        int ans = 1 << 30;
        int n = 1e6;
        // 小根堆按当前累计代价 d 排序执行 Dijkstra
        priority_queue<tuple<int, int, int>, vector<tuple<int, int, int>>, greater<tuple<int, int, int>>> pq;
        pq.push({0, start[0], start[1]});
        unordered_set<long long> vis;
        while (!pq.empty()) {
            auto [d, x, y] = pq.top();
            pq.pop();
            long long k = 1LL * x * n + y;
            if (vis.count(k)) {
                continue;
            }
            vis.insert(k);
            // 尝试从当前点 (x, y) 直接走曼哈顿距离到达终点更新答案
            ans = min(ans, d + dist(x, y, target[0], target[1]));
            for (auto& r : specialRoads) {
                int x1 = r[0], y1 = r[1], x2 = r[2], y2 = r[3], cost = r[4];
                // 枚举每条特殊路径，先走到入口再以 cost 到达出口并入堆
                pq.push({d + dist(x, y, x1, y1) + cost, x2, y2});
            }
        }
        return ans;
    }
};