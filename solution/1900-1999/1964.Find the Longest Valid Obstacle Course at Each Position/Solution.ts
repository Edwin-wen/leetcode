// ============================================================================
// 1964. 找出到每个位置为止最长的有效障碍赛跑路线 - 方法一：离散化 + 树状数组
//
// 【算法思路】
// 1. 对每个位置 k，需要求以 obstacles[k] 结尾的最长非递减子序列（LNDS）长度，即在左侧所有高度 <= obstacles[k] 的障碍中取最大长度再加 1。
// 2. 由于障碍高度值域较大，先对 obstacles 排序进行离散化，将每个高度 x 映射到 1-based 下标 i。
// 3. 使用树状数组（BinaryIndexedTree）维护前缀最大值：query(i) 查询离散化下标 <= i 的最长路线长度，update(i, v) 将新长度更新到树状数组。
//
// 【图示推演】
// 示例：obstacles = [1, 2, 3, 2]
//   离散化排序 nums = [1, 2, 2, 3]（或去重 [1, 2, 3]）
//   x=1 (i=1): query(1)=0 -> ans[0]=1, update(1, 1)
//   x=2 (i=2): query(2)=1 -> ans[1]=2, update(2, 2)
//   x=3 (i=4): query(4)=2 -> ans[2]=3, update(4, 3)
//   x=2 (i=2): query(2)=2 -> ans[3]=3, update(2, 3) -> 结果 [1, 2, 3, 3]
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，其中 n 为障碍数量，排序离散化及 n 次树状数组查询/更新均为 O(n log n)。
// 空间复杂度：O(n)，用于存储离散化数组与树状数组。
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
            // 树状数组单点更新，沿 lowbit 向上维护前缀最大值
            this.c[x] = Math.max(this.c[x], v);
            x += x & -x;
        }
    }

    query(x: number): number {
        let s = 0;
        while (x > 0) {
            s = Math.max(s, this.c[x]);
            // 树状数组前缀查询，沿 lowbit 向下汇总最大值
            x -= x & -x;
        }
        return s;
    }
}

function longestObstacleCourseAtEachPosition(obstacles: number[]): number[] {
    const nums: number[] = [...obstacles];
    nums.sort((a, b) => a - b);
    const n: number = nums.length;
    const ans: number[] = [];
    const tree: BinaryIndexedTree = new BinaryIndexedTree(n);
    const search = (x: number): number => {
        let [l, r] = [0, n];
        while (l < r) {
            const mid = (l + r) >> 1;
            if (nums[mid] >= x) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    };
    for (let k = 0; k < n; ++k) {
        // 二分查找当前高度的离散化下标（1-based）
        const i: number = search(obstacles[k]) + 1;
        // 查询高度 <= x 的最长路线长度并加 1，随后回写树状数组
        ans[k] = tree.query(i) + 1;
        tree.update(i, ans[k]);
    }
    return ans;
}
