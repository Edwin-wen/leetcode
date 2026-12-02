// ============================================================================
// 1851. 包含每个查询的最小区间 - 方法一：离线排序 + 优先队列（小根堆）
//
// 【算法思路】
// 1. 将所有区间按左端点升序排序，将所有查询附带原始下标后按查询值升序排序（离线处理）。
// 2. 维护一个小根堆 pq，存储候选区间的 (区间长度, 右端点)。按查询值 x 从小到大依次处理：
//    - 将所有左端点 <= x 的区间加入小根堆；
//    - 将堆顶所有右端点 < x 的已过期区间弹出；
//    - 此时若堆非空，堆顶区间必覆盖 x 且长度最小，将其长度填入对应答案位置。
//
// 【图示推演】
// 以 intervals = [[1,4],[2,4],[3,6],[4,4]], queries = [2,3,4,5] 为例：
//   x=2: 入堆 [1,4](len=4), [2,4](len=3) -> 堆顶 (3,4) -> ans[0]=3
//   x=3: 入堆 [3,6](len=4) -> 堆顶 (3,4) 仍有效 -> ans[1]=3
//   x=4: 入堆 [4,4](len=1) -> 堆顶 (1,4) -> ans[2]=1
//   x=5: 弹出右端 < 5 的 (1,4),(3,4),(4,4) -> 堆顶 (4,6) -> ans[3]=4
//
// 【复杂度分析】
// - 时间复杂度：O(n log n + m log m)，排序及每个区间最多入堆和出堆各一次，其中 n 为区间数，m 为查询数。
// - 空间复杂度：O(n + m)，小根堆与离线查询数组。
// ============================================================================

function minInterval(intervals: number[][], queries: number[]): number[] {
    const n = intervals.length;
    const m = queries.length;

    // 区间按左端点升序，查询按坐标升序离线排序
    intervals.sort((a, b) => a[0] - b[0]);
    const qs = queries.map((x, i) => [x, i] as [number, number]).sort((a, b) => a[0] - b[0]);

    const ans = Array<number>(m).fill(-1);
    const pq = new PriorityQueue<[number, number]>((a, b) =>
        a[0] === b[0] ? a[1] - b[1] : a[0] - b[0],
    );

    let i = 0;
    for (const [x, idx] of qs) {
        // 将左端点 <= x 的区间入小根堆
        while (i < n && intervals[i][0] <= x) {
            const [l, r] = intervals[i];
            pq.enqueue([r - l + 1, r]);
            i++;
        }

        // 弹出堆顶右端点 < x 的过期区间
        while (pq.size() > 0 && pq.front()![1] < x) {
            pq.dequeue();
        }

        if (pq.size() > 0) {
            // 堆顶长度即为包含 x 的最小区间长度
            ans[idx] = pq.front()![0];
        }
    }

    return ans;
}
