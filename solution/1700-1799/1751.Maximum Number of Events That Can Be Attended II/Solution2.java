// clang-format off
// ============================================================================
// 1751. 最多可以参加的会议数目 II - 方法二：按结束时间排序 + 前缀动态规划 + 二分查找
//
// 【算法思路】
// 将所有会议按结束时间 endDay 升序排列，定义 f[i][j] 表示在前 i 个会议中最多参加 j 个会议能获得的最大价值和。
// 考虑第 i 个会议 events[i - 1] = [st, ed, val]：
// 1. 不参加：价值为 f[i - 1][j]；
// 2. 参加：在前缀 [0, i - 1) 中二分查找第一个结束时间 >= st 的位置 p，则前 p 个会议均满足 endDay < st，转移为 f[p][j - 1] + val。
// 状态转移：f[i][j] = max(f[i - 1][j], f[p][j - 1] + val)，最终返回 f[n][k]。
//
// 【图示推演】
// 例：events = [[1,2,4], [2,3,1], [3,4,3]]（按结束时间排序）, k = 2
//   i=1([1,2,4]): p=0 -> f[1][1]=4, f[1][2]=4
//   i=2([2,3,1]): p=0 -> f[2][1]=4, f[2][2]=4
//   i=3([3,4,3]): 二分首个 end>=3 得 p=1([1,2,4] 结束于 2<3) -> f[3][2] = max(4, f[1][1]+3) = 7
//
// 【复杂度分析】
// - 时间复杂度：O(n * (k + log n))，排序 O(n log n)，外层枚举 i 做一次二分 O(log n)，内层枚举 j 耗时 O(k)。
// - 空间复杂度：O(nk)，用于二维 DP 数组 f。
// ============================================================================
// clang-format on

class Solution {
    public int maxValue(int[][] events, int k) {
        // 按会议结束时间升序排列
        Arrays.sort(events, (a, b) -> a[1] - b[1]);
        int n = events.length;
        int[][] f = new int[n + 1][k + 1];
        for (int i = 1; i <= n; ++i) {
            int st = events[i - 1][0], val = events[i - 1][2];
            // 二分查找首个结束时间 >= st 的位置 p
            int p = search(events, st, i - 1);
            for (int j = 1; j <= k; ++j) {
                // 状态转移：不参加或参加当前会议
                f[i][j] = Math.max(f[i - 1][j], f[p][j - 1] + val);
            }
        }
        return f[n][k];
    }

    private int search(int[][] events, int x, int hi) {
        int l = 0, r = hi;
        while (l < r) {
            int mid = (l + r) >> 1;
            if (events[mid][1] >= x) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }
}