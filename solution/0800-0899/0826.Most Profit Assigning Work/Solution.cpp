// clang-format off
// ============================================================================
// 826. 安排工作以达到最大收益 - 方法一：排序 + 双指针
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