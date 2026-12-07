// clang-format off
// ============================================================================
// 4056. 统计相交区间对 I - 方法一：排序 + 双指针
// 【算法思路】
// 两个闭区间不相交当且仅当一个区间的右端点严格小于另一个区间的左端点。总区间对数为 n*(n-1)/2，采用补集思想减去所有不相交对数。
// 将所有左端点 starts 与右端点 ends 分别升序排序，顺序遍历每个左端点 start，用单调右移指针 i 统计 ends[i] < start 的区间个数，每个不相交对恰好被统计一次。
// 【图示推演】
// 示例: intervals = [[1, 2], [2, 3], [3, 4]], 总对数 = 3*2/2 = 3
// 排序后: starts = [1, 2, 3], ends = [2, 3, 4]
// start=1: ends[i]<1 的个数 i=0, ans=3-0=3
// start=2: ends[i]<2 的个数 i=0, ans=3-0=3
// start=3: ends[0]=2<3 -> i=1, ans=3-1=2 -> 返回 2
// 【复杂度分析】
// 时间复杂度：O(n log n)，空间复杂度：O(n)，其中 n 为区间数量。
// ============================================================================
// clang-format on

class Solution {
public:
    int countIntersectingIntervals(vector<vector<int>>& intervals) {
        int n = intervals.size();
        vector<int> starts(n), ends(n);
        for (int i = 0; i < n; i++) {
            starts[i] = intervals[i][0];
            ends[i] = intervals[i][1];
        }
        // 将左端点与右端点分别升序排列
        sort(starts.begin(), starts.end());
        sort(ends.begin(), ends.end());
        // 初始化为全部区间对总数，后续减去不相交对数
        int ans = n * (n - 1) / 2;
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