// clang-format off
// ============================================================================
// 4068. 考虑空闲时间的会议最大收益 - 方法一：排序 + 二分 + 动态规划
// 【题目描述】
// 给你一个二维整数数组 meetings，其中 meetings[i] = [start_i, end_i, revenue_i] 表示一场会议从时间 start_i 开始，在时间 end_i 结束，并可获得 revenue_i 的收益。
//
// 所有会议均采用 左闭右开区间 [start, end) 表示，因此仅在端点处相接的会议 不视为 重叠。
//
// 你可以选择任意一个会议 非空子集 ，所选会议两两不重叠。每选择一场会议，你都可以获得该会议对应的收益。
//
// 将所选会议按照 开始时间递增 的顺序排列。对于该顺序中每一对相邻会议，你还可以根据它们之间的空闲时间获得额外收益，每单位空闲时间获得 1 单位收益。空闲时间等于后一场会议的开始时间减去前一场会议的结束时间。
//
// 最早一场所选会议开始之前，以及最晚一场所选会议结束之后的空闲时间不会产生收益。如果只选择一场会议，则不会获得任何空闲时间收益。
//
// 返回可以获得的 最大总收益 。
//
// 数组的 子集 是从数组中选择若干元素得到的集合。
//
// 示例 1：
//
// 输入： meetings = [[2,5,4],[6,8,3]]
//
// 输出： 8
//
// 解释：
//
// - 选择两场会议。它们互不重叠，会议收益为 4 + 3 = 7。
//
// - 第一场会议在时间 5 结束，第二场会议在时间 6 开始，因此中间的空闲时间可额外获得 6 - 5 = 1 单位收益。
//
// - 最大总收益为 7 + 1 = 8。
//
// 示例 2：
//
// 输入： meetings = [[3,5,4],[4,7,8],[8,10,3]]
//
// 输出： 12
//
// 解释：
//
// - 选择下标为 1 和 2 的会议。它们互不重叠，会议收益为 8 + 3 = 11。
//
// - 按时间顺序，这两场会议分别从时间 4 到 7、从时间 8 到 10。中间的空闲时间可额外获得 8 - 7 = 1 单位收益。
//
// - 最大总收益为 11 + 1 = 12。
//
// 示例 3：
//
// 输入： meetings = [[1,2,2],[4,5,2],[7,9,3]]
//
// 输出： 11
//
// 解释：
//
// - 选择全部三场会议。它们互不重叠，会议收益为 2 + 2 + 3 = 7。
//
// - 从时间 2 到 4 的空闲时间可额外获得 4 - 2 = 2 单位收益。
//
// - 从时间 5 到 7 的空闲时间可额外获得 7 - 5 = 2 单位收益。
//
// - 最大总收益为 7 + 2 + 2 = 11。
//
// 提示
//
// - 1 <= meetings.length <= 10^5
//
// - meetings[i] = [start_i, end_i, revenue_i]
//
// - 0 <= start_i < end_i <= 10^9
//
// - 1 <= revenue_i <= 10^9
//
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