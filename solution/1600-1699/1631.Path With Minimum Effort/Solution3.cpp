// clang-format off
// ============================================================================
// 1631. 最小体力消耗路径 - 方法三：堆优化 Dijkstra 算法
// 【算法思路】
// 将路径代价定义为沿途边权的最大值而非累加和，仍满足无负权边的最优子结构，可直接套用堆优化 Dijkstra 算法。
// 维护 dist[i][j] 表示从 (0, 0) 到 (i, j) 的最小体力消耗，初始 dist[0][0] = 0；每次从小根堆弹出当前代价最小的格子 (t, i, j)，向四邻松弛 d = max(t, |h[x][y] - h[i][j]|)，若 d < dist[x][y] 则更新并入堆。
// 【图示推演】
// 以 heights = [[1,2,2],[3,8,2],[5,3,5]] 为例：
// 弹出 (0, 0,0) -> 松弛 (0,1) 得 1，(1,0) 得 2
// 弹出 (1, 0,1) -> 松弛 (0,2) 得 1 -> (1,2) 得 1 -> (2,2) 得 3
// 弹出 (2, 1,0) -> (2,0) 得 2 -> (2,1) 得 2 -> 松弛 (2,2) 由 3 降至 2 -> 最终 dist[2][2] = 2
// 【复杂度分析】
// 时间复杂度：O(mn log(mn))，堆优化 Dijkstra 处理 mn 个顶点与约 4mn 条边。
// 空间复杂度：O(mn)，存储 dist 数组与优先队列。
// ============================================================================
// clang-format on

class Solution {
public:
    int minimumEffortPath(vector<vector<int>>& heights) {
        int m = heights.size(), n = heights[0].size();
        int dist[m][n];
        memset(dist, 0x3f, sizeof(dist));
        dist[0][0] = 0;
        int dirs[5] = {0, 1, 0, -1, 0};
        using T = tuple<int, int, int>;
        // 小根堆按当前路径最大高度差排序
        priority_queue<T, vector<T>, greater<T>> pq;
        pq.emplace(0, 0, 0);
        while (!pq.empty()) {
            auto [t, i, j] = pq.top();
            pq.pop();
            for (int k = 0; k < 4; ++k) {
                int x = i + dirs[k], y = j + dirs[k + 1];
                if (x < 0 || x >= m || y < 0 || y >= n) {
                    continue;
                }
                // 瓶颈路径松弛：新代价为当前代价与边权的较大值
                int d = max(t, abs(heights[x][y] - heights[i][j]));
                if (d < dist[x][y]) {
                    // 找到更优路径时更新 dist 并入堆
                    dist[x][y] = d;
                    pq.emplace(d, x, y);
                }
            }
        }
        return dist[m - 1][n - 1];
    }
};