// ============================================================================
// 4051. 统计遥远子数组的数目 - 方法一：前缀和 + 树状数组
// 【算法思路】
// 利用补集思想：总非空子数组数为 n*(n+1)/2，统计不满足遥远条件的子数组，即 |s[R] - s[L] - goal| < k，等价于 s[L] 落在闭区间 [s[R] - goal - k + 1, s[R] - goal + k - 1]。
// 将前缀和数组排序用于离散化，从左到右枚举前缀和 v = s[R]：先用二分定位区间边界 [l, r]，在树状数组中查询已插入前缀和落在该区间内的数量并从答案中减去，再将 v 插入树状数组。
// 【图示推演】
// 示例: nums = [1, 2, 1], goal = 4, k = 1, 总子数组数 = 3*4/2 = 6
// 前缀和 s = [0, 1, 3, 4], 排序离散化 st = [0, 1, 3, 4]
// v=0: 查 [-4,-4] 得0, 插入0 | v=1: 查 [-3,-3] 得0, 插入1
// v=3: 查 [-1,-1] 得0, 插入3 | v=4: 查 [0,0] 得1 (s[0]=0), ans=6-1=5, 插入4
// 不遥远子数组仅 [1,2,1] (和为4, |4-4|=0<1), 最终返回 5
// 【复杂度分析】
// 时间复杂度：O(n log n)，空间复杂度：O(n)，其中 n 为数组 nums 的长度。
// ============================================================================

class BinaryIndexedTree {
    private readonly n: number;
    private readonly c: number[];

    constructor(n: number) {
        this.n = n;
        this.c = new Array(n + 1).fill(0);
    }

    // 树状数组单点更新，沿 lowbit 向上累加
    update(x: number, delta: number): void {
        while (x <= this.n) {
            this.c[x] += delta;
            x += x & -x;
        }
    }

    // 树状数组前缀和查询，沿 lowbit 向下累加
    query(x: number): number {
        let s = 0;
        while (x > 0) {
            s += this.c[x];
            x -= x & -x;
        }
        return s;
    }
}

function distantSubarrays(nums: number[], goal: number, k: number): number {
    const n = nums.length;
    const s = new Array<number>(n + 1).fill(0);

    for (let i = 0; i < n; i++) {
        s[i + 1] = s[i] + nums[i];
    }

    const st = [...s].sort((a, b) => a - b);

    // 初始化答案为非空子数组总数，采用补集相减
    let ans = (n * (n + 1)) / 2;
    const bit = new BinaryIndexedTree(st.length + 1);

    for (const v of s) {
        // 计算不遥远子数组对应的左端前缀和区间 [a, b]
        const a = v - goal - k + 1;
        const b = v - goal + k - 1;

        const l = _.sortedIndex(st, a) + 1;
        const r = _.sortedIndex(st, b + 1);

        if (l <= r) {
            // 减去树状数组中落在 [l, r] 内的前缀和频次
            ans -= bit.query(r) - bit.query(l - 1);
        }

        // 将当前前缀和 v 插入树状数组
        bit.update(_.sortedIndex(st, v) + 1, 1);
    }

    return ans;
}
