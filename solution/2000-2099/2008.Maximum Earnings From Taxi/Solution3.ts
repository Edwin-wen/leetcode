// ============================================================================
// 2008. 出租车的最大盈利 - 方法三：按起点排序倒序动态规划 + 二分查找
//
// 【算法思路】
// 将订单按起点 start 升序排序，定义后缀状态 f[i] 表示从第 i 个订单开始接单能获得的最大盈利，边界 f[m] = 0。
// 从 i = m - 1 倒序递推至 0，从而规避方法一递归深度过深的风险；每次二分查找第一个起点 >= end_i 的订单下标 j（满足 j > i，f[j] 已计算完成）。
// 状态转移：f[i] = max(f[i + 1], f[j] + end_i - start_i + tip_i)，最终答案为 f[0]。
//
// 【图示推演】
// 以 rides = [[1,5,1], [2,5,4]]（按起点排序）为例，f[2] = 0：
//   i=1([2,5,4]): 二分得 j=2, f[1] = max(f[2], f[2]+7) = 7
//   i=0([1,5,1]): 二分得 j=2, f[0] = max(f[1], f[2]+5) = 7
//   最终返回 f[0] = 7
//
// 【复杂度分析】
// 时间复杂度：O(m log m)，其中 m 为 rides 的长度。
// 空间复杂度：O(m)。
// ============================================================================

function maxTaxiEarnings(n: number, rides: number[][]): number {
    // 按起点升序排序订单
    rides.sort((a, b) => a[0] - b[0]);
    const m = rides.length;
    const f: number[] = Array(m + 1).fill(0);
    const search = (x: number, l: number): number => {
        let r = m;
        while (l < r) {
            const mid = (l + r) >> 1;
            if (rides[mid][0] >= x) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    };
    for (let i = m - 1; i >= 0; --i) {
        const [st, ed, tip] = rides[i];
        // 二分定位首个起点 >= ed 的后续订单下标 j
        const j = search(ed, i + 1);
        // 倒序更新从第 i 单开始的最大盈利 f[i]
        f[i] = Math.max(f[i + 1], f[j] + ed - st + tip);
    }
    return f[0];
}
