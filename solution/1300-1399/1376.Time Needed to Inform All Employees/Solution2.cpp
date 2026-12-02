// clang-format off
// ============================================================================
// 1376. 通知所有员工所需的时间 - 方法二：显式栈
// 【算法思路】
// 为避免 n <= 10^5 的链状树导致递归栈溢出，使用显式栈模拟后序遍历。
// 栈中存 (i, state)：state=0 表示首次访问，先压入 (i, 1) 再压入所有下属 (j, 0)；state=1 表示下属已算完，汇总 time[i] = max(time[j] + informTime[i])。
// 【图示推演】
// 栈初态: [(headID, 0)]
// 展开 (i,0) -> 压入 (i,1) 与所有子员工 (j,0)
// 弹出 (i,1) 时所有子员工 time[j] 已就绪，计算 time[i]，最终返回 time[headID]
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(n)，其中 n 为员工总数。
// ============================================================================
// clang-format on

class Solution {
public:
    int numOfMinutes(int n, int headID, vector<int>& manager, vector<int>& informTime) {
        vector<vector<int>> g(n);
        for (int i = 0; i < n; ++i) {
            if (manager[i] >= 0) {
                // 构建上司到下属的邻接表
                g[manager[i]].push_back(i);
            }
        }
        vector<int> time(n);
        vector<array<int, 2>> stk{{headID, 0}};
        while (!stk.empty()) {
            auto [i, state] = stk.back();
            stk.pop_back();
            // 首次访问压入回溯标记 (i, 1) 并展开所有下属
            if (state == 0) {
                stk.push_back({i, 1});
                for (int j : g[i]) {
                    stk.push_back({j, 0});
                }
            } else {
                int ans = 0;
                for (int j : g[i]) {
                    // 后序回溯：根据已算好的下属耗时更新 time[i]
                    ans = max(ans, time[j] + informTime[i]);
                }
                time[i] = ans;
            }
        }
        return time[headID];
    }
};
