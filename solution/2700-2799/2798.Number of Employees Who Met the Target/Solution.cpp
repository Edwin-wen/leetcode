// clang-format off
// ============================================================================
// 2798. 满足目标工作时长的员工数目 - 方法一：遍历计数
//
// 【算法思路】
// 线性遍历数组 hours 中的每个元素 x，判断其是否满足 x >= target。
// 统计所有满足条件的员工人数并返回。
//
// 【图示推演】
// hours = [0, 1, 2, 3, 4], target = 2
// 0 < 2 (否) | 1 < 2 (否) | 2 >= 2 (是) | 3 >= 2 (是) | 4 >= 2 (是)
// 满足条件的员工总数 = 3
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(1)，其中 n 为数组 hours 的长度。
// ============================================================================
// clang-format on

class Solution {
public:
    int numberOfEmployeesWhoMetTarget(vector<int>& hours, int target) {
        // 统计工作时长不小于 target 的员工人数
        return count_if(hours.begin(), hours.end(), [target](int h) { return h >= target; });
    }
};