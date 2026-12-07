// clang-format off
// ============================================================================
// 2187. 完成旅途的最少时间 - 方法一：二分查找
// 【题目描述】
// 给你一个数组 time ，其中 time[i] 表示第 i 辆公交车完成 一趟旅途 所需要花费的时间。
//
// 每辆公交车可以 连续 完成多趟旅途，也就是说，一辆公交车当前旅途完成后，可以 立马开始 下一趟旅途。每辆公交车 独立 运行，也就是说可以同时有多辆公交车在运行且互不影响。
//
// 给你一个整数 totalTrips ，表示所有公交车 总共 需要完成的旅途数目。请你返回完成 至少 totalTrips 趟旅途需要花费的 最少 时间。
//
// 示例 1：
//
// 输入：time = [1,2,3], totalTrips = 5
// 输出：3
// 解释：
// - 时刻 t = 1 ，每辆公交车完成的旅途数分别为 [1,0,0] 。
// 已完成的总旅途数为 1 + 0 + 0 = 1 。
// - 时刻 t = 2 ，每辆公交车完成的旅途数分别为 [2,1,0] 。
// 已完成的总旅途数为 2 + 1 + 0 = 3 。
// - 时刻 t = 3 ，每辆公交车完成的旅途数分别为 [3,1,1] 。
// 已完成的总旅途数为 3 + 1 + 1 = 5 。
// 所以总共完成至少 5 趟旅途的最少时间为 3 。
//
// 示例 2：
//
// 输入：time = [2], totalTrips = 1
// 输出：2
// 解释：
// 只有一辆公交车，它将在时刻 t = 2 完成第一趟旅途。
// 所以完成 1 趟旅途的最少时间为 2 。
//
// 提示：
//
// - 1 <= time.length <= 10^5
//
// - 1 <= time[i], totalTrips <= 10^7
//
// 【算法思路】
// 在时刻 t 内，所有公交车总共可完成的旅途数为 sum(floor(t / time[i]))，该值随 t 单调非递减，因此可以对答案 t 进行二分查找。
// 二分区间左边界为 1，右边界为 min(time) * totalTrips（仅由最快公交车完成所有旅途的耗时）。每次取中点 mid，若总完成趟数 >= totalTrips 则收缩右边界 right = mid，否则收缩左边界 left = mid + 1。
// 【图示推演】
// 以 time = [1, 2, 3], totalTrips = 5 为例：
// left = 1, right = 1 * 5 = 5
// mid = 3: 完成趟数 = 3/1 + 3/2 + 3/3 = 3 + 1 + 1 = 5 >= 5 -> right = 3
// mid = 2: 完成趟数 = 2/1 + 2/2 + 2/3 = 2 + 1 + 0 = 3 < 5  -> left = 3
// left == right == 3，返回最少时间 3
// 【复杂度分析】
// 时间复杂度：O(n * log(m * k))，其中 n 为 time 长度，m = min(time)，k = totalTrips。
// 空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
    public long minimumTime(int[] time, int totalTrips) {
        int mi = time[0];
        for (int v : time) {
            mi = Math.min(mi, v);
        }
        // 使用 long 防止 min(time) * totalTrips 溢出
        long left = 1, right = (long) mi * totalTrips;
        while (left < right) {
            long cnt = 0;
            long mid = (left + right) >> 1;
            for (int v : time) {
                // 统计时间 mid 内所有公交车完成的总旅途数
                cnt += mid / v;
            }
            // 完成趟数达标时收缩右边界，否则增大左边界
            if (cnt >= totalTrips) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }
}