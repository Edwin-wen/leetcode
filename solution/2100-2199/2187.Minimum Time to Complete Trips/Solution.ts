// ============================================================================
// 2187. 完成旅途的最少时间 - 方法一：二分查找
// 【算法思路】
// 在时刻 t 内，所有公交车总共可完成的旅途数为 sum(floor(t / time[i]))，该值随 t 单调非递减，因此可以对答案 t 进行二分查找。
// 二分区间左边界为 1，右边界为 min(time) * totalTrips（仅由最快公交车完成所有旅途的耗时）。每次取中点 mid，若总完成趟数 >= totalTrips 则收缩右边界 right = mid，否则收缩左边界 left = mid + 1。
// 【图示推演】
// 以 time = [1, 2, 3], totalTrips = 5 为例：
// left = 1, right = 1 * 5 = 5
// mid = 3: 完成趟数 = 3/1 + 3/2 + 3/3 = 3 + 1 + 1 = 5 >= 5 -> right = 3
// mid = 2: 完成趟数 = 2/1 + 2/2 + 2/3 = 2 + 1 + 0 = 3 < 5  -> left = 3
// left == right == 3，返回最少时间 3
// 【复杂度分析】
// 时间复杂度：O(n * log(m * k))，其中 n 为 time 长度，m = min(time)，k = totalTrips。
// 空间复杂度：O(1)。
// ============================================================================

function minimumTime(time: number[], totalTrips: number): number {
    let left = 1n;
    // 使用 BigInt 防止上界计算与位运算溢出
    let right = BigInt(Math.min(...time)) * BigInt(totalTrips);
    while (left < right) {
        const mid = (left + right) >> 1n;
        // 累加在时间 mid 内所有公交车完成的旅途总数
        const cnt = time.reduce((acc, v) => acc + mid / BigInt(v), 0n);
        // 若总趟数达标则向左收缩右边界
        if (cnt >= BigInt(totalTrips)) {
            right = mid;
        } else {
            left = mid + 1n;
        }
    }
    return Number(left);
}
