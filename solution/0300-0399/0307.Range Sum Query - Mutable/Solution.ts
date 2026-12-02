// ============================================================================
// 307. 区域和检索 - 数组可修改 - 方法一：树状数组（Fenwick 树）
//
// 【算法思路】
// 相比 303 题，本题增加了单点修改 update(index, val) 操作。如果维护普通前缀和数组，每次修改都会退化为 O(n)。
// 树状数组（Binary Indexed Tree）利用二进制低位 lowbit(x) = x & -x 维护区间动态前缀和（下标 1-based）：
// - 单点增量更新 update(x, delta)：沿 x += x & -x 向上把增量 delta 累加到所有包含位置 x 的树状节点；
// - 前缀和查询 query(x)：沿 x -= x & -x 向下累加各管辖区间和，求得 [1, x] 的总和。
// 因此 sumRange(left, right) = query(right + 1) - query(left)；update(index, val) 时先用 sumRange(index, index) 查出旧值 prev，再对位置 index + 1 施加差值 val - prev。
//
// 【图示推演】
// 示例：nums = [1, 3, 5], 1-based 树状数组 c 管辖关系：
//   c[1]=nums[0]=1, c[2]=c[1]+nums[1]=4, c[3]=nums[2]=5
// sumRange(0, 2) = query(3) - query(0) = (c[3]+c[2]) - 0 = 5 + 4 = 9
// update(1, 2) -> delta = 2 - 3 = -1 -> update(2, -1) 更新 c[2]=3 -> query(3)=5+3=8
//
// 【复杂度分析】
// - 时间复杂度：初始化 O(n log n)，单次 update 与 sumRange 均为 O(log n)。
// - 空间复杂度：O(n)，树状数组 c 占用长度为 n + 1 的空间。
// ============================================================================

class BinaryIndexedTree {
    private n: number;
    private c: number[];

    constructor(n: number) {
        this.n = n;
        this.c = Array(n + 1).fill(0);
    }

    update(x: number, delta: number): void {
        // 树状数组单点增加 delta
        while (x <= this.n) {
            this.c[x] += delta;
            x += x & -x;
        }
    }

    query(x: number): number {
        let s = 0;
        // 树状数组前缀求和
        while (x > 0) {
            s += this.c[x];
            x -= x & -x;
        }
        return s;
    }
}

class NumArray {
    private tree: BinaryIndexedTree;

    constructor(nums: number[]) {
        const n = nums.length;
        this.tree = new BinaryIndexedTree(n);
        for (let i = 0; i < n; ++i) {
            this.tree.update(i + 1, nums[i]);
        }
    }

    update(index: number, val: number): void {
        // 算出新旧差值 val - prev 后调用单点更新
        const prev = this.sumRange(index, index);
        this.tree.update(index + 1, val - prev);
    }

    sumRange(left: number, right: number): number {
        // 区间和等于 [0, right] 与 [0, left - 1] 前缀和之差
        return this.tree.query(right + 1) - this.tree.query(left);
    }
}

/**
 * Your NumArray object will be instantiated and called as such:
 * var obj = new NumArray(nums)
 * obj.update(index,val)
 * var param_2 = obj.sumRange(left,right)
 */
