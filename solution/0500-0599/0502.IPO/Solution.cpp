// clang-format off
// ============================================================================
// 502. IPO - 方法一：贪心 + 优先队列（双堆）
//
// 【算法思路】
// 当前总资本 w 只增不减，已满足启动门槛的项目之后始终可用。先将所有项目按启动资本 capital[i] 放入小根堆 q1。
// 每轮在最多 k 次选择内，把 q1 中所有启动资本不超过 w 的项目弹出并把纯利润压入大根堆 q2；随后贪心地从 q2 取出最大纯利润累加到 w，若 q2 为空则提前结束。
//
// 【图示推演】
// 以 k = 2, w = 0, profits = [1, 2, 3], capital = [0, 1, 1] 为例：
// 初始小根堆 q1: [(0,1), (1,2), (1,3)]，大根堆 q2: []
// 第 1 轮 (w=0)：解锁 (0,1) 入 q2=[1] -> 选利润 1，w 增至 1
// 第 2 轮 (w=1)：解锁 (1,2), (1,3) 入 q2=[3, 2] -> 选利润 3，w 增至 4 -> 返回 4
//
// 【复杂度分析】
// 时间复杂度 O((n + k) log n)，空间复杂度 O(n)，其中 n 为项目总数。
// ============================================================================
// clang-format on

using pii = pair<int, int>;

class Solution {
public:
    int findMaximizedCapital(int k, int w, vector<int>& profits, vector<int>& capital) {
        priority_queue<pii, vector<pii>, greater<pii>> q1;
        int n = profits.size();
        // 将所有项目按 (启动资本, 纯利润) 存入小根堆 q1
        for (int i = 0; i < n; ++i) {
            q1.push({capital[i], profits[i]});
        }
        priority_queue<int> q2;
        while (k--) {
            // 把所有启动资本不超过当前资金 w 的项目解锁放入利润大根堆 q2
            while (!q1.empty() && q1.top().first <= w) {
                q2.push(q1.top().second);
                q1.pop();
            }
            if (q2.empty()) {
                break;
            }
            // 贪心选择当前可做项目中利润最高的一项并累加资本
            w += q2.top();
            q2.pop();
        }
        return w;
    }
};