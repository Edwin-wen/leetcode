// ============================================================================
// 1235. 规划兼职工作 - 方法一：记忆化搜索 + 二分查找
//
// 【算法思路】
// 将所有兼职工作打包为 (startTime, endTime, profit) 并按开始时间升序排序。
// 定义 dfs(i) 表示从第 i 份工作开始考虑能获得的最大报酬：对于第 i 份工作，不选则收益为 dfs(i + 1)；选则通过二分查找找到第一份满足 startTime[j] >= endTime[i] 的工作 j，收益为 profit[i] + dfs(j)。
// 取两者最大值并记忆化存储 f[i]，避免重复子问题计算，最终答案为 dfs(0)。
//
// 【图示推演】
// 按开始时间排序: jobs = [(1,3,50), (2,4,10), (3,5,40), (3,6,70)]
// dfs(3): 选 70 -> 70; dfs(2): max(dfs(3)=70, 40+0) = 70
// dfs(1): 结束后无相容工作, max(dfs(2)=70, 10+0) = 70
// dfs(0): end=3 二分到 j=2, max(dfs(1)=70, 50+dfs(2)=120) = 120
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序与 n 次二分查找均为 O(n log n)。
// 空间复杂度：O(n)，用于存储排序后的工作数组、记忆化数组与递归栈。
// ============================================================================

function jobScheduling(startTime: number[], endTime: number[], profit: number[]): number {
    const n = startTime.length;
    const f = new Array(n).fill(0);
    const idx = new Array(n).fill(0).map((_, i) => i);
    // 通过下标数组按开始时间升序间接排序
    idx.sort((i, j) => startTime[i] - startTime[j]);
    const search = (x: number) => {
        let l = 0;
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
    const dfs = (i: number): number => {
        if (i >= n) {
            return 0;
        }
        if (f[i] !== 0) {
            return f[i];
        }
        // 二分查找当前工作结束后的下一份相容工作 j
        const j = search(endTime[idx[i]]);
        // 记忆化保存跳过与选择当前工作的最大收益
        return (f[i] = Math.max(dfs(i + 1), dfs(j) + profit[idx[i]]));
    };
    return dfs(0);
}
