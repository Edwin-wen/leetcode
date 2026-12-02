// clang-format off
// ============================================================================
// 2323. 完成所有工作的最短时间 II - 方法一：贪心 + 排序
// 【算法思路】
// 每个工人恰好负责一项工作，总耗时取决于所有匹配中 ceil(jobs[i] / workers[j]) 的最大值。
// 由贪心交换论证可知，让耗时更长的工作分配给每天工作时间更长的工人，可以最小化最大天数。
// 因此将 jobs 与 workers 均升序排序后一一配对，取 (jobs[i] + workers[i] - 1) / workers[i] 的最大值即可。
// 【图示推演】
// jobs = [5, 2, 4] -> 排序 [2, 4, 5]
// workers = [1, 7, 5] -> 排序 [1, 5, 7]
// 配对耗时: ceil(2/1)=2, ceil(4/5)=1, ceil(5/7)=1 -> 最大值 = 2
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序两个长度为 n 的数组。
// 空间复杂度：O(log n)，排序所需的栈空间。
// ============================================================================
// clang-format on

class Solution {
    public int minimumTime(int[] jobs, int[] workers) {
        // 两数组同时升序排序，按下标一一贪心配对
        Arrays.sort(jobs);
        Arrays.sort(workers);
        int ans = 0;
        for (int i = 0; i < jobs.length; ++i) {
            // 用整数向上取整公式更新完成所有工作的最少天数
            ans = Math.max(ans, (jobs[i] + workers[i] - 1) / workers[i]);
        }
        return ans;
    }
}