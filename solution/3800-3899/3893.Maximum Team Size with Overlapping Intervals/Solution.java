// clang-format off
// ============================================================================
// 3893. 最大重叠区间团队规模 - 方法一：二分查找
// 【题目描述】
// 给定两个整数数组 startTime 和 endTime，长度为 n。
//
// - startTime[i] 表示第 i 个员工的开始时间。
//
// - endTime[i] 表示第 i 个员工的结束时间。
//
// 如果两个员工 i 和 j 的时间区间 有重叠，则他们可以进行互动。两个区间只要 至少有一个 公共时间点，就认为是重叠的。
//
// 如果一个团队中 至少存在一个 员工，可以与团队中的所有其他成员互动，则该团队是 有效的。
//
// 返回一个整数，表示这样的团队的 最大可能规模。
//
// 示例 1：
//
// 输入：startTime = [1,2,3], endTime = [4,5,6]
//
// 输出：3
//
// 解释：
//
// - 对于 i = 0，区间为 [1, 4]。
//
// - 它与 i = 1 的区间 [2, 5] 和 i = 2 的区间 [3, 6] 都有重叠。
//
// - 因此，索引 0 可以与所有其他索引互动，团队规模为 3。
//
// 示例 2：
//
// 输入：startTime = [2,5,8], endTime = [3,7,9]
//
// 输出：1
//
// 解释：
//
// - 对于 i = 0，区间 [2, 3] 与 [5, 7] 和 [8, 9] 都没有重叠。
//
// - 对于 i = 1，区间 [5, 7] 与 [2, 3] 和 [8, 9] 都没有重叠。
//
// - 对于 i = 2，区间 [8, 9] 与 [2, 3] 和 [5, 7] 都没有重叠。
//
// - 因此，没有任何一个索引可以与其他所有人互动，最大团队规模为 1。
//
// 示例 3：
//
// 输入：startTime = [3,4,6], endTime = [8,5,7]
//
// 输出：3
//
// 解释：
//
// - 对于 i = 0，区间为 [3, 8]。
//
// - 它与 i = 1 的区间 [4, 5] 和 i = 2 的区间 [6, 7] 都有重叠。
//
// - 因此，索引 0 可以与所有其他索引互动，团队规模为 3。
//
// 提示：
//
// - 1 <= n == startTime.length == endTime.length <= 10^5
//
// - 0 <= startTime[i] <= endTime[i] <= 10^9
//
// 【算法思路】
// 有效团队中必然存在一个「中心」员工，其时间区间与团队内所有其他成员的区间均有重叠，因此最大团队规模等于所有员工中「与该员工区间重叠的员工总数（含自身）」的最大值。
// 将所有区间的左端点 startTime 与右端点 endTime 分别排序；对任意区间 [l, r]，开始时间 <= r 的人数为 j，结束时间 < l 的人数为 i，两者之差 j - i 即为与 [l, r] 有交集的区间数。
// 【图示推演】
// 以 startTime = [1, 2, 3], endTime = [4, 5, 6] 为例：
//   排序后 startTime = [1, 2, 3], endTime = [4, 5, 6]
//   对区间 [1, 4]：endTime <= 0 的个数 i = 0，startTime <= 4 的个数 j = 3 -> 重叠数 3 - 0 = 3
//   遍历所有区间取最大值，最终返回 3
// 【复杂度分析】
// 时间复杂度：O(n log n)，空间复杂度：O(n)，其中 n 为员工数量。
// ============================================================================
// clang-format on

class Solution {
    public int maximumTeamSize(int[] startTime, int[] endTime) {
        int n = startTime.length;
        int[][] intervals = new int[n][2];
        for (int i = 0; i < n; i++) {
            intervals[i][0] = startTime[i];
            intervals[i][1] = endTime[i];
        }
        // 分别对所有区间的开始时间与结束时间排序
        Arrays.sort(startTime);
        Arrays.sort(endTime);

        int ans = 0;
        for (int[] it : intervals) {
            int l = it[0], r = it[1];

            // 二分统计结束时间严格小于 l 的区间数 i
            int i = search(endTime, l - 1);
            // 二分统计开始时间不大于 r 的区间数 j，j - i 即为重叠区间数
            int j = search(startTime, r);

            ans = Math.max(ans, j - i);
        }

        return ans;
    }

    private int search(int[] arr, int x) {
        int l = 0, r = arr.length;
        while (l < r) {
            int mid = (l + r) >>> 1;
            if (arr[mid] > x) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }
}
