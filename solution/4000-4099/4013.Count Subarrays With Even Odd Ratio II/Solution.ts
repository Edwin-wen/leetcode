// ============================================================================
// 4013. 按奇偶比统计子数组 II - 方法一：前缀和 + 树状数组
// 【算法思路】
// 条件 y > 0 且 x/y <= a/b 等价于 a*y - b*x >= 0（全偶数子数组 y=0 时该式为 -b*x < 0 自动排除）。将奇数映射为 +a、偶数映射为 -b，问题转化为统计前缀和满足 s[L] <= s[R] (L < R) 的下标对数。
// 对前缀和数组 s 离散化后，从左到右遍历 s，用树状数组查询已出现且不超过当前离散排名 x 的个数并累加，再将 x 插入树状数组。
// 【图示推演】
// nums = [1, 2, 1, 2], a = 3, b = 2 -> 映射 arr = [+3, -2, +3, -2]
// 前缀和 s = [0, 3, 1, 4, 2] -> 离散化排名: 0->1, 1->2, 2->3, 3->4, 4->5
// 遍历 s: 0(查<=1得0), 3(查<=4得1), 1(查<=2得1), 4(查<=5得3), 2(查<=3得2)
// 累计答案 = 0 + 1 + 1 + 3 + 2 = 7
// 【复杂度分析】
// 时间复杂度 O(n log n)，空间复杂度 O(n)。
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
        let sum = 0;
        while (x > 0) {
            sum += this.c[x];
            x -= x & -x;
        }
        return sum;
    }
}

function countRatioSubarrays(nums: number[], a: number, b: number): number {
    const n = nums.length;

    const s = new Array<number>(n + 1).fill(0);

    for (let i = 0; i < n; i++) {
        // 奇数记为 +a、偶数记为 -b，构建前缀和数组
        s[i + 1] = s[i] + (nums[i] % 2 === 1 ? a : -b);
    }

    const st = [...s].sort((x, y) => x - y);

    const uniq: number[] = [];
    for (const x of st) {
        if (uniq.length === 0 || uniq[uniq.length - 1] !== x) {
            uniq.push(x);
        }
    }

    const bit = new BinaryIndexedTree(uniq.length + 1);

    let ans = 0;

    for (const v of s) {
        // 二分定位前缀和 v 的离散化排名（1-based）
        const x = _.sortedIndex(uniq, v) + 1;

        // 查询左侧满足 s[L] <= s[R] 的前缀数量并插入当前值
        ans += bit.query(x);
        bit.update(x, 1);
    }

    return ans;
}
