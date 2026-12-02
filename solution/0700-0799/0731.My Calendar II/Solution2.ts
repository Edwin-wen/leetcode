// ============================================================================
// 731. 我的日程安排表 II - 方法二：动态开点线段树
//
// 【算法思路】
// 时间坐标可达 10^9，采用动态开点线段树在值域 [1, 10^9 + 1] 上维护区间最大重叠次数 v 与懒标记 add。
// 为避免坐标 0 的边界问题，将半开区间 [startTime, endTime) 整体右移 1 映射为闭区间 [startTime + 1, endTime]。
// 预订前先 query 该区间最大值，若 >= 2 则再加 1 会三重重叠，直接返回 false；否则执行区间加 1。
//
// 【图示推演】
// 根节点 [1, 1e9+1] (v=0, add=0)
// book(10, 20) -> 查 [11, 20] 最大值 0 < 2 -> 修改 [11, 20] += 1
// book(10, 40) -> 查 [11, 40] 最大值 1 < 2 -> 修改 [11, 40] += 1 ([11,20] 变为 2)
// book(5, 15)  -> 查 [6, 15] 与 [11, 15] 重叠得最大值 2 >= 2 -> 拒绝返回 false
//
// 【复杂度分析】
// 时间复杂度 O(n log U)，空间复杂度 O(n log U)，其中 n 为预订次数，U = 10^9。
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

    modify(l: number, r: number, v: number, node: Node | null = this.root): void {
        if (l > r || !node) {
            return;
        }
        // 若当前节点范围被完全覆盖，直接更新最大值 v 和懒标记 add
        if (node.l >= l && node.r <= r) {
            node.v += v;
            node.add += v;
            return;
        }
        this.pushdown(node);
        if (l <= node.mid) {
            this.modify(l, r, v, node.left);
        }
        if (r > node.mid) {
            this.modify(l, r, v, node.right);
        }
        this.pushup(node);
    }

    query(l: number, r: number, node: Node | null = this.root): number {
        if (l > r || !node) {
            return 0;
        }
        if (node.l >= l && node.r <= r) {
            return node.v;
        }
        this.pushdown(node);
        let v = 0;
        if (l <= node.mid) {
            v = Math.max(v, this.query(l, r, node.left));
        }
        if (r > node.mid) {
            v = Math.max(v, this.query(l, r, node.right));
        }
        return v;
    }

    private pushup(node: Node): void {
        if (node.left && node.right) {
            node.v = Math.max(node.left.v, node.right.v);
        }
    }

    // 动态生成缺失的子节点，并把累积懒标记下传至左右孩子
    private pushdown(node: Node): void {
        if (!node.left) {
            node.left = new Node(node.l, node.mid);
        }
        if (!node.right) {
            node.right = new Node(node.mid + 1, node.r);
        }
        if (node.add) {
            let left = node.left;
            let right = node.right;
            left.add += node.add;
            right.add += node.add;
            left.v += node.add;
            right.v += node.add;
            node.add = 0;
        }
    }
}

class MyCalendarTwo {
    private tree: SegmentTree = new SegmentTree();

    constructor() {}

    book(startTime: number, endTime: number): boolean {
        // 先查询区间 [startTime + 1, endTime] 的历史峰值，达到 2 则不可预订
        if (this.tree.query(startTime + 1, endTime) >= 2) {
            return false;
        }
        this.tree.modify(startTime + 1, endTime, 1);
        return true;
    }
}

/**
 * Your MyCalendarTwo object will be instantiated and called as such:
 * var obj = new MyCalendarTwo()
 * var param_1 = obj.book(startTime,endTime)
 */
