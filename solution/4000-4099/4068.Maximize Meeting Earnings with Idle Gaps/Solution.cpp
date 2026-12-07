// clang-format off
// ============================================================================
// 4068. 考虑空闲时间的会议最大收益 - 方法一：排序 + 二分 + 动态规划
// 【算法思路】
// 将会议按结束时间升序排序，设 f[i] 为最后选择第 i 场会议时的最大总收益。若前一场选满足 end_j <= start_i 的会议 j，则 f[i] = revenue_i + start_i + max(f[j] - end_j)。
// 维护前缀最大值 preMax[k] = max_{j < k}(f[j] - end_j)。处理第 i 场会议时，二分查找首个结束时间大于 start_i 的位置 j，若存在合法前驱则累加 preMax[j] + start_i，并用 f[i] - end_i 更新 preMax[i + 1]。
// 【图示推演】
// 示例: meetings = [[2, 5, 4], [6, 8, 3]] (已按 end 排序)
// i=0 [2,5,4]: 无合法前驱 -> val = 4, ans = 4, preMax[1] = 4 - 5 = -1
// i=1 [6,8,3]: start=6 >= end_0=5, 二分得 j=1 -> val = 3 + preMax[1] + 6 = 8
// ans = max(4, 8) = 8 (收益 4+3=7 加上空闲 6-5=1) -> 返回 8
// 【复杂度分析】
// 时间复杂度：O(n log n)，空间复杂度：O(n)，其中 n 为会议数量。
// ============================================================================
// clang-format on

class Solution {
public:
    long long maxEarnings(vector<vector<int>>& meetings) {
        int n = meetings.size();
        // 按会议结束时间升序排序，使所有可衔接的前驱构成连续前缀
        sort(meetings.begin(), meetings.end(), [](auto& a, auto& b) {
            return a[1] < b[1];
        });

        // preMax[k] 维护前 k 场会议中 f[j] - end_j 的最大值
        vector<long long> preMax(n + 1, LLONG_MIN / 2);
        long long ans = 0;

        for (int i = 0; i < n; i++) {
            int start = meetings[i][0];
            int end = meetings[i][1];
            int revenue = meetings[i][2];

            long long val = revenue;
            if (start >= meetings[0][1]) {
                // 二分查找首个结束时间大于 start 的位置 j，即合法前驱前缀长度
                int j = upper_bound(meetings.begin(), meetings.begin() + i, start,
                            [](int x, const vector<int>& y) {
                                return x < y[1];
                            })
                    - meetings.begin();
                val += preMax[j] + start;
            }

            ans = max(ans, val);
            // 用当前会议的 val - end 更新前缀最大值表
            preMax[i + 1] = max(preMax[i], val - end);
        }

        return ans;
    }
};