// ============================================================================
// 632. 最小区间 - 方法二：优先队列（小根堆）
//
// 【算法思路】
// 由于每个列表本身已非递减有序，可用 k 路归并思想维护每个列表的当前指针。
// 用小根堆保存 k 个列表当前的最小值及其 (值, 组号, 组内下标)，同时用变量 max 跟踪当前堆内最大值；每次弹出堆顶最小值 min，用 [min, max] 更新最优区间，并将该列表的下一个元素入堆同时更新 max，直到某一列表耗尽。
//
// 【图示推演】
// 初始各列表首元素入堆: (0,组1), (4,组0), (5,组2), max = 5 => 区间 [0, 5]
// 弹出 0 推进组1 -> 入堆 9, max=9 => 堆 [4,5,9], 区间 [4, 9]
// 弹出 4 推进组0 -> 入堆 10, max=10 => 堆 [5,9,10], 区间 [5, 10]
// 当组1到达 20、组2到达 22、组0到达 24 时, 区间 [20, 24] 长度 4 最短
//
// 【复杂度分析】
// 时间复杂度 O(N log k)，空间复杂度 O(k)，其中 N 为总元素数，k 为列表个数。
// ============================================================================

const smallestRange = (nums: number[][]): number[] => {
    // 初始化小根堆用于动态获取 k 个当前指针中的最小值
    const pq = new PriorityQueue<number[]>((a, b) => a[0] - b[0]);
    const n = nums.length;
    let [l, r, max] = [0, Number.POSITIVE_INFINITY, Number.NEGATIVE_INFINITY];

    // 压入每个列表的首元素并维护当前窗口上界 max
    for (let j = 0; j < n; j++) {
        const x = nums[j][0];
        pq.enqueue([x, j, 0]);
        max = Math.max(max, x);
    }

    // 当所有列表都有元素在堆中时不断弹出最小端并推进指针
    while (pq.size() === n) {
        const [min, j, i] = pq.dequeue();

        // 若 [min, max] 区间更短则更新最优左右端点
        if (max - min < r - l) {
            [l, r] = [min, max];
        }

        const iNext = i + 1;
        // 推进刚弹出元素所属列表的游标，若已到末尾则循环自然结束
        if (iNext < nums[j].length) {
            const next = nums[j][iNext];
            pq.enqueue([next, j, iNext]);
            max = Math.max(max, next);
        }
    }

    return [l, r];
};
