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

public class Solution {
    public int NumBusesToDestination(int[][] routes, int source, int target) {
        if (source == target) {
            return 0;
        }

        // Use Dictionary to map stops to bus routes
        // 建立每个站点对应的公交线路集合映射
        var g = new Dictionary<int, List<int>>();
        for (int i = 0; i < routes.Length; i++) {
            foreach (int stop in routes[i]) {
                if (!g.ContainsKey(stop)) {
                    g[stop] = new List<int>();
                }
                g[stop].Add(i);
            }
        }

        // If source or target is not in the mapping, return -1
        if (!g.ContainsKey(source) || !g.ContainsKey(target)) {
            return -1;
        }

        // Initialize queue and visited sets
        var q = new Queue<int[]>();
        var visBus = new HashSet<int>();
        var visStop = new HashSet<int>();
        // 将起点与乘车数 0 入队并记录已访问站点
        q.Enqueue(new int[] { source, 0 });
        visStop.Add(source);

        // Begin BFS
        while (q.Count > 0) {
            var current = q.Dequeue();
            int stop = current[0], busCount = current[1];

            // If the current stop is the target stop, return the bus count
            if (stop == target) {
                return busCount;
            }

            // Traverse all bus routes passing through the current stop
            // 扩展经过当前站点的每条未乘过的公交车，将沿途新站点入队
            foreach (int bus in g[stop]) {
                if (visBus.Add(bus)) {
                    // Traverse all stops on this bus route
                    foreach (int nextStop in routes[bus]) {
                        if (visStop.Add(nextStop)) {
                            q.Enqueue(new int[] { nextStop, busCount + 1 });
                        }
                    }
                }
            }
        }

        return -1; // If unable to reach the target stop, return -1
    }
}
