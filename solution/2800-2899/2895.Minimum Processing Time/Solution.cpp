// clang-format off
// ============================================================================
// 2895. 最小处理时间 - 方法一：贪心 + 排序
//
// 【算法思路】
// 每颗处理器有 4 个核心并行工作，其完成时间等于「处理器空闲时间 + 分配给它的 4 个任务中的最大耗时」。
// 根据贪心（排序不等式），越早空闲的处理器应分配耗时最长的 4 个任务，以最小化所有处理器的最大完成时间。
// 将 processorTime 和 tasks 均升序排序，从 tasks 末尾每次步进 -4 取出当前最长任务与最早空闲处理器配对，取最大完成时间即可。
//
// 【图示推演】
// 示例：processorTime = [8, 10], tasks = [2, 2, 3, 1, 8, 7, 4, 5]
// 排序后：processorTime = [8, 10], tasks = [1, 2, 2, 3, 4, 5, 7, 8]
// 处理器 8  分配最长 4 个 [8, 7, 5, 4] -> 完成时间 8 + 8 = 16
// 处理器 10 分配剩余 4 个 [3, 2, 2, 1] -> 完成时间 10 + 3 = 13
// 答案 = max(16, 13) = 16
//
// 【复杂度分析】
// - 时间复杂度：O(n log n)，n 为任务总数，瓶颈在于排序。
// - 空间复杂度：O(log n)，排序所需的递归栈空间。
// ============================================================================
// clang-format on

class Solution {
public:
    int minProcessingTime(vector<int>& processorTime, vector<int>& tasks) {
        sort(processorTime.begin(), processorTime.end());
        sort(tasks.begin(), tasks.end());
        int ans = 0, i = tasks.size() - 1;
        for (int t : processorTime) {
            // 最早空闲处理器配对当前最长任务，更新最大完成时间
            ans = max(ans, t + tasks[i]);
            // 每颗处理器消耗 4 个任务，下标前移 4 位
            i -= 4;
        }
        return ans;
    }
};