// ============================================================================
// 1964. 找出到每个位置为止最长的有效障碍赛跑路线 - 方法一：离散化 + 树状数组
//
// 【题目描述】
// 你打算构建一些障碍赛跑路线。给你一个 下标从 0 开始 的整数数组 obstacles ，数组长度为 n ，其中 obstacles[i] 表示第 i 个障碍的高度。
//
// 对于每个介于 0 和 n - 1 之间（包含 0 和 n - 1）的下标 i ，在满足下述条件的前提下，请你找出 obstacles 能构成的最长障碍路线的长度：
//
// - 你可以选择下标介于 0 到 i 之间（包含 0 和 i）的任意个障碍。
//
// - 在这条路线中，必须包含第 i 个障碍。
//
// - 你必须按障碍在 obstacles 中的 出现顺序 布置这些障碍。
//
// - 除第一个障碍外，路线中每个障碍的高度都必须和前一个障碍 相同 或者 更高 。
//
// 返回长度为 n 的答案数组 ans ，其中 ans[i] 是上面所述的下标 i 对应的最长障碍赛跑路线的长度。
//
// 示例 1：
//
// 输入：obstacles = [1,2,3,2]
// 输出：[1,2,3,3]
// 解释：每个位置的最长有效障碍路线是：
// - i = 0: [1], [1] 长度为 1
// - i = 1: [1,2], [1,2] 长度为 2
// - i = 2: [1,2,3], [1,2,3] 长度为 3
// - i = 3: [1,2,3,2], [1,2,2] 长度为 3
//
// 示例 2：
//
// 输入：obstacles = [2,2,1]
// 输出：[1,2,1]
// 解释：每个位置的最长有效障碍路线是：
// - i = 0: [2], [2] 长度为 1
// - i = 1: [2,2], [2,2] 长度为 2
// - i = 2: [2,2,1], [1] 长度为 1
//
// 示例 3：
//
// 输入：obstacles = [3,1,5,6,4,2]
// 输出：[1,1,2,3,2,2]
// 解释：每个位置的最长有效障碍路线是：
// - i = 0: [3], [3] 长度为 1
// - i = 1: [3,1], [1] 长度为 1
// - i = 2: [3,1,5], [3,5] 长度为 2, [1,5] 也是有效的障碍赛跑路线
// - i = 3: [3,1,5,6], [3,5,6] 长度为 3, [1,5,6] 也是有效的障碍赛跑路线
// - i = 4: [3,1,5,6,4], [3,4] 长度为 2, [1,4] 也是有效的障碍赛跑路线
// - i = 5: [3,1,5,6,4,2], [1,2] 长度为 2
//
// 提示：
//
// - n == obstacles.length
//
// - 1 <= n <= 10^5
//
// - 1 <= obstacles[i] <= 10^7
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
