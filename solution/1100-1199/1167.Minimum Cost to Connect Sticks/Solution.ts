// ============================================================================
// 1167. 连接木棍的最低费用 - 方法一：贪心 + 优先队列（小根堆）
// 【题目描述】
// 你有一些长度为正整数的木棍。这些长度以数组 sticks 的形式给出， sticks[i] 是第 i 个木棍的长度。
//
// 你可以通过支付 x + y 的成本将任意两个长度为 x 和 y 的木棍连接成一个木棍。你必须连接所有的木棍，直到剩下一个木棍。
//
// 返回以这种方式将所有给定的木棍连接成一个木棍的 最小成本 。
//
// 示例 1：
//
// 输入：sticks = [2,4,3]
// 输出：14
// 解释：从 sticks = [2,4,3] 开始。
// 1. 连接 2 和 3 ，费用为 2 + 3 = 5 。现在 sticks = [5,4]
// 2. 连接 5 和 4 ，费用为 5 + 4 = 9 。现在 sticks = [9]
// 所有木棍已经连成一根，总费用 5 + 9 = 14
//
// 示例 2：
//
// 输入：sticks = [1,8,3,5]
// 输出：30
// 解释：从 sticks = [1,8,3,5] 开始。
// 1. 连接 1 和 3 ，费用为 1 + 3 = 4 。现在 sticks = [4,8,5]
// 2. 连接 4 和 5 ，费用为 4 + 5 = 9 。现在 sticks = [9,8]
// 3. 连接 9 和 8 ，费用为 9 + 8 = 17 。现在 sticks = [17]
// 所有木棍已经连成一根，总费用 4 + 9 + 17 = 30
//
// 示例 3：
//
// 输入：sticks = [5]
// 输出：0
// 解释：只有一根木棍，不必再连接。总费用 0
//
// 提示：
//
// - 1 <= sticks.length <= 10^4
//
// - 1 <= sticks[i] <= 10^4
//
// 【算法思路】
// 越早被合并的木棍，其长度在后续合并中会被重复累加越多次（哈夫曼树思想）。因此贪心策略是每次选取当前最短的两根木棍合并。
// 将所有木棍放入小根堆，循环弹出最小的两根 x、y，将合并费用 x + y 累加到答案并将新木棍 x + y 压回堆中，直到堆中仅剩一根木棍。
// 【图示推演】
// 以 sticks = [2, 4, 3] 为例，小根堆初始为 [2, 3, 4]：
//   1. 弹出 2 和 3，费用 +5，压入 5 -> 堆为 [4, 5]
//   2. 弹出 4 和 5，费用 +9，压入 9 -> 堆为 [9]（仅剩 1 根，结束）
// 总最低费用 = 5 + 9 = 14。
// 【复杂度分析】
// 时间复杂度：O(n log n)，共进行 n - 1 次合并，每次堆操作 O(log n)；空间复杂度：O(n)。
// ============================================================================

function connectSticks(sticks: number[]): number {
    // 用自定义小根堆维护所有木棍长度
    const pq = new Heap(sticks);
    let ans = 0;
    // 当剩余木棍数大于 1 时，贪心取出最短两根合并
    while (pq.size() > 1) {
        const x = pq.pop();
        const y = pq.pop();
        ans += x + y;
        // 将合并后的新木棍重新压入小根堆
        pq.push(x + y);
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
