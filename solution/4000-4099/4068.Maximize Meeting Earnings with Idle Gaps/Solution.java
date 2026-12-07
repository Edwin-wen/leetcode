// clang-format off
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
// clang-format on

class Solution {
    public long maxEarnings(int[][] meetings) {
        int n = meetings.length;
        // 按会议结束时间升序排序
        Arrays.sort(meetings, (a, b) -> a[1] - b[1]);

        // preMax[k] 维护前 k 场会议中 f[j] - end_j 的前缀最大值
        long[] preMax = new long[n + 1];
        Arrays.fill(preMax, Long.MIN_VALUE / 2);

        long ans = 0;

        for (int i = 0; i < n; i++) {
            int start = meetings[i][0];
            int end = meetings[i][1];
            int revenue = meetings[i][2];

            long val = revenue;
            if (start >= meetings[0][1]) {
                // 二分找到结束时间 <= start 的会议个数 j 并累加最优前驱贡献
                int j = upperBound(meetings, start, i);
                val += preMax[j] + start;
            }

            ans = Math.max(ans, val);
            // 用当前会议的 val - end 更新 preMax[i + 1]
            preMax[i + 1] = Math.max(preMax[i], val - end);
        }

        return ans;
    }

    private int upperBound(int[][] meetings, int target, int hi) {
        int l = 0, r = hi;
        while (l < r) {
            int m = (l + r) >>> 1;
            if (meetings[m][1] <= target) {
                l = m + 1;
            } else {
                r = m;
            }
        }
        return l;
    }
}