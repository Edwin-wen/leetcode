// ============================================================================
// 2555. 两个线段获得的最多奖品 - 方法一：动态规划 + 二分查找
//
// 【算法思路】
// 奖品坐标已按非递减有序排列，两条长度均为 k 的线段可看作互不重叠地覆盖两段连续下标（若重叠可平移分开而不减少覆盖数）。
// 定义 f[i] 表示仅在前 i 个奖品中放置一条长度为 k 的线段所能获得的最大奖品数（f[0] = 0）。
// 枚举第二条线段的右端点落在第 i 个奖品位置 x = prizePositions[i-1] 上，二分查找最左下标 j
// 使得 prizePositions[j] >= x - k，则第二条线段覆盖 i - j 个奖品，第一条线段在前 j 个奖品中最多覆盖 f[j] 个，
// 用 f[j] + i - j 更新答案，同时维护前缀最优 f[i] = max(f[i-1], i - j)。
//
// 【图示推演】
// 以 prizePositions = [1, 1, 2, 2, 3, 3, 5], k = 2 为例：
//   i=6, x=3: x-k=1 -> j=0, 本段覆盖 6 个, f[6]=6, ans=6
//   i=7, x=5: x-k=3 -> j=4 (首个 >=3 的下标), 本段覆盖 7-4=3 个
//   此时 f[4]=4（前 4 个 [1,1,2,2] 覆盖 4 个），ans = max(6, 4+3) = 7。
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，其中 n 为奖品总数，每个位置做一次二分查找耗时 O(log n)。
// 空间复杂度：O(n)，前缀 DP 数组 f 占用 O(n) 空间。
// ============================================================================

function maximizeWin(prizePositions: number[], k: number): number {
    const n = prizePositions.length;
    const f: number[] = Array(n + 1).fill(0);
    let ans = 0;
    const search = (x: number): number => {
        let left = 0;
        let right = n;
        // 手写 lower_bound 二分查找首个 >= x 的位置
        while (left < right) {
            const mid = (left + right) >> 1;
            if (prizePositions[mid] >= x) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    };
    for (let i = 1; i <= n; ++i) {
        const x = prizePositions[i - 1];
        const j = search(x - k);
        // 组合前缀单段最优 f[j] 与当前线段覆盖数 i - j
        ans = Math.max(ans, f[j] + i - j);
        // 递推更新前缀单段最优值 f[i]
        f[i] = Math.max(f[i - 1], i - j);
    }
    return ans;
}
