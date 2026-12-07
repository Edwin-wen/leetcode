// clang-format off
// ============================================================================
// 3975. 筛选忙碌区间 - 方法一：区间合并
// 【题目描述】
// 给你一个二维整数数组 occupiedIntervals，其中 occupiedIntervals[i] = [start_i, end_i] 表示你处于忙碌状态的一个时间区间。每个区间从 start_i 开始，到 end_i 结束，并且 包含 两个端点。这些区间可能会 重叠。
//
// 此外，另给你两个整数 freeStart 和 freeEnd，它们定义了一个你空闲的时间区间。该空闲区间从 freeStart 开始，到 freeEnd 结束，并且 包含 两个端点。
//
// 你的任务是先将所有重叠或相接的忙碌区间 合并 ，然后从合并后的忙碌区间中 移除 空闲区间内的 所有 整数点。
//
// 如果第二个区间正好从第一个区间结束后的下一个位置开始，则称这两个区间相接。例如，[1, 1] 和 [2, 2] 相接，应合并为 [1, 2]。
//
// 返回按 升序 排列的 剩余 忙碌区间。返回的区间必须 互不重叠 ，并且区间数量应尽可能 最少 。如果没有剩余的忙碌整数点，则返回 空列表 。
//
// 示例 1：
//
// 输入： occupiedIntervals = [[2,6],[4,8],[10,10],[10,12],[14,16]], freeStart = 7, freeEnd = 11
//
// 输出： [[2,6],[12,12],[14,16]]
//
// 解释：
//
// - 合并后，忙碌区间为 [2, 8]、[10, 12] 和 [14, 16]。
//
// - 排除空闲区间 [7, 11] 后，得到 [2, 6]、[12, 12] 和 [14, 16]。
//
// 示例 2：
//
// 输入： occupiedIntervals = [[1,5],[2,3]], freeStart = 3, freeEnd = 8
//
// 输出： [[1,2]]
//
// 解释：
//
// - 合并后，忙碌区间为 [1, 5]。
//
// - 排除空闲区间 [3, 8] 后，得到 [1, 2]。
//
// 提示：
//
// - 1 <= occupiedIntervals.length <= 5 * 10^4
//
// - occupiedIntervals[i].length == 2
//
// - 1 <= start_i <= end_i <= 10^9
//
// - 1 <= freeStart <= freeEnd <= 10^9
//
// 【算法思路】
// 先将所有忙碌区间按左端点升序排序，再合并重叠或相接的区间（由于区间包含整数端点，当 last[1] + 1 >= cur[0] 时即可合并），得到互不重叠且按升序排列的忙碌区间集合 busy。
// 随后遍历 busy 中的每个区间 [s, e]，从中移除空闲区间 [freeStart, freeEnd]：若无交集则完整保留；若有交集，则分别保留左侧剩余部分 [s, freeStart - 1]（当 s < freeStart）和右侧剩余部分 [freeEnd + 1, e]（当 e > freeEnd）。
// 【图示推演】
// 示例：occupiedIntervals = [[2,6],[4,8],[10,10],[10,12],[14,16]], free = [7, 11]
// 1. 排序并合并重叠/相接区间：
//    [2,6] + [4,8] -> [2,8]；[10,10] + [10,12] -> [10,12]；[14,16] 独立
//    得到 busy = [[2,8], [10,12], [14,16]]
// 2. 移除空闲区间 [7, 11]：
//    [2,8]   左侧保留 [2,6]，右侧无剩余 -> [2,6]
//    [10,12] 左侧无剩余，右侧保留 [12,12] -> [12,12]
//    [14,16] 与 [7,11] 无交集 -> [14,16]
// 最终返回 [[2,6], [12,12], [14,16]]。
// 【复杂度分析】
// 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为数组 occupiedIntervals 的长度。
// ============================================================================
// clang-format on

class Solution {
    public List<List<Integer>> filterOccupiedIntervals(
        int[][] occupiedIntervals, int freeStart, int freeEnd) {
        // 按左端点升序排序所有忙碌区间
        Arrays.sort(occupiedIntervals, (a, b) -> a[0] - b[0]);

        List<int[]> busy = new ArrayList<>();
        busy.add(occupiedIntervals[0]);

        for (int i = 1; i < occupiedIntervals.length; i++) {
            int[] cur = occupiedIntervals[i];
            int[] last = busy.get(busy.size() - 1);

            // 不重叠且不相接，将当前区间加入合并列表
            if (last[1] + 1 < cur[0]) {
                busy.add(cur);
            } else {
                // 重叠或相接，更新末尾区间的最大右端点
                last[1] = Math.max(last[1], cur[1]);
            }
        }

        List<List<Integer>> ans = new ArrayList<>();

        for (int[] interval : busy) {
            int s = interval[0], e = interval[1];

            // 与空闲区间无交集，直接保留整个区间
            if (e < freeStart || s > freeEnd) {
                ans.add(Arrays.asList(s, e));
            } else {
                // 保留空闲区间左侧剩余部分
                if (s < freeStart) {
                    ans.add(Arrays.asList(s, freeStart - 1));
                }
                // 保留空闲区间右侧剩余部分
                if (e > freeEnd) {
                    ans.add(Arrays.asList(freeEnd + 1, e));
                }
            }
        }

        return ans;
    }
}