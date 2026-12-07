// ============================================================================
// 2921. 价格递增的最大利润三元组 II - 方法一：树状数组
//
// 【算法思路】
// 枚举中间商品 j，需要快速查询左侧价格严格小于 prices[j] 的最大利润 left[j] 以及右侧价格严格大于 prices[j] 的最大利润 right[j]。
// 以价格为下标建立两棵维护前缀最大值的树状数组：正序遍历时用 tree1 查询 [1, prices[i] - 1] 的最大值；倒序遍历时将价格对称映射为 m + 1 - prices[i]，用 tree2 查询对称前缀最大值，最后枚举中间下标合并答案。
//
// 【图示推演】
// 以 prices = [10, 2, 3, 4], profits = [100, 2, 7, 10], m = 10 为例：
//   正序扫 tree1：i=2 (price=3) 查询 query(2) = 2 -> left[2] = 2
//   倒序扫 tree2（对称值 11 - price）：i=2 (对称值 8) 查询 query(7) = 10 -> right[2] = 10
//   枚举合并：i=2 满足 left[2]>0 且 right[2]>0，总利润 = 2 + 7 + 10 = 19
//
// 【复杂度分析】
// 时间复杂度：O(n log M)，其中 n 为数组长度，M <= 5000 为最大价格。
// 空间复杂度：O(n + M)，用于存储 left、right 数组及两棵树状数组。
// ============================================================================

class BinaryIndexedTree {
    private n: number;
    private c: number[];

    constructor(n: number) {
        this.n = n;
        this.c = Array(n + 1).fill(0);
    }

    update(x: number, v: number): void {
        while (x <= this.n) {
            // 单点更新树状数组维护的前缀最大利润
            this.c[x] = Math.max(this.c[x], v);
            x += x & -x;
        }
    }

    query(x: number): number {
        let mx = 0;
        while (x > 0) {
            mx = Math.max(mx, this.c[x]);
            x -= x & -x;
        }
        return mx;
    }
}

function maxProfit(prices: number[], profits: number[]): number {
    const n: number = prices.length;
    const left: number[] = Array(n).fill(0);
    const right: number[] = Array(n).fill(0);
    const m = Math.max(...prices);

    const tree1: BinaryIndexedTree = new BinaryIndexedTree(m + 1);
    const tree2: BinaryIndexedTree = new BinaryIndexedTree(m + 1);

    for (let i = 0; i < n; i++) {
        const x: number = prices[i];
        // 查询左侧价格严格小于 prices[i] 的最大利润
        left[i] = tree1.query(x - 1);
        tree1.update(x, profits[i]);
    }

    for (let i = n - 1; i >= 0; i--) {
        // 将价格对称映射，把右侧严格大于转为前缀严格小于查询
        const x: number = m + 1 - prices[i];
        right[i] = tree2.query(x - 1);
        tree2.update(x, profits[i]);
    }

    let ans: number = -1;

    for (let i = 0; i < n; i++) {
        // 左右两侧均存在合法商品时，更新最大利润和
        if (left[i] > 0 && right[i] > 0) {
            ans = Math.max(ans, left[i] + profits[i] + right[i]);
        }
    }

    return ans;
}
