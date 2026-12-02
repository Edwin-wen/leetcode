// clang-format off
// ============================================================================
// 1834. 单线程 CPU - 方法一：排序 + 优先队列（小根堆）
//
// 【算法思路】
// 1. 为每个任务附带原始下标后，按入队时间 enqueueTime 升序排序。
// 2. 维护当前时间 t 和小根堆 q（按「执行时间 processingTime 优先、原始下标次之」排序），存放所有已到达（enqueueTime <= t）的待执行任务。
// 3. 若堆为空，说明当前空闲，直接将时间 t 快进到下一未入队任务的入队时间；将所有到达时间 <= t 的任务入堆后，弹出堆顶执行并累加 t += pt。
//
// 【图示推演】
// 以 tasks = [[1,2],[2,4],[3,2],[4,1]] 为例（附下标后已按入队时间有序）：
//   初始 t=0, q=[] -> 堆空，t 跳至 1 -> 任务0(pt=2,idx=0)入堆 -> 弹出 0，ans=[0], t=3
//   t=3 -> 任务1(4,1)、任务2(2,2)入堆 -> 堆顶为 (2,2) -> 弹出 2，ans=[0,2], t=5
//   t=5 -> 任务3(1,3)入堆 -> 堆顶为 (1,3) -> 弹出 3，ans=[0,2,3], t=6
//   t=6 -> 弹出 (4,1) -> ans=[0,2,3,1], t=10，结束
//
// 【复杂度分析】
// - 时间复杂度：O(n log n)，排序与每个任务入堆/出堆各一次均需 O(n log n)。
// - 空间复杂度：O(n)，优先队列与结果数组占用 O(n) 空间。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> getOrder(vector<vector<int>>& tasks) {
        int n = 0;
        // 在每个任务末尾追加原始下标，便于排序后找回编号
        for (auto& task : tasks) task.push_back(n++);
        // 按入队时间 enqueueTime 升序排序
        sort(tasks.begin(), tasks.end());
        using pii = pair<int, int>;
        // 小根堆，按 (执行时间, 原始下标) 字典序优先调度
        priority_queue<pii, vector<pii>, greater<pii>> q;
        int i = 0;
        long long t = 0;
        vector<int> ans;
        while (!q.empty() || i < n) {
            // CPU 空闲时将当前时间 t 快进至下一个到达的任务
            if (q.empty()) t = max(t, (long long) tasks[i][0]);
            // 将所有在当前时间 t 及之前到达的任务加入候选堆
            while (i < n && tasks[i][0] <= t) {
                q.push({tasks[i][1], tasks[i][2]});
                ++i;
            }
            // 取出执行时间最短（同则下标最小）的任务执行
            auto [pt, j] = q.top();
            q.pop();
            ans.push_back(j);
            // 推进当前时间至该任务执行完毕
            t += pt;
        }
        return ans;
    }
};