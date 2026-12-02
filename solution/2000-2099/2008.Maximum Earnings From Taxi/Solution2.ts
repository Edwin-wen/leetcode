// ============================================================================
// 2008. 出租车的最大盈利 - 方法二：按终点排序动态规划 + 二分查找
//
// 【算法思路】
// 将订单按终点 end 升序排序，定义 f[i] 表示前 i 个订单（1-indexed）能获得的最大盈利，初始 f[0] = 0。
// 对于第 i 个订单（rides[i-1]）：不接单收益为 f[i - 1]；接单则二分查找满足 end < start_i + 1（即 end <= start_i）的最大前缀长度 j，收益为 f[j] + end_i - start_i + tip_i。
// 状态转移：f[i] = max(f[i - 1], f[j] + end_i - start_i + tip_i)，最终答案为 f[m]。
//
// 【图示推演】
// 以 rides = [[1,5,1], [2,5,4]]（按终点排序）为例：
//   i=1([1,5,1]): 二分得 j=0, f[1] = max(f[0], f[0]+5) = 5
//   i=2([2,5,4]): 二分得 j=0, f[2] = max(f[1], f[0]+7) = 7
//   最终返回 f[2] = 7
//
// 【复杂度分析】
// 时间复杂度：O(m log m)，其中 m 为 rides 的长度。
// 空间复杂度：O(m)。
// ============================================================================

function maxTaxiEarnings(n: number, rides: number[][]): number {
    // 按订单终点升序排序
    rides.sort((a, b) => a[1] - b[1]);
    const m = rides.length;
    const f: number[] = Array(m + 1).fill(0);
    const search = (x: number, r: number): number => {
        let l = 0;
        while (l < r) {
            const mid = (l + r) >> 1;
            if (rides[mid][1] >= x) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    };
    for (let i = 1; i <= m; ++i) {
        const [st, ed, tip] = rides[i - 1];
        // 二分查找第一个终点 >= st + 1 的下标 j
        const j = search(st + 1, i);
        // 状态转移：在不接单与接单之间取最大收益
        f[i] = Math.max(f[i - 1], f[j] + ed - st + tip);
    }
    return f[m];
}
