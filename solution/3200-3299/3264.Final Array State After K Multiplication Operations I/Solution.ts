// ============================================================================
// 3264. K 次乘运算后的最终数组 I - 方法一：优先队列（小根堆）+ 模拟
// 【算法思路】
// 每次操作需要找到当前数组中的最小值（若存在多个最小值则取下标最小者），将其乘以 multiplier。
// 使用小根堆维护所有元素下标，比较器以 nums[i] 为第一关键字、下标 i 为第二关键字。循环 k 次：弹出堆顶下标 i，将 nums[i] 乘以 multiplier 后重新入堆即可。
// 【图示推演】
// 以 nums = [2, 1, 3, 5, 6], k = 5, multiplier = 2 为例：
// 1) 最小 nums[1]=1 -> 变为 2: [2, 2, 3, 5, 6]
// 2) 最小 nums[0]=2 (下标更小) -> 变为 4: [4, 2, 3, 5, 6]
// 3) 最小 nums[1]=2 -> 4；4) nums[2]=3 -> 6；5) nums[0]=4 -> 8，最终 [8, 4, 6, 5, 6]。
// 【复杂度分析】
// 时间复杂度 O((n + k) log n)，空间复杂度 O(n)，其中 n 为数组 nums 的长度。
// ============================================================================

function getFinalState(nums: number[], k: number, multiplier: number): number[] {
    const pq = new PriorityQueue<number>((i, j) =>
        // 以元素值为第一关键字、下标为第二关键字构建小根堆
        nums[i] === nums[j] ? i - j : nums[i] - nums[j],
    );

    for (let i = 0; i < nums.length; ++i) {
        pq.enqueue(i);
    }
    while (k--) {
        const i = pq.dequeue()!;
        // 对堆顶最小元素执行乘运算后重新入堆
        nums[i] *= multiplier;
        pq.enqueue(i);
    }
    return nums;
}
