// ============================================================================
// 1263. 推箱子 - 方法一：双端队列 + 0-1 BFS
//
// 【题目描述】
// 「推箱子」是一款风靡全球的益智小游戏，玩家需要将箱子推到仓库中的目标位置。
//
// 游戏地图用大小为 m x n 的网格 grid 表示，其中每个元素可以是墙、地板或者是箱子。
//
// 现在你将作为玩家参与游戏，按规则将箱子 'B' 移动到目标位置 'T' ：
//
// - 玩家用字符 'S' 表示，只要他在地板上，就可以在网格中向上、下、左、右四个方向移动。
//
// - 地板用字符 '.' 表示，意味着可以自由行走。
//
// - 墙用字符 '#' 表示，意味着障碍物，不能通行。
//
// - 箱子仅有一个，用字符 'B' 表示。相应地，网格上有一个目标位置 'T'。
//
// - 玩家需要站在箱子旁边，然后沿着箱子的方向进行移动，此时箱子会被移动到相邻的地板单元格。记作一次「推动」。
//
// - 玩家无法越过箱子。
//
// 返回将箱子推到目标位置的最小 推动 次数，如果无法做到，请返回 -1。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：grid = [["#","#","#","#","#","#"],
// ["#","T","#","#","#","#"],
// ["#",".",".","B",".","#"],
// ["#",".","#","#",".","#"],
// ["#",".",".",".","S","#"],
// ["#","#","#","#","#","#"]]
// 输出：3
// 解释：我们只需要返回推箱子的次数。
//
// 示例 2：
//
// 输入：grid = [["#","#","#","#","#","#"],
// ["#","T","#","#","#","#"],
// ["#",".",".","B",".","#"],
// ["#","#","#","#",".","#"],
// ["#",".",".",".","S","#"],
// ["#","#","#","#","#","#"]]
// 输出：-1
//
// 示例 3：
//
// 输入：grid = [["#","#","#","#","#","#"],
// ["#","T",".",".","#","#"],
// ["#",".","#","B",".","#"],
// ["#",".",".",".",".","#"],
// ["#",".",".",".","S","#"],
// ["#","#","#","#","#","#"]]
// 输出：5
// 解释：向下、向左、向左、向上再向上。
//
// 提示：
//
// - m == grid.length
//
// - n == grid[i].length
//
// - 1 <= m, n <= 20
//
// - grid 仅包含字符 '.', '#', 'S' , 'T', 以及 'B'。
//
// - grid 中 'S', 'B' 和 'T' 各只能出现一个。
//
// 【算法思路】
// 将 (玩家位置, 箱子位置) 压缩为一维坐标对 (f(si, sj), f(bi, bj)) 作为图中的状态节点，目标是用最少的「推动次数」使箱子到达 'T'。
// 玩家在空地上自由移动不消耗推箱次数（边权为 0），当玩家走入箱子当前格并将箱子沿同方向推进一格时消耗 1 次推动（边权为 1）。
// 采用 0-1 BFS（双端队列）：边权为 0 的新状态压入队头，边权为 1 的新状态压入队尾，配合二维布尔数组 vis 去重，首次出队且箱子位于 'T' 时的推动次数 d 即为最优解。
//
// 【图示推演】
// 初始状态 (S, B, d=0) 入队
// 玩家普通移动 (sx, sy) != (bi, bj): 代价 0 -> (S', B, d) 从队头入队
// 玩家推动箱子 (sx, sy) == (bi, bj) 且 (bx, by) 可达: 代价 1 -> (B, B', d+1) 从队尾入队
// 首次弹出 grid[bi][bj] == 'T' 即返回最少推箱次数 d
//
// 【复杂度分析】
// 时间复杂度：O(m^2 * n^2)，状态总数为 (m * n)^2，每个状态最多入队出队一次。
// 空间复杂度：O(m^2 * n^2)，用于存储访问标记数组 vis 与双端队列。
//
// 【语言实现说明】
// TypeScript 版本手写了基于分块环形缓冲区的双端队列 Deque，以 O(1) 实现 0-1 BFS 的队头插入与队尾插入。
// ============================================================================

function minPushBox(grid: string[][]): number {
    const [m, n] = [grid.length, grid[0].length];
    let [si, sj, bi, bj] = [0, 0, 0, 0];
    for (let i = 0; i < m; ++i) {
        for (let j = 0; j < n; ++j) {
            if (grid[i][j] === 'S') {
                [si, sj] = [i, j];
            } else if (grid[i][j] === 'B') {
                [bi, bj] = [i, j];
            }
        }
    }
    const f = (i: number, j: number): number => i * n + j;
    const check = (i: number, j: number): boolean =>
        i >= 0 && i < m && j >= 0 && j < n && grid[i][j] !== '#';

    const q: Deque<[number, number, number]> = new Deque();
    const vis: boolean[][] = new Array(m * n).fill(0).map(() => new Array(m * n).fill(false));
    q.push([f(si, sj), f(bi, bj), 0]);
    vis[f(si, sj)][f(bi, bj)] = true;
    const dirs: number[] = [-1, 0, 1, 0, -1];
    while (q.size() > 0) {
        const [s, b, d] = q.shift()!;
        const [si, sj] = [Math.floor(s / n), s % n];
        const [bi, bj] = [Math.floor(b / n), b % n];
        // 箱子首次出队位于 'T'，返回最少推动次数 d
        if (grid[bi][bj] === 'T') {
            return d;
        }
        for (let k = 0; k < 4; ++k) {
            const [sx, sy] = [si + dirs[k], sj + dirs[k + 1]];
            if (!check(sx, sy)) {
                continue;
            }
            if (sx === bi && sy === bj) {
                const [bx, by] = [bi + dirs[k], bj + dirs[k + 1]];
                if (!check(bx, by) || vis[f(sx, sy)][f(bx, by)]) {
                    continue;
                }
                vis[f(sx, sy)][f(bx, by)] = true;
                // 推动箱子（边权 1），压入双端队列尾部
                q.push([f(sx, sy), f(bx, by), d + 1]);
            } else if (!vis[f(sx, sy)][f(bi, bj)]) {
                vis[f(sx, sy)][f(bi, bj)] = true;
                // 玩家空走（边权 0），压入双端队列头部
                q.unshift([f(sx, sy), f(bi, bj), d]);
            }
        }
    }
    return -1;
}

class CircularDeque<T> {
    prev: CircularDeque<T> | null;
    next: CircularDeque<T> | null;
    begin: number;
    end: number;
    empty: boolean;
    data: T[];
    constructor(N: number) {
        this.prev = this.next = null;
        this.begin = this.end = 0;
        this.empty = true;
        this.data = Array(N);
    }

    isFull(): boolean {
        return this.end === this.begin && !this.empty;
    }

    isEmpty(): boolean {
        return this.empty;
    }

    push(val: T): boolean {
        if (this.isFull()) return false;
        this.empty = false;
        this.data[this.end] = val;
        this.end = (this.end + 1) % this.data.length;
        return true;
    }

    front(): T | undefined {
        return this.isEmpty() ? undefined : this.data[this.begin];
    }

    back(): T | undefined {
        return this.isEmpty() ? undefined : this.data[this.end - 1];
    }

    pop(): T | undefined {
        if (this.isEmpty()) return undefined;
        const value = this.data[this.end - 1];
        this.end = (this.end - 1) % this.data.length;
        if (this.end < 0) this.end += this.data.length;
        if (this.end === this.begin) this.empty = true;
        return value;
    }

    unshift(val: T): boolean {
        if (this.isFull()) return false;
        this.empty = false;
        this.begin = (this.begin - 1) % this.data.length;
        if (this.begin < 0) this.begin += this.data.length;
        this.data[this.begin] = val;
        return true;
    }

    shift(): T | undefined {
        if (this.isEmpty()) return undefined;
        const value = this.data[this.begin];
        this.begin = (this.begin + 1) % this.data.length;
        if (this.end === this.begin) this.empty = true;
        return value;
    }

    *values(): Generator<T, void, undefined> {
        if (this.isEmpty()) return undefined;
        let i = this.begin;
        do {
            yield this.data[i];
            i = (i + 1) % this.data.length;
        } while (i !== this.end);
    }
}

class Deque<T> {
    head: CircularDeque<T>;
    tail: CircularDeque<T>;
    _size: number;
    constructor(collection: T[] = []) {
        this.head = new CircularDeque<T>(128);
        this.tail = new CircularDeque<T>(128);
        this.tail.empty = this.head.empty = false;
        this.tail.prev = this.head;
        this.head.next = this.tail;
        this._size = 0;
        for (const item of collection) this.push(item);
    }

    size(): number {
        return this._size;
    }

    push(val: T): void {
        let last = this.tail.prev!;
        if (last.isFull()) {
            const inserted = new CircularDeque<T>(128);

            this.tail.prev = inserted;
            inserted.next = this.tail;

            last.next = inserted;
            inserted.prev = last;

            last = inserted;
        }
        last.push(val);
        this._size++;
    }

    back(): T | undefined {
        if (this._size === 0) return;
        return this.tail.prev!.back();
    }

    pop(): T | undefined {
        if (this.head.next === this.tail) return undefined;
        const last = this.tail.prev!;
        const value = last.pop();
        if (last.isEmpty()) {
            this.tail.prev = last.prev;
            last.prev!.next = this.tail;
        }
        this._size--;
        return value;
    }

    unshift(val: T): void {
        let first = this.head.next!;
        if (first.isFull()) {
            const inserted = new CircularDeque<T>(128);

            this.head.next = inserted;
            inserted.prev = this.head;

            inserted.next = first;
            first.prev = inserted;

            first = inserted;
        }
        first.unshift(val);
        this._size++;
    }

    shift(): T | undefined {
        if (this.head.next === this.tail) return undefined;
        const first = this.head.next!;
        const value = first.shift();
        if (first.isEmpty()) {
            this.head.next = first.next;
            first.next!.prev = this.head;
        }
        this._size--;
        return value;
    }

    front(): T | undefined {
        if (this._size === 0) return undefined;
        return this.head.next!.front();
    }

    *values(): Generator<T, void, undefined> {
        let node = this.head.next!;
        while (node !== this.tail) {
            for (const value of node.values()) yield value;
            node = node.next!;
        }
    }
}
