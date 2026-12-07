// clang-format off
// ============================================================================
// 2617. 网格图中最少访问的格子数 - 方法一：优先队列
// 【题目描述】
// 给你一个下标从 0 开始的 m x n 整数矩阵 grid 。你一开始的位置在 左上角 格子 (0, 0) 。
//
// 当你在格子 (i, j) 的时候，你可以移动到以下格子之一：
//
// - 满足 j < k <= grid[i][j] + j 的格子 (i, k) （向右移动），或者
//
// - 满足 i < k <= grid[i][j] + i 的格子 (k, j) （向下移动）。
//
// 请你返回到达 右下角 格子 (m - 1, n - 1) 需要经过的最少移动格子数，如果无法到达右下角格子，请你返回 -1 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：grid = [[3,4,2,1],[4,2,3,1],[2,1,0,0],[2,4,0,0]]
// 输出：4
// 解释：上图展示了到达右下角格子经过的 4 个格子。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：grid = [[3,4,2,1],[4,2,1,1],[2,1,1,0],[3,4,1,0]]
// 输出：3
// 解释：上图展示了到达右下角格子经过的 3 个格子。
//
// 示例 3：
//
// [图示见题面]
//
// 输入：grid = [[2,1,0],[1,0,0]]
// 输出：-1
// 解释：无法到达右下角格子。
//
// 提示：
//
// - m == grid.length
//
// - n == grid[i].length
//
// - 1 <= m, n <= 10^5
//
// - 1 <= m * n <= 10^5
//
// - 0 <= grid[i][j] < m * n
//
// - grid[m - 1][n - 1] == 0
//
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