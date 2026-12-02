// ============================================================================
// 1751. 最多可以参加的会议数目 II - 方法三：按开始时间排序 + 逆序动态规划 + 二分查找
//
// 【算法思路】
// 将方法一的记忆化搜索改写为自底向上的迭代 DP，避免当 n 较大时递归调用栈溢出。
// 按开始时间升序排列后，令 f[i][c] 表示从第 i 个会议起最多参加 c 个会议的最大价值和，从 i = n - 1 倒序填表至 0：
// 对每个 i，先二分找到首个开始时间严格大于 events[i][1] 的后继会议 p（因 p > i，f[p] 已计算完毕），再对 c = 0..k 转移 f[i][c] = max(f[i + 1][c], f[p][c - 1] + val)。
//
// 【图示推演】
// 例：events = [[1,2,4], [2,3,1], [3,4,3]], k = 2（倒序填表）
//   i=2([3,4,3]): p=3 -> f[2][1]=3, f[2][2]=3
//   i=1([2,3,1]): p=3 -> f[1][1]=max(3,1)=3, f[1][2]=3
//   i=0([1,2,4]): p=2 -> f[0][2]=max(f[1][2], f[2][1]+4)=max(3, 7)=7
//
// 【复杂度分析】
// - 时间复杂度：O(n * (k + log n))，每个会议仅执行一次二分查找与 O(k) 状态转移。
// - 空间复杂度：O(nk)，用于二维 DP 数组 f。
// ============================================================================

function maxValue(events: number[][], k: number): number {
    // 按会议开始时间升序排列
    events.sort((a, b) => a[0] - b[0]);
    const n = events.length;
    const f: number[][] = Array.from({ length: n + 1 }, () => Array(k + 1).fill(0));
    const search = (ed: number, lo: number): number => {
        let left = lo;
        let right = n;
        while (left < right) {
            const mid = (left + right) >> 1;
            if (events[mid][0] > ed) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    };
    for (let i = n - 1; i >= 0; --i) {
        const ed = events[i][1],
            val = events[i][2];
        // 二分查找首个开始时间严格大于 ed 的后继会议 p
        const p = search(ed, i + 1);
        for (let c = 0; c <= k; ++c) {
            f[i][c] = f[i + 1][c];
            if (c > 0) {
                // 倒序 DP 转移：比较不参加与参加当前会议的价值
                f[i][c] = Math.max(f[i][c], f[p][c - 1] + val);
            }
        }
    }
    return f[0][k];
}
