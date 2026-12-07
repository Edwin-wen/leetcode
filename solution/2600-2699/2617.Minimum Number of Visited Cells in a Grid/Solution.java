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
    public int minimumVisitedCells(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int[][] dist = new int[m][n];
        // 为每行每列维护按最短距离排序的小根堆
        PriorityQueue<int[]>[] row = new PriorityQueue[m];
        PriorityQueue<int[]>[] col = new PriorityQueue[n];
        for (int i = 0; i < m; ++i) {
            Arrays.fill(dist[i], -1);
            row[i] = new PriorityQueue<>((a, b) -> a[0] == b[0] ? a[1] - b[1] : a[0] - b[0]);
        }
        for (int i = 0; i < n; ++i) {
            col[i] = new PriorityQueue<>((a, b) -> a[0] == b[0] ? a[1] - b[1] : a[0] - b[0]);
        }
        dist[0][0] = 1;
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                // 弹出同行中无法到达列 j 的过期堆顶
                while (!row[i].isEmpty() && grid[i][row[i].peek()[1]] + row[i].peek()[1] < j) {
                    row[i].poll();
                }
                if (!row[i].isEmpty() && (dist[i][j] == -1 || row[i].peek()[0] + 1 < dist[i][j])) {
                    dist[i][j] = row[i].peek()[0] + 1;
                }
                // 弹出同列中无法到达行 i 的过期堆顶
                while (!col[j].isEmpty() && grid[col[j].peek()[1]][j] + col[j].peek()[1] < i) {
                    col[j].poll();
                }
                if (!col[j].isEmpty() && (dist[i][j] == -1 || col[j].peek()[0] + 1 < dist[i][j])) {
                    dist[i][j] = col[j].peek()[0] + 1;
                }
                if (dist[i][j] != -1) {
                    // 当前格子可达时，入行堆与列堆参与后续松弛
                    row[i].offer(new int[] {dist[i][j], j});
                    col[j].offer(new int[] {dist[i][j], i});
                }
            }
        }
        return dist[m - 1][n - 1];
    }
}