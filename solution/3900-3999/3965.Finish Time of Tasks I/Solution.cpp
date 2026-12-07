// clang-format off
// ============================================================================
// 3965. 任务完成时间 I - 方法一：DFS
//
// 【题目描述】
// 给你一个整数 n，表示项目中的任务数量，编号从 0 到 n - 1。这些任务以任务 0 为根的 树 的形式连接。这由一个长度为 n - 1 的二维整数数组 edges 表示，其中 edges[i] = [u_i, v_i] 表示任务 u_i 是任务 v_i 的父节点。
//
// 同时给你一个长度为 n 的数组 baseTime，其中 baseTime[i] 表示完成任务 i 所需的时间。
//
// 每个任务的 完成时间 计算如下：
//
// - 叶子任务：完成时间为 baseTime[i]。
//
// - 非叶子任务：
//
// - 令 earliest 为其子节点中的 最小 完成时间，latest 为其子节点中的 最大 完成时间。
//
// - 令 ownDuration 为 (latest - earliest) + baseTime[i]。
//
// - 任务 i 的完成时间为 latest + ownDuration。
//
// 返回根任务 0 的完成时间。
//
// 示例 1：
//
// 输入： n = 3, edges = [[0,1],[1,2]], baseTime = [9,5,3]
//
// 输出： 17
//
// 解释：
//
// -
// - 0 9 1 5 2 3
//
// - 任务 2 是叶子节点，因此其完成时间为 baseTime[2] = 3。
//
// - 任务 1 有一个子任务 2：
//
// - earliest = latest = 3
//
// - ownDuration = (latest - earliest) + baseTime[1] = 5
//
// - 任务 1 的完成时间为 3 + 5 = 8
//
// - 任务 0 有一个完成时间为 8 的子任务：
//
// - earliest = latest = 8
//
// - ownDuration = (latest - earliest) + baseTime[0] = 9
//
// - 任务 0 的完成时间为 8 + 9 = 17
//
// 示例 2：
//
// 输入： n = 3, edges = [[0,1],[0,2]], baseTime = [4,7,6]
//
// 输出： 12
//
// 解释：
//
// -
// - 0 4 1 7 2 6
//
// - 任务 1 是叶子节点，因此其完成时间为 baseTime[1] = 7。
//
// - 任务 2 是叶子节点，因此其完成时间为 baseTime[2] = 6。
//
// - 任务 0 有两个子任务，完成时间分别为 7 和 6：
//
// - earliest = 6, latest = 7
//
// - ownDuration = (latest - earliest) + baseTime[0] = (7 - 6) + 4 = 5
//
// - 任务 0 的完成时间为 latest + ownDuration = 7 + 5 = 12
//
// 示例 3：
//
// 输入： n = 4, edges = [[0,1],[0,2],[2,3]], baseTime = [5,8,2,1]
//
// 输出： 18
//
// 解释：
//
// - 任务 1 是叶子节点，因此其完成时间为 baseTime[1] = 8。
//
// - 任务 3 是叶子节点，因此其完成时间为 baseTime[3] = 1。
//
// - 任务 2 有一个子任务 3：
//
// - earliest = latest = 1
//
// - ownDuration = (latest - earliest) + baseTime[2] = 0 + 2 = 2
//
// - 任务 2 的完成时间为 latest + ownDuration = 1 + 2 = 3
//
// - 任务 0 有两个子任务，完成时间分别为 8 和 3：
//
// - earliest = 3, latest = 8
//
// - ownDuration = (latest - earliest) + baseTime[0] = (8 - 3) + 5 = 10
//
// - 任务 0 的完成时间为 latest + ownDuration = 8 + 10 = 18
//
// 提示：
//
// - 1 <= n <= 10^5
//
// - edges.length = n - 1
//
// - edges[i] == [u_i, v_i]
//
// - 0 <= u_i, v_i <= n - 1
//
// - u_i != v_i
//
// - 输入保证 edges 表示一棵有效的树。
//
// - baseTime.length == n
//
// - 1 <= baseTime[i] <= 10^5
//
// - 每个任务的完成时间保证小于 2^53。
//
// 【算法思路】
// 任务依赖构成以 0 为根的有向树，非叶任务的完成时间依赖于其所有子任务的最早与最晚完成时间，适合自底向上后序 DFS。
// 叶子节点直接返回 baseTime[i]；非叶节点遍历子节点求出 earliest 与 latest，自身耗时 ownDuration = (latest - earliest) + baseTime[i]，总完成时间为 latest + ownDuration。
//
// 【图示推演】
// 示例：n = 3, edges = [[0,1],[1,2]], baseTime = [9,5,3]
// 树结构：0(9) -> 1(5) -> 2(3)
// 自底向上计算：
//   dfs(2) = 3 (叶子)
//   dfs(1)：earliest=3, latest=3, own=(3-3)+5=5 -> 3+5 = 8
//   dfs(0)：earliest=8, latest=8, own=(8-8)+9=9 -> 8+9 = 17
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个节点与每条边恰好访问一次。
// - 空间复杂度：O(n)，邻接表与递归栈空间均为 O(n)。
// ============================================================================
// clang-format on

class Solution {
public:
    long long finishTime(int n, vector<vector<int>>& edges, vector<int>& baseTime) {
        vector<vector<int>> g(n);

        // 根据有向边构建父节点到子节点的邻接表
        for (auto& e : edges) {
            g[e[0]].push_back(e[1]);
        }

        auto dfs = [&](this auto&& dfs, int i) -> long long {
            // 叶子任务直接返回其基础耗时 baseTime[i]
            if (g[i].empty()) {
                return baseTime[i];
            }

            long long earliest = LLONG_MAX / 4;
            long long latest = -LLONG_MAX / 4;

            // 递归计算各子任务完成时间，维护最早与最晚完成时间
            for (int j : g[i]) {
                long long a = dfs(j);
                earliest = min(earliest, a);
                latest = max(latest, a);
            }

            // 按题意计算当前任务自身耗时并返回总完成时间
            long long own_duration = (latest - earliest) + baseTime[i];
            return latest + own_duration;
        };

        return dfs(0);
    }
};
