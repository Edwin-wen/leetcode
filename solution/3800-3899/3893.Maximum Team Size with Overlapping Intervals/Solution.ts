// ============================================================================
// 3893. 最大重叠区间团队规模 - 方法一：二分查找
// 【算法思路】
// 有效团队中必然存在一个「中心」员工，其时间区间与团队内所有其他成员的区间均有重叠，因此最大团队规模等于所有员工中「与该员工区间重叠的员工总数（含自身）」的最大值。
// 将所有区间的左端点 startTime 与右端点 endTime 分别排序；对任意区间 [l, r]，开始时间 <= r 的人数为 j，结束时间 < l 的人数为 i，两者之差 j - i 即为与 [l, r] 有交集的区间数。
// 【图示推演】
// 以 startTime = [1, 2, 3], endTime = [4, 5, 6] 为例：
//   排序后 startTime = [1, 2, 3], endTime = [4, 5, 6]
//   对区间 [1, 4]：endTime <= 0 的个数 i = 0，startTime <= 4 的个数 j = 3 -> 重叠数 3 - 0 = 3
//   遍历所有区间取最大值，最终返回 3
// 【复杂度分析】
// 时间复杂度：O(n log n)，空间复杂度：O(n)，其中 n 为员工数量。
// ============================================================================

function maximumTeamSize(startTime: number[], endTime: number[]): number {
    const n = startTime.length;
    const intervals: [number, number][] = Array.from({ length: n }, (_, i) => [
        startTime[i],
        endTime[i],
    ]);

    // 分别对所有区间的开始时间与结束时间排序
    startTime.sort((a, b) => a - b);
    endTime.sort((a, b) => a - b);

    let ans = 0;
    for (const [l, r] of intervals) {
        // 二分统计结束时间严格小于 l 的区间数 i
        const i = search(endTime, l - 1);
        // 二分统计开始时间不大于 r 的区间数 j，j - i 即为重叠区间数
        const j = search(startTime, r);

        ans = Math.max(ans, j - i);
    }

    return ans;
}

function search(arr: number[], x: number): number {
    let l = 0;
    let r = arr.length;
    while (l < r) {
        const mid = (l + r) >> 1;
        if (arr[mid] > x) {
            r = mid;
        } else {
            l = mid + 1;
        }
    }
    return l;
}
