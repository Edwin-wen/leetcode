// clang-format off
// ============================================================================
// 3386. 按下时间最长的按钮 - 方法一：一次遍历
// 【算法思路】
// events 已按时间戳递增排序。第一个按钮的按下耗时即为其时间戳 events[0][1]，其余第 k 个按钮的耗时为相邻时间差 d = events[k][1] - events[k-1][1]。
// 线性遍历所有事件，维护当前最大耗时 t 与对应按钮下标 ans：当 d > t，或 d == t 且当前下标更小时更新 ans 和 t。
// 【图示推演】
// 示例 1: events = [[1,2], [2,5], [3,9], [1,15]]
// 初始: ans = 1, t = 2
// k=1: d = 5-2 = 3 > 2 -> ans = 2, t = 3
// k=2: d = 9-5 = 4 > 3 -> ans = 3, t = 4
// k=3: d = 15-9 = 6 > 4 -> ans = 1, t = 6 -> 返回 1
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为事件数量。空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
public:
    int buttonWithLongestTime(vector<vector<int>>& events) {
        // 第一个按钮的按下时长即其时间戳
        int ans = events[0][0], t = events[0][1];
        for (int k = 1; k < events.size(); ++k) {
            int i = events[k][0], t2 = events[k][1], t1 = events[k - 1][1];
            int d = t2 - t1;
            // 耗时更长，或耗时相等但按钮编号更小时更新答案
            if (d > t || (d == t && ans > i)) {
                ans = i;
                t = d;
            }
        }
        return ans;
    }
};
