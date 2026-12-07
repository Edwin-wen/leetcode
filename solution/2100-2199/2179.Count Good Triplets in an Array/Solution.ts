// ============================================================================
// 2179. 统计数组中好三元组数目 - 方法一：树状数组
//
// 【题目描述】
// 给你两个下标从 0 开始且长度为 n 的整数数组 nums1 和 nums2 ，两者都是 [0, 1, ..., n - 1] 的 排列 。
//
// 好三元组 指的是 3 个 互不相同 的值，且它们在数组 nums1 和 nums2 中出现顺序保持一致。换句话说，如果我们将 pos1_v 记为值 v 在 nums1 中出现的位置，pos2_v 为值 v 在 nums2 中的位置，那么一个好三元组定义为 0 <= x, y, z <= n - 1 ，且 pos1_x < pos1_y < pos1_z 和 pos2_x < pos2_y < pos2_z 都成立的 (x, y, z) 。
//
// 请你返回好三元组的 总数目 。
//
// 示例 1：
//
// 输入：nums1 = [2,0,1,3], nums2 = [0,1,2,3]
// 输出：1
// 解释：
// 总共有 4 个三元组 (x,y,z) 满足 pos1_x < pos1_y < pos1_z ，分别是 (2,0,1) ，(2,0,3) ，(2,1,3) 和 (0,1,3) 。
// 这些三元组中，只有 (0,1,3) 满足 pos2_x < pos2_y < pos2_z 。所以只有 1 个好三元组。
//
// 示例 2：
//
// 输入：nums1 = [4,0,1,3,2], nums2 = [4,1,0,2,3]
// 输出：4
// 解释：总共有 4 个好三元组 (4,0,3) ，(4,0,2) ，(4,1,3) 和 (4,1,2) 。
//
// 提示：
//
// - n == nums1.length == nums2.length
//
// - 3 <= n <= 10^5
//
// - 0 <= nums1[i], nums2[i] <= n - 1
//
// - nums1 和 nums2 是 [0, 1, ..., n - 1] 的排列。
//
// 【算法思路】
// 先用 pos 数组记录每个值在 nums2 中的 1-based 下标位置。随后按顺序遍历 nums1，将当前元素 num 视为好三元组的中间元素 y，设其在 nums2 中的位置为 p = pos[num]。
// 用树状数组维护已遍历元素在 nums2 中的出现情况：在 nums1 左侧且在 nums2 左侧的元素个数为 left = query(p)；在 nums1 右侧且在 nums2 右侧的元素个数为 right = (n - p) - (已插入总数 - left)。以 y 为中心的好三元组数为 left * right，累加后执行 update(p, 1)。
//
// 【图示推演】
// 以 nums1 = [4,0,1,3,2], nums2 = [4,1,0,2,3] 为例，pos = {4:1, 1:2, 0:3, 2:4, 3:5}：
//   num=4 (p=1): left=0, right=4-0=4 -> +0, 插入 p=1
//   num=0 (p=3): left=1, right=2-0=2 -> +2, 插入 p=3
//   num=1 (p=2): left=1, right=3-1=2 -> +2, 插入 p=2
//   num=3 (p=5): left=3, right=0-0=0 -> +0, 插入 p=5
//   num=2 (p=4): left=3, right=1-1=0 -> +0 -> 总计 4 个好三元组
//
// 【复杂度分析】
// - 时间复杂度：O(n log n)，其中 n 为排列长度，每个元素执行常数次树状数组查询与更新。
// - 空间复杂度：O(n)，用于存储位置映射 pos 与树状数组。
// ============================================================================

class BinaryIndexedTree {
    private c: number[];
    private n: number;

    constructor(n: number) {
        this.n = n;
        this.c = Array(n + 1).fill(0);
    }

    private static lowbit(x: number): number {
        return x & -x;
    }

    update(x: number, delta: number): void {
        while (x <= this.n) {
            this.c[x] += delta;
            x += BinaryIndexedTree.lowbit(x);
        }
    }

    query(x: number): number {
        let s = 0;
        while (x > 0) {
            s += this.c[x];
            x -= BinaryIndexedTree.lowbit(x);
        }
        return s;
    }
}

function goodTriplets(nums1: number[], nums2: number[]): number {
    const n = nums1.length;
    const pos = new Map<number, number>();
    // 映射每个值到其在 nums2 中的 1-based 位置
    nums2.forEach((v, i) => pos.set(v, i + 1));

    const tree = new BinaryIndexedTree(n);
    let ans = 0;

    for (const num of nums1) {
        const p = pos.get(num)!;
        // 用树状数组求左侧合法元素数 left 与右侧合法元素数 right
        const left = tree.query(p);
        const total = tree.query(n);
        const right = n - p - (total - left);
        ans += left * right;
        // 将当前位置 p 在树状数组中单点加 1
        tree.update(p, 1);
    }

    return ans;
}
