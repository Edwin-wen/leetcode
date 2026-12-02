// clang-format off
// ============================================================================
// 2365. 任务调度器 II - 方法一：哈希表 + 模拟
//
// 【算法思路】
// 任务必须按给定顺序执行，用哈希表 day 记录每种任务下一次允许被执行的最早天数，变量 ans 记录当前天数。
// 依次处理每个任务 task：先令 ans 自增 1 表示进入下一天；若 ans < day[task]，则必须休息至第 day[task] 天（即 ans = max(ans, day[task])）；完成后更新 day[task] = ans + space + 1。
//
// 【图示推演】
// 示例：tasks = [1, 2, 1, 2, 3, 1], space = 3
//   task=1: ans=1 -> day[1]=5  | task=2: ans=2 -> day[2]=6
//   task=1: ans=max(3,5)=5 -> day[1]=9 | task=2: ans=max(6,6)=6 -> day[2]=10
//   task=3: ans=7 -> day[3]=11 | task=1: ans=max(8,9)=9 -> 返回 9
//
// 【复杂度分析】
// 时间复杂度：O(n)，顺序遍历所有任务一次。
// 空间复杂度：O(n)，哈希表记录每种任务的最早可执行天数。
// ============================================================================
// clang-format on

class Solution {
public:
    long long taskSchedulerII(vector<int>& tasks, int space) {
        unordered_map<int, long long> day;
        long long ans = 0;
        for (int& task : tasks) {
            ++ans;
            // 若尚未过冷却期，直接快进到该任务最早可执行的天数 day[task]
            ans = max(ans, day[task]);
            // 更新同类型任务下一次允许执行的最早日期
            day[task] = ans + space + 1;
        }
        return ans;
    }
};