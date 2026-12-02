// clang-format off
// ============================================================================
// 2054. 两个最好的不重叠活动 - 方法一：排序 + 二分查找
// 【算法思路】
// 将所有活动按开始时间升序排序，预处理后缀最大价值数组 f，其中 f[i] 表示从第 i 个活动到最后一个活动中任选一个活动的最大价值。
// 枚举每个活动 e 作为第一个参加的活动，在排序后的数组中二分查找第一个开始时间严格大于 e[1]（当前结束时间）的活动下标 left；若 left < n，则加上后缀最大值 f[left]，更新全局最大价值和。
// 【图示推演】
// 示例：events = [[1,3,2], [2,4,3], [4,5,2]]（已按开始时间排序）
//   后缀最大值 f = [3, 3, 2, 0]
//   枚举 [1,3,2]：首个 start > 3 为下标 2([4,5,2]) -> 2 + f[2] = 4
//   枚举 [2,4,3]：无 start > 4 -> 仅选自身 3
//   枚举 [4,5,2]：无 start > 5 -> 仅选自身 2；最终答案 4。
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序与 n 次二分查找均为 O(n log n)。
// 空间复杂度：O(n)，用于存储后缀最大值数组 f。
// ============================================================================
// clang-format on

class Solution {
    public int maxTwoEvents(int[][] events) {
        // 按开始时间升序排列所有活动
        Arrays.sort(events, (a, b) -> a[0] - b[0]);
        int n = events.length;
        int[] f = new int[n + 1];
        for (int i = n - 1; i >= 0; --i) {
            // 倒序计算后缀最大价值数组 f
            f[i] = Math.max(f[i + 1], events[i][2]);
        }
        int ans = 0;
        for (int[] e : events) {
            int v = e[2];
            int left = 0, right = n;
            while (left < right) {
                int mid = (left + right) >> 1;
                // 二分查找首个开始时间大于当前活动结束时间 e[1] 的下标
                if (events[mid][0] > e[1]) {
                    right = mid;
                } else {
                    left = mid + 1;
                }
            }
            if (left < n) {
                v += f[left];
            }
            ans = Math.max(ans, v);
        }
        return ans;
    }
}