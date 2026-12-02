// ============================================================================
// 57.  插入区间 - 方法二：一次遍历
//
// 【算法思路】
// 原列表 intervals 本身已按左端点升序且互不重叠，因此无需再次排序，一次线性扫描即可完成插入与合并。
// 维护待插入区间 [st, ed]（初始为 newInterval）及布尔标志 insert：遇到完全在右侧的区间（ed < s）时，若尚未插入则先放入 [st, ed] 并置位 insert，再放当前区间；遇到完全在左侧的区间（e < st）时直接放入当前区间；否则两者重叠，合并更新 st = min(st, s), ed = max(ed, e)。最后若仍未插入则补入 [st, ed]。
//
// 【图示推演】
// 以 intervals = [[1,2],[3,5],[6,7],[8,10],[12,16]], newInterval = [4,8] 为例：
// [1,2]: e(2) < st(4)，完全在左 -> 写入 [1,2]
// [3,5], [6,7], [8,10]: 均与 [st,ed] 相交 -> 依次融合为 [3,8] -> [3,8] -> [3,10]
// [12,16]: ed(10) < s(12)，完全在右 -> 先写入合并后的 [3,10] (insert=true)，再写入 [12,16]
//
// 【复杂度分析】
// 时间复杂度 O(n)：仅单次线性遍历原区间列表。
// 空间复杂度 O(1)：除返回结果外仅使用常数个端点与状态变量。
// ============================================================================

public class Solution {
    public int[][] Insert(int[][] intervals, int[] newInterval) {
        var ans = new List<int[]>();
        int st = newInterval[0], ed = newInterval[1];
        bool insert = false;
        foreach (var interval in intervals) {
            int s = interval[0], e = interval[1];
            // 当前区间位于 [st, ed] 右侧，先确保尚未插入的 [st, ed] 落入结果再写入当前区间
            if (ed < s) {
                if (!insert) {
                    ans.Add(new int[]{st, ed});
                    insert = true;
                }
                ans.Add(interval);
            // 当前区间完全在 [st, ed] 左侧且无交集，直接收入答案
            } else if (st > e) {
                ans.Add(interval);
            } else {
                // 发生重叠时融合两区间边界，暂不写入以继续吞并后续可能相交的区间
                st = Math.Min(st, s);
                ed = Math.Max(ed, e);
            }
        }
        // 循环结束仍未写入 [st, ed]（如处于最右端或空输入），补入末尾
        if (!insert) {
            ans.Add(new int[]{st, ed});
        }
        return ans.ToArray();
    }
}
