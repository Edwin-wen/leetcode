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
//
// 【语言实现说明】
// TypeScript 标准库无内置优先队列，本实现内置了二叉小根堆 Heap 支持 Dijkstra 算法。
// ============================================================================

function minimumCost(start: number[], target: number[], specialRoads: number[][]): number {
    const dist = (x1: number, y1: number, x2: number, y2: number): number => {
        return Math.abs(x1 - x2) + Math.abs(y1 - y2);
    };
    // 使用手写小根堆按累计代价 d 升序扩展状态
    const q = new Heap<[number, number, number]>((a, b) => a[0] - b[0]);
    q.push([0, start[0], start[1]]);
    const n = 1000000;
    const vis: Set<number> = new Set();
    let ans = 1 << 30;
    while (q.size()) {
        const [d, x, y] = q.pop();
        const k = x * n + y;
        if (vis.has(k)) {
            continue;
        }
        vis.add(k);
        // 尝试从当前点直达终点更新最小代价
        ans = Math.min(ans, d + dist(x, y, target[0], target[1]));
        for (const [x1, y1, x2, y2, cost] of specialRoads) {
            // 枚举每条特殊路径，将到达出口的状态压入堆中
            q.push([d + dist(x, y, x1, y1) + cost, x2, y2]);
        }
    }
    return ans;
}

type Compare<T> = (lhs: T, rhs: T) => number;

class Heap<T = number> {
    data: Array<T | null>;
    lt: (i: number, j: number) => boolean;
    constructor();
    constructor(data: T[]);
    constructor(compare: Compare<T>);
    constructor(data: T[], compare: Compare<T>);
    constructor(data: T[] | Compare<T>, compare?: (lhs: T, rhs: T) => number);
    constructor(
        data: T[] | Compare<T> = [],
        compare: Compare<T> = (lhs: T, rhs: T) => (lhs < rhs ? -1 : lhs > rhs ? 1 : 0),
    ) {
        if (typeof data === 'function') {
            compare = data;
            data = [];
        }
        this.data = [null, ...data];
        this.lt = (i, j) => compare(this.data[i]!, this.data[j]!) < 0;
        for (let i = this.size(); i > 0; i--) this.heapify(i);
    }

    size(): number {
        return this.data.length - 1;
    }

    push(v: T): void {
        this.data.push(v);
        let i = this.size();
        while (i >> 1 !== 0 && this.lt(i, i >> 1)) this.swap(i, (i >>= 1));
    }

    pop(): T {
        this.swap(1, this.size());
        const top = this.data.pop();
        this.heapify(1);
        return top!;
    }

    top(): T {
        return this.data[1]!;
    }
    heapify(i: number): void {
        while (true) {
            let min = i;
            const [l, r, n] = [i * 2, i * 2 + 1, this.data.length];
            if (l < n && this.lt(l, min)) min = l;
            if (r < n && this.lt(r, min)) min = r;
            if (min !== i) {
                this.swap(i, min);
                i = min;
            } else break;
        }
    }

    clear(): void {
        this.data = [null];
    }

    private swap(i: number, j: number): void {
        const d = this.data;
        [d[i], d[j]] = [d[j], d[i]];
    }
}
