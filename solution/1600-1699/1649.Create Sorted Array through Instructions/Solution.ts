// ============================================================================
// 1649. 通过指令创建有序数组 - 方法一：树状数组
//
// 【算法思路】
// 依次插入 instructions[i] = x 时，需要统计已插入元素中严格小于 x 和严格大于 x 的个数。
// 使用树状数组维护各数值的出现频次：query(x - 1) 即严格小于 x 的元素个数，
// i - query(x) 即严格大于 x 的元素个数，取两者较小值累加至答案，再执行 update(x, 1)。
//
// 【图示推演】
// 示例：instructions = [1, 5, 6, 2]
//   i=0, x=1: query(0)=0, 0-query(1)=0 -> cost=0，插入 1
//   i=1, x=5: query(4)=1, 1-query(5)=0 -> cost=0，插入 5
//   i=2, x=6: query(5)=2, 2-query(6)=0 -> cost=0，插入 6
//   i=3, x=2: query(1)=1, 3-query(2)=2 -> cost=min(1,2)=1，总代价=1
//
// 【复杂度分析】
// 时间复杂度：O(n log M)，其中 n 为指令长度，M 为元素最大值。
// 空间复杂度：O(M)，树状数组存储空间。
// ============================================================================

class BinaryIndexedTree {
    private n: number;
    private c: number[];

    constructor(n: number) {
        this.n = n;
        this.c = new Array(n + 1).fill(0);
    }

    public update(x: number, v: number): void {
        while (x <= this.n) {
            this.c[x] += v;
            // 沿 lowbit 向上更新树状数组
            x += x & -x;
        }
    }

    public query(x: number): number {
        let s = 0;
        while (x > 0) {
            s += this.c[x];
            // 沿 lowbit 向下累加前缀和
            x -= x & -x;
        }
        return s;
    }
}

function createSortedArray(instructions: number[]): number {
    const m = Math.max(...instructions);
    const tree = new BinaryIndexedTree(m);
    let ans = 0;
    const mod = 10 ** 9 + 7;
    for (let i = 0; i < instructions.length; ++i) {
        const x = instructions[i];
        // 计算严格小于 x 和严格大于 x 个数的较小值
        const cost = Math.min(tree.query(x - 1), i - tree.query(x));
        ans = (ans + cost) % mod;
        // 将当前元素 x 加入树状数组
        tree.update(x, 1);
    }
    return ans;
}
