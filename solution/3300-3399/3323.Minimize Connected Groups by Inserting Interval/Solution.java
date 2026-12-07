// clang-format off
// ============================================================================
// 3323. 通过插入区间最小化连通组 - 方法一：排序 + 二分查找
//
// 【题目描述】
// 给定一个 2 维数组 intervals，其中 intervals[i] = [start_i, end_i] 表示区间 i 的开头和结尾。另外还给定一个整数 k。
//
// 你必须向数组 恰好添加一个 新的区间 [start_new, end_new] 使得：
//
// - 新区间的长度，end_new - start_new 最多为 k。
//
// - 在添加之后，intervals 中 连通组 的数量 最少。
//
// 区间的 连通组 是一起覆盖了从最小点到最大点的连续范围，中间没有间隙的区间的最大集合。下面是一些例子：
//
// - 区间组 [[1, 2], [2, 5], [3, 3]] 是连通的，因为它们一起覆盖了 1 到 5 的范围，中间没有任何间隔。
//
// - 然而，区间组 [[1, 2], [3, 4]] 不是连通的，因为 (2, 3) 段没有被覆盖。
//
// 返回在数组 恰好添加一个 新区间后，连通组的 最小 数量。
//
// 示例 1：
//
// 输入：intervals = [[1,3],[5,6],[8,10]], k = 3
//
// 输出：2
//
// 解释：
//
// 在添加区间 [3, 5] 后，我们有两个连通组：[[1, 3], [3, 5], [5, 6]] 和 [[8, 10]]。
//
// 示例 2:
//
// 输入：intervals = [[5,10],[1,1],[3,3]], k = 1
//
// 输出：3
//
// 解释：
//
// 在添加区间 [1, 1] 后，我们有三个连通组：[[1, 1], [1, 1]]，[[3, 3]]，和 [[5, 10]]。
//
// 提示：
//
// - 1 <= intervals.length <= 10^5
//
// - intervals[i] == [start_i, end_i]
//
// - 1 <= start_i <= end_i <= 10^9
//
// - 1 <= k <= 10^9
//
// 【算法思路】
// 先将所有区间按左端点升序排序并合并所有相交区间，得到互不相交的有序区间列表 merged，此时初始连通组数量为 |merged|。
// 插入一个长度至多为 k 的新区间 [start_new, end_new]，最优策略一定是将其左端对齐某个合并后区间 merged[i] 的右端点 e，从而向右覆盖至 e + k。
// 利用二分查找找到第一个左端点 >= e + k + 1 的区间下标 j，则区间 i..j-1 共 j - i 个区间会被桥接为 1 个连通组，减少 j - i - 1 个连通组；枚举所有 i 取最小连通组数即可。
//
// 【图示推演】
// 以 intervals = [[1,3],[5,6],[8,10]], k = 3 为例：
//   排序合并后 merged = [[1,3], [5,6], [8,10]]，共 3 组
//   i=0: e=3，桥接范围 [3, 6]，找左端 >= 7 的首个下标 j=2 -> 剩余 3-(2-0-1)=2 组
//   i=1: e=6，桥接范围 [6, 9]，找左端 >= 10 的首个下标 j=3 -> 剩余 3-(3-1-1)=2 组
//   i=2: e=10，j=3 -> 剩余 3-(3-2-1)=3 组，最终最小值为 2。
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序耗时 O(n log n)，合并 O(n)，枚举每个合并区间并二分查找 O(n log n)。
// 空间复杂度：O(n)，用于存储合并后的区间数组 merged。
// ============================================================================
// clang-format on

class Solution {
    public int minConnectedGroups(int[][] intervals, int k) {
        // 按区间左端点升序排序，便于线性合并相交区间
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        List<int[]> merged = new ArrayList<>();
        merged.add(intervals[0]);
        for (int i = 1; i < intervals.length; i++) {
            int[] interval = intervals[i];
            int[] last = merged.get(merged.size() - 1);
            // 当前区间与上一个合并区间不重叠则新增，否则扩展右端点
            if (last[1] < interval[0]) {
                merged.add(interval);
            } else {
                last[1] = Math.max(last[1], interval[1]);
            }
        }

        int ans = merged.size();
        for (int i = 0; i < merged.size(); i++) {
            int[] interval = merged.get(i);
            // 二分查找首个左端点 >= e + k + 1 的区间下标 j
            int j = binarySearch(merged, interval[1] + k + 1);
            // 区间 i 到 j-1 合并为 1 组，更新最小连通组数
            ans = Math.min(ans, merged.size() - (j - i - 1));
        }

        return ans;
    }

    private int binarySearch(List<int[]> nums, int x) {
        int l = 0, r = nums.size();
        while (l < r) {
            int mid = (l + r) >> 1;
            if (nums.get(mid)[0] >= x) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }
}
