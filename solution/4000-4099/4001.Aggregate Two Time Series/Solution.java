// clang-format off
// ============================================================================
// 4001. 聚合两个时间序列 - 方法一：双指针
// 【算法思路】
// 两个时间序列均按 timestamp 严格递增。缺失时间戳取「下一个更晚时间戳」的值，意味着双指针指向的当前元素正好是另一序列在更早时间点上的补齐值。
// 用指针 i、j 同步归并：每次取较小时间戳并累加 v1 + v2（相等时双指针同移，否则仅较小者右移）；某一序列结束后，另一序列剩余元素直接追加（对端补 0）。
// 【图示推演】
// series1 = [[1,3],[4,1]], series2 = [[2,2],[5,2]]
// i=0(1,3), j=0(2,2): t1<t2 -> 输出 [1, 3+2=5], i->1
// i=1(4,1), j=0(2,2): t2<t1 -> 输出 [2, 1+2=3], j->1
// i=1(4,1), j=1(5,2): t1<t2 -> 输出 [4, 1+2=3], i->2(耗尽)
// 剩余 j=1(5,2): 直接追加 [5, 2] -> 结果 [[1,5],[2,3],[4,3],[5,2]]
// 【复杂度分析】
// 时间复杂度 O(m + n)，空间复杂度 O(m + n)，m、n 为两序列长度。
// ============================================================================
// clang-format on

class Solution {
    public List<List<Integer>> aggregateTimeSeries(int[][] series1, int[][] series2) {
        int m = series1.length, n = series2.length;
        int i = 0, j = 0;
        List<List<Integer>> ans = new ArrayList<>();

        while (i < m && j < n) {
            int t1 = series1[i][0], v1 = series1[i][1];
            int t2 = series2[j][0], v2 = series2[j][1];

            // 时间戳相同：两值相加并同时推进两个指针
            if (t1 == t2) {
                ans.add(List.of(t1, v1 + v2));
                i++;
                j++;
            // t1 更早：series2 在 t1 缺失，借用更晚的 v2 参与求和
            } else if (t1 < t2) {
                ans.add(List.of(t1, v1 + v2));
                i++;
            } else {
                ans.add(List.of(t2, v1 + v2));
                j++;
            }
        }

        // series2 已耗尽无更晚时间戳，series1 剩余项按原值追加
        while (i < m) {
            ans.add(List.of(series1[i][0], series1[i][1]));
            i++;
        }

        while (j < n) {
            ans.add(List.of(series2[j][0], series2[j][1]));
            j++;
        }

        return ans;
    }
}