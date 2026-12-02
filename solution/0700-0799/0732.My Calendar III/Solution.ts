// ============================================================================
// 732. 我的日程安排表 III - 方法一：动态开点线段树
//
// 【算法思路】
// 由于时间坐标范围达到 [0, 10^9]，使用动态开点线段树在 [1, 10^9 + 1] 上维护区间最大覆盖次数 v 与懒标记 add。
// 每次调用 book(start, end) 都会接受该预订，把半开区间 [start, end) 映射为闭区间 [start + 1, end] 并执行区间加 1。
// 修改完成后直接查询整棵线段树根节点覆盖范围 [1, 10^9 + 1] 的最大值，即为当前全局最大 k 次预订。
//
// 【图示推演】
// 根节点 [1, 1e9+1] (v=0)
// 1. book(10, 20) -> [11, 20] += 1 -> 全局 max = 1
// 2. book(50, 60) -> [51, 60] += 1 -> 全局 max = 1
// 3. book(10, 40) -> [11, 40] += 1 -> [11, 20] 升至 2 -> 全局 max = 2
// 4. book(5, 15)  -> [6, 15]  += 1 -> [11, 15] 升至 3 -> 全局 max = 3
//
// 【复杂度分析】
// 时间复杂度 O(n log U)，空间复杂度 O(n log U)，其中 n 为调用次数，U = 10^9。
// ============================================================================

class Node {
    left: Node | null = null;
    right: Node | null = null;
    l: number;
    r: number;
    mid: number;
    v: number = 0;
    add: number = 0;

    constructor(l: number, r: number) {
        this.l = l;
        this.r = r;
        this.mid = (l + r) >> 1;
    }
}

class SegmentTree {
    private root: Node = new Node(1, 1e9 + 1);

    constructor() {}

    modify(l: number, r: number, v: number, node: Node = this.root): void {
        if (l > r) {
            return;
        }
        // 若节点区间完全在 [l, r] 内，直接累加 v 与懒标记 add
        if (node.l >= l && node.r <= r) {
            node.v += v;
            node.add += v;
            return;
        }
        this.pushdown(node);
        if (l <= node.mid) {
            this.modify(l, r, v, node.left!);
        }
        if (r > node.mid) {
            this.modify(l, r, v, node.right!);
        }
        this.pushup(node);
    }

    query(l: number, r: number, node: Node = this.root): number {
        if (l > r) {
            return 0;
        }
        if (node.l >= l && node.r <= r) {
            return node.v;
        }
        this.pushdown(node);
        let v = 0;
        if (l <= node.mid) {
            v = Math.max(v, this.query(l, r, node.left!));
        }
        if (r > node.mid) {
            v = Math.max(v, this.query(l, r, node.right!));
        }
        return v;
    }

    private pushup(node: Node): void {
        node.v = Math.max(node.left!.v, node.right!.v);
    }

    // 动态创建左右儿子并下传懒标记以确保查询与回溯正确
    private pushdown(node: Node): void {
        if (node.left === null) {
            node.left = new Node(node.l, node.mid);
        }
        if (node.right === null) {
            node.right = new Node(node.mid + 1, node.r);
        }
        if (node.add !== 0) {
            const left = node.left!;
            const right = node.right!;
            left.add += node.add;
            right.add += node.add;
            left.v += node.add;
            right.v += node.add;
            node.add = 0;
        }
    }
}

class MyCalendarThree {
    private tree: SegmentTree;

    constructor() {
        this.tree = new SegmentTree();
    }

    book(start: number, end: number): number {
        // 在闭区间 [start + 1, end] 上加 1，并查询整个值域的最大重叠数
        this.tree.modify(start + 1, end, 1);
        return this.tree.query(1, 1e9 + 1);
    }
}

/**
 * Your MyCalendarThree object will be instantiated and called as such:
 * var obj = new MyCalendarThree()
 * var param_1 = obj.book(startTime, endTime)
 */
