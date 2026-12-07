// clang-format off
// ============================================================================
// 57. 插入区间 - 方法一：排序 + 区间合并
//
// 【题目描述】
// 给你一个 无重叠的 ，按照区间起始端点排序的区间列表 intervals，其中 intervals[i] = [start_i, end_i] 表示第 i 个区间的开始和结束，并且 intervals 按照 start_i 升序排列。同样给定一个区间 newInterval = [start, end] 表示另一个区间的开始和结束。
//
// 如果两个区间 至少 共享一个点，则认为它们是重叠的。
//
// 在 intervals 中插入区间 newInterval，使得 intervals 依然按照 start_i 升序排列，且区间之间不重叠（如果有必要的话，可以合并区间）。
//
// 返回插入之后的 intervals。
//
// 注意 你不需要原地修改 intervals。你可以创建一个新数组然后返回它。
//
// 示例 1：
//
// 输入：intervals = [[1,3],[6,9]], newInterval = [2,5]
// 输出：[[1,5],[6,9]]
//
// 示例 2：
//
// 输入：intervals = [[1,2],[3,5],[6,7],[8,10],[12,16]], newInterval = [4,8]
// 输出：[[1,2],[3,10],[12,16]]
// 解释：这是因为新的区间 [4,8] 与 [3,5],[6,7],[8,10] 重叠。
//
// 提示：
//
// - 0 <= intervals.length <= 10^4
//
// - intervals[i].length == 2
//
// - 0 <= start_i <= end_i <= 10^5
//
// - intervals 根据 start_i 按 升序 排列
//
// - newInterval.length == 2
//
// - 0 <= start <= end <= 10^5
//
// 【算法思路】
// 直接把新区间 newInterval 追加到 intervals 末尾，问题即化归为「56. 合并区间」。
// 将所有区间按左端点升序排列后，从左向右线性扫描，用结果列表末尾区间与当前区间比对：不重叠则直接追加，重叠则将末尾右端点更新为二者较大值。
//
// 【图示推演】
// 以 intervals = [[1,3], [6,9]], newInterval = [2,5] 为例：
// 追加并按左端排序 -> [[1,3], [2,5], [6,9]]
// 放入 [1,3] -> 读入 [2,5] 与 [1,3] 重叠，末尾更新为 [1,5]
// 读入 [6,9] 与 [1,5] 断开（5 < 6），直接追加 -> 返回 [[1,5], [6,9]]
//
// 【复杂度分析】
// 时间复杂度 O(n log n)：追加后重新排序耗时 O(n log n)，合并扫描耗时 O(n)。
// 空间复杂度 O(n)：构造合并后的区间集合与排序辅助空间。
// ============================================================================
// clang-format on

class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        int[][] newIntervals = new int[intervals.length + 1][2];
        for (int i = 0; i < intervals.length; ++i) {
            newIntervals[i] = intervals[i];
        }
        // 将新区间放入扩容数组末尾，转化为标准合并区间问题
        newIntervals[intervals.length] = newInterval;
        return merge(newIntervals);
    }

    private int[][] merge(int[][] intervals) {
        // 按起点升序排序
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
        List<int[]> ans = new ArrayList<>();
        ans.add(intervals[0]);
        for (int i = 1; i < intervals.length; ++i) {
            int s = intervals[i][0], e = intervals[i][1];
            // 判断是否与答案末尾区间断开，断开则追加、重叠则扩大右端点
            if (ans.get(ans.size() - 1)[1] < s) {
                ans.add(intervals[i]);
            } else {
                ans.get(ans.size() - 1)[1] = Math.max(ans.get(ans.size() - 1)[1], e);
            }
        }
        return ans.toArray(new int[ans.size()][]);
    }
}