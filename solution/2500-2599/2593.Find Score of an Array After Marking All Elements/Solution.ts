// ============================================================================
// 2593. 标记所有元素后数组的分数 - 方法一：优先队列（小根堆）
//
// 【算法思路】
// 1. 将所有元素以二元组 (nums[i], i) 放入小根堆，按值升序、值相等按下标升序弹出，并用布尔数组 vis 记录元素是否已被标记。
// 2. 每次弹出堆顶最小未标记元素 (x, i)，将 x 累加到总分 ans，同时标记位置 i 及其左右相邻位置 i-1、i+1。
// 3. 随后惰性清理堆顶：若堆顶元素已被标记则不断弹出，直到堆顶未标记或堆为空。
//
// 【图示推演】
// 示例: nums = [2, 1, 3, 4, 5, 2]
// 小根堆按 (值, 下标) 排序: (1,1), (2,0), (2,5), (3,2), (4,3), (5,4)
// 弹出 (1,1): ans=1，标记 0,1,2；清理已标记的 (2,0)
// 弹出 (2,5): ans=3，标记 4,5；清理已标记的 (3,2)
// 弹出 (4,3): ans=7，标记 2,3,4；清理 (5,4) 结束，返回 7
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，空间复杂度：O(n)。
// ============================================================================

interface pair {
    x: number;
    i: number;
}

function findScore(nums: number[]): number {
    const q = new PriorityQueue({
        // 按值升序、下标升序构建小根堆
        compare: (a: pair, b: pair) => (a.x === b.x ? a.i - b.i : a.x - b.x),
    });
    const n = nums.length;
    const vis: boolean[] = new Array(n).fill(false);
    for (let i = 0; i < n; ++i) {
        q.enqueue({ x: nums[i], i });
    }
    let ans = 0;
    while (!q.isEmpty()) {
        const { x, i } = q.dequeue()!;
        if (vis[i]) {
            continue;
        }
        // 累加未标记的最小值并标记其邻域
        ans += x;
        vis[i] = true;
        if (i - 1 >= 0) {
            vis[i - 1] = true;
        }
        if (i + 1 < n) {
            vis[i + 1] = true;
        }
        // 惰性弹出堆顶已被标记的元素
        while (!q.isEmpty() && vis[q.front()!.i]) {
            q.dequeue();
        }
    }
    return ans;
}
