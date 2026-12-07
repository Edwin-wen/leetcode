// clang-format off
// ============================================================================
// 57.  插入区间 - 方法二：一次遍历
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
// clang-format on

class Solution {
public:
    vector<vector<int>> insert(vector<vector<int>>& intervals, vector<int>& newInterval) {
        vector<vector<int>> ans;
        int st = newInterval[0], ed = newInterval[1];
        bool insert = false;
        for (auto& interval : intervals) {
            int s = interval[0], e = interval[1];
            // 当前区间完全在合并段右侧，说明之后再无区间会与 [st, ed] 重叠，先落位 [st, ed]
            if (ed < s) {
                if (!insert) {
                    ans.push_back({st, ed});
                    insert = true;
                }
                ans.push_back(interval);
            // 当前区间完全在 [st, ed] 左侧，直接写入答案
            } else if (e < st) {
                ans.push_back(interval);
            } else {
                // 两区间有交集，扩张合并段 [st, ed] 的覆盖范围
                st = min(st, s);
                ed = max(ed, e);
            }
        }
        // 若直至末尾都未遇到更靠右的区间（或原列表为空），收尾补入 [st, ed]
        if (!insert) {
            ans.push_back({st, ed});
        }
        return ans;
    }
};