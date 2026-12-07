// ============================================================================
// 3739. 统计主要元素子数组数目 II - 方法一：树状数组
//
// 【算法思路】
// 将等于 target 的元素映射为 +1，其余元素映射为 -1，则 target 是子数组主要元素等价于该子数组元素和 > 0。
// 设前缀和为 s[i]，以右端点 i 结尾的合法子数组数量，等于此前出现过且满足 s[j] < s[i] 的前缀和个数。
// 由于前缀和范围在 [-n, n]，将其整体右移 n + 1 映射到 [1, 2n + 1]，
// 使用树状数组动态维护各前缀和的出现次数，每次先查询 query(s - 1) 累加答案，再 update(s, 1)。
//
// 【图示推演】
// 以 nums = [1, 2, 2, 3], target = 2 (n = 4, 偏移 +5) 为例：
// 初始: s = 5, BIT 插入 5
// x=1(-1): s = 4, query(3)=0, 插入 4
// x=2(+1): s = 5, query(4)=1, 插入 5  (ans=1)
// x=2(+1): s = 6, query(5)=3, 插入 6  (ans=4)
// x=3(-1): s = 5, query(4)=1, 插入 5  (ans=5) -> 返回 5。
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，遍历数组 n 次，每次树状数组查询与更新均为 O(log n)。
// 空间复杂度：O(n)，树状数组长度为 2n + 2。
// ============================================================================

class BinaryIndexedTree {
    private n: number;
    private c: number[];

    constructor(n: number) {
        this.n = n;
        this.c = Array(n + 1).fill(0);
    }

    update(x: number, delta: number): void {
        // 树状数组单点更新
        for (; x <= this.n; x += x & -x) {
            this.c[x] += delta;
        }
    }

    query(x: number): number {
        let s = 0;
        // 树状数组前缀查询
        for (; x > 0; x -= x & -x) {
            s += this.c[x];
        }
        return s;
    }
}

function countMajoritySubarrays(nums: number[], target: number): number {
    const n = nums.length;
    const tree = new BinaryIndexedTree(2 * n + 1);
    // 将初始前缀和 0 右移 n + 1 映射为正下标
    let s = n + 1;
    tree.update(s, 1);
    let ans = 0;
    for (const x of nums) {
        s += x === target ? 1 : -1;
        // 查询严格小于当前前缀和 s 的历史出现次数
        ans += tree.query(s - 1);
        tree.update(s, 1);
    }
    return ans;
}
