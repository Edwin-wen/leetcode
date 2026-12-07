// ============================================================================
// 1627. 带阈值的图连通性 - 方法一：并查集 + 调和级数枚举倍数
// 【题目描述】
// 有 n 座城市，编号从 1 到 n 。编号为 x 和 y 的两座城市直接连通的前提是： x 和 y 的公因数中，至少有一个 严格大于 某个阈值 threshold 。更正式地说，如果存在整数 z ，且满足以下所有条件，则编号 x 和 y 的城市之间有一条道路：
//
// - x % z == 0
//
// - y % z == 0
//
// - z > threshold
//
// 给你两个整数 n 和 threshold ，以及一个待查询数组，请你判断每个查询 queries[i] = [a_i, b_i] 指向的城市 a_i 和 b_i 是否连通（即，它们之间是否存在一条路径）。
//
// 返回数组 answer ，其中answer.length == queries.length 。如果第 i 个查询中指向的城市 a_i 和 b_i 连通，则 answer[i] 为 true ；如果不连通，则 answer[i] 为 false 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：n = 6, threshold = 2, queries = [[1,4],[2,5],[3,6]]
// 输出：[false,false,true]
// 解释：每个数的因数如下：
// 1: 1
// 2: 1, 2
// 3: 1, 3
// 4: 1, 2, 4
// 5: 1, 5
// 6: 1, 2, 3, 6
// 所有大于阈值的的因数已经加粗标识，只有城市 3 和 6 共享公约数 3 ，因此结果是：
// [1,4] 1 与 4 不连通
// [2,5] 2 与 5 不连通
// [3,6] 3 与 6 连通，存在路径 3--6
//
// 示例 2：
//
// [图示见题面]
//
// 输入：n = 6, threshold = 0, queries = [[4,5],[3,4],[3,2],[2,6],[1,3]]
// 输出：[true,true,true,true,true]
// 解释：每个数的因数与上一个例子相同。但是，由于阈值为 0 ，所有的因数都大于阈值。因为所有的数字共享公因数 1 ，所以所有的城市都互相连通。
//
// 示例 3：
//
// [图示见题面]
//
// 输入：n = 5, threshold = 1, queries = [[4,5],[4,5],[3,2],[2,3],[3,4]]
// 输出：[false,false,false,false,false]
// 解释：只有城市 2 和 4 共享的公约数 2 严格大于阈值 1 ，所以只有这两座城市是连通的。
// 注意，同一对节点 [x, y] 可以有多个查询，并且查询 [x，y] 等同于查询 [y，x] 。
//
// 提示：
//
// - 2
//
// - 0
//
// - 1
//
// - queries[i].length == 2
//
// - 1
//
// - a_i != b_i
//
// 【算法思路】
// 若两座城市存在大于 threshold 的公因数 z，则它们必然同为 z 的倍数；因此只需对每个 z ∈ (threshold, n]，将 z 与它的所有倍数 2z, 3z, ... 在并查集中合并，即可完整建立图的连通分量。
// 预处理完成后，对每个查询 [a, b]，只需在并查集中判断 find(a) == find(b) 即可在近乎 O(1) 时间内回答是否连通。
// 【图示推演】
// 以 n = 6, threshold = 2 为例：
// 枚举 z = 3：合并 (3, 6)；z = 4, 5, 6 无 <= 6 的更大倍数
// 连通块：{1}, {2}, {3, 6}, {4}, {5}
// 查询 [1,4]->false, [2,5]->false, [3,6]->true
// 【复杂度分析】
// 时间复杂度：O((n log n + q) * α(n))，枚举倍数的总次数为调和级数 O(n log n)，q 为查询数。
// 空间复杂度：O(n)，并查集父指针与秩数组占用 O(n) 空间。
// ============================================================================

class UnionFind {
    p: number[];
    size: number[];
    constructor(n: number) {
        this.p = Array(n)
            .fill(0)
            .map((_, i) => i);
        this.size = Array(n).fill(1);
    }

    find(x: number): number {
        if (this.p[x] !== x) {
            // 路径压缩查找根节点
            this.p[x] = this.find(this.p[x]);
        }
        return this.p[x];
    }

    union(a: number, b: number): boolean {
        const [pa, pb] = [this.find(a), this.find(b)];
        if (pa === pb) {
            return false;
        }
        if (this.size[pa] > this.size[pb]) {
            this.p[pb] = pa;
            this.size[pa] += this.size[pb];
        } else {
            this.p[pa] = pb;
            this.size[pb] += this.size[pa];
        }
        return true;
    }
}

function areConnected(n: number, threshold: number, queries: number[][]): boolean[] {
    const uf = new UnionFind(n + 1);
    for (let a = threshold + 1; a <= n; ++a) {
        // 枚举大于 threshold 的公因数 a 及其倍数进行合并
        for (let b = a * 2; b <= n; b += a) {
            uf.union(a, b);
        }
    }
    // 判断每组查询的两个城市是否连通
    return queries.map(([a, b]) => uf.find(a) === uf.find(b));
}
