// clang-format off
// ============================================================================
// 2617. 网格图中最少访问的格子数 - 方法一：优先队列
// 【算法思路】
// 记 dist[i][j] 为从 (0, 0) 到 (i, j) 的最少访问格子数，初始 dist[0][0] = 1，其余为 -1。
// 到达 (i, j) 只能来自同行左侧某个满足 grid[i][j'] + j' >= j 的格子，或同列上方某个满足 grid[i'][j] + i' >= i 的格子。
// 为每一行和每一列分别维护一个按 dist 排序的小根堆：按行列顺序遍历 (i, j) 时，先弹出堆顶已无法跳到当前位置的过期元素，
// 再用有效堆顶的 dist + 1 松弛 dist[i][j]；若 (i, j) 可达，则将其压入对应的行堆与列堆。
// 【图示推演】
// 按行优先顺序扫描格子 (i, j)：
//   1. 行小根堆 row[i] 弹出 grid[i][j'] + j' < j 的过期堆顶 -> 若非空用 top.dist + 1 更新 dist[i][j]
//   2. 列小根堆 col[j] 弹出 grid[i'][j] + i' < i 的过期堆顶 -> 若非空用 top.dist + 1 更新 dist[i][j]
//   3. 若 dist[i][j] != -1，将 (dist[i][j], j) 入 row[i]，(dist[i][j], i) 入 col[j]
// 【复杂度分析】
// 时间复杂度：O(m * n * log(m * n))，每个格子至多入行堆、列堆各一次并出堆各一次。
// 空间复杂度：O(m * n)，用于 dist 数组与行列优先队列。
// ============================================================================
// clang-format on

class Solution {
public:
    int minimumVisitedCells(vector<vector<int>>& grid) {
        int m = grid.size(), n = grid[0].size();
        vector<vector<int>> dist(m, vector<int>(n, -1));
        using pii = pair<int, int>;
        // 为每行和每列分别维护按距离排序的小根堆
        priority_queue<pii, vector<pii>, greater<pii>> row[m];
        priority_queue<pii, vector<pii>, greater<pii>> col[n];
        dist[0][0] = 1;
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                // 惰性删除同行中已无法跳到列 j 的过期堆顶
                while (!row[i].empty() && grid[i][row[i].top().second] + row[i].top().second < j) {
                    row[i].pop();
                }
                if (!row[i].empty() && (dist[i][j] == -1 || row[i].top().first + 1 < dist[i][j])) {
                    dist[i][j] = row[i].top().first + 1;
                }
                // 惰性删除同列中已无法跳到行 i 的过期堆顶
                while (!col[j].empty() && grid[col[j].top().second][j] + col[j].top().second < i) {
                    col[j].pop();
                }
                if (!col[j].empty() && (dist[i][j] == -1 || col[j].top().first + 1 < dist[i][j])) {
                    dist[i][j] = col[j].top().first + 1;
                }
                if (dist[i][j] != -1) {
                    // 若当前格子可达，将其加入对应行堆和列堆供后续转移
                    row[i].emplace(dist[i][j], j);
                    col[j].emplace(dist[i][j], i);
                }
            }
        }
        return dist[m - 1][n - 1];
    }
};