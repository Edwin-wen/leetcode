// ============================================================================
// 4068. 考虑空闲时间的会议最大收益 - 方法一：排序 + 二分 + 动态规划
// 【算法思路】
// 将会议按结束时间升序排序，设 f[i] 为最后选择第 i 场会议时的最大总收益。若前一场选满足 end_j <= start_i 的会议 j，则 f[i] = revenue_i + start_i + max(f[j] - end_j)。
// 维护前缀最大值 preMax[k] = max_{j < k}(f[j] - end_j)。处理第 i 场会议时，二分查找首个结束时间大于 start_i 的位置 j，若存在合法前驱则累加 preMax[j] + start_i，并用 f[i] - end_i 更新 preMax[i + 1]。
// 【图示推演】
// 示例: meetings = [[2, 5, 4], [6, 8, 3]] (已按 end 排序)
// i=0 [2,5,4]: 无合法前驱 -> val = 4, ans = 4, preMax[1] = 4 - 5 = -1
// i=1 [6,8,3]: start=6 >= end_0=5, 二分得 j=1 -> val = 3 + preMax[1] + 6 = 8
// ans = max(4, 8) = 8 (收益 4+3=7 加上空闲 6-5=1) -> 返回 8
// 【复杂度分析】
// 时间复杂度：O(n log n)，空间复杂度：O(n)，其中 n 为会议数量。
// ============================================================================

function maxEarnings(meetings: number[][]): number {
    const n = meetings.length;
    // 按结束时间升序排序，保证合法前驱会议构成一个前缀
    meetings.sort((a, b) => a[1] - b[1]);

    const preMax = new Array<number>(n + 1).fill(-Infinity);
    let ans = 0;

    for (let i = 0; i < n; i++) {
        const start = meetings[i][0];
        const end = meetings[i][1];
        const revenue = meetings[i][2];

        let val = revenue;
        if (start >= meetings[0][1]) {
            let l = 0;
            let r = i;
            // 二分查找首个结束时间大于 start 的位置 l
            while (l < r) {
                const m = (l + r) >> 1;
                if (meetings[m][1] <= start) {
                    l = m + 1;
                } else {
                    r = m;
                }
            }
            // 累加最优前驱贡献 preMax[l] + start
            val += preMax[l] + start;
        }

        ans = Math.max(ans, val);
        // 更新前缀最大值 preMax[i + 1] = max(preMax[i], val - end)
        preMax[i + 1] = Math.max(preMax[i], val - end);
    }

    return ans;
}
