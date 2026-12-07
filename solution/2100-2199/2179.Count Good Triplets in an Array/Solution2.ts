// ============================================================================
// 2179. 统计数组中好三元组数目 - 方法二：线段树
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
// 整体思路与方法一相同：枚举 nums1 中的每个元素作为好三元组的中间值 y，设其在 nums2 中的 1-based 位置为 p。
// 使用线段树维护区间 [1, n] 内已遍历元素的个数，单次查询 [1, p] 得到左侧合法元素数 left，结合 [1, n] 总数算出右侧尚未遍历且位置大于 p 的元素数 right = (n - p) - (total - left)，累加 left * right 后单点更新位置 p 加 1。
//
// 【图示推演】
// 以 nums1 = [2,0,1,3], nums2 = [0,1,2,3] 为例，pos = {0:1, 1:2, 2:3, 3:4}：
//   num=2 (p=3): query[1,3]=0 -> left=0, right=1 -> +0, modify(3,+1)
//   num=0 (p=1): query[1,1]=0 -> left=0, right=2 -> +0, modify(1,+1)
//   num=1 (p=2): query[1,2]=1 -> left=1, right=1 -> +1, modify(2,+1)
//   num=3 (p=4): query[1,4]=3 -> left=3, right=0 -> +0 -> 总计 1 个好三元组
//
// 【复杂度分析】
// - 时间复杂度：O(n log n)，建树 O(n)，每次单点修改与区间查询均为 O(log n)。
// - 空间复杂度：O(n)，线段树节点数组大小为 4n。
// ============================================================================

class Node {
    l: number = 0;
    r: number = 0;
    v: number = 0;
}

class SegmentTree {
    private tr: Node[];

    constructor(n: number) {
        this.tr = Array(4 * n);
        for (let i = 0; i < 4 * n; i++) {
            this.tr[i] = new Node();
        }
        this.build(1, 1, n);
    }

    private build(u: number, l: number, r: number): void {
        this.tr[u].l = l;
        this.tr[u].r = r;
        if (l === r) return;
        const mid = (l + r) >> 1;
        this.build(u << 1, l, mid);
        this.build((u << 1) | 1, mid + 1, r);
    }

    modify(u: number, x: number, v: number): void {
        if (this.tr[u].l === x && this.tr[u].r === x) {
            this.tr[u].v += v;
            return;
        }
        const mid = (this.tr[u].l + this.tr[u].r) >> 1;
        if (x <= mid) {
            this.modify(u << 1, x, v);
        } else {
            this.modify((u << 1) | 1, x, v);
        }
        this.pushup(u);
    }

    private pushup(u: number): void {
        this.tr[u].v = this.tr[u << 1].v + this.tr[(u << 1) | 1].v;
    }

    query(u: number, l: number, r: number): number {
        if (this.tr[u].l >= l && this.tr[u].r <= r) {
            return this.tr[u].v;
        }
        const mid = (this.tr[u].l + this.tr[u].r) >> 1;
        let res = 0;
        if (l <= mid) {
            res += this.query(u << 1, l, r);
        }
        if (r > mid) {
            res += this.query((u << 1) | 1, l, r);
        }
        return res;
    }
}

function goodTriplets(nums1: number[], nums2: number[]): number {
    const n = nums1.length;
    const pos = new Map<number, number>();
    // 记录各值在 nums2 中的 1-based 位置
    nums2.forEach((v, i) => pos.set(v, i + 1));

    const tree = new SegmentTree(n);
    let ans = 0;

    for (const num of nums1) {
        const p = pos.get(num)!;
        // 通过线段树区间查询计算 left 与 right
        const left = tree.query(1, 1, p);
        const total = tree.query(1, 1, n);
        const right = n - p - (total - left);
        ans += left * right;
        // 将位置 p 单点加 1 标记为已遍历
        tree.modify(1, p, 1);
    }

    return ans;
}
