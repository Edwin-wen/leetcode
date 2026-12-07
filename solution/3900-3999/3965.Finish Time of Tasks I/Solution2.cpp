// clang-format off
// ============================================================================
// 3965. 任务完成时间 I - 方法二：显式栈
//
// 【算法思路】
// 当树退化为长链时递归深度可达 10^5，使用显式栈模拟后序遍历可避免栈溢出。
// 栈中保存 (节点, 状态)：状态 0 表示首次访问，若是叶子直接记录 baseTime[i]，否则压入 (i, 1) 再压入所有子节点 (j, 0)；状态 1 表示子节点已全部算完，汇总 earliest 与 latest 计算 fin[i]。
//
// 【图示推演】
// 示例：0(9) -> 1(5) -> 2(3)
// 入栈/出栈模拟后序：
//   弹出 (0,0) -> 压入 (0,1), (1,0)
//   弹出 (1,0) -> 压入 (1,1), (2,0)
//   弹出 (2,0) -> 叶子, fin[2] = 3
//   弹出 (1,1) -> fin[1] = 3 + (3-3+5) = 8
//   弹出 (0,1) -> fin[0] = 8 + (8-8+9) = 17
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个节点最多入栈出栈两次。
// - 空间复杂度：O(n)，邻接表、完成时间数组及显式栈共占用 O(n) 空间。
// ============================================================================
// clang-format on

class Solution {
public:
    long long finishTime(int n, vector<vector<int>>& edges, vector<int>& baseTime) {
        vector<vector<int>> g(n);
        for (auto& e : edges) {
            g[e[0]].push_back(e[1]);
        }
        vector<long long> fin(n);
        // 显式栈存储 (节点, 状态)，0 表示首次展开，1 表示子节点已算完
        vector<array<int, 2>> stk{{0, 0}};
        while (!stk.empty()) {
            auto [i, state] = stk.back();
            stk.pop_back();
            if (state == 0) {
                if (g[i].empty()) {
                    fin[i] = baseTime[i];
                } else {
                    // 先压入当前节点的后序结算状态，再压入所有子节点
                    stk.push_back({i, 1});
                    for (int j : g[i]) {
                        stk.push_back({j, 0});
                    }
                }
            } else {
                long long earliest = LLONG_MAX;
                long long latest = LLONG_MIN;
                for (int j : g[i]) {
                    earliest = min(earliest, fin[j]);
                    latest = max(latest, fin[j]);
                }
                // 所有子节点完成后，汇总 earliest/latest 计算 fin[i]
                long long ownDuration = (latest - earliest) + baseTime[i];
                fin[i] = latest + ownDuration;
            }
        }
        return fin[0];
    }
};
