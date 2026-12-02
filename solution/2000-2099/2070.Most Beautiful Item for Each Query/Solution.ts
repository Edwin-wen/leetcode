// ============================================================================
// 2070. 每一个查询的最大美丽值 - 方法一：排序 + 离线查询
// 【算法思路】
// 将物品按价格升序排序，同时将查询的下标按查询价格升序排序（离线处理）。
// 按价格从小到大依次处理每个查询，使用单调递增的指针 i 扫描所有价格不超过当前查询价格的物品，
// 同时维护当前已扫描物品的最大美丽值 mx，扫描结束后 mx 即为当前查询的答案并写回原下标位置。
// 【图示推演】
// 示例: items = [[1,2],[2,4],[3,2],[3,5],[5,6]] (已按价格排序)
// queries = [1, 2, 3, 4, 5, 6]
// q=1: 扫入 [1,2] -> mx=2
// q=2: 扫入 [2,4] -> mx=4
// q=3: 扫入 [3,2],[3,5] -> mx=5; q=4 无新物品 -> mx=5
// q=5: 扫入 [5,6] -> mx=6; q=6 无新物品 -> mx=6
// 【复杂度分析】
// 时间复杂度：O(n log n + m log m)，其中 n 为物品数，m 为查询数。
// 空间复杂度：O(m + log n)，用于存储查询下标排序与排序栈空间。
// ============================================================================

function maximumBeauty(items: number[][], queries: number[]): number[] {
    const n = items.length;
    const m = queries.length;
    // 将物品按价格升序排序
    items.sort((a, b) => a[0] - b[0]);
    const idx: number[] = Array(m)
        .fill(0)
        .map((_, i) => i);
    // 将查询下标按查询价格升序排序
    idx.sort((i, j) => queries[i] - queries[j]);
    let [i, mx] = [0, 0];
    const ans: number[] = Array(m).fill(0);
    for (const j of idx) {
        // 双指针单调扫过价格 <= queries[j] 的物品并更新 mx
        while (i < n && items[i][0] <= queries[j]) {
            mx = Math.max(mx, items[i][1]);
            ++i;
        }
        // 将结果写回原查询下标 j
        ans[j] = mx;
    }
    return ans;
}
