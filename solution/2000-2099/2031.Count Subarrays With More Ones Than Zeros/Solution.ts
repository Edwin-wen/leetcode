// ============================================================================
// 2031. 1 比 0 多的子数组个数 - 方法一：前缀和 + 树状数组
//
// 【算法思路】
// 将数组中的 0 视为 -1、1 保持为 +1，则子数组 nums[l..r] 中 1 比 0 多等价于区间和 > 0，即前缀和 s[r] > s[l - 1]。
// 前缀和值域为 [-n, n]，加上偏移量 base = n + 1 后映射到树状数组下标 [1, 2n + 1]；初始将前缀和 0（下标 base）频次加 1。
// 遍历数组累加当前前缀和 s，查询树状数组中严格小于 s 的历史前缀和个数 query(s - 1 + base) 并累加取模，再将当前前缀和 s 加入树状数组。
//
// 【图示推演】
// 以 nums = [0, 1, 1, 0, 1] 为例，转为 [-1, +1, +1, -1, +1]：
//   初始历史前缀和：{0}
//   s=-1: 小于 -1 有 0 个 -> ans=0, 集合={-1,0}
//   s=0:  小于  0 有 1 个 -> ans=1, 集合={-1,0,0}
//   s=1:  小于  1 有 3 个 -> ans=4, ... 最终 ans = 9
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，其中 n 为数组 nums 的长度。
// 空间复杂度：O(n)。
// ============================================================================

class BinaryIndexedTree {
    private n: number;
    private c: number[];

    constructor(n: number) {
        this.n = n;
        this.c = Array(n + 1).fill(0);
    }

    update(x: number, v: number): void {
        // 树状数组单点更新操作
        for (; x <= this.n; x += x & -x) {
            this.c[x] += v;
        }
    }

    query(x: number): number {
        let s = 0;
        for (; x > 0; x -= x & -x) {
            s += this.c[x];
        }
        return s;
    }
}

function subarraysWithMoreZerosThanOnes(nums: number[]): number {
    const n: number = nums.length;
    const base: number = n + 1;
    const tree: BinaryIndexedTree = new BinaryIndexedTree(n + base);
    // 将初始前缀和 0 平移 base 后写入树状数组
    tree.update(base, 1);
    const mod: number = 1e9 + 7;
    let ans: number = 0;
    let s: number = 0;
    for (const x of nums) {
        s += x || -1;
        // 统计严格小于当前前缀和 s 的历史前缀和个数
        ans += tree.query(s - 1 + base);
        ans %= mod;
        tree.update(s + base, 1);
    }
    return ans;
}
