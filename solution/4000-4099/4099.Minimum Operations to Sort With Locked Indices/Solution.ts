// ============================================================================
// 4099. 将锁定数组排序的最少操作次数 - 方法一：树状数组 + 贪心
// 【算法思路】
// 总操作次数分为最少相邻交换次数和最少解锁次数：最少相邻交换次数恒等于排列的逆序对数 inv，可倒序遍历配合树状数组在 O(n log n) 内求出。
// 正序遍历维护前缀最大值 mx：每当 mx == i + 1 时切出一个极小独立区间 [j..i]。若区间长度 > 1（即 i > j），其内部所有下标都必须参与跨界交换，因此必须全部解锁；累加所需解锁次数 cnt，若 cnt > k 返回 -1，否则返回 cnt + inv。
// 【图示推演】
// 以 nums = [2, 1, 3, 4], locked = [0, 1, 0, 1], k = 1 为例：
// 逆序对统计：仅 (2, 1) -> inv = 1
// 极小独立区间划分：[0..1] (mx=2, 长度>1 需解锁 locked[0]+locked[1]=1), [2..2] (长度1 不需解锁), [3..3] (长度1 不需解锁)
// cnt = 1 <= k -> 总操作次数 = cnt + inv = 1 + 1 = 2
// 【复杂度分析】
// 时间复杂度：O(n log n)，树状数组统计逆序对耗时 O(n log n)，划分独立区间耗时 O(n)。
// 空间复杂度：O(n)，用于树状数组存储。
// ============================================================================

class BinaryIndexedTree {
    private n: number;
    private c: number[];

    constructor(n: number) {
        this.n = n;
        this.c = new Array(n + 1).fill(0);
    }

    update(x: number, delta: number): void {
        while (x <= this.n) {
            this.c[x] += delta;
            x += x & -x;
        }
    }

    query(x: number): number {
        let s = 0;
        while (x > 0) {
            s += this.c[x];
            x -= x & -x;
        }
        return s;
    }
}

function minOperations(nums: number[], locked: number[], k: number): number {
    const n = nums.length;
    const bit = new BinaryIndexedTree(n);
    let inv = 0;
    for (let i = n - 1; i >= 0; --i) {
        // 倒序遍历配合树状数组统计逆序对总数 inv
        inv += bit.query(nums[i] - 1);
        bit.update(nums[i], 1);
    }

    let [cnt, mx, j] = [0, 0, 0];
    for (let i = 0; i < n; ++i) {
        mx = Math.max(mx, nums[i]);
        // 前缀最大值等于 i + 1，切出极小独立区间 [j..i]
        if (mx === i + 1) {
            if (i > j) {
                // 长度大于 1 的独立区间内所有锁定位置均需解锁
                for (let p = j; p <= i; ++p) {
                    cnt += locked[p];
                }
            }
            j = i + 1;
        }
    }

    return cnt > k ? -1 : cnt + inv;
}
