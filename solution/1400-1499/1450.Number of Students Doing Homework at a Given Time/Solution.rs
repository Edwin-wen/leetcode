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

impl Solution {
    pub fn busy_student(start_time: Vec<i32>, end_time: Vec<i32>, query_time: i32) -> i32 {
        let mut ans = 0;
        for i in 0..start_time.len() {
            // 检查 query_time 是否在当前学生的作业时间闭区间内
            if start_time[i] <= query_time && end_time[i] >= query_time {
                // 满足条件则计数加 1
                ans += 1;
            }
        }
        ans
    }
}
