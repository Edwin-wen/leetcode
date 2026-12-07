// ============================================================================
// 2926. 平衡子序列的最大和 - 方法一：动态规划 + 离散化树状数组
//
// 【算法思路】
// 平衡条件 nums[i] - nums[j] >= i - j 可移项转化为 nums[i] - i >= nums[j] - j。令 arr[i] = nums[i] - i，问题等价于在 arr 上选出非递减子序列，使其对应的 nums 元素和最大。
// 设 f[i] 为以 i 结尾的平衡子序列最大和，则 f[i] = max(max_{j < i, arr[j] <= arr[i]} f[j], 0) + nums[i]。对 arr 排序去重离散化后，用维护前缀最大值的树状数组在 O(log n) 内完成查询与更新，最终查询整个值域最大值即可。
//
// 【图示推演】
// 以 nums = [3, 3, 5, 6] 为例，arr[i] = nums[i] - i = [3, 2, 3, 3]：
//   离散化 s = [2, 3]（名次 2->1, 3->2）：
//   i=0 (x=3, rank=2): query(2)=-inf -> v=0+3=3,  update(2, 3)
//   i=1 (x=3, rank=1): query(1)=-inf -> v=0+3=3,  update(1, 3)
//   i=2 (x=5, rank=2): query(2)=3    -> v=3+5=8,  update(2, 8)
//   i=3 (x=6, rank=2): query(2)=8    -> v=8+6=14, update(2, 14)
//   最终 query(2) = 14
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，其中 n 为数组长度，排序离散化与 n 次树状数组操作均耗时 O(n log n)。
// 空间复杂度：O(n)，用于存储离散化数组和树状数组。
// ============================================================================

class BinaryIndexedTree {
    private n: number;
    private c: number[];

    constructor(n: number) {
        this.n = n;
        this.c = Array(n + 1).fill(-Infinity);
    }

    update(x: number, v: number): void {
        while (x <= this.n) {
            this.c[x] = Math.max(this.c[x], v);
            x += x & -x;
        }
    }

    query(x: number): number {
        let mx = -Infinity;
        while (x > 0) {
            mx = Math.max(mx, this.c[x]);
            x -= x & -x;
        }
        return mx;
    }
}

function maxBalancedSubsequenceSum(nums: number[]): number {
    const n = nums.length;
    const arr = Array(n).fill(0);
    for (let i = 0; i < n; ++i) {
        // 移项构造 arr[i] = nums[i] - i，将平衡条件转化为非递减
        arr[i] = nums[i] - i;
    }
    arr.sort((a, b) => a - b);
    let m = 0;
    for (let i = 0; i < n; ++i) {
        if (i === 0 || arr[i] !== arr[i - 1]) {
            arr[m++] = arr[i];
        }
    }
    arr.length = m;
    const tree = new BinaryIndexedTree(m);
    const search = (nums: number[], x: number): number => {
        let [l, r] = [0, nums.length];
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
    for (let i = 0; i < n; ++i) {
        // 二分查找当前 arr[i] 对应的离散化名次（1-based）
        const j = search(arr, nums[i] - i) + 1;
        // 查询 arr <= arr[i] 的最大前缀和（负值则舍弃另起炉灶），加上 nums[i]
        const v = Math.max(tree.query(j), 0) + nums[i];
        tree.update(j, v);
    }
    // 全局最大平衡子序列和即为整个值域的前缀最大值
    return tree.query(m);
}
