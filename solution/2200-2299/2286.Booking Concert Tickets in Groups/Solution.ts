// ============================================================================
// 2286. 以组为单位订音乐会的门票 - 方法一：线段树
//
// 【算法思路】
// 用线段树维护所有排（1-based 编号 1..n）的剩余座位数，每个节点记录区间剩余座位总和 s 与单排最大剩余座位数 mx。
// gather(k, maxRow)：通过 queryIdx 在 [1, maxRow+1] 上二分查找最左侧满足 mx >= k 的排号 i；若找到，则该排起始座位为 m - s，并将该排剩余座位数更新为 s - k。
// scatter(k, maxRow)：先用 querySum 检查 [1, maxRow+1] 总剩余座位是否不少于 k；若足够，则用 queryIdx 找到首个还有空座的排 i，从第 i 排起依次扣减空座直至凑满 k 个。
//
// 【图示推演】
// 以 n = 2, m = 5 为例（初始每排剩余 [5, 5]）：
//   gather(4, 0) -> 第 1 排剩余 5>=4 -> 分配 [0, 0]，剩余变为 [1, 5]
//   gather(2, 0) -> 第 1 排剩余 1<2  -> 无解，返回 []
//   scatter(5, 1)-> 总剩余 6>=5 -> 第 1 排扣 1 变 0，第 2 排扣 4 变 1 -> 返回 true
//
// 【复杂度分析】
// 时间复杂度：建树 O(n)；gather 单次 O(log n)；scatter 均摊 O(log n)（每排最多被清空一次）。
// 空间复杂度：O(n)，线段树数组占用 4n 空间。
// ============================================================================

class Node {
    l: number;
    r: number;
    mx: number;
    s: number;

    constructor() {
        this.l = 0;
        this.r = 0;
        this.mx = 0;
        this.s = 0;
    }
}

class SegmentTree {
    private tr: Node[];
    private m: number;

    constructor(n: number, m: number) {
        this.m = m;
        this.tr = Array.from({ length: n << 2 }, () => new Node());
        this.build(1, 1, n);
    }

    private build(u: number, l: number, r: number): void {
        this.tr[u].l = l;
        this.tr[u].r = r;
        if (l === r) {
            this.tr[u].s = this.m;
            this.tr[u].mx = this.m;
            return;
        }
        const mid = (l + r) >> 1;
        this.build(u << 1, l, mid);
        this.build((u << 1) | 1, mid + 1, r);
        this.pushup(u);
    }

    public modify(u: number, x: number, v: number): void {
        if (this.tr[u].l === x && this.tr[u].r === x) {
            this.tr[u].s = v;
            this.tr[u].mx = v;
            return;
        }
        const mid = (this.tr[u].l + this.tr[u].r) >> 1;
        if (x <= mid) {
            this.modify(u << 1, x, v);
        } else {
            this.modify((u << 1) | 1, x, v);
        }
        this.pushup(u);
    }

    public querySum(u: number, l: number, r: number): number {
        if (this.tr[u].l >= l && this.tr[u].r <= r) {
            return this.tr[u].s;
        }
        const mid = (this.tr[u].l + this.tr[u].r) >> 1;
        let v = 0;
        if (l <= mid) {
            v += this.querySum(u << 1, l, r);
        }
        if (r > mid) {
            v += this.querySum((u << 1) | 1, l, r);
        }
        return v;
    }

    public queryIdx(u: number, l: number, r: number, k: number): number {
        if (this.tr[u].mx < k) {
            return 0;
        }
        if (this.tr[u].l === this.tr[u].r) {
            return this.tr[u].l;
        }
        const mid = (this.tr[u].l + this.tr[u].r) >> 1;
        // 优先在左子树查找满足剩余座位 >= k 的最小排号
        if (this.tr[u << 1].mx >= k) {
            return this.queryIdx(u << 1, l, r, k);
        }
        if (r > mid) {
            return this.queryIdx((u << 1) | 1, l, r, k);
        }
        return 0;
    }

    private pushup(u: number): void {
        this.tr[u].s = this.tr[u << 1].s + this.tr[(u << 1) | 1].s;
        this.tr[u].mx = Math.max(this.tr[u << 1].mx, this.tr[(u << 1) | 1].mx);
    }
}

class BookMyShow {
    private n: number;
    private m: number;
    private tree: SegmentTree;

    constructor(n: number, m: number) {
        this.n = n;
        this.m = m;
        this.tree = new SegmentTree(n, m);
    }

    public gather(k: number, maxRow: number): number[] {
        ++maxRow;
        // 在线段树上查找 [1, maxRow] 中首个剩余座位 >= k 的排
        const i = this.tree.queryIdx(1, 1, maxRow, k);
        if (i === 0) {
            return [];
        }
        const s = this.tree.querySum(1, i, i);
        this.tree.modify(1, i, s - k);
        return [i - 1, this.m - s];
    }

    public scatter(k: number, maxRow: number): boolean {
        ++maxRow;
        // 先判断前 maxRow 排的总剩余座位数是否足够分配 k 人
        if (this.tree.querySum(1, 1, maxRow) < k) {
            return false;
        }
        let i = this.tree.queryIdx(1, 1, maxRow, 1);
        for (let j = i; j <= this.n; ++j) {
            const s = this.tree.querySum(1, j, j);
            if (s >= k) {
                this.tree.modify(1, j, s - k);
                return true;
            }
            k -= s;
            this.tree.modify(1, j, 0);
        }
        return true;
    }
}
