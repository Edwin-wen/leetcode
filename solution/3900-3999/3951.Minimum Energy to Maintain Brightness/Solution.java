// clang-format off
// ============================================================================
// 3951. 维持亮度的最小总能量 - 方法一：区间合并
//
// 【题目描述】
// 给你一个整数 n，表示有 n 个灯泡排成一排，下标从 0 到 n - 1。
//
// 同时给你一个整数 brightness 和一个二维整数数组 intervals，其中 intervals[i] = [start_i, end_i] 表示一个 闭 时间区间，在该时间区间内 必须 满足照明要求。
//
// 在每个时间单位，每个灯泡都可以独立地开启或关闭。开启的灯泡会 照亮 其自身的位置及其 相邻 的位置（如果存在）。
//
// 某个单位时间的 总照明度 是被 照亮 的位置数量。每个位置 至多 只计算 一次。
//
// 对于一个单位时间，如果它被 intervals 中 至少 一个时间区间覆盖，那么这个单位时间内 总照明度 必须 至少 为 brightness。如果一个单位时间没有被任何时间区间覆盖，那么所有灯泡可以保持关闭。一个单位时间内开启的一个灯泡消耗 1 单位的能量。
//
// 返回一个整数，表示所需的 最小 总能量。
//
// 示例 1：
//
// 输入： n = 5, brightness = 5, intervals = [[6,12]]
//
// 输出： 14
//
// 解释：
//
// - 开启位于位置 1 和 4 的灯泡。
//
// - 当前序列状态：0 1 0 0 1.
//
// - 全部 5 个位置都被照亮，因此达到了要求的亮度。
//
// - 有效区间长度为 12 - 6 + 1 = 7，因此总能量为 2 * 7 = 14。
//
// 示例 2：
//
// 输入： n = 2, brightness = 1, intervals = [[0,0],[2,2]]
//
// 输出： 2
//
// 解释：
//
// - 在每个有效区间开启一个灯泡。
//
// - 每个区间长度为 1，因此总有效时间为 1 + 1 = 2。
//
// - 总能量为 1 * 2 = 2。
//
// 示例 3：
//
// 输入： n = 4, brightness = 2, intervals = [[1,3],[2,4]]
//
// 输出： 4
//
// 解释：
//
// - 开启一个灯泡。它可以照亮至少 2 个位置。
//
// - 有效区间有重叠，因此总有效时间是 [1,4] 的长度，即 4。
//
// - 总能量为 1 * 4 = 4。
//
// 提示：
//
// - 1 <= n <= 10^6
//
// - 1 <= brightness <= n
//
// - 1 <= intervals.length <= 10^5
//
// - intervals[i] == [start_i, end_i]
//
// - 0 <= start_i <= end_i <= 10^9
//
// 【算法思路】
// 每个开启的灯泡最多照亮自身及左右相邻共 3 个位置，因此每个需要照明的单位时间至少要开启 ceil(brightness / 3) = (brightness + 2) / 3 个灯泡。
// 由于重叠时间区间只需满足一次照明要求，先将 intervals 按左端点排序并合并重叠区间，再将每个合并后区间覆盖的单位时间长度 (end - start + 1) 乘以单时刻最小能量并累加。
//
// 【图示推演】
// 示例：brightness = 5, intervals = [[6, 12]]
// 单时刻最少开启灯泡数：ceil(5 / 3) = (5 + 2) / 3 = 2
// 合并后区间：[6, 12]，覆盖时间点数 m = 12 - 6 + 1 = 7
// 总最小能量 = 2 * 7 = 14
//
// 【复杂度分析】
// 时间复杂度：O(m log m)，其中 m 为区间数组 intervals 的长度，主要耗时在排序。
// 空间复杂度：O(m)，用于存储合并后的区间列表。
// ============================================================================
// clang-format on

class Solution {
    public long minEnergy(int n, int brightness, int[][] intervals) {
        // 按左端点升序排序区间
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        List<int[]> merged = new ArrayList<>();
        merged.add(intervals[0]);
        for (int i = 1; i < intervals.length; i++) {
            int[] x = intervals[i];
            int[] last = merged.get(merged.size() - 1);
            // 合并重叠区间，避免重复计算同一单位时间
            if (last[1] < x[0]) {
                merged.add(x);
            } else {
                last[1] = Math.max(last[1], x[1]);
            }
        }
        long ans = 0;
        for (int[] interval : merged) {
            int start = interval[0];
            int end = interval[1];
            int m = end - start + 1;
            // 单时刻需 ceil(brightness / 3) 能量，乘以区间点数累加
            ans += (brightness + 2L) / 3 * m;
        }
        return ans;
    }
}