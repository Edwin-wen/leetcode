// ============================================================================
// 3525. 求出数组的 X 值 II - 方法一：线段树
// 【题目描述】
// 给你一个由 正整数 组成的数组 nums 和一个 正整数 k。同时给你一个二维数组 queries，其中 queries[i] = [index_i, value_i, start_i, x_i]。
//
// 你可以对 nums 执行 一次 操作，移除 nums 的任意 后缀 ，使得 nums 仍然非空。
//
// 给定一个 x，nums 的 x值 定义为执行以上操作后剩余元素的 乘积 除以 k 的 余数 为 x 的方案数。
//
// 对于 queries 中的每个查询，你需要执行以下操作，然后确定 x_i 对应的 nums 的 x值：
//
// - 将 nums[index_i] 更新为 value_i。仅这个更改在接下来的所有查询中保留。
//
// - 移除 前缀 nums[0..(start_i - 1)]（nums[0..(-1)] 表示 空前缀 ）。
//
// 返回一个长度为 queries.length 的数组 result，其中 result[i] 是第 i 个查询的答案。
//
// 数组的一个 前缀 是从数组开始位置到任意位置的子数组。
//
// 数组的一个 后缀 是从数组中任意位置开始直到结束的子数组。
//
// 子数组 是数组中一段连续的元素序列。
//
// 注意：操作中所选的前缀或后缀可以是 空的 。
//
// 注意：x值在本题中与问题 I 有不同的定义。
//
// 示例 1：
//
// 输入： nums = [1,2,3,4,5], k = 3, queries = [[2,2,0,2],[3,3,3,0],[0,1,0,1]]
//
// 输出： [2,2,2]
//
// 解释：
//
// - 对于查询 0，nums 变为 [1, 2, 2, 4, 5] 。移除空前缀后，可选操作包括：
//
// - 移除后缀 [2, 4, 5] ，nums 变为 [1, 2]。
//
// - 不移除任何后缀。nums 保持为 [1, 2, 2, 4, 5]，乘积为 80，对 3 取余为 2。
//
// - 对于查询 1，nums 变为 [1, 2, 2, 3, 5] 。移除前缀 [1, 2, 2] 后，可选操作包括：
//
// - 不移除任何后缀，nums 为 [3, 5]。
//
// - 移除后缀 [5] ，nums 为 [3]。
//
// - 对于查询 2，nums 保持为 [1, 2, 2, 3, 5] 。移除空前缀后。可选操作包括：
//
// - 移除后缀 [2, 2, 3, 5]。nums 为 [1]。
//
// - 移除后缀 [3, 5]。nums 为 [1, 2, 2]。
//
// 示例 2：
//
// 输入： nums = [1,2,4,8,16,32], k = 4, queries = [[0,2,0,2],[0,2,0,1]]
//
// 输出： [1,0]
//
// 解释：
//
// - 对于查询 0，nums 变为 [2, 2, 4, 8, 16, 32]。唯一可行的操作是：
//
// - 移除后缀 [2, 4, 8, 16, 32]。
//
// - 对于查询 1，nums 仍为 [2, 2, 4, 8, 16, 32]。没有任何操作能使余数为 1。
//
// 示例 3：
//
// 输入： nums = [1,1,2,1,1], k = 2, queries = [[2,1,0,1]]
//
// 输出： [5]
//
// 提示：
//
// - 1 <= nums[i] <= 10^9
//
// - 1 <= nums.length <= 10^5
//
// - 1 <= k <= 5
//
// - 1 <= queries.length <= 2 * 10^4
//
// - queries[i] == [index_i, value_i, start_i, x_i]
//
// - 0 <= index_i <= nums.length - 1
//
// - 1 <= value_i <= 10^9
//
// - 0 <= start_i <= nums.length - 1
//
// - 0 <= x_i <= k - 1
//
// 【算法思路】
// 每次查询先持久化修改 nums[index] = value，再强制移除前缀 nums[0..start-1]，之后可移除任意后缀，因此等价于统计区间 [start, n-1] 中有多少非空前缀的乘积模 k 等于 x。
// 由于 k <= 5 且支持单点修改与区间查询，使用线段树维护每个区间的信息：prod 表示整个区间的元素乘积模 k，cnt[r] 表示该区间内乘积模 k 为 r 的非空前缀个数。
// 合并左右子区间 a 和 b 时：c.prod = (a.prod * b.prod) % k；左区间前缀直接继承 a.cnt，跨过左区间到达右区间的前缀则将 b.cnt[r] 累加到 c.cnt[(a.prod * r) % k]。
// 【图示推演】
// 设 k = 3，左区间 a = [1, 2] (prod=2, cnt=[0,1,1])，右区间 b = [2, 4] (prod=2, cnt=[0,0,2])：
// 1. 合并整段乘积：c.prod = (2 * 2) % 3 = 1
// 2. 继承左段前缀：c.cnt = [0, 1, 1]
// 3. 合并右段前缀：r=2 时 (2 * 2) % 3 = 1，c.cnt[1] += b.cnt[2](2) -> c.cnt = [0, 3, 1]
// 4. 查询 [start+1, n] 后直接读取返回结点的 cnt[x] 即可
// 【复杂度分析】
// 时间复杂度：O((n + q) * k * log n)，建树 O(n * k)，每次修改与查询耗时 O(k * log n)。
// 空间复杂度：O(n * k)，线段树节点数组占用 4n 个节点。
// ============================================================================

class Node {
    l: number;
    r: number;
    prod: number;
    cnt: number[];

    constructor(l: number, r: number, k: number) {
        this.l = l;
        this.r = r;
        this.prod = 1;
        this.cnt = Array(k).fill(0);
    }
}

class SegmentTree {
    private k: number;
    private tr: Node[];

    constructor(nums: number[], k: number) {
        this.k = k;
        this.tr = Array(nums.length << 2);
        this.build(1, 1, nums.length, nums);
    }

    // 合并左右区间节点：整段乘积相乘，右段前缀经左段总积映射后累加
    private merge(a: Node, b: Node): Node {
        const c = new Node(0, 0, this.k);
        c.prod = (a.prod * b.prod) % this.k;
        c.cnt = a.cnt.slice();
        for (let r = 0; r < this.k; ++r) {
            // 将右段前缀余数 r 映射到 (a.prod * r) % k
            c.cnt[(a.prod * r) % this.k] += b.cnt[r];
        }
        return c;
    }

    private pushup(u: number): void {
        const p = this.merge(this.tr[u << 1], this.tr[(u << 1) | 1]);
        this.tr[u].prod = p.prod;
        this.tr[u].cnt = p.cnt;
    }

    private build(u: number, l: number, r: number, nums: number[]): void {
        this.tr[u] = new Node(l, r, this.k);
        if (l === r) {
            const v = nums[l - 1] % this.k;
            this.tr[u].prod = v;
            this.tr[u].cnt[v] = 1;
            return;
        }
        const mid = (l + r) >> 1;
        this.build(u << 1, l, mid, nums);
        this.build((u << 1) | 1, mid + 1, r, nums);
        this.pushup(u);
    }

    modify(u: number, x: number, v: number): void {
        if (this.tr[u].l === this.tr[u].r) {
            // 单点修改叶子节点并重置其前缀余数计数
            v %= this.k;
            this.tr[u].prod = v;
            this.tr[u].cnt.fill(0);
            this.tr[u].cnt[v] = 1;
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

    query(u: number, l: number, r: number): Node {
        if (this.tr[u].l >= l && this.tr[u].r <= r) {
            return this.tr[u];
        }
        const mid = (this.tr[u].l + this.tr[u].r) >> 1;
        if (r <= mid) {
            return this.query(u << 1, l, r);
        }
        if (l > mid) {
            return this.query((u << 1) | 1, l, r);
        }
        return this.merge(this.query(u << 1, l, r), this.query((u << 1) | 1, l, r));
    }
}

function resultArray(nums: number[], k: number, queries: number[][]): number[] {
    const n = nums.length;
    const tree = new SegmentTree(nums, k);
    const ans: number[] = [];
    for (const [idx, val, start, x] of queries) {
        tree.modify(1, idx + 1, val);
        // 修改后查询 [start+1, n] 区间余数为 x 的方案数
        ans.push(tree.query(1, start + 1, n).cnt[x]);
    }
    return ans;
}
