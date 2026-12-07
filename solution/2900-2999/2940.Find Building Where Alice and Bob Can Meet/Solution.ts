// ============================================================================
// 2940. 找到 Alice 和 Bob 可以相遇的建筑 - 方法一：离线排序 + 离散化树状数组
//
// 【题目描述】
// 给你一个下标从 0 开始的正整数数组 heights ，其中 heights[i] 表示第 i 栋建筑的高度。
//
// 如果一个人在建筑 i ，且存在 i < j 的建筑 j 满足 heights[i] < heights[j] ，那么这个人可以移动到建筑 j 。
//
// 给你另外一个数组 queries ，其中 queries[i] = [a_i, b_i] 。第 i 个查询中，Alice 在建筑 a_i ，Bob 在建筑 b_i_ 。
//
// 请你能返回一个数组 ans ，其中 ans[i] 是第 i 个查询中，Alice 和 Bob 可以相遇的 最左边的建筑 。如果对于查询 i ，Alice 和 Bob 不能相遇，令 ans[i] 为 -1 。
//
// 示例 1：
//
// 输入：heights = [6,4,8,5,2,7], queries = [[0,1],[0,3],[2,4],[3,4],[2,2]]
// 输出：[2,5,-1,5,2]
// 解释：第一个查询中，Alice 和 Bob 可以移动到建筑 2 ，因为 heights[0] < heights[2] 且 heights[1] < heights[2] 。
// 第二个查询中，Alice 和 Bob 可以移动到建筑 5 ，因为 heights[0] < heights[5] 且 heights[3] < heights[5] 。
// 第三个查询中，Alice 无法与 Bob 相遇，因为 Alice 不能移动到任何其他建筑。
// 第四个查询中，Alice 和 Bob 可以移动到建筑 5 ，因为 heights[3] < heights[5] 且 heights[4] < heights[5] 。
// 第五个查询中，Alice 和 Bob 已经在同一栋建筑中。
// 对于 ans[i] != -1 ，ans[i] 是 Alice 和 Bob 可以相遇的建筑中最左边建筑的下标。
// 对于 ans[i] == -1 ，不存在 Alice 和 Bob 可以相遇的建筑。
//
// 示例 2：
//
// 输入：heights = [5,3,8,2,6,1,4,6], queries = [[0,7],[3,5],[5,2],[3,0],[1,6]]
// 输出：[7,6,-1,4,6]
// 解释：第一个查询中，Alice 可以直接移动到 Bob 的建筑，因为 heights[0] < heights[7] 。
// 第二个查询中，Alice 和 Bob 可以移动到建筑 6 ，因为 heights[3] < heights[6] 且 heights[5] < heights[6] 。
// 第三个查询中，Alice 无法与 Bob 相遇，因为 Bob 不能移动到任何其他建筑。
// 第四个查询中，Alice 和 Bob 可以移动到建筑 4 ，因为 heights[3] < heights[4] 且 heights[0] < heights[4] 。
// 第五个查询中，Alice 可以直接移动到 Bob 的建筑，因为 heights[1] < heights[6] 。
// 对于 ans[i] != -1 ，ans[i] 是 Alice 和 Bob 可以相遇的建筑中最左边建筑的下标。
// 对于 ans[i] == -1 ，不存在 Alice 和 Bob 可以相遇的建筑。
//
// 提示：
//
// - 1 <= heights.length <= 5 * 10^4
//
// - 1 <= heights[i] <= 10^9
//
// - 1 <= queries.length <= 5 * 10^4
//
// - queries[i] = [a_i, b_i]
//
// - 0 <= a_i, b_i <= heights.length - 1
//
// 【算法思路】
// 将每个查询规范化为 l <= r：若 l == r 或 heights[l] < heights[r]，两人可直接于建筑 r 相遇；否则需在 r 右侧寻找满足 heights[j] > heights[l] 的最小下标 j。
// 将查询按右端点 r 降序离线排序，维护指针 j 从 n - 1 向左扫描，把所有 j > r 的建筑按离散化后的「逆序高度名次」插入维护前缀最小下标的树状数组中；随后查询严格高于 heights[l] 的最小下标即可。
//
// 【图示推演】
// 以 heights = [6, 4, 8, 5, 2, 7], queries = [[0, 1], [0, 3]] 为例：
//   按 r 降序处理查询：
//     q=[0, 3] (l=0, r=3, h[0]=6 >= h[3]=5): 先将 j=5 (h=7), j=4 (h=2) 插入树状数组
//       查询高度 > 6 的最小下标 -> 命中 j=5，ans[1] = 5
//     q=[0, 1] (l=0, r=1, h[0]=6 >= h[1]=4): 再将 j=3 (h=5), j=2 (h=8) 插入树状数组
//       查询高度 > 6 的最小下标 -> 命中 j=2，ans[0] = 2
//
// 【复杂度分析】
// 时间复杂度：O((n + m) log n + m log m)，其中 n、m 分别为建筑数与查询数。
// 空间复杂度：O(n + m)，用于存储离散化数组、树状数组及离线索引。
// ============================================================================

class BinaryIndexedTree {
    private n: number;
    private c: number[];
    private inf: number = 1 << 30;

    constructor(n: number) {
        this.n = n;
        this.c = Array(n + 1).fill(this.inf);
    }

    update(x: number, v: number): void {
        while (x <= this.n) {
            this.c[x] = Math.min(this.c[x], v);
            x += x & -x;
        }
    }

    query(x: number): number {
        let mi = this.inf;
        while (x > 0) {
            mi = Math.min(mi, this.c[x]);
            x -= x & -x;
        }
        return mi === this.inf ? -1 : mi;
    }
}

function leftmostBuildingQueries(heights: number[], queries: number[][]): number[] {
    const n = heights.length;
    const m = queries.length;
    for (const q of queries) {
        if (q[0] > q[1]) {
            [q[0], q[1]] = [q[1], q[0]];
        }
    }
    const idx: number[] = Array(m)
        .fill(0)
        .map((_, i) => i);
    // 将查询下标按右端点 r 从大到小离线排序
    idx.sort((i, j) => queries[j][1] - queries[i][1]);
    const tree = new BinaryIndexedTree(n);
    const ans: number[] = Array(m).fill(-1);
    const s = [...heights];
    s.sort((a, b) => a - b);
    const search = (x: number) => {
        let [l, r] = [0, n];
        while (l < r) {
            const mid = (l + r) >> 1;
            if (s[mid] >= x) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    };
    let j = n - 1;
    for (const i of idx) {
        const [l, r] = queries[i];
        while (j > r) {
            // 将建筑高度离散化并反向映射，使「高度更大」转为树状数组前缀
            const k = n - search(heights[j]) + 1;
            tree.update(k, j);
            --j;
        }
        // 若两人同位置或左侧建筑更矮，可直接在建筑 r 相遇
        if (l === r || heights[l] < heights[r]) {
            ans[i] = r;
        } else {
            const k = n - search(heights[l]);
            // 在树状数组中查询所有高度严格大于 heights[l] 的最左建筑下标
            ans[i] = tree.query(k);
        }
    }
    return ans;
}
