// clang-format off
// ============================================================================
// 4057. 统计相交区间对 II - 方法一：排序 + 双指针
// 【题目描述】
// 给你一个包含 n 个元素的二维整数数组 intervals，其中 intervals[i] = [start_i, end_i] 表示从 start_i 到 end_i 的 闭区间。
//
// 返回满足 0 <= i < j < n，且 intervals[i] 与 intervals[j] 相交 的下标对 (i, j) 的数量。
//
// 如果两个区间至少有一个公共点，则称它们 相交。仅共享一个端点的情况也视为相交。
//
// 示例 1：
//
// 输入： intervals = [[1,2],[2,3],[3,4]]
//
// 输出： 2
//
// 解释：
//
// 共有 2 对相交区间：
//
// - 区间 [1, 2] 和 [2, 3] 在点 2 处相交。
//
// - 区间 [2, 3] 和 [3, 4] 在点 3 处相交。
//
// 示例 2：
//
// 输入： intervals = [[1,5],[2,4],[3,6]]
//
// 输出： 3
//
// 解释：
//
// 共有 3 对相交区间：
//
// - [1, 5] 和 [2, 4] 的交集为 [2, 4]。
//
// - [1, 5] 和 [3, 6] 的交集为 [3, 5]。
//
// - [2, 4] 和 [3, 6] 的交集为 [3, 4]。
//
// 示例 3：
//
// 输入： intervals = [[1,2],[3,4],[5,6]]
//
// 输出： 0
//
// 解释：
//
// 不存在相交的区间对。因此，答案为 0。
//
// 提示：
//
// - 2 <= n == intervals.length <= 10^5
//
// - intervals[i] = [start_i, end_i]
//
// - 0 <= start_i <= end_i <= 10^9
//
// 【算法思路】
// 两个闭区间不相交当且仅当一个区间的右端点严格小于另一个区间的左端点。总区间对数为 n*(n-1)/2（可达 10^10 量级，需使用 64 位整数），减去所有不相交对数即为答案。
// 将所有左端点 starts 与右端点 ends 分别升序排序，顺序遍历每个左端点 start，用单调右移指针 i 统计 ends[i] < start 的区间个数，每个不相交对恰好被统计一次。
// 【图示推演】
// 示例: intervals = [[1, 2], [2, 3], [3, 4]], 总对数 = 3*2/2 = 3
// 排序后: starts = [1, 2, 3], ends = [2, 3, 4]
// start=1: ends[i]<1 -> i=0, ans=3
// start=2: ends[i]<2 -> i=0, ans=3
// start=3: ends[0]=2<3 -> i=1, ans=3-1=2 -> 返回 2
// 【复杂度分析】
// 时间复杂度：O(n log n)，空间复杂度：O(n)，其中 n 为区间数量。
// ============================================================================
// clang-format on

class Solution {
public:
    long long countIntersectingIntervals(vector<vector<int>>& intervals) {
        int n = intervals.size();
        vector<int> starts(n), ends(n);
        for (int i = 0; i < n; i++) {
            starts[i] = intervals[i][0];
            ends[i] = intervals[i][1];
        }
        // 分别对左端点和右端点升序排序
        sort(starts.begin(), starts.end());
        sort(ends.begin(), ends.end());
        // 使用 64 位整数保存总区间对数防止溢出
        long long ans = 1LL * n * (n - 1) / 2;
        int i = 0;
        for (int start : starts) {
            // 双指针推进统计在当前左端点之前已结束的区间数
            while (i < n && ends[i] < start) {
                i++;
            }
            ans -= i;
        }
        return ans;
    }
};