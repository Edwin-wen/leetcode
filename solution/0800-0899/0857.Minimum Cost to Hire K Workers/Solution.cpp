// clang-format off
// ============================================================================
// 857. 雇佣 K 名工人的最低成本 - 方法一：贪心 + 优先队列（大根堆）
// 【算法思路】
// 若选定 k 名工人，设总工作质量为 tot、组内统一时薪（单位质量工资）为 r，则每名工人所得 r * q_i >= w_i 要求 r >= max(w_i / q_i)。
// 总成本为 tot * r，因此将所有工人按性价比倒数（单位质量期望工资 ratio = w_i / q_i）升序排列并依次枚举作为组内最大比率。
// 遍历时用大根堆维护当前已选工人的质量 q_i：当堆内超过或等于 k 人时先计算 tot * ratio 更新最小成本，随后弹出堆顶最大质量以保证后续候选人的质量总和 tot 最小。
//
// 【图示推演】
// quality = [10,20,5], wage = [70,50,30], k = 2
// 按 wage/quality 升序: (2.5, q=20), (6.0, q=5), (7.0, q=10)
// 加入 (2.5, 20): 堆=[20], tot=20 (<k)
// 加入 (6.0, 5):  堆=[20, 5], tot=25 (==k) ─> ans=25*6.0=150; 弹出堆顶 20, tot=5
// 加入 (7.0, 10): 堆=[10, 5], tot=15 (==k) ─> ans=min(150, 15*7.0)=105; 弹出 10
// 返回最低总成本 105.0
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序耗时 O(n log n)，每个工人至多入堆出堆一次。
// 空间复杂度：O(n)，用于存储排序数组与大小为 k 的优先队列。
// ============================================================================
// clang-format on

class Solution {
public:
    double mincostToHireWorkers(vector<int>& quality, vector<int>& wage, int k) {
        int n = quality.size();
        vector<pair<double, int>> t(n);
        for (int i = 0; i < n; ++i) {
            // 记录每位工人的「最低单位质量工资」与「工作质量」
            t[i] = {(double) wage[i] / quality[i], quality[i]};
        }
        // 按单位质量工资升序排列，保证当前工人比率可覆盖此前所有工人
        sort(t.begin(), t.end());
        priority_queue<int> pq;
        double ans = 1e18;
        int tot = 0;
        for (auto& [x, q] : t) {
            tot += q;
            pq.push(q);
            if (pq.size() == k) {
                // 凑齐 k 人后用当前最大比率 x 乘总质量 tot 更新最小花费，并弹出最大质量
                ans = min(ans, tot * x);
                tot -= pq.top();
                pq.pop();
            }
        }
        return ans;
    }
};