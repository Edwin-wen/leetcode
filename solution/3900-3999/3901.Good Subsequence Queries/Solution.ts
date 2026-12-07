// ============================================================================
// 3901. 好子序列查询 - 方法一：线段树 + GCD
// 【算法思路】
// 只有 p 的倍数才能进入 GCD 恰为 p 的子序列。用线段树维护每个位置的值：若 nums[i] 是 p 的倍数则存 nums[i]，否则存 0（gcd(x, 0) = x），同时维护 p 的倍数个数 cnt。
// 每次单点更新后，若根节点全局 GCD 不等于 p 则无解；若等于 p 且 cnt < n（直接取全部 p 的倍数）或 n > 6（因值域内最多 6 个不同质因子，必可删去 1 个元素仍保持 GCD 为 p）则必有解；仅当 cnt == n 且 n <= 6 时枚举删除一个位置并用线段树查询左右区间 GCD 合并判断。
// 【图示推演】
// 以 nums = [4, 8, 12, 16], p = 2, queries = [[0, 3], [2, 6]] 为例：
//   查询 [0, 3]：nums 变为 [3, 8, 12, 16]，线段树存 [0, 8, 12, 16]，根 GCD = 4 != 2 -> 否
//   查询 [2, 6]：nums 变为 [3, 8, 6, 16]，线段树存 [0, 8, 6, 16]，根 GCD = 2 且 cnt = 3 < 4 -> 是
//   累计满足条件的查询次数为 1
// 【复杂度分析】
// 时间复杂度：O((n + q) log n)，空间复杂度：O(n)。
// ============================================================================

function gcd(a: number, b: number): number {
    while (b !== 0) {
        [a, b] = [b, a % b];
    }
    return a;
}

class SegNode {
    l: number;
    r: number;
    g: number;

    constructor(l: number, r: number) {
        this.l = l;
        this.r = r;
        this.g = 0;
    }
}

class SegmentTree {
    tr: SegNode[];

    constructor(n: number) {
        this.tr = Array(n << 2);
        this.build(1, 1, n);
    }

    build(u: number, l: number, r: number): void {
        this.tr[u] = new SegNode(l, r);
        if (l === r) {
            return;
        }
        const mid = (l + r) >> 1;
        this.build(u << 1, l, mid);
        this.build((u << 1) | 1, mid + 1, r);
    }

    pushup(u: number): void {
        // 向上合并左右子区间的 GCD
        this.tr[u].g = gcd(this.tr[u << 1].g, this.tr[(u << 1) | 1].g);
    }

    modify(u: number, x: number, v: number): void {
        if (this.tr[u].l === this.tr[u].r) {
            this.tr[u].g = v;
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

    query(u: number, l: number, r: number): number {
        if (l > r) {
            return 0;
        }
        if (this.tr[u].l >= l && this.tr[u].r <= r) {
            return this.tr[u].g;
        }
        const mid = (this.tr[u].l + this.tr[u].r) >> 1;
        if (r <= mid) {
            return this.query(u << 1, l, r);
        }
        if (l > mid) {
            return this.query((u << 1) | 1, l, r);
        }
        return gcd(this.query(u << 1, l, mid), this.query((u << 1) | 1, mid + 1, r));
    }
}

function countGoodSubseq(nums: number[], p: number, queries: number[][]): number {
    const n = nums.length;
    const tree = new SegmentTree(n);
    let cnt = 0;
    for (let i = 0; i < n; ++i) {
        // 仅将 p 的倍数写入线段树，非倍数位置保持为 0
        if (nums[i] % p === 0) {
            tree.modify(1, i + 1, nums[i]);
            ++cnt;
        }
    }

    let ans = 0;
    for (const [idx, val] of queries) {
        if (nums[idx] % p === 0) {
            tree.modify(1, idx + 1, 0);
            --cnt;
        }
        if (val % p === 0) {
            tree.modify(1, idx + 1, val);
            ++cnt;
        }
        nums[idx] = val;

        if (tree.tr[1].g !== p) {
            continue;
        }
        // 全局 GCD 为 p 时，若非全为倍数或 n > 6 则必存在长度 < n 的好子序列
        if (cnt < n || n > 6) {
            ++ans;
            continue;
        }
        for (let i = 1; i <= n; ++i) {
            const leftG = tree.query(1, 1, i - 1);
            const rightG = tree.query(1, i + 1, n);
            // 当 n <= 6 且全为 p 的倍数时，枚举删除位置 i 并合并左右区间 GCD 校验
            if (gcd(leftG, rightG) === p) {
                ++ans;
                break;
            }
        }
    }
    return ans;
}
