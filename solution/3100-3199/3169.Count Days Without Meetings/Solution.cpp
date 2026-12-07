// clang-format off
// ============================================================================
// 3169. 无需开会的工作日 - 方法一：排序
//
// 【算法思路】
// 将所有会议按开始时间升序排序，使用变量 last 维护已处理会议覆盖到的最晚结束天数。
// 遍历每个会议区间 [st, ed]：若 last < st，说明区间 (last, st) 内共有 st - last - 1 天无会议安排，累加到答案中；随后更新 last = max(last, ed)。
// 遍历结束后，将最后一次会议之后的空闲天数 days - last 累加到答案中即可。
//
// 【图示推演】
// 以 days = 10, meetings = [[5,7],[1,3],[9,10]] 为例：
//   排序后: [1,3], [5,7], [9,10]，初始 ans = 0, last = 0
//   [1,3]  -> last(0) < 1，ans += 1 - 0 - 1 = 0，last = 3
//   [5,7]  -> last(3) < 5，ans += 5 - 3 - 1 = 1（第 4 天），last = 7
//   [9,10] -> last(7) < 9，ans += 9 - 7 - 1 = 1（第 8 天），last = 10
//   收尾   -> ans += 10 - 10 = 0，最终返回 2
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，空间复杂度：O(log n)，其中 n 为会议数量。
// ============================================================================
// clang-format on

class Solution {
public:
    int countDays(int days, vector<vector<int>>& meetings) {
        // 按会议开始时间升序排序，便于顺序合并区间并统计间隙
        sort(meetings.begin(), meetings.end());
        int ans = 0, last = 0;
        for (auto& e : meetings) {
            int st = e[0], ed = e[1];
            if (last < st) {
                // 当前会议与先前最晚结束时间存在空档，累加无会议天数
                ans += st - last - 1;
            }
            // 更新已覆盖会议区间的最晚结束时间
            last = max(last, ed);
        }
        // 补上最后一次会议结束到第 days 天之间的空闲天数
        ans += days - last;
        return ans;
    }
};