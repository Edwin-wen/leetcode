// clang-format off
// ============================================================================
// 826. 安排工作以达到最大收益 - 方法一：排序 + 双指针
// 【题目描述】
// 你有 n 个工作和 m 个工人。给定三个数组： difficulty, profit 和 worker ，其中:
//
// - difficulty[i] 表示第 i 个工作的难度，profit[i] 表示第 i 个工作的收益。
//
// - worker[i] 是第 i 个工人的能力，即该工人只能完成难度小于等于 worker[i] 的工作。
//
// 每个工人 最多 只能安排 一个 工作，但是一个工作可以 完成多次 。
//
// - 举个例子，如果 3 个工人都尝试完成一份报酬为 $1 的同样工作，那么总收益为 $3 。如果一个工人不能完成任何工作，他的收益为 $0 。
//
// 返回 在把工人分配到工作岗位后，我们所能获得的最大利润 。
//
// 示例 1：
//
// 输入: difficulty = [2,4,6,8,10], profit = [10,20,30,40,50], worker = [4,5,6,7]
// 输出: 100
// 解释: 工人被分配的工作难度是 [4,4,6,6] ，分别获得 [20,20,30,30] 的收益。
//
// 示例 2:
//
// 输入: difficulty = [85,47,57], profit = [24,66,99], worker = [40,25,25]
// 输出: 0
//
// 提示:
//
// - n == difficulty.length
//
// - n == profit.length
//
// - m == worker.length
//
// - 1 <= n, m <= 10^4
//
// - 1 <= difficulty[i], profit[i], worker[i] <= 10^5
//
// 【算法思路】
// 将所有工作打包为 (难度, 收益) 并按难度升序排列，同时将工人数组 worker 按能力升序排列。
// 由于工人能力单调递增，能完成的工作集合也单调扩大：用指针 i 遍历工作数组，每遇到一个工人 w，就不断将难度 <= w 的工作纳入候选，并同步维护当前可达的最大收益 mx。
// 将每个工人对应的最大收益 mx 累加到总收益 ans 中即可。
// 【图示推演】
// 以 difficulty=[2,4,6,8,10], profit=[10,20,30,40,50], worker=[4,5,6,7] 为例：
//   w=4: 推进 i 覆盖难度 2(10), 4(20) -> mx=20, ans=20
//   w=5: 无新工作满足 <=5 -> mx=20, ans=40
//   w=6: 推进 i 覆盖难度 6(30) -> mx=30, ans=70
//   w=7: 无新工作满足 <=7 -> mx=30, ans=100。
// 【复杂度分析】
// 时间复杂度：O(n log n + m log m)，排序工作和工人各需对数线性时间，双指针扫描 O(n + m)。
// 空间复杂度：O(n)，用于存储打包排序后的工作列表。
// ============================================================================
// clang-format on

class Solution {
public:
    int maxProfitAssignment(vector<int>& difficulty, vector<int>& profit, vector<int>& worker) {
        // 将工人按能力升序排列，便于双指针单调推进
        sort(worker.begin(), worker.end());
        int n = profit.size();
        vector<pair<int, int>> jobs;
        for (int i = 0; i < n; ++i) {
            jobs.emplace_back(difficulty[i], profit[i]);
        }
        // 将工作按难度升序排列
        sort(jobs.begin(), jobs.end());
        int ans = 0, mx = 0, i = 0;
        for (int w : worker) {
            while (i < n && jobs[i].first <= w) {
                // 纳入所有当前工人可胜任的工作，维护历史最大收益 mx
                mx = max(mx, jobs[i++].second);
            }
            ans += mx;
        }
        return ans;
    }
};