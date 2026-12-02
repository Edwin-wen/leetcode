// ============================================================================
// 815. 公交路线 - 方法一：BFS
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

function numBusesToDestination(routes: number[][], source: number, target: number): number {
    if (source === target) {
        return 0;
    }

    // 建立站点到公交线路编号的映射 Map
    const g: Map<number, number[]> = new Map();
    for (let i = 0; i < routes.length; i++) {
        for (const stop of routes[i]) {
            if (!g.has(stop)) {
                g.set(stop, []);
            }
            g.get(stop)!.push(i);
        }
    }

    if (!g.has(source) || !g.has(target)) {
        return -1;
    }

    // 初始化队列和线路、站点两个去重 Set
    const q: [number, number][] = [[source, 0]];
    const visBus: Set<number> = new Set();
    const visStop: Set<number> = new Set([source]);

    for (const [stop, busCount] of q) {
        if (stop === target) {
            return busCount;
        }
        // 按线路展开未访问站点，保证每条线路至多遍历一次
        for (const bus of g.get(stop)!) {
            if (!visBus.has(bus)) {
                visBus.add(bus);
                for (const nextStop of routes[bus]) {
                    if (!visStop.has(nextStop)) {
                        visStop.add(nextStop);
                        q.push([nextStop, busCount + 1]);
                    }
                }
            }
        }
    }
    return -1;
}
