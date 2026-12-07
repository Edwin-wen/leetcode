// ============================================================================
// 3165. 不包含相邻元素的子序列的最大和 - 方法一：线段树
//
// 【算法思路】
// 每次单点修改后需要快速求整个数组不包含相邻元素的子序列最大和（类似动态打家劫舍），适合用线段树维护区间 DP 状态。
// 每个线段树节点维护四个状态：s00（不选左端、不选右端）、s01（不选左端、可选右端）、s10（可选左端、不选右端）、s11（可选左端、可选右端）。合并左右子区间时，保证左子区间右端点与右子区间左端点不同时被选即可 O(1) pushup。每次单点修改后取根节点 s11 累加并取模。
//
// 【图示推演】
// 示例：nums = [3, 5, 9], queries = [[1, -2], [0, -3]]
//   叶子初始化：s11 = max(0, v)，其余 s00 = s01 = s10 = 0
//   查询 1：nums[1] = -2 -> 数组 [3, -2, 9]
//     左半 [3, -2]：s10 = 3, s11 = 3；右半 [9]：s11 = 9
//     合并根节点 s11 = max(left.s10 + right.s11, left.s11 + right.s01) = max(3+9, 3+0) = 12
//   查询 2：nums[0] = -3 -> 数组 [-3, -2, 9] -> 根节点 s11 = 9
//   累计答案 = (12 + 9) % (10^9+7) = 21
//
// 【复杂度分析】
// 时间复杂度：O((n + q) log n)，建树初始化 O(n log n)，每次单点修改与查询 O(log n)。
// 空间复杂度：O(n)，线段树节点数组大小约为 4n。
// ============================================================================

class Node {
    s00 = 0;
    s01 = 0;
    s10 = 0;
    s11 = 0;

    constructor(
        public l: number,
        public r: number,
    ) {}
}

class SegmentTree {
    tr: Node[];

    constructor(n: number) {
        this.tr = Array(n * 4);
        this.build(1, 1, n);
    }

    build(u: number, l: number, r: number) {
        this.tr[u] = new Node(l, r);
        if (l === r) {
            return;
        }
        const mid = (l + r) >> 1;
        this.build(u << 1, l, mid);
        this.build((u << 1) | 1, mid + 1, r);
    }

    query(u: number, l: number, r: number): number {
        if (this.tr[u].l >= l && this.tr[u].r <= r) {
            return this.tr[u].s11;
        }
        const mid = (this.tr[u].l + this.tr[u].r) >> 1;
        let ans = 0;
        if (r <= mid) {
            ans = this.query(u << 1, l, r);
        }
        if (l > mid) {
            ans = Math.max(ans, this.query((u << 1) | 1, l, r));
        }
        return ans;
    }

    pushup(u: number) {
        const left = this.tr[u << 1];
        const right = this.tr[(u << 1) | 1];
        // 合并左右子树状态，确保跨区间相邻位置不同时选取
        this.tr[u].s00 = Math.max(left.s00 + right.s10, left.s01 + right.s00);
        this.tr[u].s01 = Math.max(left.s00 + right.s11, left.s01 + right.s01);
        this.tr[u].s10 = Math.max(left.s10 + right.s10, left.s11 + right.s00);
        this.tr[u].s11 = Math.max(left.s10 + right.s11, left.s11 + right.s01);
    }

    modify(u: number, x: number, v: number) {
        if (this.tr[u].l === this.tr[u].r) {
            // 叶子节点更新 s11 = max(0, v)
            this.tr[u].s11 = Math.max(0, v);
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
}

function maximumSumSubsequence(nums: number[], queries: number[][]): number {
    const n = nums.length;
    const tree = new SegmentTree(n);
    for (let i = 0; i < n; i++) {
        tree.modify(1, i + 1, nums[i]);
    }
    let ans = 0;
    const mod = 1e9 + 7;
    for (const [i, x] of queries) {
        // 执行单点修改并将整段最大和累加取模
        tree.modify(1, i + 1, x);
        ans = (ans + tree.query(1, 1, n)) % mod;
    }
    return ans;
}
