// ============================================================================
// 2659. 将数组清空 - 方法一：哈希表 + 排序 + 树状数组（或有序列表）
// 【题目描述】
// 给你一个包含若干 互不相同 整数的数组 nums ，你需要执行以下操作 直到数组为空 ：
//
// - 如果数组中第一个元素是当前数组中的 最小值 ，则删除它。
//
// - 否则，将第一个元素移动到数组的 末尾 。
//
// 请你返回需要多少个操作使 nums 为空。
//
// 示例 1：
//
// 输入：nums = [3,4,-1]
// 输出：5
//
// |
//
// | Operation |
// | Array |
//
// |
//
// | 1 |
// | [4, -1, 3] |
//
// | 2 |
// | [-1, 3, 4] |
//
// | 3 |
// | [3, 4] |
//
// | 4 |
// | [4] |
//
// | 5 |
// | [] |
//
// 示例 2：
//
// 输入：nums = [1,2,4,3]
// 输出：5
//
// |
//
// | Operation |
// | Array |
//
// |
//
// | 1 |
// | [2, 4, 3] |
//
// | 2 |
// | [4, 3] |
//
// | 3 |
// | [3, 4] |
//
// | 4 |
// | [4] |
//
// | 5 |
// | [] |
//
// 示例 3：
//
// 输入：nums = [1,2,3]
// 输出：3
//
// |
//
// | Operation |
// | Array |
//
// |
//
// | 1 |
// | [2, 3] |
//
// | 2 |
// | [3] |
//
// | 3 |
// | [] |
//
// 提示：
//
// - 1 <= nums.length <= 10^5
//
// - -10^9 <= nums[i] <= 10^9
//
// - nums 中的元素 互不相同 。
//
// 【算法思路】
// 由于每次只能删除当前最小值，元素的删除顺序严格按数值升序进行。用哈希表 pos 记录每个值在原数组中的下标，再将 nums 升序排序。
// 删除首个最小值需 ans = pos[nums[0]] + 1 步。此后从当前最小值下标 i 移动到下一个最小值下标 j 并删除时，
// 所需步数为两下标间隔 j - i 减去其间已删除元素的个数（用树状数组或有序列表 O(log n) 查询）；若 i > j 说明需要绕数组末尾回到前面，额外加上当前剩余元素数 n - k。
// 【图示推演】
// nums = [3, 4, -1] -> pos={3:0, 4:1, -1:2}，排序后 [-1, 3, 4]：
//   删 -1 (下标 2): 初始 ans = 2 + 1 = 3
//   k=0: i=2 -> j=0 (i>j): d = 0 - 2 - (0 - 0) + (3 - 0) = 1 -> ans = 4，标记 2 已删
//   k=1: i=0 -> j=1 (i<j): d = 1 - 0 - (0 - 0) = 1 -> ans = 5 -> 返回 5
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序与树状数组/有序列表查询均为 O(n log n)。
// 空间复杂度：O(n)，用于位置哈希表与树状数组/有序列表。
// ============================================================================

class BinaryIndexedTree {
    private n: number;
    private c: number[];

    constructor(n: number) {
        this.n = n;
        this.c = Array(n + 1).fill(0);
    }

    public update(x: number, v: number): void {
        while (x <= this.n) {
            this.c[x] += v;
            x += x & -x;
        }
    }

    public query(x: number): number {
        let s = 0;
        while (x > 0) {
            s += this.c[x];
            x -= x & -x;
        }
        return s;
    }
}

function countOperationsToEmptyArray(nums: number[]): number {
    const pos: Map<number, number> = new Map();
    const n = nums.length;
    for (let i = 0; i < n; ++i) {
        pos.set(nums[i], i);
    }
    nums.sort((a, b) => a - b);
    const tree = new BinaryIndexedTree(n);
    // 删除首个最小值的初始步数
    let ans = pos.get(nums[0])! + 1;
    for (let k = 0; k < n - 1; ++k) {
        const i = pos.get(nums[k])!;
        const j = pos.get(nums[k + 1])!;
        // 利用树状数组扣除两下标间已删除的元素数
        let d = j - i - (tree.query(j + 1) - tree.query(i + 1));
        if (i > j) {
            // i > j 时需绕环，增加当前剩余长度 n - k
            d += n - k;
        }
        ans += d;
        tree.update(i + 1, 1);
    }
    return ans;
}
