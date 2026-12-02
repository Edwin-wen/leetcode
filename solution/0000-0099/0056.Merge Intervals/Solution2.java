// clang-format off
// ============================================================================
// 56. 合并区间 - 方法二：排序 + 原地更新结果末尾
//
// 【算法思路】
// 按左端点升序排序后，直接将首个区间放入结果列表 ans，把 ans 的最后一个元素当作当前正在合并的活动区间。
// 遍历后续每个区间 [s, e]：若 ans.back()[1] < s（不重叠），直接追加新区间；否则原地把 ans.back()[1] 更新为 max(ans.back()[1], e)，省去额外端点变量与循环结束后的收尾写入。
//
// 【图示推演】
// 以 intervals = [[1,4], [4,5]] 为例：
// 排序后放入首段：ans = [[1, 4]]
// 遍历 [4, 5]: ans[-1][1](4) >= 4（端点接触即重叠）-> 原地改写右端点 ans[-1][1] = max(4, 5) = 5
// 遍历结束，直接返回 ans = [[1, 5]]
//
// 【复杂度分析】
// 时间复杂度 O(n log n)：排序耗时 O(n log n)，单趟合并耗时 O(n)。
// 空间复杂度 O(log n)：排序栈空间开销（不含返回值）。
// ============================================================================
// clang-format on

class Solution {
    public int[][] merge(int[][] intervals) {
        // 按起点升序排序（本题坐标非负且在 10^4 内，a[0] - b[0] 不会溢出）
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
        List<int[]> ans = new ArrayList<>();
        ans.add(intervals[0]);
        for (int i = 1; i < intervals.length; ++i) {
            int s = intervals[i][0], e = intervals[i][1];
            // 若末尾区间右端严格小于 s 则不重叠，直接追加当前区间
            if (ans.get(ans.size() - 1)[1] < s) {
                ans.add(intervals[i]);
            } else {
                // 存在交集时原地取最大右端点更新结果末尾
                ans.get(ans.size() - 1)[1] = Math.max(ans.get(ans.size() - 1)[1], e);
            }
        }
        return ans.toArray(new int[ans.size()][]);
    }
}