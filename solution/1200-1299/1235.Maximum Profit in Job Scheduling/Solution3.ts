// ============================================================================
// 1235. 规划兼职工作 - 方法三：动态规划 + 二分查找
//
// 【算法思路】
// 将方法一的记忆化搜索改写为自底向上的迭代动态规划，避免深递归带来的栈溢出风险。
// 将工作按开始时间升序排序，定义 f[i] 表示从第 i 份工作开始能获得的最大报酬，边界 f[n] = 0。
// 从 i = n - 1 倒序填表至 0：二分查找首个开始时间 >= endTime[i] 的工作 j（由于 j > i，f[j] 已计算），转移方程 f[i] = max(f[i + 1], profit[i] + f[j])，最终返回 f[0]。
//
// 【图示推演】
// 按开始时间排序: jobs = [(1,3,50), (2,4,10), (3,5,40), (3,6,70)], f[4]=0
// i=3 (3,6,70): j=4 -> f[3] = max(0, 70+0) = 70
// i=2 (3,5,40): j=4 -> f[2] = max(70, 40+0) = 70
// i=1 (2,4,10): j=4 -> f[1] = max(70, 10+0) = 70
// i=0 (1,3,50): j=2 -> f[0] = max(70, 50+f[2]) = 120
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序与倒序填表中的 n 次二分查找均为 O(n log n)。
// 空间复杂度：O(n)，用于存储排序后的工作数组与 DP 表 f。
// ============================================================================

function jobScheduling(startTime: number[], endTime: number[], profit: number[]): number {
    const n = startTime.length;
    const f = new Array(n + 1).fill(0);
    const idx = new Array(n).fill(0).map((_, i) => i);
    // 通过下标数组按开始时间升序排序
    idx.sort((i, j) => startTime[i] - startTime[j]);
    const search = (x: number, left: number) => {
        let l = left;
        let r = n;
        while (l < r) {
            const mid = (l + r) >> 1;
            if (startTime[idx[mid]] >= x) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    };
    for (let i = n - 1; i >= 0; --i) {
        // 二分查找当前工作结束后的首个相容工作下标 j
        const j = search(endTime[idx[i]], i + 1);
        // 倒序更新从第 i 份工作开始的最大收益
        f[i] = Math.max(f[i + 1], f[j] + profit[idx[i]]);
    }
    return f[0];
}
