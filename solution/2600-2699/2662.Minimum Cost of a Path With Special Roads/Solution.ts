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
