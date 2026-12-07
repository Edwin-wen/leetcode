// clang-format off
// ============================================================================
// 815. 公交路线 - 方法一：BFS
// 【题目描述】
// 给你一个数组 routes ，表示一系列公交线路，其中每个 routes[i] 表示一条公交线路，第 i 辆公交车将会在上面循环行驶。
//
// - 例如，路线 routes[0] = [1, 5, 7] 表示第 0 辆公交车会一直按序列 1 -> 5 -> 7 -> 1 -> 5 -> 7 -> 1 -> ... 这样的车站路线行驶。
//
// 现在从 source 车站出发（初始时不在公交车上），要前往 target 车站。 期间仅可乘坐公交车。
//
// 求出 最少乘坐的公交车数量 。如果不可能到达终点车站，返回 -1 。
//
// 示例 1：
//
// 输入：routes = [[1,2,7],[3,6,7]], source = 1, target = 6
// 输出：2
// 解释：最优策略是先乘坐第一辆公交车到达车站 7 , 然后换乘第二辆公交车到车站 6 。
//
// 示例 2：
//
// 输入：routes = [[7,12],[4,5,15],[6],[15,19],[9,12,13]], source = 15, target = 12
// 输出：-1
//
// 提示：
//
// - 1 .
//
// - 1
//
// - routes[i] 中的所有值 互不相同
//
// - sum(routes[i].length)
//
// - 0
//
// - 0
//
// 【算法思路】
// 求从 source 到 target 的最少乘坐公交车数，同一辆公交车内的任意两站之间只需乘车 1 次，因此应按「换乘公交次数」作为 BFS 层级扩展。
// 先建立站点到经过它的所有公交线路索引的倒排哈希表 g；若 source == target 直接返回 0，若起终点任一不在 g 中则返回 -1。
// 使用队列按 (当前站点, 已乘车数) 进行 BFS，并分别维护已访问公交线路集合 visBus 与已访问站点集合 visStop，确保每条线路与每个站点至多扩展一次。
// 【图示推演】
// 示例：routes = [[1,2,7], [3,6,7]], source = 1, target = 6
//   倒排表 g: 1->[0], 2->[0], 7->[0,1], 3->[1], 6->[1]
//   起点入队: (1, 0)
//   第 1 轮乘 0 号车 -> 站 2(1), 站 7(1) 入队
//   第 2 轮从站 7 乘 1 号车 -> 站 3(2), 站 6(2) -> 命中 target=6, 返回 2
// 【复杂度分析】
// 时间复杂度：O(L)，其中 L 为所有公交线路站点总数，每条线路和每个站点最多访问一次。
// 空间复杂度：O(L)，用于存储站点到线路映射表及 BFS 队列与去重集合。
// ============================================================================
// clang-format on

class Solution {
public:
    int numBusesToDestination(vector<vector<int>>& routes, int source, int target) {
        if (source == target) {
            return 0;
        }

        // 构建站点到公交线路下标列表的倒排映射 g
        unordered_map<int, vector<int>> g;
        for (int i = 0; i < routes.size(); i++) {
            for (int stop : routes[i]) {
                g[stop].push_back(i);
            }
        }

        if (!g.contains(source) || !g.contains(target)) {
            return -1;
        }

        queue<pair<int, int>> q;
        unordered_set<int> visBus;
        unordered_set<int> visStop;
        // 起点入队（乘车次数 0）并标记起点已访问
        q.push({source, 0});
        visStop.insert(source);

        while (!q.empty()) {
            auto [stop, busCount] = q.front();
            q.pop();

            if (stop == target) {
                return busCount;
            }

            // 枚举经过当前站点的未访问公交线路，将该线路所有未访问站点以 busCount+1 入队
            for (int bus : g[stop]) {
                if (!visBus.contains(bus)) {
                    visBus.insert(bus);
                    for (int nextStop : routes[bus]) {
                        if (!visStop.contains(nextStop)) {
                            visStop.insert(nextStop);
                            q.push({nextStop, busCount + 1});
                        }
                    }
                }
            }
        }

        return -1;
    }
};
