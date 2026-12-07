// clang-format off
// ============================================================================
// 2662. 前往目标的最小代价 - 方法一：Dijkstra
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