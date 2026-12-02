// clang-format off
// ============================================================================
// 1450. 在既定时间做作业的学生人数 - 方法一：直接遍历
// 【算法思路】
// 第 i 名学生在 queryTime 正在做作业，当且仅当 startTime[i] <= queryTime <= endTime[i]。
// 一次遍历所有学生的起止时间区间，统计满足条件的学生数量即可。
// 【图示推演】
// startTime = [1, 2, 3], endTime = [3, 2, 7], queryTime = 4
// 学生 0: 4 in [1, 3]? 否
// 学生 1: 4 in [2, 2]? 否
// 学生 2: 4 in [3, 7]? 是 -> ans = 1
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(1)，其中 n 为学生人数。
// ============================================================================
// clang-format on

class Solution {
public:
    int busyStudent(vector<int>& startTime, vector<int>& endTime, int queryTime) {
        int ans = 0;
        // 遍历所有学生的作业起止时间区间
        for (int i = 0; i < startTime.size(); ++i) {
            // 判断 queryTime 是否在 [startTime[i], endTime[i]] 闭区间内并累加
            ans += startTime[i] <= queryTime && queryTime <= endTime[i];
        }
        return ans;
    }
};