// clang-format off
// ============================================================================
// 4057. 统计相交区间对 II - 方法一：排序 + 双指针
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
    public long countIntersectingIntervals(int[][] intervals) {
        int n = intervals.length;
        int[] starts = new int[n];
        int[] ends = new int[n];
        for (int i = 0; i < n; i++) {
            starts[i] = intervals[i][0];
            ends[i] = intervals[i][1];
        }
        // 将左端点与右端点分别升序排列
        Arrays.sort(starts);
        Arrays.sort(ends);
        // 使用 long 类型保存总区间对数避免溢出
        long ans = (long) n * (n - 1) / 2;
        int i = 0;
        for (int start : starts) {
            // 双指针统计右端点严格小于当前左端点的区间个数
            while (i < n && ends[i] < start) {
                i++;
            }
            ans -= i;
        }
        return ans;
    }
}