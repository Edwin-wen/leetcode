// ============================================================================
// 2762. 不间断子数组 - 方法二：单调队列 + 双指针
// 【算法思路】
// 1. 用单调递增队列 minQ 维护窗口最小值下标，单调递减队列 maxQ 维护窗口最大值下标。
// 2. 右端点 r 加入后，若 nums[maxQ[0]] - nums[minQ[0]] > 2，则弹出队首下标更小（更靠左）的极值，并将左端点 l 推进至该下标 + 1。
// 3. 窗口合法后，以 r 结尾的不间断子数组数量为 r - l + 1，累加到答案中。
// 【图示推演】
// 例: nums = [5, 4, 2, 4]
// r=0(5): minQ=[0], maxQ=[0], l=0 -> +1
// r=1(4): minQ=[1], maxQ=[0,1], l=0 -> +2
// r=2(2): minQ=[2], maxQ=[0,1,2] -> 5-2>2 且 maxQ[0]=0<2 -> 弹 0, l=1 -> +2
// r=3(4): minQ=[2,3], maxQ=[1,3], l=1 -> +3 => 总计 8
// 【复杂度分析】
// 时间复杂度：O(n)，每个元素至多入队出队一次；空间复杂度：O(n)。
// ============================================================================

function continuousSubarrays(nums: number[]): number {
    const [minQ, maxQ]: [number[], number[]] = [[], []];
    const n = nums.length;
    let res = 0;

    for (let r = 0, l = 0; r < n; r++) {
        const x = nums[r];
        // 维护单调递增队列 minQ（队首为窗口最小值下标）
        while (minQ.length && nums[minQ.at(-1)!] > x) minQ.pop();
        while (maxQ.length && nums[maxQ.at(-1)!] < x) maxQ.pop();
        minQ.push(r);
        maxQ.push(r);

        // 极差大于 2 时，弹出更靠左的队首并推进左边界 l
        while (minQ.length && maxQ.length && nums[maxQ[0]] - nums[minQ[0]] > 2) {
            if (maxQ[0] < minQ[0]) {
                l = maxQ[0] + 1;
                maxQ.shift();
            } else {
                l = minQ[0] + 1;
                minQ.shift();
            }
        }

        // 累加所有以 r 为右端点的合法子数组个数
        res += r - l + 1;
    }

    return res;
}
