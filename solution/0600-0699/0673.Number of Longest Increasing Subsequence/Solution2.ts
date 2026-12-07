// ============================================================================
// 673. 最长递增子序列的个数 - 方法二：离散化 + 树状数组
//
// 【题目描述】
// 给定一个未排序的整数数组 nums ， 返回最长递增子序列的个数 。
//
// 注意 这个数列必须是 严格 递增的。
//
// 示例 1:
//
// 输入: [1,3,5,4,7]
// 输出: 2
// 解释: 有两个最长递增子序列，分别是 [1, 3, 4, 7] 和[1, 3, 5, 7]。
//
// 示例 2:
//
// 输入: [2,2,2,2,2]
// 输出: 5
// 解释: 最长递增子序列的长度是1，并且存在5个子序列的长度为1，因此输出5。
//
// 提示:
//
// - 1 <= nums.length <= 2000
//
// - -10^6 <= nums[i] <= 10^6
//
// 【算法思路】
// 方法一的瓶颈在于内层循环线性扫描所有满足 nums[j] < nums[i] 的前驱。可以将数组排序去重进行值域离散化（映射到 1..m），并用树状数组（Binary Indexed Tree）按值域下标维护前缀区间 [1, x] 内的「(最长递增子序列长度 v, 该长度的方案总数 cnt)」。
// 顺次遍历原数组 nums 中的每个数 x：先二分查找其离散化排名 i，调用 tree.query(i - 1) 在 O(log n) 时间内汇总所有严格小于 x 的历史元素所构成的最佳长度 v 与方案数 cnt。
// 随后以新长度 v + 1 和方案数 max(cnt, 1)（若无更小前驱则自身单独成长度为 1、方案数 1 的序列）更新树状数组位置 i。全部处理完成后，查询 tree.query(m) 即可得到全局最长序列的总条数。
//
// 【图示推演】
// 示例：nums = [1, 3, 5, 4, 7]，离散化 arr = [1, 3, 4, 5, 7] (m = 5)
// x=1(i=1): query(0)=(0,0) -> update(1, 1, 1)
// x=3(i=2): query(1)=(1,1) -> update(2, 2, 1)
// x=5(i=4): query(3)=(2,1) -> update(4, 3, 1)
// x=4(i=3): query(2)=(2,1) -> update(3, 3, 1)
// x=7(i=5): query(4)=(3,2) -> update(5, 4, 2) -> tree.query(5) 返回 (4, 2)，答案为 2
//
// 【复杂度分析】
// - 时间复杂度：O(n log n)，排序去重与 n 次二分、树状数组查询/更新均耗时 O(log n)。
// - 空间复杂度：O(n)，离散化数组与树状数组均占用线性空间。
// ============================================================================

class BinaryIndexedTree {
    private n: number;
    private c: number[];
    private d: number[];

    constructor(n: number) {
        this.n = n;
        this.c = Array(n + 1).fill(0);
        this.d = Array(n + 1).fill(0);
    }

    // 树状数组按长度最优原则更新最大长度 c 与方案数 d
    update(x: number, v: number, cnt: number): void {
        while (x <= this.n) {
            if (this.c[x] < v) {
                this.c[x] = v;
                this.d[x] = cnt;
            } else if (this.c[x] === v) {
                this.d[x] += cnt;
            }
            x += x & -x;
        }
    }

    // 前缀查询 [1..x] 中的最大长度及其方案总数
    query(x: number): [number, number] {
        let v = 0;
        let cnt = 0;
        while (x > 0) {
            if (this.c[x] > v) {
                v = this.c[x];
                cnt = this.d[x];
            } else if (this.c[x] === v) {
                cnt += this.d[x];
            }
            x -= x & -x;
        }
        return [v, cnt];
    }
}

function findNumberOfLIS(nums: number[]): number {
    // 去重并排序得到离散化值域数组 arr
    const arr: number[] = [...new Set(nums)].sort((a, b) => a - b);
    const m: number = arr.length;
    const tree: BinaryIndexedTree = new BinaryIndexedTree(m);
    const search = (x: number): number => {
        let l = 0,
            r = arr.length;
        while (l < r) {
            const mid = (l + r) >> 1;
            if (arr[mid] >= x) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l + 1;
    };
    for (const x of nums) {
        const i: number = search(x);
        // 查出比当前值严格小的前缀 LIS 长度 v 与方案数 cnt，再更新自身
        const [v, cnt]: [number, number] = tree.query(i - 1);
        tree.update(i, v + 1, Math.max(cnt, 1));
    }
    return tree.query(m)[1];
}
